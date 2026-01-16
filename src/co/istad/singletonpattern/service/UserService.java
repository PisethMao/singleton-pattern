package co.istad.singletonpattern.service;

import co.istad.singletonpattern.model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAll() throws SQLException;

    Optional<User> findById(int id) throws SQLException;

    Optional<User> findByName(String name) throws SQLException;

    int create(User user) throws SQLException;

    int deleteById(int id) throws SQLException;
}
