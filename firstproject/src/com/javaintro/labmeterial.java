package com.javaintro;


public class labmeterial {
	static long raw_meterail_cost=18000;
	static long labour_cost = 12000;
	static long factory_overhead = 6000;
	static long package_cost = 3000;
	static long m_distribution_cost = 4000;
	
	double wastage() {
		double wastage =(raw_meterail_cost*0.05);
		double scrap=(raw_meterail_cost*0.02);
		double total_raw_meterail= raw_meterail_cost+wastage-scrap;
		System.out.println(wastage);
		return total_raw_meterail;
	}

	double net_cost(){
	
		double net_cost = wastage()+labour_cost+factory_overhead+package_cost +m_distribution_cost;
		double cost_of_pen=net_cost/2000;
		System.out.println("cost of single pen:"+cost_of_pen);
		return net_cost;
		
	}
	
	public static void main(String[] args) {
		labmeterial l1= new labmeterial();
		l1.net_cost();
		
	}

}
