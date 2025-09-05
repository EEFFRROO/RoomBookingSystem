package eeffrroo.room_booking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = RoomController.class)
public class RoomControllerTest {

    @Autowired
    private MockMvc mockMvc;

}
