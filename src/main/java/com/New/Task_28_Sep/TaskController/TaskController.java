package com.New.Task_28_Sep.TaskController;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.New.Task_28_Sep.TaskService.*;

@RestController
@RequestMapping("/WebService")
public class TaskController {
	TaskService taskService = new TaskService();
	
	@RequestMapping("/goldprice")
	public double getGoldRate(@RequestParam double weight,@RequestParam int purity, @RequestParam boolean WithGst){
		return taskService.getRealTimePrice(weight, purity, WithGst);
				
	}
	
	@RequestMapping("/EbCalculator")
	public double getEbBill(@RequestParam double ConsumedUnit)
	{
		return taskService.getEbBill(ConsumedUnit);
	}

	
	@RequestMapping("/taxcalculator/{taxRegime}")
	public double getTax(@PathVariable String taxRegime, @RequestParam int salary) {
		return taskService.findTax(taxRegime,salary);
		
	}
	
	@RequestMapping("/BmiCalc")
	public double BmiCalc(@RequestParam double weight, @RequestParam double height) {
	    return taskService.BmiFinder(weight, height);
	}
	
	@RequestMapping("/convertTemperature")
	public double convertTemperature(@RequestParam double celsius) {
        return taskService.temConvert(celsius);
    }
	
	@RequestMapping("/calculateInterest")
	public double calculateInterest(
	            @RequestParam double principal,
	            @RequestParam double rate,
	            @RequestParam double time) {
	        return taskService.calculateInterest(principal,rate,time) ;
	 }
	

}
