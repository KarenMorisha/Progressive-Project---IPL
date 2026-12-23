package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.CricketerDAO;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplJdbc implements CricketerService {
CricketerDAO cricketerDAO;
public CricketerServiceImplJdbc(CricketerDAO cricketerDAO){
    this.cricketerDAO = cricketerDAO;
}

@Override
public Integer addCricketer(Cricketer cricketer) throws SQLException{
    // TODO Auto-generated method stub
    return cricketerDAO.addCricketer(cricketer);
}


public void deleteCricketer(int cricketer_id) throws SQLException{
    // TODO Auto-generated method stub
    cricketerDAO.deleteCricketer(cricketer_id);
    
}

@Override
public List<Cricketer> getAllCricketers() throws SQLException{
    // TODO Auto-generated method stub
    return cricketerDAO.getAllCricketers();
}

@Override
public List<Cricketer> getAllCricketersSortedByExperience() throws SQLException{
    // TODO Auto-generated method stub
    List<Cricketer> cricketers = cricketerDAO.getAllCricketers();
    cricketers.sort(Comparator.comparingInt(Cricketer::getExperience));
    return cricketers;
}

@Override
public Cricketer getCricketerById(int cricketerId) throws SQLException{
    // TODO Auto-generated method stub
    return cricketerDAO.getCricketerById(cricketerId);
}

public void updateCricketer(Cricketer cricketer) throws SQLException{
    // TODO Auto-generated method stub
    cricketerDAO.updateCricketer(cricketer);
   
}




}