package co.istad.singletonpattern.service;

import co.istad.singletonpattern.dao.UserDao;
import co.istad.singletonpattern.model.User;
import lombok.RequiredArgsConstructor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    @Override
    public List<User> findAll() throws SQLException {
        return userDao.findAll();
    }

    @Override
    public Optional<User> findById(int id) throws SQLException {
        return userDao.findById((long) id);
    }

    @Override
    public Optional<User> findByName(String name) throws SQLException {
        return userDao.findByUsername(name);
    }

    @Override
    public int create(User user) throws SQLException {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        if (user.getUsername() == null || user.getUsername().isBlank())
            throw new IllegalArgumentException("Username cannot be null or blank");
        if (user.getPassword() == null || user.getPassword().isBlank())
            throw new IllegalArgumentException("Password cannot be null or blank");
        if (userDao.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Username already exists: " + user.getUsername());
        }
        return userDao.save(user);
    }

    @Override
    public int deleteById(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("Invalid id: " + id);
        return userDao.deleteById((long) id);
    }
}
