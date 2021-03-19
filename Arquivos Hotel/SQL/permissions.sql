ALTER TABLE `permissions`
	ADD COLUMN `premiar_moedas` INT NULL DEFAULT '10' AFTER `cmd_nitro`,
	ADD COLUMN `premiar_duckets` INT NULL DEFAULT '10' AFTER `premiar_moedas`,
	ADD COLUMN `premiar_diamantes` INT NULL DEFAULT '10' AFTER `premiar_duckets`,
	ADD COLUMN `premiar_gotw` INT NULL DEFAULT '0' AFTER `premiar_diamantes`;