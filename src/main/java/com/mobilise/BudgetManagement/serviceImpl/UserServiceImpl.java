package com.mobilise.BudgetManagement.serviceImpl;

import com.mobilise.BudgetManagement.dto.UserReqDto;
import com.mobilise.BudgetManagement.dto.UserResDto;
import com.mobilise.BudgetManagement.entities.Organization;
import com.mobilise.BudgetManagement.entities.User;
import com.mobilise.BudgetManagement.mappers.UserMapper;
import com.mobilise.BudgetManagement.repository.OrganizationRepository;
import com.mobilise.BudgetManagement.repository.UserRepository;
import com.mobilise.BudgetManagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final UserMapper userMapper;


    @Override
    public UserResDto onboardUser(UserReqDto userReqDto) {

        if (userRepository.existsByEmpId(userReqDto.getEmpId())) {
            throw new RuntimeException("Employee already exists with empId: " + userReqDto.getEmpId());
        }

//        Organization organization = organizationRepository.findById(userReqDto.getOrganizationId())
//                .orElseThrow(() ->
//                        new RuntimeException("Organization not found with id: "
//                                + userReqDto.getOrganizationId()));

        User user = userMapper.toEntity(userReqDto);

        user.setStatus(true);
        user.setIsApproved(false);

        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }



    @Override
    public UserResDto updateUser(Long userId, UserReqDto userReqDto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        user.setName(userReqDto.getName());
        user.setEmail(userReqDto.getEmail());
        user.setRole(userReqDto.getRole());
        user.setAddress(userReqDto.getAddress());

        User updatedUser = userRepository.save(user);

        return userMapper.toDto(updatedUser);
    }



    @Override
    public UserResDto getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        return userMapper.toDto(user);
    }

    @Override
    public UserResDto getUserByEmpId(String empId) {

        User user = userRepository.findByEmpId(empId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with empId: " + empId));

        return userMapper.toDto(user);
    }

    @Override
    public List<UserResDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Override
    public Boolean approveUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        if (user.getIsApproved()) {
            throw new RuntimeException("User is already approved");
        }

        user.setIsApproved(true);

        userRepository.save(user);

        return true;
    }

    @Override
    public Boolean disableUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + userId));

        if (!user.getStatus()) {
            throw new RuntimeException("User is already disabled");
        }
        user.setStatus(false);
        userRepository.save(user);
        return true;
    }
}
