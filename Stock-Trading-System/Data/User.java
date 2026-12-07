package Data;

import java.util.UUID;

public class User {
    private final UUID userId;
    private String name;
    private Integer age;
    private TradingAccount tradingAccount;

    public User(UUID userId, String name, Integer age) {
        this.userId = userId;
        this.name = name;
        this.age = age;
        this.tradingAccount = null;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public TradingAccount getTradingAccount() {
        return tradingAccount;
    }

    public void setTradingAccount(TradingAccount tradingAccount) {
        this.tradingAccount = tradingAccount;
    }
}