CREATE TABLE `phbplugin_pegarmobis_logs` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`user_id` INT(11) NULL DEFAULT NULL,
	`item_id` INT(11) NULL DEFAULT NULL,
	`dono_item_id` INT(11) NULL DEFAULT NULL,
	`quarto_id` INT(11) NULL DEFAULT NULL,
	`time` INT(11) NULL DEFAULT NULL,
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
;
