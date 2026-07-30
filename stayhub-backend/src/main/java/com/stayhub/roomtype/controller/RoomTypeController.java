package com.stayhub.roomtype.controller;

import com.stayhub.roomtype.dto.CreateRoomTypeRequestDto;
import com.stayhub.roomtype.dto.RoomTypeResponseDto;;
import com.stayhub.roomtype.service.RoomTypeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class RoomTypeController {

    private final RoomTypeService roomTypeService;

    public RoomTypeController(RoomTypeService roomTypeService) {
        this.roomTypeService = roomTypeService;
    }

    @PostMapping("/properties/{propertyId}/room-types")
    public RoomTypeResponseDto addRoomType(@PathVariable Long propertyId,
                                           @Valid @RequestBody CreateRoomTypeRequestDto request){

        return roomTypeService.addRoomType(propertyId, request);
    }


    @GetMapping("/properties/{propertyId}/room-types")
    public List<RoomTypeResponseDto> getRoomTypeByProperty(@PathVariable Long propertyId){

        return roomTypeService.getRoomTypesByProperty(propertyId);
    }

    @PutMapping("/room-types/{roomTypeId}")
    public RoomTypeResponseDto updateRoomType(
            @PathVariable Long roomTypeId,
            @Valid @RequestBody CreateRoomTypeRequestDto request) {

        return roomTypeService.updateRoomType(roomTypeId, request);
    }

    @DeleteMapping("/room-types/{roomTypeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRoomType(@PathVariable Long roomTypeId){

        roomTypeService.deleteRoomType(roomTypeId);
    }
}
