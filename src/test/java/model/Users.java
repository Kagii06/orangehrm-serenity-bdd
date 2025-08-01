package model;

import org.junit.jupiter.params.aggregator.ArgumentsAccessor;

import java.util.HashMap;
public class Users {
    public static HashMap<String, String> getUserInfo (ArgumentsAccessor args) {

        HashMap<String, String> users = new HashMap<>();
        users.put("firstName", args.getString(0));
        users.put("middleName",args.getString(1));
        users.put("lastName",args.getString(2));
        users.put("employeeId", args.getString(3));
        users.put("otherId", args.getString(4));
        users.put("driversLicenseNumber", args.getString(5));
        users.put("licenseExpiryDate", args.getString(6));
        users.put("nationality", args.getString(7));
        users.put("maritalStatus", args.getString(8));
        users.put("dateOfBirth", args.getString(9));
        users.put("gender", args.getString(10));
        return users;
    }
}
