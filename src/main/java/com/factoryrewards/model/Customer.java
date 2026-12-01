package com.factoryrewards.model;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="customers",uniqueConstraints=@UniqueConstraint(columnNames="mobile"))
public class Customer {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;@Column(nullable=false) private String name;@Column(nullable=false,unique=true,length=10) private String mobile;@Column(nullable=false) private int coins=0;private Instant joinedAt=Instant.now();public Customer(){}public Customer(String n,String m){name=n;mobile=m;}public Long getId(){return id;}public String getName(){return name;}public String getMobile(){return mobile;}public int getCoins(){return coins;}public Instant getJoinedAt(){return joinedAt;}public void addCoins(int n){coins+=n;}}
