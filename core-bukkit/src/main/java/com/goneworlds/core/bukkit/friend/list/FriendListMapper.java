package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.Friend;
import com.goneworlds.proto.astraeus.player.friend.FriendListResponse;
import com.google.inject.Singleton;
import com.google.protobuf.Timestamp;
import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

@Singleton
public class FriendListMapper {

    public @NotNull FriendList fromProto(@NotNull List<FriendListResponse.Success.Player> protoFriends) {
        Map<UUID, Friend> friends = new HashMap<>();

        for (FriendListResponse.Success.Player protoFriend : protoFriends) {
            UUID friendId = UUID.fromString(protoFriend.getPlayerId());
            String friendName = protoFriend.getPlayerName();
            boolean isOnline = protoFriend.getIsOnline();
            Timestamp since = protoFriend.getSince();

            Instant instant = Instant.ofEpochSecond(since.getSeconds(), since.getNanos());
            friends.put(friendId, new Friend(friendId, friendName, isOnline, instant));
        }

        return new FriendList(friends);
    }
}
