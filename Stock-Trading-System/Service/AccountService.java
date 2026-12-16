package Service;

import Repository.UserList;

public class AccountService {

    UserList UserList;

    public AccountService(UserList UserList) {
        this.UserList = UserList;
    }

    public void depositMoneyForUser(String userId, double amount) {
        UserList.getUserById(userId).getTradingAccount().deposit(amount);
    }
    
    public void withdrawMoneyForUser(String userId, double amount) {
        UserList.getUserById(userId).getTradingAccount().withdraw(amount);
    }
}
