package com.facebook.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.facebook.dto.RegisterRequestDto;
import com.facebook.dto.RegisterResponseDto;
import com.facebook.entity.Register;
import com.facebook.exceptions.ResourceNotFoundException;
import com.facebook.exceptions.UserAlreadyExistsException;
import com.facebook.repository.RegisterRepository;

@Service
public class RegisterServiceImpl implements RegisterService {

	@Autowired
	RegisterRepository registerRepo;

	@Override
	public RegisterResponseDto createNewUser(RegisterRequestDto registerRequestDto) {

		// Check Email/Mobile Already Exists
		if (registerRepo.existsByEmail(registerRequestDto.getEmail())) {
			throw new UserAlreadyExistsException(
					"User already exists with Email/Mobile : " + registerRequestDto.getEmail());
		}

		Register register = new Register();
		register.setFirstName(registerRequestDto.getFirstName());
		register.setSurname(registerRequestDto.getSurname());
		register.setDay(registerRequestDto.getDay());
		register.setMonth(registerRequestDto.getMonth());
		register.setYear(registerRequestDto.getYear());
		register.setGender(registerRequestDto.getGender());
		register.setEmail(registerRequestDto.getEmail());
		register.setPassword(registerRequestDto.getPassword());

		Register registerResponse = registerRepo.save(register);

		RegisterResponseDto registerResponseDto = new RegisterResponseDto();

		registerResponseDto.setId(registerResponse.getId());

		registerResponseDto.setFirstName(registerResponse.getFirstName());
		registerResponseDto.setSurname(registerResponse.getSurname());
		registerResponseDto.setDay(registerResponse.getDay());
		registerResponseDto.setMonth(registerResponse.getMonth());
		registerResponseDto.setYear(registerResponse.getYear());
		registerResponseDto.setGender(registerResponse.getGender());
		registerResponseDto.setEmail(registerResponse.getEmail());
		registerResponseDto.setPassword(registerResponse.getPassword());

		return registerResponseDto;

	}

	@Override
	public List<RegisterResponseDto> getAllRegisterUser() {

		List<Register> listRegisterdUsers = registerRepo.findAll();

		List<RegisterResponseDto> listRegisterResponseDtp = listRegisterdUsers.stream()
				.map(this::convertRegisterToRegisterResponseDto).collect(Collectors.toList());

		return listRegisterResponseDtp;
	}

	public RegisterResponseDto convertRegisterToRegisterResponseDto(Register register) {
		RegisterResponseDto registerResponseDto = new RegisterResponseDto();

		registerResponseDto.setId(register.getId());

		registerResponseDto.setFirstName(register.getFirstName());
		registerResponseDto.setSurname(register.getSurname());
		registerResponseDto.setDay(register.getDay());
		registerResponseDto.setMonth(register.getMonth());
		registerResponseDto.setYear(register.getYear());
		registerResponseDto.setGender(register.getGender());
		registerResponseDto.setEmail(register.getEmail());
		registerResponseDto.setPassword(register.getPassword());

		return registerResponseDto;
	}

	@Override
	public RegisterResponseDto getRegisterUserAsPerId(long id) {

		Register register = registerRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));

		return convertRegisterToRegisterResponseDto(register);

	}

	@Override
	public void deleteRegisterUser(long id) {

		Register register = registerRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + id));

		registerRepo.delete(register);

	}

	@Override
	public RegisterResponseDto updateRegisterUser(long id, RegisterRequestDto registerRequestDto) {

		Register existingUser = registerRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + id));

		// Update fields
		existingUser.setFirstName(registerRequestDto.getFirstName());
		existingUser.setSurname(registerRequestDto.getSurname());
		existingUser.setDay(registerRequestDto.getDay());
		existingUser.setMonth(registerRequestDto.getMonth());
		existingUser.setYear(registerRequestDto.getYear());
		existingUser.setGender(registerRequestDto.getGender());
		existingUser.setEmail(registerRequestDto.getEmail());
		existingUser.setPassword(registerRequestDto.getPassword());

		Register updatedUser = registerRepo.save(existingUser);

		return convertRegisterToRegisterResponseDto(updatedUser);
	}

	@Override
	public RegisterResponseDto updatePartialRegisterUser(long id, RegisterRequestDto registerRequestDto) {

		Register existingUser = registerRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + id));

		// Update fields
		if (registerRequestDto.getFirstName() != null) {
			existingUser.setFirstName(registerRequestDto.getFirstName());
		}

		if (registerRequestDto.getSurname() != null) {
			existingUser.setSurname(registerRequestDto.getSurname());

		}

		Register updatedUser = registerRepo.save(existingUser);
		System.out.println(updatedUser);
		
		return convertRegisterToRegisterResponseDto(updatedUser);

	}

}
