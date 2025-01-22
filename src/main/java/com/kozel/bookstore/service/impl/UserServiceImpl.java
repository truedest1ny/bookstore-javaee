package com.kozel.bookstore.service.impl;

import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.entity.User;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.dto.UserCreateDto;
import com.kozel.bookstore.service.dto.UserDto;
import com.kozel.bookstore.service.dto.UserDtoShowing;
import com.kozel.bookstore.service.dto.UserLoginDto;
import com.kozel.bookstore.service.mapper.DataMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class UserServiceImpl implements UserService {

    private static final Logger log = LogManager.getLogger(UserServiceImpl.class);
    private final UserDao userDao;
    private final DataMapper dataMapper;

    public UserServiceImpl(UserDao userDao, DataMapper dataMapper) {
        this.userDao = userDao;
        this.dataMapper = dataMapper;
    }

    @Override
    public List<UserDto> getAll() {

        log.debug("Called getAll() method");

        return userDao.findAll()
                .stream()
                .map(dataMapper::toDto)
                .toList();
    }

    @Override
    public List<UserDtoShowing> getUsersDtoShort() {

        log.debug("Called getUsersDtoShort() method");

        return userDao.findAll()
                .stream()
                .map(dataMapper::toDtoShorted)
                .toList();
    }

    @Override
    public UserDto getById(Long id) {

        log.debug("Called getById() method");

        User user = userDao.findById(id);
        if (user == null)
        {
            throw new RuntimeException("Cannot find book by id " + id);
        }
        return dataMapper.toDto(user);
    }

    @Override
    public Long create(UserCreateDto userCreateDto) {

        log.debug("Called create() method");

        User entity = dataMapper.toEntity(userCreateDto);
        entity.setRole(User.Role.CUSTOMER);
        return userDao.save(entity);

    }

    @Override
    public UserDto update(UserDto userDto) {

        log.debug("Called update() method");

        User entity = dataMapper.toEntity(userDto);
        User savedUser = userDao.update(entity);
        return dataMapper.toDto(savedUser);
    }

    @Override
    public void disable(Long id) {

        log.debug("Called disable() method");

        boolean success = userDao.deleteById(id);
        if (!success)
        {
            throw new RuntimeException("Cannot delete user (id = " + id + ")");
        }
    }

    @Override
    public UserDto login(UserLoginDto userLoginDto) {

        log.debug("Called login() method");

        User user = userDao.findByLogin(userLoginDto.getLogin());

        if (user == null){
            throw new RuntimeException("No user with such login (" + userLoginDto.getLogin() +").");
        }

        if (!user.getPassword().equals(userLoginDto.getPassword())){
            throw new RuntimeException("Incorrect password for user with login (" + userLoginDto.getLogin() + ")!");
        }


        return dataMapper.toDto(user);
    }
}
