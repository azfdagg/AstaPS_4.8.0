package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.entity.GameEntity;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.SceneEntityDisappearNotifyOuterClass.SceneEntityDisappearNotify;
import emu.grasscutter.net.proto.VisionTypeOuterClass.VisionType;
import java.util.Collection;

public class PacketSceneEntityDisappearNotify extends BasePacket {

    public PacketSceneEntityDisappearNotify(GameEntity entity, VisionType disappearType) {
        super(PacketOpcodes.SceneEntityDisappearNotify, 11);

        SceneEntityDisappearNotify proto =
                SceneEntityDisappearNotify.newBuilder()
                        .setDisappearType(disappearType)
                        .addEntityList(entity.getId())
                        .build();

        // [AB-TRACE] temporary: hex of the single-entity Disappear (avatar switch path).
        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] SceneEntityDisappearNotify(single) hex={} vision={} eid={}",
                        emu.grasscutter.utils.Utils.bytesToHex(proto.toByteArray()),
                        proto.getDisappearType(),
                        entity.getId());

        this.setData(proto);
    }

    public PacketSceneEntityDisappearNotify(
            Collection<GameEntity> entities, VisionType disappearType) {
        super(PacketOpcodes.SceneEntityDisappearNotify, 11);

        SceneEntityDisappearNotify.Builder proto =
                SceneEntityDisappearNotify.newBuilder().setDisappearType(disappearType);

        entities.forEach(e -> proto.addEntityList(e.getId()));

        this.setData(proto);
    }
}
