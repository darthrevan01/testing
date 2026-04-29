package me.darthrevan.testing;

import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.Player;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.InstanceManager;
import net.minestom.server.instance.block.Block;

class Main {

    static void main(String[] args) {
        MinecraftServer mainServer = MinecraftServer.init();

        InstanceManager instanceManager = MinecraftServer.getInstanceManager();
        InstanceContainer container = instanceManager.createInstanceContainer();
        GlobalEventHandler eventHandler = MinecraftServer.getGlobalEventHandler();

        container.setGenerator(unit -> unit.modifier().fillHeight(0, 40, Block.STONE));

        eventHandler.addListener(AsyncPlayerConfigurationEvent.class, event -> {
            final Player player = event.getPlayer();
            event.setSpawningInstance(container);
            player.setRespawnPoint(new Pos(0, 42, 0));
        });

        mainServer.start("0.0.0.0", 25565);
    }
}
