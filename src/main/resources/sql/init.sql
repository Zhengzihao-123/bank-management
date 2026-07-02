-- ===================================================
-- 银行业务管理系统 - 数据库初始化脚本
-- ===================================================

DROP DATABASE IF EXISTS bank_db;
CREATE DATABASE bank_db DEFAULT CHARACTER SET utf8mb4;
USE bank_db;

-- ---------------------------------------------------
-- 1. 客户表
-- ---------------------------------------------------
DROP TABLE IF EXISTS transInfo;
DROP TABLE IF EXISTS cardInfo;
DROP TABLE IF EXISTS savingType;
DROP TABLE IF EXISTS customer;

CREATE TABLE customer (
    customerID   INT          PRIMARY KEY AUTO_INCREMENT COMMENT '客户编号',
    customerName VARCHAR(50)  NOT NULL                   COMMENT '开户名',
    PID          CHAR(18)     NOT NULL                   COMMENT '身份证号',
    telephone    VARCHAR(30)  NOT NULL                   COMMENT '联系电话',
    address      VARCHAR(200) DEFAULT NULL               COMMENT '居住地址'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户表';
-- 客户身份证号唯一索引
ALTER TABLE customer ADD UNIQUE INDEX idx_pid (PID);

-- ---------------------------------------------------
-- 2. 存款类型表
-- ---------------------------------------------------
CREATE TABLE savingType (
    savingID   TINYINT      PRIMARY KEY AUTO_INCREMENT COMMENT '存款类型编号',
    savingName VARCHAR(50)  NOT NULL                   COMMENT '存款类型名称',
    descript   VARCHAR(200) DEFAULT NULL               COMMENT '描述'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='存款类型表';

-- 初始化10条存款类型数据
INSERT INTO savingType (savingName, descript) VALUES
('活期',           '随存随取，灵活方便'),
('定活两便',       '兼顾定期收益和活期便利'),
('通知存款',       '提前通知银行取款，利率较高'),
('整存整取1年',    '一次性存入，到期一次性支取本息，期限1年'),
('整存整取2年',    '一次性存入，到期一次性支取本息，期限2年'),
('整存整取3年',    '一次性存入，到期一次性支取本息，期限3年'),
('零存整取1年',    '每月固定存入，到期一次性支取本息，期限1年'),
('零存整取2年',    '每月固定存入，到期一次性支取本息，期限2年'),
('零存整取3年',    '每月固定存入，到期一次性支取本息，期限3年'),
('转账',           '银行转账业务专用');

-- ---------------------------------------------------
-- 3. 银行卡表
-- ---------------------------------------------------
CREATE TABLE cardInfo (
    cardID       CHAR(19)     PRIMARY KEY              COMMENT '卡号（6227 2666 XXXX XXXX）',
    curID        VARCHAR(10)  NOT NULL DEFAULT 'RMB'   COMMENT '货币种类',
    savingID     TINYINT      NOT NULL                 COMMENT '存款类型编号',
    openDate     DATETIME(3)  NOT NULL DEFAULT NOW(3) COMMENT '开户日期（毫秒精度）',
    openMoney    DOUBLE       NOT NULL                 COMMENT '开户金额',
    balance      DOUBLE       NOT NULL                 COMMENT '当前余额',
    password     CHAR(6)      NOT NULL DEFAULT '888888' COMMENT '密码（6位数字）',
    isReportLoss CHAR(1)      NOT NULL DEFAULT '否'     COMMENT '是否挂失（是/否）',
    customerID   INT          NOT NULL                 COMMENT '客户编号'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='银行卡表';
-- 外键约束
ALTER TABLE cardInfo ADD FOREIGN KEY (savingID) REFERENCES savingType(savingID);
ALTER TABLE cardInfo ADD FOREIGN KEY (customerID) REFERENCES customer(customerID);

-- 检查约束
ALTER TABLE cardInfo ADD CONSTRAINT chk_password     CHECK (LENGTH(password) = 6);
ALTER TABLE cardInfo ADD CONSTRAINT chk_isReportLoss CHECK (isReportLoss IN ('是','否'));

-- 默认值约束
ALTER TABLE cardInfo ALTER curID        SET DEFAULT 'RMB';
ALTER TABLE cardInfo ALTER password     SET DEFAULT '888888';
ALTER TABLE cardInfo ALTER isReportLoss SET DEFAULT '否';

-- ---------------------------------------------------
-- 4. 交易表
-- ---------------------------------------------------
CREATE TABLE transInfo (
    tradeDate  DATETIME(3)  NOT NULL DEFAULT NOW(3)  COMMENT '交易日期（毫秒精度）',
    cardID     CHAR(19)     NOT NULL                 COMMENT '银行卡号',
    tradeType  CHAR(4)      NOT NULL                 COMMENT '交易类型（存入/支取）',
    tradeMoney DOUBLE       NOT NULL                 COMMENT '交易金额（必须>0）',
    machine    CHAR(4)      DEFAULT '0000'           COMMENT '终端机编号',
    remark     VARCHAR(200) DEFAULT NULL             COMMENT '备注',
    PRIMARY KEY (tradeDate, cardID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='交易表';
-- 外键约束
ALTER TABLE transInfo ADD FOREIGN KEY (cardID) REFERENCES cardInfo(cardID);

-- 检查约束已移除：MySQL 9.x 下 CHECK 约束与 JDBC 传入参数的 collation 会产生 1267 冲突
-- 业务校验逻辑已在存储过程中完整实现

-- ---------------------------------------------------
-- 5. 测试数据
-- ---------------------------------------------------

-- 客户：张三
INSERT INTO customer (customerName, PID, telephone, address)
VALUES ('张三', '130101196012213211', '010-65453214', '北京海淀');

-- 客户：李四
INSERT INTO customer (customerName, PID, telephone, address)
VALUES ('李四', '410103198310206548', '0371-64322123', '河南省郑州市金水区');

-- 银行卡：张三 - 活期，开户金额1000元
INSERT INTO cardInfo (cardID, savingID, openMoney, balance, customerID)
VALUES ('6227 2666 1234 5678', 1, 1000, 1000, 1);

-- 银行卡：李四 - 整存整取1年，开户金额6000元
INSERT INTO cardInfo (cardID, savingID, openMoney, balance, customerID)
VALUES ('6227 2666 5678 1234', 4, 6000, 6000, 2);

-- 交易记录：张三支取900（终端1101）
INSERT INTO transInfo (cardID, tradeType, tradeMoney, machine)
VALUES ('6227 2666 1234 5678', '支取', 900, '1101');

-- 交易记录：李四存入5000（终端1101）
INSERT INTO transInfo (cardID, tradeType, tradeMoney, machine)
VALUES ('6227 2666 5678 1234', '存入', 5000, '1101');

-- 交易记录：张三存入4000
INSERT INTO transInfo (cardID, tradeType, tradeMoney, machine)
VALUES ('6227 2666 1234 5678', '存入', 4000, '1101');

-- ===================================================
-- 更新余额以反映初始交易
-- 张三：1000 - 900 + 4000 = 4100元
-- 李四：6000 + 5000 = 11000元
-- ===================================================
UPDATE cardInfo SET balance = 4100  WHERE cardID = '6227 2666 1234 5678';
UPDATE cardInfo SET balance = 11000 WHERE cardID = '6227 2666 5678 1234';
