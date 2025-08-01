package model;

import org.junit.jupiter.params.aggregator.ArgumentsAccessor;

import java.util.HashMap;
public class Account {
    public static HashMap<String, String> getAccountInfo (ArgumentsAccessor args) {

        HashMap<String, String> account = new HashMap<>();
        account.put("userRole", args.getString(0));
        account.put("employeeName",args.getString(1));
        account.put("userName",args.getString(3));
        account.put("status", args.getString(2));
        account.put("password", args.getString(4));
        account.put("confirmPassword", args.getString(5));

        return account;
    }
}
