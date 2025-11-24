package com.hibernate.HibernateORM.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
@Entity
public class CheifMinister {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cMno;
	private String cName;
	private int age;
}
