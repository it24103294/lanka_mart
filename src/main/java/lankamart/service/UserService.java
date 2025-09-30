package lankamart.service;

import lankamart.dto.UserDto;
import java.util.List;

public interface UserService {
    void saveUser(UserDto userDto);
    UserDto getUserById(Long userId);
    List<UserDto> getAllUsers();
    void deleteUser(Long userId);
}
