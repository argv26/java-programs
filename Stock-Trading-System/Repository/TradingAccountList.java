package Repository;

import java.util.List;
import Data.TradingAccount;
import java.util.Map;
import java.util.UUID;
import java.util.HashMap;
import java.util.ArrayList;

public class TradingAccountList {
    Map<UUID, TradingAccount> tradingAccounts;

    public TradingAccountList() {
        this.tradingAccounts = new HashMap<>();
    }

    public List<TradingAccount> getTradingAccounts() {
        return new ArrayList<>(tradingAccounts.values());
    }

    public void updateTradingAccount(TradingAccount tradingAccount) {
        tradingAccounts.put(tradingAccount.getId(), tradingAccount);
    }
}
