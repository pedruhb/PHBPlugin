CREATE TABLE `graficos_phbplugin` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`onlines` VARCHAR(50) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	`quartos` VARCHAR(50) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	`timestamp` INT(11) NULL DEFAULT NULL,
	PRIMARY KEY (`id`) USING BTREE,
	UNIQUE INDEX `timestamp` (`timestamp`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=InnoDB
ROW_FORMAT=COMPACT
AUTO_INCREMENT=253
;
