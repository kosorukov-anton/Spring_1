package com.spring.techserv.dataClient;

import com.spring.techserv.dto.BookingResponseDTO;

import java.util.List;

public interface DataClient {
    List<Integer> processBooking(List<BookingResponseDTO> bookingRequest);
}
