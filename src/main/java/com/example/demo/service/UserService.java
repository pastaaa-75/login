package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public List<User> findAll() {
		return userRepository.findAll();
	}

	public Optional<User> findById(Long id) {
		return userRepository.findById(id);
	}

	public Optional<User> findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	public User create(User user) {
		return userRepository.save(user);
	}

	public User update(Long id, User data) {
		return userRepository.findById(id)
			.map(existing -> {
				existing.setUsername(data.getUsername());
				existing.setPassword(data.getPassword());
				existing.setFullName(data.getFullName());
				return userRepository.save(existing);
			})
			.orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
	}

	public void delete(Long id) {
		userRepository.deleteById(id);
	}
}


