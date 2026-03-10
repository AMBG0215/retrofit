package com.gabriel.emplms.transform;
import com.gabriel.emplms.entity.ProductData;
import com.gabriel.emplms.model.Product;
import org.springframework.stereotype.Service;
@Service
public class TransformProductServiceImpl implements TransformProductService {
	@Override
	public ProductData transform(Product product){
		ProductData productData = new ProductData();
		productData.setId(product.getId());
		productData.setDescription(product.getDescription());
		productData.setName(product.getName());
		productData.setPrice(product.getPrice());
		productData.setQuantity(product.getQuantity());
		productData.setCategory(product.getCategory());
		return productData;
	}
	@Override

	public Product transform(ProductData productData){;
		Product product = new Product();
		product.setId(productData.getId());
		product.setDescription(productData.getDescription());
		product.setName(productData.getName());
		product.setPrice(productData.getPrice());
		product.setQuantity(productData.getQuantity());
		product.setCategory(productData.getCategory());
		return product;
	}
}
