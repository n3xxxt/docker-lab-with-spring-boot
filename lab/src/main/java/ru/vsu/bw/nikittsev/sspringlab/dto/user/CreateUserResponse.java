package ru.vsu.bw.nikittsev.sspringlab.dto.user;

public class CreateUserResponse {
    private String login;
    private Integer id;

    public CreateUserResponse(String login, Integer id) {
        this.login = login;
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }
}
