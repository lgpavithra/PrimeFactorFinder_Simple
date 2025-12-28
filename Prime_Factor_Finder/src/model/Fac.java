package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Fac {
	 public List<Integer> getPrimeFactors(Integer numb) {

		List<Integer> factors = new ArrayList<Integer>();

		int divisor = 2;//current factor: if not divisible increment it

		while (divisor*divisor <= numb) {
			/*
			 * Since numb = numb/divisor and sqrt(numb) * sqrt(numb) = numb, 
			 * if one factor equals sqrt(numb) other must be less than sqrt(numb)
			 * 		let, 12
			 * 			12 /2 = 6 --> 6*2 = 12;		6 > sqrt(12) so 2 < sqrt(12)
			 * 			6  /2 = 3 --> 3*2 =  6;		3 > sqrt(6)  so 2 < sqrt(6)
			 * 			3  /3 = 1 --> 1*3 =  3;		1 < sqrt(3)  so 3 > sqrt(3)
			 * If the divisor > numb, the remaining factor of the received number as argument must be the current value of numb 
			 * The remaining factor is added in below of the code
			 * */

			if (numb % divisor > 0) {// if not divisible 
				divisor++;
			} else {// if divisible
				numb = numb / divisor;
				factors.add(divisor);
			}
		}
		
		if(1 < numb) factors.add(numb);//because if the input number is less than 1 this condition should be checked.
		System.out.println(factors);
		return factors;
	}
	
}
