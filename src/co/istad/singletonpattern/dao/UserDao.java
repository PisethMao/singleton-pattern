package co.istad.singletonpattern.dao;

import co.istad.singletonpattern.model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserDao {
    List<User> findAll() throws SQLException;
    int save(User user) throws SQLException;
    Optional<User> findById(Long id) throws SQLException;
    Optional<User> findByUsername(String username) throws SQLException;
    boolean existsByUsername(String username) throws SQLException;
    int deleteById(Long id) throws SQLException;
}
