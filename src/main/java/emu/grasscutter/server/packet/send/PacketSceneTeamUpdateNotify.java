package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.player.Player;
import emu.grasscutter.net.packet.BasePacket;
import emu.grasscutter.net.packet.PacketOpcodes;
import emu.grasscutter.net.proto.AbilitySyncStateInfoOuterClass.AbilitySyncStateInfo;
import emu.grasscutter.net.proto.SceneTeamAvatarOuterClass.SceneTeamAvatar;
import emu.grasscutter.net.proto.SceneTeamUpdateNotifyOuterClass.SceneTeamUpdateNotify;

public class PacketSceneTeamUpdateNotify extends BasePacket {

    public PacketSceneTeamUpdateNotify(Player player) {
        super(PacketOpcodes.SceneTeamUpdateNotify, 11);

        boolean isMp = player.getWorld().isMultiplayer();
        AbilitySyncStateInfo initedAbility = AbilitySyncStateInfo.newBuilder()
            .setIsInited(true)
            .build();

        var proto = SceneTeamUpdateNotify.newBuilder()
            .setIsInMp(isMp);

        for (var p : player.getWorld().getPlayers()) {
            var curEntity = p.getTeamManager().getCurrentAvatarEntity();
            for (var entityAvatar : p.getTeamManager().getActiveTeam(true)) {
                boolean isCur = curEntity != null && curEntity.getId() == entityAvatar.getId();
                long weaponGuid = entityAvatar.getAvatar().getWeapon() != null
                    ? entityAvatar.getAvatar().getWeapon().getGuid() : 0L;

                var avBuilder = SceneTeamAvatar.newBuilder()
                    .setEntityId(entityAvatar.getId())
                    .setWeaponEntityId(entityAvatar.getWeaponEntityId())
                    .setIsPlayerCurAvatar(isCur)
                    .setWeaponGuid(weaponGuid)
                    .setSceneId(p.getSceneId())
                    .setAvatarAbilityInfo(initedAbility)
                    .setPlayerUid(p.getUid())
                    .setAvatarGuid(entityAvatar.getAvatar().getGuid())
                    .setWeaponAbilityInfo(initedAbility)
                    .setAbilityControlBlock(entityAvatar.getAbilityControlBlock())
                    .setIsOnScene(isCur)
                    .setSceneEntityInfo(entityAvatar.toProto());

                // avatar_info / scene_avatar_info are MP-only fields (see 7.2 reference:
                // they are set inside the isMultiplayer() branch). scene_entity_info must be
                // present for every avatar, single-player included - the client takes the
                // own avatar's motion_info and EntityAuthorityInfo from it, and without it
                // locomotion and avatar switching never reconcile.
                if (isMp) {
                    avBuilder.setAvatarInfo(entityAvatar.getAvatar().toProto());
                    avBuilder.setSceneAvatarInfo(entityAvatar.getSceneAvatarInfo());
                }

                proto.addSceneTeamAvatarList(avBuilder.build());
            }
        }

        var built = proto.build();
        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] SceneTeamUpdateNotify hex={} isMp={} count={}",
                        emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                        built.getIsInMp(),
                        built.getSceneTeamAvatarListCount());
        for (var sta : built.getSceneTeamAvatarListList()) {
            emu.grasscutter.Grasscutter.getLogger()
                    .info(
                            "[AB-TRACE]   SceneTeamAvatar uid={} guid={} entityId={} weaponEntityId={} isCur={} isOnScene={} hasAvatarInfo={} hasSceneAvatarInfo={} hasSceneEntityInfo={}",
                            sta.getPlayerUid(),
                            sta.getAvatarGuid(),
                            sta.getEntityId(),
                            sta.getWeaponEntityId(),
                            sta.getIsPlayerCurAvatar(),
                            sta.getIsOnScene(),
                            sta.hasAvatarInfo(),
                            sta.hasSceneAvatarInfo(),
                            sta.hasSceneEntityInfo());
        }

        this.setData(built);
    }
}
