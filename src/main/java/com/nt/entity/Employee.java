package com.nt.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Table(name = "emp")
@Entity
@Data
@NoArgsConstructor
//@RequiredArgsConstructor
@AllArgsConstructor
public class Employee
{
	@Id
   @SequenceGenerator(name="empseq",sequenceName = "emp_seq_01",initialValue = 1000,allocationSize = 1)
   @GeneratedValue(generator = "empseq",strategy = GenerationType.SEQUENCE)
	private Integer empno;
	//@Nonnull
	private String ename;
	//@Nonnull
	private String job;
	//@Nonnull
	private Double sal;
	//@Nonnull
	private Integer deptno=10;
	
}
