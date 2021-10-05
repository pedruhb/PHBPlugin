package com.eu.habbo.phbcommands.eventloader;

import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phbcommands.Main;
import com.eu.habbo.phbcommands.commands.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHBCommands] - Loading commands...");
            CommandHandler.addCommand(new AfkCommand());
            CommandHandler.addCommand(new BlockCMDCommand());
            CommandHandler.addCommand(new BuilderCommand());
            CommandHandler.addCommand(new BuyRoomCommand());
            CommandHandler.addCommand(new CataLTDCommand());
            CommandHandler.addCommand(new ChangeRoomOwner());
            CommandHandler.addCommand(new CloseDiceCommand());
            CommandHandler.addCommand(new CloseRoomCommand());
            CommandHandler.addCommand(new DjCommand());
            CommandHandler.addCommand(new EmptyInventoryPHBCommand());
            CommandHandler.addCommand(new FlagUserCommand());
            CommandHandler.addCommand(new GetHotelRandomUser());
            CommandHandler.addCommand(new GetRoomRandomUser());
            CommandHandler.addCommand(new GiveAchievementScore());
            CommandHandler.addCommand(new GiveCreditsCommand());
            CommandHandler.addCommand(new GivePointsCommand());
            CommandHandler.addCommand(new GoToRoomCommand());
            CommandHandler.addCommand(new HitCommand());
            CommandHandler.addCommand(new InvisibleCommand());
            CommandHandler.addCommand(new LayCommand());
            CommandHandler.addCommand(new LoginStaffCommand());
            CommandHandler.addCommand(new OpenRoomCommand());
            CommandHandler.addCommand(new PayCommand());
            CommandHandler.addCommand(new RankAlertCommand());
            CommandHandler.addCommand(new RewardCommand());
            CommandHandler.addCommand(new RewardPromoCommand());
            CommandHandler.addCommand(new RollDiceCommand());
            CommandHandler.addCommand(new SellRoomCommand());
            CommandHandler.addCommand(new SetRoomAsPublicRoomCommand());
            CommandHandler.addCommand(new ShowOnlinesCommand());
            CommandHandler.addCommand(new SitCommand());
            CommandHandler.addCommand(new StaffsOnCommand());
            CommandHandler.addCommand(new SuperPullCommand());
            CommandHandler.addCommand(new SuperPushCommand());
            CommandHandler.addCommand(new TeleportRoomToMeCommand());
            CommandHandler.addCommand(new TeleportToMeCommand());
            CommandHandler.addCommand(new ToTieCommand());
            CommandHandler.addCommand(new UpdateCatalogCommand());
            CommandHandler.addCommand(new UsersOnCommand());
            CommandHandler.addCommand(new ViewFakesCommand());
            CommandHandler.addCommand(new WhereIsItCommand());
        } catch (Exception ex) {
           LOGGER.info(ex.getMessage());
        }
    }
}
