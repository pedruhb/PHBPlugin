CREATE TABLE `phbplugin_wired_givefurni` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`user_id` INT(11) NOT NULL,
	`room_id` INT(11) NOT NULL,
	`item_id` INT(11) NOT NULL,
	`wired_id` INT(11) NOT NULL,
	`timestamp` VARCHAR(50) NOT NULL COLLATE 'latin1_swedish_ci',
	PRIMARY KEY (`id`) USING BTREE
)
COMMENT='Tabela responsável por salvar dados do Wired de dar mobis somente uma vez.'
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
;
