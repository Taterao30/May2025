package com.facebook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.facebook.dto.RegisterRequestDto;
import com.facebook.dto.RegisterResponseDto;
import com.facebook.service.RegisterService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
public class RegisterController {

	@Autowired
	RegisterService registerService;

	@PostMapping(path = "/api/register")
	@Operation(summary = "Create New User")
	public ResponseEntity<RegisterResponseDto> registerNewUser(@RequestBody @Valid RegisterRequestDto registerUser) {

		RegisterResponseDto registerResponseDto = registerService.createNewUser(registerUser);

		return new ResponseEntity<>(registerResponseDto, HttpStatus.CREATED);
	}

	@GetMapping(path = "/api/register")
	@Operation(summary = "Get All Registered Users")
	public ResponseEntity<List<RegisterResponseDto>> getAllRegisteredUsers() {
		List<RegisterResponseDto> listRegisterResponseDto = registerService.getAllRegisterUser();
		return new ResponseEntity<>(listRegisterResponseDto, HttpStatus.OK);
	}

	@GetMapping(path = "/api/register/{id}")
	@Operation(summary = "Get User By ID")
	public ResponseEntity<RegisterResponseDto> getRegisterEmployerAsPerId(@PathVariable long id) {

		RegisterResponseDto registerResponseDto = registerService.getRegisterUserAsPerId(id);

		return new ResponseEntity<>(registerResponseDto, HttpStatus.OK);
	}

	@DeleteMapping(path = "/api/register/{id}")
	@Operation(summary = "Delete User By ID")
	public ResponseEntity<Void> deleteEmployee(@PathVariable long id) {

		registerService.deleteRegisterUser(id);

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping(path = "/api/register/{id}")
	@Operation(summary = "Update User By ID")

	public ResponseEntity<RegisterResponseDto> updateRegisterUser(@PathVariable long id,
			@Valid @RequestBody RegisterRequestDto registerRequestDto) {

		RegisterResponseDto registerResponseDto = registerService.updateRegisterUser(id, registerRequestDto);

		return new ResponseEntity<>(registerResponseDto, HttpStatus.OK);
	}

	
	@PatchMapping(path = "/api/register/{id}")
	@Operation(summary = "Update User By ID")

	public ResponseEntity<RegisterResponseDto> updatePartialRegisterUser(@PathVariable long id,
		@RequestBody RegisterRequestDto registerRequestDto) {

		RegisterResponseDto registerResponseDto = registerService.updateRegisterUser(id, registerRequestDto);

		return new ResponseEntity<>(registerResponseDto, HttpStatus.OK);
	}

	
	
	
}
