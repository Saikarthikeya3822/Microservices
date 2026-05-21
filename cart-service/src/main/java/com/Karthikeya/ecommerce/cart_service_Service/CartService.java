package com.Karthikeya.ecommerce.cart_service_Service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Karthikeya.ecommerce.cart_service_Model.Cart;
import com.Karthikeya.ecommerce.cart_service_Repo.CartRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {

	@Autowired
	private CartRepository cartRepository;

	@Transactional
	public Cart addToCart(Cart cart, MultipartFile imageFile) throws Exception {
		cart.setImagename(imageFile.getOriginalFilename());
		cart.setImagetype(imageFile.getContentType());
		cart.setImagedata(imageFile.getBytes());
		return cartRepository.save(cart);
	}

	@Transactional
	public List<Cart> getCartByUser(UUID userId) {
		return cartRepository.findByUserid(userId);
	}
}
