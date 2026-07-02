USE bank_db;

DELIMITER $$

DROP PROCEDURE IF EXISTS proc_deposit_withdraw$$
CREATE PROCEDURE proc_deposit_withdraw(
    IN  p_cardID     CHAR(19),
    IN  p_password   CHAR(6),
    IN  p_tradeMoney DOUBLE,
    IN  p_tradeType  CHAR(4),
    IN  p_machine    CHAR(4),
    OUT p_result     VARCHAR(200)
)
COMMENT '存款/取款：调试版本，获取真实错误信息'
BEGIN
    DECLARE v_balance   DOUBLE;
    DECLARE v_dbPassword CHAR(6);
    DECLARE v_loss      CHAR(1);
    DECLARE v_errno     INT;
    DECLARE v_errmsg    VARCHAR(255);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        GET STACKED DIAGNOSTICS CONDITION 1
            v_errno = MYSQL_ERRNO,
            v_errmsg = MESSAGE_TEXT;
        ROLLBACK;
        SET p_result = CONCAT('ERR(', v_errno, '): ', v_errmsg);
    END;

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

DELIMITER ;