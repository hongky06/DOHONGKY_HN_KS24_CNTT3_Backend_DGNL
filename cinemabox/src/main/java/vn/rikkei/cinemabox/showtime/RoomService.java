package vn.rikkei.cinemabox.showtime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class RoomService {

    private final RoomRepository roomRepository;
    private final ShowtimeRepository showtimeRepository;

    public RoomService(RoomRepository roomRepository, ShowtimeRepository showtimeRepository) {
        this.roomRepository = roomRepository;
        this.showtimeRepository = showtimeRepository;
    }

    public RoomResponse getById(Long id) {
        Optional<Room> result = roomRepository.findById(id);
        if (result.isEmpty()) {
            throw new ResourceNotFoundException("Không tìm thấy phòng id=" + id);
        }

        Room room = result.get();
        long showtimeCount = showtimeRepository.countByRoom_Id(id);
        return new RoomResponse(room.getId(), room.getName(), room.getTotalSeats(), showtimeCount);
    }
}
