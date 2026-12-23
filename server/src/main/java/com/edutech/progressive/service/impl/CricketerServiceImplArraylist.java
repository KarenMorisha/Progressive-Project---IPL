package com.edutech.progressive.service.impl;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplArraylist  implements CricketerService{

    private List<Cricketer> cricketers = new ArrayList<>();

    @Override
    public Integer addCricketer(Cricketer cricketer) {
        // TODO Auto-generated method stub
        cricketers.add(cricketer);
        return cricketers.size();
    }

    @Override
    public List<Cricketer> getAllCricketers() {
        // TODO Auto-generated method stub
        return cricketers;
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {
        // TODO Auto-generated method stub
        List<Cricketer> sorted = new ArrayList<>(cricketers);
        Collections.sort(sorted);
        return sorted;
    }
    public  void emptyArrayList(){
    cricketers.clear();
}

    

}