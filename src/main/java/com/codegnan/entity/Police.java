package com.codegnan.entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name="police")
public class Police {
	@Id
	@Column(name="id")
	private int pid;
	@Column(name="name")
	private String pname;
	@Column(name="mail")
	private String email;
	@Column(name="sal")
	private double salary;
}
