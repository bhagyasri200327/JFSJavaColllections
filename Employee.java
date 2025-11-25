package com.codegnan.collections;

import java.util.Objects;

public class Employee {
private int Emp_id;
private String Emp_Name;
private double salary;
public Employee(int emp_id, String emp_Name, double salary) {
	super();
	Emp_id = emp_id;
	Emp_Name = emp_Name;
	this.salary = salary;
}
public int getEmp_id() {
	return Emp_id;
}
public void setEmp_id(int emp_id) {
	Emp_id = emp_id;
}
public String getEmp_Name() {
	return Emp_Name;
}
public void setEmp_Name(String emp_Name) {
	Emp_Name = emp_Name;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
@Override
public int hashCode() {
	return Objects.hash(Emp_Name, Emp_id, salary);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Employee other = (Employee) obj;
	return Objects.equals(Emp_Name, other.Emp_Name) && Emp_id == other.Emp_id
			&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
}
@Override
public String toString() {
	return "[" + Emp_id + ", " + Emp_Name + ", " + salary + "]";
}

}