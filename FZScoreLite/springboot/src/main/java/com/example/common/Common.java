package com.example.common;
import com.example.entity.Unit;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Common {

public static String UnitListIDToSQLIn(List<Unit> unitList){
    String out="(";
    for(int i=0;i<unitList.size();i++){
        out=out+"'"+unitList.get(i).getUnitId()+"',";
            }
    out=out.substring(0,out.length()-1)+")";
    return out;


}



}
