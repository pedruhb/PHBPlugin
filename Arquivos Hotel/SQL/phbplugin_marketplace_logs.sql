CREATE TABLE `phbplugin_marketplace_logs` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`item_id` INT(11) NULL DEFAULT NULL,
	`base_item_id` INT(11) NULL DEFAULT NULL,
	`vendedor` INT(11) NULL DEFAULT NULL,
	`comprador` INT(11) NULL DEFAULT NULL,
	`limited_sells` INT(11) NULL DEFAULT '0',
	`limited_stack` INT(11) NULL DEFAULT '0',
	`time` INT(11) NULL DEFAULT NULL,
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
AUTO_INCREMENT=2
;
