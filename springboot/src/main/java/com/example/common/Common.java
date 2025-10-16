package com.example.common;

import com.example.entity.Unit;
import com.example.entity.User;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

@Service
public class Common {

    public static String UnitListIDToSQLIn(List<Unit> unitList) {
        String out = "(";
        for (int i = 0; i < unitList.size(); i++) {
            out = out + "'" + unitList.get(i).getUnitId() + "',";
        }
        out = out.substring(0, out.length() - 1) + ")";
        return out;
    }

    public static String UserListSFToSQLInsert(List<User> userList) {
        String out = "";
        for (int i = 0; i < userList.size(); i++) {
            out = out + "('" + userList.get(i).getUserSF() + "'),";
        }
        out = out.substring(0, out.length() - 1);
        return out;
    }
    public static String UnitListSFToSQLInsert(List<Unit> unitList) {
        String out = "";
        for (int i = 0; i < unitList.size(); i++) {
            out = out + "('" + unitList.get(i).getUnitId() + "'),";
        }
        out = out.substring(0, out.length() - 1);
        return out;
    }

    public static String GetDecoder(String str)  {
byte[] b64=Base64.getDecoder().decode(  str.substring(0, str.length() - 1)  );
           return new String(b64, StandardCharsets.UTF_8);


    }

}
