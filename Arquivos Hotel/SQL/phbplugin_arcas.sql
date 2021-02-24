CREATE TABLE `phbplugin_arcas` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`item_id` INT(11) NOT NULL DEFAULT '0',
	`premio` INT(11) NOT NULL DEFAULT '0',
	`premio_tipo` ENUM('moedas','duckets','diamantes','gotw','item') NOT NULL DEFAULT 'moedas' COLLATE 'latin1_swedish_ci',
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
;