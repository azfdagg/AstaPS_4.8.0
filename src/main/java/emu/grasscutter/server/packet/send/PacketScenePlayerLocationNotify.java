package emu.grasscutter.server.packet.send;

import emu.grasscutter.Grasscutter;
import emu.grasscutter.game.player.Player;
import emu.grasscutter.game.world.Scene;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.ScenePlayerLocationNotifyOuterClass.ScenePlayerLocationNotify;

public class PacketScenePlayerLocationNotify extends BasePacket {

    public PacketScenePlayerLocationNotify(Scene scene) {
        super(PacketOpcodes.ScenePlayerLocationNotify, 11);

        ScenePlayerLocationNotify.Builder proto =
                ScenePlayerLocationNotify.newBuilder().setSceneId(scene.getId());

        for (Player p : scene.getPlayers()) {
            proto.addPlayerLocList(p.getPlayerLocationInfo());
        }

        var built = proto.build();
        var locs = built.getPlayerLocListList();
        Grasscutter.getLogger().info(
                "[AB-TRACE] ScenePlayerLocationNotify hex={} sceneId={} players={}",
                emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                built.getSceneId(),
                locs.stream()
                        .map(l -> "uid=" + l.getUid()
                                + " pos=(" + l.getPos().getX() + "," + l.getPos().getY() + "," + l.getPos().getZ() + ")"
                                + " rot=(" + l.getRot().getX() + "," + l.getRot().getY() + "," + l.getRot().getZ() + ")")
                        .toList());

        this.setData(built);
    }
}
