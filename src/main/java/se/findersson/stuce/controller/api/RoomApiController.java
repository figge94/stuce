package se.findersson.stuce.controller.api;

import org.springframework.web.bind.annotation.*;
import se.findersson.stuce.dto.RoomResponse;
import se.findersson.stuce.model.Room;
import se.findersson.stuce.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import se.findersson.stuce.dto.RoomRequest;
import se.findersson.stuce.dto.RoomUpdateRequest;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomApiController {

    private final RoomService roomService;

    public RoomApiController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomResponse> getAllRooms() {
        return roomService.findAll().stream()
                .map(RoomResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public RoomResponse getRoom(@PathVariable Long id) {
        return RoomResponse.from(roomService.getRoomById(id));
    }

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(
            @Valid @RequestBody RoomRequest request) {

        RoomResponse saved = RoomResponse.from(
                roomService.createRoom(
                        request.displayName(),
                        request.name(),
                        request.description()
                )
        );

        return ResponseEntity.created(
                URI.create("/api/rooms/" + saved.id())
        ).body(saved);
    }

    @PutMapping("/{id}")
    public RoomResponse updateRoom(
            @PathVariable Long id,
            @Valid @RequestBody RoomUpdateRequest request) {

        Room room = roomService.updateRoom(
                id,
                request.name(),
                request.description()
        );

        return RoomResponse.from(room);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {

        roomService.deleteRoom(id);

        return ResponseEntity.noContent().build();
    }
}