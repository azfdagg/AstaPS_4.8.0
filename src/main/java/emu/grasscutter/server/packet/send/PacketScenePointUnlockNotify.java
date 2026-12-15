package emu.grasscutter.server.packet.send;

import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.ScenePointUnlockNotifyOuterClass.ScenePointUnlockNotify;

public class PacketScenePointUnlockNotify extends BasePacket {
    public PacketScenePointUnlockNotify(int sceneId, int pointId) {
        super(PacketOpcodes.ScenePointUnlockNotify, 11);

        ScenePointUnlockNotify.Builder p =
            ScenePointUnlockNotify.newBuilder()
                .setSceneId(sceneId)
                .addPointList(pointId)
                .addUnhidePointList(pointId);

        this.setData(p);
    }

    public PacketScenePointUnlockNotify(int sceneId, Iterable<Integer> pointIds) {
        super(PacketOpcodes.ScenePointUnlockNotify, 11);

        ScenePointUnlockNotify.Builder p =
            ScenePointUnlockNotify.newBuilder()
                .setSceneId(sceneId)
                .addAllPointList(pointIds)
                .addAllUnhidePointList(pointIds);

        this.setData(p);
    }

    public PacketScenePointUnlockNotify(emu.grasscutter.game.player.Player p, int sceneId, int pointId) { this(sceneId, pointId); }
    public PacketScenePointUnlockNotify(emu.grasscutter.game.player.Player p, int sceneId, java.util.Set<Integer> points) { this(sceneId, points); }
    public static PacketScenePointUnlockNotify lock(int sceneId, int pointId) { return new PacketScenePointUnlockNotify(sceneId, pointId); }
    public static PacketScenePointUnlockNotify visibility(int sceneId, java.util.List<Integer> pts, boolean vis) { return new PacketScenePointUnlockNotify(sceneId, pts); }
}
