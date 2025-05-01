package com.nter.evaluanter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link UserServiceImpl}.
 * <p>
 * This class verifies the main user operations: create, read and delete.
 * It also validates the business exceptions {@link UserAlreadyExistsException}
 * and {@link UserNotFoundException}.
 */
class UserServiceImplTest {

    private UserServiceImpl userService;
    private static final String SAMPLE_NAME = "Andres";
    private static final Integer NOT_EXISTING_ID = 999;

    /**
     * Initializes a fresh instance of {@link UserServiceImpl} before each test.
     */
    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl();
    }

    /**
     * Builds a sample user entity with the provided name and predefined address and birthdate.
     *
     * @param name the name of the user
     * @return a new {@link UserEntity} instance
     */
    private UserEntity getSampleUser(String name) {
        Address address = Address.builder()
                                .addressName("Street example")
                                .postalCode(23301L)
                                .addressNumber(10)
                                .build();

        return UserEntity.builder()
                .name(name)
                .birthDate(new Date())
                .address(address)
                .build();
    }

    /**
     * This test save a new user successfully and assign an ID.
     */
    @Test
    @DisplayName("Save user successfully")
    @Tag("CRUD_User")
    void saveUser() {
        UserEntity user = getSampleUser(SAMPLE_NAME);
        UserEntity savedUser = userService.saveUser(user);

        assertNotNull(savedUser.getId());
        assertEquals(SAMPLE_NAME, savedUser.getName());
        assertEquals(1, userService.findUsers().size());
    }

    /**
     * This test throw {@link UserAlreadyExistsException} when saving a user with duplicate name.
     */
    @Test
    @DisplayName("Save user throws exception when user already exists")
    @Tag("CRUD_User")
    void saveUserAlreadyExists() {
        userService.saveUser(getSampleUser(SAMPLE_NAME));
        UserEntity duplicatedUser = getSampleUser(SAMPLE_NAME);
        UserAlreadyExistsException exception = assertThrows(UserAlreadyExistsException.class,
                () -> userService.saveUser(duplicatedUser));

        assertEquals("User with name '" + SAMPLE_NAME + "' already exists", exception.getMessage());
    }

    /**
     * This test return a list containing all saved users.
     */
    @Test
    @DisplayName("Find all users")
    @Tag("CRUD_User")
    void findUsers() {
        userService.saveUser(getSampleUser("Ana"));
        userService.saveUser(getSampleUser("Maria"));

        List<UserEntity> users = userService.findUsers();
        assertEquals(2, users.size());
    }

    /**
     * This test find a user by name when the user exists.
     */
    @Test
    @DisplayName("Find user by name - found")
    @Tag("CRUD_User")
    void findUserByName() {
        userService.saveUser(getSampleUser(SAMPLE_NAME));
        Optional<UserEntity> userOpt = userService.findUserByName(SAMPLE_NAME);

        assertTrue(userOpt.isPresent());
        assertEquals(SAMPLE_NAME, userOpt.get().getName());
    }

    /**
     * This test return an empty {@link Optional} when user is not found by name.
     */
    @Test
    @DisplayName("Find user by name - not found")
    @Tag("CRUD_User")
    void findUserByNameNotFound() {
        Optional<UserEntity> userOpt = userService.findUserByName("NotExistingName");
        assertFalse(userOpt.isPresent());
    }

    /**
     * This test retrieve a user by their ID successfully.
     */
    @Test
    @DisplayName("Find user by ID - success")
    @Tag("CRUD_User")
    void findUserById() {
        UserEntity userSaved = userService.saveUser(getSampleUser(SAMPLE_NAME));
        UserEntity userFound = userService.findUserById(userSaved.getId());

        assertEquals(userSaved.getId(), userFound.getId());
    }

    /**
     * This test throw {@link UserNotFoundException} when no user is found with the given ID.
     */
    @Test
    @DisplayName("Find user by ID - not found")
    @Tag("CRUD_User")
    void findUserByIdNotFound() {
        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.findUserById(NOT_EXISTING_ID));

        assertEquals("User not found with ID: " + NOT_EXISTING_ID, exception.getMessage());
    }

    /**
     * This test delete an existing user by ID and return the deleted user.
     */
    @Test
    @DisplayName("Delete user by ID")
    @Tag("CRUD_User")
    void deleteUserById() {
        UserEntity saved = userService.saveUser(getSampleUser(SAMPLE_NAME));
        UserEntity deleted = userService.deleteUserById(saved.getId());

        assertEquals(SAMPLE_NAME, deleted.getName());
        assertTrue(userService.findUsers().isEmpty());
    }

    /**
     * This test throw {@link UserNotFoundException} when attempting to delete a non-existent user.
     */
    @Test
    @DisplayName("Delete user by ID - not found")
    @Tag("CRUD_User")
    void deleteUserByIdNotFound() {
        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.deleteUserById(NOT_EXISTING_ID));

        assertEquals("User not found with ID: " + NOT_EXISTING_ID, exception.getMessage());
    }
}
