package com.example.todolist.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "account")
@Data
@NoArgsConstructor
@ToString(exclude = { "password", "groupsList" })
public class Account implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "login_id")
	private String loginId;

	@Column(name = "name")
	private String name;

	@Column(name = "password")
	private String password;

	// こちらを所有者側にする
	@ManyToMany
	@JoinTable(name = "groups_account", joinColumns = @JoinColumn(name = "account_id"), inverseJoinColumns = @JoinColumn(name = "groups_id"))
	@OrderBy("id asc")
	private List<Groups> groupsList = new ArrayList<>();

	public Account(Integer id, String loginId, String name, String password) {
		this.id = id;
		this.loginId = loginId;
		this.name = name;
		this.password = password;
	}

	public Account(Integer id) {
		this.id = id;
	}

	public Account(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}
