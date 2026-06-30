package ge.ibsu.demo.entities.enums;

public enum Permission {
    EMPLOYEE_READ("employee:read"),
    EMPLOYEE_ADD("employee:add"),
    CINEMA_READ("cinema:read"),
    CINEMA_WRITE("cinema:write");

    private String keyword;

    Permission(String keyword) {
        this.keyword = keyword;
    }

    public String getKeyword() {
        return keyword;
    }
}
