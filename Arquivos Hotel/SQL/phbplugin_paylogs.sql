CREATE TABLE `phbplugin_paylogs` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`user_envia` INT(11) NOT NULL DEFAULT '0',
	`user_recebe` INT(11) NOT NULL DEFAULT '0',
	`valor` INT(11) NOT NULL DEFAULT '0',
	`currency` INT(11) NOT NULL DEFAULT '0',
	`time` INT(11) NOT NULL DEFAULT '0',
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
;
