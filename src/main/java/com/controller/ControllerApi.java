package com.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerApi {
public String name;
public int age;
@GetMapping(value="/one")
public String word() {
	return "HelloWorld";
}
@GetMapping("/two")
public int num() {
	int a=5;
	int b=10;
	return a*b;
}
@GetMapping("/three/{a}/{b}")
public int nums(@PathVariable int a, @PathVariable int b) {
	return a+b;
}
@GetMapping("/four/{a}/{b}")
public boolean number(@PathVariable int a,@PathVariable int b) {
	if(a>b) {
		return true;
	}
	else {
		return false;
	}
}
@GetMapping("/five/{a}")
public List<Integer> even(@PathVariable int a) {
	List<Integer> result= new ArrayList<>();
	for(int i=1; i<a; i++) {
		if(i%2==0) {
			result.add(i);
		}
	}
	return result;
}
@GetMapping("/six/{a}")
public List<Integer> prime(@PathVariable int a){
	List<Integer> result= new ArrayList<>();
	for(int i=2; i<a; i++) {
		boolean isPrime=true;
		for(int j=2; j<i; j++) {
			if(i%j==0) {
				isPrime=false;
			}
		}
		if(isPrime==true) {
			result.add(i);
		}
	}
	return result;
}
@GetMapping("/seven/{a}/{b}")
public String odd(@PathVariable int a, @PathVariable int b) {
	if(a%2!=0) {
		return a+" is odd";
	}
	else if(b%2!=0) {
		return b+" is odd";
	}
	return null;
}
@GetMapping("/eight")
public int evenarr(@RequestParam int[] a) {
	int max=a[0];
	for(int i=0; i<a.length; i++) {
		if(max<a[i]) {
			max=a[i];

		}
	}
	return max;
}
@GetMapping("/nine")
public String one(@RequestParam String a, @RequestParam String b) {
	if(a.equals("raj") && b.equals("kumar")) {
		return "successful";
	}
	else {
		return "Not Successful";
	}
}
@GetMapping("/ten")
public List<Integer> oddarr(@RequestParam int a) {
	List<Integer> result=new ArrayList<>();
	for(int i=0; i<a; i++) {
		if(i%2!=0) {
			result.add(i);
		}
	}
	return result;

}
@PostMapping("/eleven")
public Employee empDetails(@RequestBody Employee a) {
	return a;
}

@PostMapping("/twelve")
public List<Employee> emps(@RequestBody List<Employee> rn){
	return rn;
}

@PostMapping("/thirteen")
public List<Employee> emp(@RequestBody List<Employee> rn){
return rn.stream().filter(x-> x.getAge()>25).sorted(Comparator.comparing(Employee::getAge)).collect(Collectors.toList());
}
@PostMapping("/fourteen")
public String e(@RequestBody List<Employee> rn) {
	return "Salary Details: "+rn.stream().map(x->x.getSalary()).sorted().collect(Collectors.toList());
}

@PostMapping("/fifteen")
public Map<Integer, List<String>> r(@RequestBody List<Employee> rn){
	return rn.stream().collect(Collectors.groupingBy(Employee::getSalary,Collectors.mapping(Employee::getName,Collectors.toList())));
}

@PostMapping("/sixteen")
public Integer max(@RequestBody List<Employee> rn) {
	return rn.stream().map(x->x.getSalary()).sorted(Comparator.reverseOrder()).findFirst().get();
}

@PostMapping("/seventeen")
public Integer max1(@RequestBody List<Employee> rn) {
	return rn.stream().map(x-> x.getAge()).max(Comparable::compareTo).get();
}

@PostMapping("/eighteen")
public boolean anymat(@RequestBody List<Employee> rn) {
	return rn.stream().anyMatch(x-> x.getName().equals("raj"));
}

}

