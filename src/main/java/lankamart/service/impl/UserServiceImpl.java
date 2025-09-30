package lankamart.service.impl;

import lankamart.dto.UserDto;
import lankamart.entity.User;
import lankamart.repository.UserRepository;
import lankamart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void saveUser(UserDto userDto) {
        User toSave = convertToEntity(userDto);
        if (toSave.getId() != null) {
            userRepository.findById(toSave.getId()).ifPresent(existing -> {
                if (toSave.getPassword() == null || toSave.getPassword().isEmpty()) {
                    toSave.setPassword(existing.getPassword());
                }
            });
        }
        userRepository.save(toSave);
    }

    @Override
    public UserDto getUserById(Long userId) { return userRepository.findById(userId).map(this::convertToDto).orElse(null); }

    @Override
    public List<UserDto> getAllUsers() { return userRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList()); }

    @Override
    public void deleteUser(Long userId) { userRepository.deleteById(userId); }

    private UserDto convertToDto(User user) { return new UserDto(user.getId(), user.getUsername(), user.getEmail(), null, user.getRole()); }

    private User convertToEntity(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setRole(userDto.getRole());
        return user;
    }
}
