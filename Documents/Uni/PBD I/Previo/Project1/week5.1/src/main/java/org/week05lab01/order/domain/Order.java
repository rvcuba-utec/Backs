package org.week05lab01.order.domain;

import org.week05lab01.client.domain.Client;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity(name = "sales_order")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	Client client;

	public Order() {
	}

	public Order(Long id, Client client) {
		this.id = id;
		this.client = client;
	}
}
