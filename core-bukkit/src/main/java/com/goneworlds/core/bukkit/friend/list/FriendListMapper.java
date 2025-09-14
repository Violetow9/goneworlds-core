package com.goneworlds.core.bukkit.friend.list;

import com.goneworlds.core.bukkit.friend.Friend;
import com.goneworlds.proto.astraeus.player.friend.ListFriendshipsResponse;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Created by Violetow9 on 14/09/2025
 */

public class FriendListMapper {

    public @NotNull FriendList fromProto(@NotNull List<ListFriendshipsResponse.Success.Player> protoFriends) {
        Map<UUID, Friend> friends = new HashMap<>();

        for (ListFriendshipsResponse.Success.Player protoFriend : protoFriends) {
            UUID friendId = UUID.fromString(protoFriend.getPlayerId());
            String friendName = protoFriend.getPlayerName();
            long since = protoFriend.getSince();

            friends.put(friendId, new Friend(friendId, friendName, since));
        }

        return new FriendList(friends);
    }
}
