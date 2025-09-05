package eeffrroo.room_booking_system.service;

import eeffrroo.room_booking_system.repository.RoomRepository;
import eeffrroo.room_booking_system.service.impl.RoomServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RoomServiceTest {

    @Mock
    RoomRepository roomRepository;

    @InjectMocks
    RoomServiceImpl service;


    @Test
    void test_listAvailable() {
        when(roomRepository.listAvailableByTime(any())).thenReturn(List.of());
        List<?> result = service.listAvailable();
        assertInstanceOf(List.class, result);
        assertEquals(0, result.size());
        verify(roomRepository, times(1)).listAvailableByTime(any());
    }
}
