-- ===================================================
-- 银行业务管理系统 - 存储过程脚本
-- ===================================================

USE bank_db;

-- ===================================================
-- 存储过程1：存款/取款
-- ===================================================
DELIMITER $$

DROP PROCEDURE IF EXISTS proc_deposit_withdraw$$
CREATE PROCEDURE proc_deposit_withdraw(
    IN  p_cardID     CHAR(19),
    IN  p_password   CHAR(6),
    IN  p_tradeMoney DOUBLE,
    IN  p_tradeType  CHAR(4),
    IN  p_machine    CHAR(4),
    OUT p_result     VARCHAR(20)
)
COMMENT '存款/取款：校验密码→挂失→余额→事务执行'
BEGIN
    DECLARE v_balance    DOUBLE;
    DECLARE v_dbPassword CHAR(6);
    DECLARE v_loss       CHAR(1);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_result = '系统错误';
    END;

    -- 1. 前置校验
    SELECT password, balance, isReportLoss
      INTO v_dbPassword, v_balance, v_loss
    FROM cardInfo WHERE cardID = p_cardID;

    IF v_dbPassword != p_password THEN
        SET p_result = '密码错误';
    ELSEIF v_loss = '是' THEN
        SET p_result = '卡已挂失';
    ELSEIF p_tradeType = '支取' AND v_balance < p_tradeMoney THEN
        SET p_result = '余额不足';
    ELSE
        -- 2. 事务执行
        START TRANSACTION;

        SELECT balance INTO v_balance
        FROM cardInfo WHERE cardID = p_cardID FOR UPDATE;

        IF p_tradeType = '支取' THEN
            UPDATE cardInfo SET balance = balance - p_tradeMoney
            WHERE cardID = p_cardID;
        ELSE
            UPDATE cardInfo SET balance = balance + p_tradeMoney
            WHERE cardID = p_cardID;
        END IF;

        INSERT INTO transInfo (tradeDate, cardID, tradeType, tradeMoney, machine)
        VALUES (NOW(3), p_cardID, p_tradeType, p_tradeMoney, p_machine);

        COMMIT;
        SET p_result = '成功';
    END IF;
END$$

-- ===================================================
-- 存储过程2：随机卡号生成
-- ===================================================
DROP PROCEDURE IF EXISTS proc_generate_cardid$$
CREATE PROCEDURE proc_generate_cardid(OUT p_cardID CHAR(19))
COMMENT '生成随机卡号：6227 2666 XXXX XXXX，查重直到唯一'
BEGIN
    DECLARE v_rand   INT;
    DECLARE v_part1  CHAR(4);
    DECLARE v_part2  CHAR(4);
    DECLARE v_exists INT DEFAULT 1;

    WHILE v_exists > 0 DO
        SET v_rand   = FLOOR(RAND() * 100000000);
        SET v_part1  = LPAD(FLOOR(v_rand / 10000), 4, '0');
        SET v_part2  = LPAD(v_rand MOD 10000, 4, '0');
        SET p_cardID = CONCAT('6227 2666 ', v_part1, ' ', v_part2);

        SELECT COUNT(*) INTO v_exists
        FROM cardInfo WHERE cardID = p_cardID;
    END WHILE;
END$$

-- ===================================================
-- 存储过程3：资金流通/盈利统计
-- ===================================================
DROP PROCEDURE IF EXISTS proc_statistics$$
CREATE PROCEDURE proc_statistics(
    OUT p_circulation DOUBLE,
    OUT p_profit      DOUBLE
)
COMMENT '资金流通统计：流通金额=总存入-总支取；盈利=总支取×0.008-总存入×0.003'
BEGIN
    DECLARE v_totalIn  DOUBLE DEFAULT 0;
    DECLARE v_totalOut DOUBLE DEFAULT 0;

    SELECT IFNULL(SUM(tradeMoney), 0) INTO v_totalIn
    FROM transInfo WHERE tradeType = '存入';

    SELECT IFNULL(SUM(tradeMoney), 0) INTO v_totalOut
    FROM transInfo WHERE tradeType = '支取';

    SET p_circulation = v_totalIn - v_totalOut;
    SET p_profit      = v_totalOut * 0.008 - v_totalIn * 0.003;
END$$

-- ===================================================
-- 存储过程4：转账
-- ===================================================
DROP PROCEDURE IF EXISTS proc_transfer$$
CREATE PROCEDURE proc_transfer(
    IN  p_fromCardID CHAR(19),
    IN  p_toCardID   CHAR(19),
    IN  p_amount     DOUBLE,
    IN  p_password   CHAR(6),
    IN  p_machine    CHAR(4),
    OUT p_result     VARCHAR(20)
)
COMMENT '转账：扣款→入账→两条交易记录，失败全部回滚'
BEGIN
    DECLARE v_balance  DOUBLE;
    DECLARE v_dbPwd    CHAR(6);
    DECLARE v_loss     CHAR(1);
    DECLARE v_toExists INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_result = '系统错误';
    END;

    -- 1. 前置校验
    SELECT password, balance, isReportLoss
      INTO v_dbPwd, v_balance, v_loss
    FROM cardInfo WHERE cardID = p_fromCardID;

    SELECT COUNT(*) INTO v_toExists
    FROM cardInfo WHERE cardID = p_toCardID;

    IF v_dbPwd != p_password THEN
        SET p_result = '密码错误';
    ELSEIF v_loss = '是' THEN
        SET p_result = '卡已挂失';
    ELSEIF v_balance < p_amount THEN
        SET p_result = '余额不足';
    ELSEIF v_toExists = 0 THEN
        SET p_result = '转入卡无效';
    ELSEIF p_fromCardID = p_toCardID THEN
        SET p_result = '不能转入同一账户';
    ELSE
        -- 2. 事务执行
        START TRANSACTION;

        SELECT balance INTO v_balance
        FROM cardInfo WHERE cardID = p_fromCardID FOR UPDATE;

        UPDATE cardInfo SET balance = balance - p_amount
        WHERE cardID = p_fromCardID;

        UPDATE cardInfo SET balance = balance + p_amount
        WHERE cardID = p_toCardID;

        INSERT INTO transInfo (tradeDate, cardID, tradeType, tradeMoney, machine, remark)
        VALUES (NOW(3), p_fromCardID, '支取', p_amount, p_machine, CONCAT('转账至', p_toCardID));

        INSERT INTO transInfo (tradeDate, cardID, tradeType, tradeMoney, machine, remark)
        VALUES (NOW(3), p_toCardID, '存入', p_amount, p_machine, CONCAT('来自', p_fromCardID));

        COMMIT;
        SET p_result = '成功';
    END IF;
END$$

DELIMITER ;
