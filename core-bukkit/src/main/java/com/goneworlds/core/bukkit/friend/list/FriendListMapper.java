package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.Friend;
import com.goneworlds.proto.astraeus.player.friend.ListResponse;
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

public class FriendListMapper {

    public @NotNull FriendList fromProto(@NotNull List<ListResponse.Success.Player> protoFriends) {
        Map<UUID, Friend> friends = new HashMap<>();

        for (ListResponse.Success.Player protoFriend : protoFriends) {
            UUID friendId = UUID.fromString(protoFriend.getPlayerId());
            String friendName = protoFriend.getPlayerName();
            boolean isOnline = protoFriend.getStatus().equalsIgnoreCase("online");
            Timestamp since = protoFriend.getSince();

            Instant instant = Instant.ofEpochSecond(since.getSeconds(), since.getNanos());
            friends.put(friendId, new Friend(friendId, friendName, isOnline, instant));
        }

        return new FriendList(friends);
    }
}
