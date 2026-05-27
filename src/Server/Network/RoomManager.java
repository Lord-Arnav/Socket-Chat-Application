import java.util.concurrent.ConcurrentHashMap;

public class RoomManager {

    public static ConcurrentHashMap<
            String,
            ChatRoom> rooms =
            new ConcurrentHashMap<>();

    public static ChatRoom getRoom(
            String roomName) {

        rooms.putIfAbsent(
                roomName,
                new ChatRoom(roomName));

        return rooms.get(roomName);
    }
}