        ALTER TABLE `permissions`
	    ADD COLUMN `respects` INT(11) NOT NULL DEFAULT '3' AFTER `level`,
	    ADD COLUMN `respectspet` INT(11) NOT NULL DEFAULT '3' AFTER `respects`;