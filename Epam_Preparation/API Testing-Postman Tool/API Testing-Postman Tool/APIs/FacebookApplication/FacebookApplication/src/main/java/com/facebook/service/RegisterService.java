package com.facebook.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.facebook.dto.RegisterRequestDto;
import com.facebook.dto.RegisterResponseDto;

public interface RegisterService {

	RegisterResponseDto createNewUser(RegisterRequestDto registerRequestDto);

	List<RegisterResponseDto> getAllRegisterUser();

	RegisterResponseDto getRegisterUserAsPerId(long id);

	void deleteRegisterUser(long id);

	RegisterResponseDto updateRegisterUser(long id, RegisterRequestDto registerRequestDto);

	RegisterResponseDto updatePartialRegisterUser(long id, RegisterRequestDto registerRequestDto);

}
