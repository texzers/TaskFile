package com.New.Task_28_Sep.TaskService;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class TaskService {
private static double TodayPrice_24K = 12089.41;
private static double TodayPrice_22K = 11073.90;
private static double TodayPrice_18K = 9067.06;
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);
	public double getRealTimePrice(double weight,int purity,boolean WithGst) {
		switch (purity){
			case 24:{
				if (WithGst) {
				  double PerGramRate = weight * TodayPrice_24K;
				  double gst = (PerGramRate/100) * 3;
				  logger.info("Gst rate "+gst);
				  return gst+ TodayPrice_24K;
				  
				}
				else {
					return weight * TodayPrice_24K;
				}
			}
			case 22:{
				if (WithGst) {
					  double PerGramRate = weight * TodayPrice_22K;
					  double gst = (PerGramRate/100) * 3;
					  return gst +TodayPrice_22K;
					  
					}
					else {
						return weight * TodayPrice_22K;
					}
			}
			case 18:{
				if (WithGst) {
					  double PerGramRate = weight * TodayPrice_18K;
					  double gst = (PerGramRate/100) * 3;
					  return gst + TodayPrice_18K;
					  
					}
					else {
						return weight * TodayPrice_18K;
					}
			}
			
			default:
				return 0;
		}
			

	}
	public double getEbBill(double consumedUnit) {
		double billAmount = 0.0;

        if (consumedUnit <= 100) {
            billAmount = 0; // first 100 units free
        } else if (consumedUnit <= 200) {
            billAmount = (consumedUnit - 100) * 2.35;
        } else if (consumedUnit <= 400) {
            billAmount = (100 * 2.35) + (consumedUnit - 200) * 4.70;
        } else if (consumedUnit <= 500) {
            billAmount = (100 * 2.35) + (200 * 4.70) + (consumedUnit - 400) * 6.30;
        } else if (consumedUnit <= 600) {
            billAmount = (100 * 2.35) + (200 * 4.70) + (100 * 6.30) + (consumedUnit - 500) * 8.40;
        } else if (consumedUnit <= 800) {
            billAmount = (100 * 2.35) + (200 * 4.70) + (100 * 6.30) + (100 * 8.40)
                       + (consumedUnit - 600) * 9.45;
        } else if (consumedUnit <= 1000) {
            billAmount = (100 * 2.35) + (200 * 4.70) + (100 * 6.30) + (100 * 8.40) 
                       + (200 * 9.45) + (consumedUnit - 800) * 10.50;
        } else {
            billAmount = (100 * 2.35) + (200 * 4.70) + (100 * 6.30) + (100 * 8.40) 
                       + (200 * 9.45) + (200 * 10.50) + (consumedUnit - 1000) * 11.55;
        }

        return billAmount;
	}
	public double findTax(String taxRegime, int salary) {
		double taxableIncome = salary;
        double tax = 0.0;
        if (taxRegime.equalsIgnoreCase("newregime")) {
            taxableIncome = Math.max(0, taxableIncome - 50000);
        }

        if (taxRegime.equalsIgnoreCase("oldregime")) {
            if (taxableIncome <= 250000) {
                tax = 0;
            } else if (taxableIncome <= 500000) {
                tax = (taxableIncome - 250000) * 0.05;
            } else if (taxableIncome <= 1000000) {
                tax = (250000 * 0.05) + (taxableIncome - 500000) * 0.20;
            } else {
                tax = (250000 * 0.05) + (500000 * 0.20) + (taxableIncome - 1000000) * 0.30;
            }

            // Rebate under 87A (if taxable <= 5L)
            if (taxableIncome <= 500000) {
                tax = 0;
            }
        } 
        
        else if (taxRegime.equalsIgnoreCase("newregime")) {
            if (taxableIncome <= 300000) {
                tax = 0;
            } else if (taxableIncome <= 600000) {
                tax = (taxableIncome - 300000) * 0.05;
            } else if (taxableIncome <= 900000) {
                tax = (300000 * 0.05) + (taxableIncome - 600000) * 0.10;
            } else if (taxableIncome <= 1200000) {
                tax = (300000 * 0.05) + (300000 * 0.10) + (taxableIncome - 900000) * 0.15;
            } else if (taxableIncome <= 1500000) {
                tax = (300000 * 0.05) + (300000 * 0.10) + (300000 * 0.15) + (taxableIncome - 1200000) * 0.20;
            } else {
                tax = (300000 * 0.05) + (300000 * 0.10) + (300000 * 0.15) + (300000 * 0.20) + (taxableIncome - 1500000) * 0.30;
            }
            if (taxableIncome <= 700000) {
                tax = 0;
            }
        }
        tax = tax + (tax * 0.04);
        return tax;
	}
	public double BmiFinder(double weight, double height) {
		double Bmi = weight /(height * height);
		return Bmi;
	}
	public double temConvert(double celsius) {
		return (celsius * 9 / 5) + 32;
	}
	public double calculateInterest(double principal, double rate, double time) {
		return (principal * rate * time) / 100.0;
	}
	
}
