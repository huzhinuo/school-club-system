DROP DATABASE IF EXISTS `user_db1`;
CREATE DATABASE `user_db1` CHARACTER SET 'utf8mb4' COLLATE 'utf8mb4_general_ci';
USE `user_db1`;

-- 用户表
CREATE TABLE `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `role` INT NOT NULL DEFAULT 0 COMMENT '0-学生, 1-社团管理员, 2-系统管理员',
    `club_id` BIGINT COMMENT '用于社团管理员',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 社团表
CREATE TABLE `club` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(100) NOT NULL,
    `description` TEXT,
    `status` INT DEFAULT 0 COMMENT '0-活跃, 1-不活跃',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 活动表
CREATE TABLE `activity` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT,
    `club_id` BIGINT NOT NULL,
    `start_time` DATETIME NOT NULL,
    `end_time` DATETIME NOT NULL,
    `location` VARCHAR(200),
    `max_people` INT NOT NULL,
    `current_people` INT DEFAULT 0,
    `status` INT DEFAULT 0 COMMENT '0-草稿, 1-待审核, 2-已发布, 3-进行中, 4-已结束, 5-已取消',
    `is_deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 报名表
CREATE TABLE `registration` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `activity_id` BIGINT NOT NULL,
    `user_id` BIGINT NOT NULL,
    `status` INT DEFAULT 0 COMMENT '0-已报名, 1-已签到, 2-已签退, 3-已取消',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `sign_in_time` DATETIME,
    `sign_out_time` DATETIME,
    UNIQUE KEY `uk_activity_user` (`activity_id`, `user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 评论表
CREATE TABLE `comment` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `activity_id` BIGINT NOT NULL,
    `user_id` BIGINT NOT NULL,
    `parent_id` BIGINT DEFAULT NULL,
    `content` TEXT NOT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 公告表
CREATE TABLE `announcement` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT NOT NULL,
    `is_top` TINYINT DEFAULT 0,
    `priority` INT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 通知表
CREATE TABLE `notification` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `content` TEXT NOT NULL,
    `is_read` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 初始化数据
-- 密码是 '123456' (在实际应用中应加密，此处为了演示使用明文或模拟哈希)
-- 本演示为了简化存储明文，或者如果实现逻辑则简单哈希。
-- 假设暂用明文，因为未明确要求引入安全库(Spring Security/Shiro)，但在“认证与安全”部分暗示了基于简单会话的认证。
INSERT INTO `user` (`username`, `password`, `role`) VALUES ('admin', '123456', 2);
INSERT INTO `user` (`username`, `password`, `role`) VALUES ('student1', '123456', 0);
INSERT INTO `user` (`username`, `password`, `role`) VALUES ('club_admin', '123456', 1);

INSERT INTO `club` (`name`, `description`) VALUES ('Coding Club', 'For programming enthusiasts');
UPDATE `user` SET `club_id` = 1 WHERE `username` = 'club_admin';
