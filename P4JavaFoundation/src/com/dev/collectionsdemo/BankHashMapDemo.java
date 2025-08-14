package com.dev.collectionsdemo;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class BankHashMapDemo {

	public static void main(String[] args) {

		HashMap<Customer, Account> customerAccDetails = new HashMap<>();

		customerAccDetails.put(new Customer(111, "Tyler"), new Account(3983487, 987.12));
		customerAccDetails.put(new Customer(222, "Tony"), new Account(3487349, 8794873.27));
		customerAccDetails.put(new Customer(333, "Peter"), new Account(3984383, 676374.98));
		customerAccDetails.put(new Customer(444, "Banner"), new Account(3987437, 4853893.2));
		
		for(Entry<Customer, Account> entry : customerAccDetails.entrySet()) {
			entry.getKey().getDetails();
			System.out.println();
			entry.getValue().getDetails();
			System.out.println("\n-------------------\n");
		}
		
//		Set<Entry<Customer, Account>> custDetails = customerAccDetails.entrySet();
		
//		System.out.println(custDetails);

	}

}
