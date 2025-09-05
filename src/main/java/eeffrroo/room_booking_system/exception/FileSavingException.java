package eeffrroo.room_booking_system.exception;

import org.springframework.http.HttpStatus;

public class FileSavingException extends ApiException {
    public static String CODE = "FILE_SAVING_EXCEPTION";

    public FileSavingException() {
        super(
                CODE,
                "Произошла ошибка при сохранении файла",
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
