package se.findersson.stuce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.findersson.stuce.entity.Room;

import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    Optional<Room> findByInviteCode(String inviteCode);

    boolean existsByInviteCode(String inviteCode);
}