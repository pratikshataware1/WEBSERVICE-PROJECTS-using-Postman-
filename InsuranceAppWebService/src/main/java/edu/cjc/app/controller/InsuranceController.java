package edu.cjc.app.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import edu.cjc.app.model.Insurance;
import edu.cjc.app.servicei.InsuranceServicei;

@RestController
public class InsuranceController {
	
	@Autowired
	InsuranceServicei isi;
	
	@PostMapping("savee")
	public Insurance save(@RequestBody Insurance insurance) {
	return 	isi.saveInsurance(insurance);	
	}
	@GetMapping("get")
	public List<Insurance> getAll(){
		return isi.getAllData();
		
	}
	@DeleteMapping("/deletebyid/{id}")
	public String deleteById(@PathVariable int id) {
	    isi.deleteById(id);
	    return "Insurance deleted successfully with id: " + id;
	}
	@GetMapping("/get/{id}")   
    public Insurance getById(@PathVariable int id) {
        return isi.getById(id);
    }
	
}
