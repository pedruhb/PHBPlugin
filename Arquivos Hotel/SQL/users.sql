ALTER TABLE `users`
	ADD COLUMN `game_level` INT(11) NULL DEFAULT '0' AFTER `extra_rank`,
	ADD COLUMN `game_total_level` INT(11) NULL DEFAULT '0' AFTER `game_level`,
	ADD COLUMN `event_alert` ENUM('true','false') NULL DEFAULT 'true' AFTER `game_total_level`,
	ADD COLUMN `sex_enabled` ENUM('true','false') NULL DEFAULT 'true' AFTER `event_alert`,
	ADD COLUMN `prefixo` VARCHAR(15) NULL DEFAULT 'off' AFTER `sex_enabled`,
	ADD COLUMN `prefixo_cor` VARCHAR(50) NULL DEFAULT 'off' AFTER `prefixo`,
	ADD COLUMN `nome_cor` VARCHAR(50) NULL DEFAULT 'off' AFTER `prefixo_cor`,
	ADD COLUMN `texto_cor` VARCHAR(50) NULL DEFAULT 'black' AFTER `nome_cor`,
	ADD COLUMN `nitro_enabled` ENUM('true','false') NULL DEFAULT 'false' AFTER `texto_cor`;
