package com.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "instructorDeatils")
public class InstructorDeatils {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="hobby")
    private String hobby;
    @Column(name="youtube_channel")
    private String youttube_channel;
	public InstructorDeatils(String hobby, String youttube_channel) {
		super();
		this.hobby = hobby;
		this.youttube_channel = youttube_channel;
	}
}
