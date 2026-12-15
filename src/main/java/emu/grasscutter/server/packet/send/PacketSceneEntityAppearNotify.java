package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.entity.GameEntity;
import emu.grasscutter.game.player.Player;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.SceneEntityAppearNotifyOuterClass.SceneEntityAppearNotify;
import emu.grasscutter.net.proto.VisionTypeOuterClass.VisionType;
import java.util.Collection;

public class PacketSceneEntityAppearNotify extends BasePacket {

    public PacketSceneEntityAppearNotify(GameEntity entity) {
        super(PacketOpcodes.SceneEntityAppearNotify, 11);

        SceneEntityAppearNotify.Builder proto =
            SceneEntityAppearNotify.newBuilder()
                .setAppearType(VisionType.VISION_TYPE_BORN)
                .addEntityList(entity.toProto());

        this.setData(proto.build());

    }

    public PacketSceneEntityAppearNotify(GameEntity entity, VisionType vision, int param) {
        super(PacketOpcodes.SceneEntityAppearNotify, 11);

        SceneEntityAppearNotify.Builder proto =
            SceneEntityAppearNotify.newBuilder()
                .setAppearType(vision)
                .setParam(param)
                .addEntityList(entity.toProto());

        var built = proto.build();
        // [AB-TRACE] temporary: hex of the single-entity Appear (avatar switch path).
        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] SceneEntityAppearNotify(single) hex={} vision={} param={} eid={} entities={}",
                        emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                        built.getAppearType(),
                        built.getParam(),
                        entity.getId(),
                        built.getEntityListCount());

        this.setData(built);
    }

    public PacketSceneEntityAppearNotify(Player player) {
        this(player.getTeamManager().getCurrentAvatarEntity());
    }

    public PacketSceneEntityAppearNotify(
        Collection<? extends GameEntity> entities, VisionType visionType) {
        super(PacketOpcodes.SceneEntityAppearNotify, 11);

        SceneEntityAppearNotify.Builder proto =
            SceneEntityAppearNotify.newBuilder().setAppearType(visionType);

        entities.forEach(e -> proto.addEntityList(e.toProto()));

        var built = proto.build();
        // [AB-TRACE] temporary: hex of the multi-entity Appear.
        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] SceneEntityAppearNotify(multi) hex={} vision={} entities={}",
                        emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                        built.getAppearType(),
                        built.getEntityListCount());

        this.setData(built);
    }
}
