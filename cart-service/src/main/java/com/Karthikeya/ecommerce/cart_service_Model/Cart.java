package com.Karthikeya.ecommerce.cart_service_Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart")
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cartid")
	private Long cartid;

	@Column(name = "prodid")
	private Long prodid;

	@Column(name = "userid")
	private UUID userid;

	@Column(name = "username")
	private String username;

	@Column(name = "prodname")
	private String prodname;

	@Column(name = "price")
	private Double price;

	@Column(name = "imagename")
	private String imagename;

	@Column(name = "imagetype")
	private String imagetype;

	@Lob
	@Column(name = "imagedata", columnDefinition = "BYTEA")
	private byte[] imagedata;

	public Cart() {
	}

	public Cart(Long cartid, UUID userid, String username, Long prodid, String prodname, Double price) {
		this.cartid = cartid;
		this.userid = userid;
		this.username = username;
		this.prodid = prodid;
		this.prodname = prodname;
		this.price = price;
	}

	// Getters & Setters

	public Long getCartid() {
		return cartid;
	}

	public void setCartid(Long cartid) {
		this.cartid = cartid;
	}

	public Long getProdid() {
		return prodid;
	}

	public void setProdid(Long prodid) {
		this.prodid = prodid;
	}

	public UUID getUserid() {
		return userid;
	}

	public void setUserid(UUID userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getProdname() {
		return prodname;
	}

	public void setProdname(String prodname) {
		this.prodname = prodname;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getImagename() {
		return imagename;
	}

	public void setImagename(String imagename) {
		this.imagename = imagename;
	}

	public String getImagetype() {
		return imagetype;
	}

	public void setImagetype(String imagetype) {
		this.imagetype = imagetype;
	}

	public byte[] getImagedata() {
		return imagedata;
	}

	public void setImagedata(byte[] imagedata) {
		this.imagedata = imagedata;
	}
}
