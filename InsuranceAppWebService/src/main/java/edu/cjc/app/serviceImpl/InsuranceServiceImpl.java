package edu.cjc.app.serviceImpl;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.cjc.app.model.Insurance;
import edu.cjc.app.repository.InsuranceRepo;
import edu.cjc.app.servicei.InsuranceServicei;

@Service
public class InsuranceServiceImpl implements InsuranceServicei {
	
	
	@Autowired
	InsuranceRepo ir;

	@Override
	public Insurance saveInsurance(Insurance insurance) {
		 double p = insurance.getTotalAmount();
	        double r = insurance.getRateOfInterest() / 12 / 100; // monthly rate
	        int n = insurance.getNoOfMonths();
	        double emi = (p * r * Math.pow(1 + r, n)) /(Math.pow(1 + r, n) - 1);
	        insurance.setMonthlyEmi(emi);
	return	ir.save(insurance);
	}

	@Override
	public List<Insurance> getAllData() {
		return ir.findAll();
		
	}

	@Override
	public void deleteById(int id) {
		ir.deleteById(id);
		
	}

	@Override
	public Insurance getById(int id) {
		 Optional<Insurance> opt = ir.findById(id);
	        return opt.orElse(null);
		
	}

	
}
