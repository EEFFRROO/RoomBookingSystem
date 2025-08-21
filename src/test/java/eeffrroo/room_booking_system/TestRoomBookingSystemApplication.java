package eeffrroo.room_booking_system;

import org.springframework.boot.SpringApplication;

public class TestRoomBookingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.from(RoomBookingSystemApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
