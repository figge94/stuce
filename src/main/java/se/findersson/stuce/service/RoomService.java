package se.findersson.stuce.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.findersson.stuce.model.Room;
import se.findersson.stuce.model.User;
import se.findersson.stuce.model.RoomMember;
import se.findersson.stuce.enums.RoomRole;
import se.findersson.stuce.repository.RoomRepository;
import se.findersson.stuce.repository.UserRepository;
import se.findersson.stuce.repository.RoomMemberRepository;
import java.util.Locale;
import java.util.List;
import se.findersson.stuce.exception.RoomNotFoundException;

import java.security.SecureRandom;

@Service
public class RoomService {

    private static final String CODE_CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private final SecureRandom random = new SecureRandom();

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final RoomMemberRepository roomMemberRepository;

    public RoomService(
            RoomRepository roomRepository,
            UserRepository userRepository,
            RoomMemberRepository roomMemberRepository) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
        this.roomMemberRepository = roomMemberRepository;
    }

    @Transactional
    public Room createRoom(String displayName,
                           String name,
                           String description) {

        User user = userRepository.save(new User(displayName));

        Room room = roomRepository.save(
                new Room(name, description, generateInviteCode())
        );

        roomMemberRepository.save(
                new RoomMember(user, room, RoomRole.OWNER)
        );

        return room;
    }

    @Transactional
    public Room joinRoom(String displayName, String inviteCode) {

        Room room = roomRepository
                .findByInviteCode(inviteCode.trim().toUpperCase(Locale.ROOT))
                .orElseThrow(() ->
                        new IllegalArgumentException("Rumskoden är ogiltig."));

        User user = userRepository.save(new User(displayName));

        roomMemberRepository.save(
                new RoomMember(user, room, RoomRole.MEMBER)
        );

        return room;
    }

    @Transactional(readOnly = true)
    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException(id));
    }

    @Transactional
    public Room updateRoom(Long id, String name, String description) {

        Room room = getRoomById(id);

        // Update editable room properties
        room.setName(name);
        room.setDescription(description);

        return roomRepository.save(room);
    }

    @Transactional
    public void deleteRoom(Long id) {

        Room room = getRoomById(id);

        // Remove memberships before deleting the room
        roomMemberRepository.deleteAllByRoomId(id);

        roomRepository.delete(room);
    }

    private String generateInviteCode() {
        String code;

        do {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < 6; i++) {
                int index = random.nextInt(CODE_CHARACTERS.length());
                builder.append(CODE_CHARACTERS.charAt(index));
            }

            code = builder.toString();

        } while (roomRepository.existsByInviteCode(code));

        return code;
    }
}