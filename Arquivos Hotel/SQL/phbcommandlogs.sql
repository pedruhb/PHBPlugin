 CREATE TABLE `phbcommandlogs` (
	`user_id` INT(11) NOT NULL,
	`room_id` INT(11) NOT NULL,
	`timestamp` INT(11) NOT NULL,
	`command` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',
	`params` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',
	`succes` ENUM('no','yes') NOT NULL DEFAULT 'yes' COLLATE 'latin1_swedish_ci',
	INDEX `user_id` (`user_id`) USING BTREE,
	INDEX `user_data` (`user_id`, `timestamp`) USING BTREE,
	INDEX `command` (`command`) USING BTREE
    )
    COLLATE='latin1_swedish_ci'
    ENGINE=MyISAM
    ROW_FORMAT=DYNAMIC
       ;