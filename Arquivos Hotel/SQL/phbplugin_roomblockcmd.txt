CREATE TABLE `phbplugin_roomblockcmd` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`room_id` INT(11) NULL DEFAULT NULL,
	`comando` VARCHAR(100) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	`timestamp` INT(11) NULL DEFAULT NULL,
	`user` INT(11) NULL DEFAULT NULL,
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
;
