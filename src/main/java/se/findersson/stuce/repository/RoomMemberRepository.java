package se.findersson.stuce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.findersson.stuce.model.RoomMember;

import java.util.List;
import java.util.Optional;

public interface RoomMemberRepository extends JpaRepository<RoomMember, Long> {

    List<RoomMember> findAllByRoomId(Long roomId);

    List<RoomMember> findAllByUserId(Long userId);

    Optional<RoomMember> findByUserIdAndRoomId(Long userId, Long roomId);

    boolean existsByUserIdAndRoomId(Long userId, Long roomId);

    void deleteAllByRoomId(Long roomId);
}