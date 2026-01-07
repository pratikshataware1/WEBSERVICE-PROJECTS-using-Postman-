package edu.cjc.app.servicei;

import java.util.List;

import edu.cjc.app.model.Insurance;

public interface InsuranceServicei {

public 	Insurance saveInsurance(Insurance insurance);

public List<Insurance> getAllData();

public void deleteById(int id);

public Insurance getById(int id);

}
