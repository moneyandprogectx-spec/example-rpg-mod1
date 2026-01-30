package com.example.examplemod.command;
import com.example.examplemod.core.player.ClassUtil;
import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.player.PlayerClass;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class ClassCommand {

    public static void register(CommandDispatcher<CommandSourceStack> d){

        d.register(
                Commands.literal("class")

                        // ===== /class show =====
                        .then(Commands.literal("show")
                                .executes(ctx -> {

                                    Player p =
                                            ctx.getSource()
                                                    .getPlayerOrException();

                                    p.getCapability(
                                                    PlayerDataProvider.DATA)
                                            .ifPresent(data -> {

                                                PlayerClass cls =
                                                        data.getPlayerClass();

                                                ctx.getSource()
                                                        .sendSuccess(() ->
                                                                        Component.literal(
                                                                                "Твой класс: "
                                                                                        + cls.getName()
                                                                        ),
                                                                false);
                                            });

                                    return 1;
                                })
                        )

                        // ===== /class set <тип> (админ) =====
                        .then(Commands.literal("set")
                                .requires(s -> s.hasPermission(2))

                                .then(Commands.argument(
                                                "type",
                                                StringArgumentType.word())

                                        .executes(ctx -> {

                                            Player p =
                                                    ctx.getSource()
                                                            .getPlayerOrException();

                                            String s =
                                                    StringArgumentType.getString(
                                                            ctx,"type");

                                            PlayerClass cls =
                                                    PlayerClass.valueOf(
                                                            s.toUpperCase());

                                            p.getCapability(
                                                            PlayerDataProvider.DATA)
                                                    .ifPresent(
                                                            data ->{
                                                                    data.setPlayerClass(cls);
                                                                    ClassUtil.apply(p, true);});

                                            ctx.getSource()
                                                    .sendSuccess(() ->
                                                                    Component.literal(
                                                                            "Класс изменён: "
                                                                                    + cls.getName()),
                                                            true);

                                            return 1;
                                        }))
                        )
        );
    }
}

