package com.Ecommerce.EcommerceBackend.Service;
import com.Ecommerce.EcommerceBackend.Dto.ProductResponseDto;
import com.Ecommerce.EcommerceBackend.EcommerceException.NotFoundException;
import com.Ecommerce.EcommerceBackend.Model.Product;
import com.Ecommerce.EcommerceBackend.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements ProductServiceInterface {

private ProductRepository productRepository;
    @Autowired
   public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    private ProductResponseDto productResponseDto(Product product){
        ProductResponseDto resProduct=new ProductResponseDto();
        resProduct.setId(product.getId());
        resProduct.setName(product.getCategory().getCategoriesName());
        resProduct.setTitle(product.getTitle());
        resProduct.setDescription(product.getDescription());
        resProduct.setPrice(product.getPrice());
        return resProduct;

    }
    @Cacheable(value = "product",key = "#id")
    @Override
    public ProductResponseDto getProduct(Long id) throws NotFoundException{
        Optional<Product>products=productRepository.findById(id);
        if(products.isEmpty()){
            throw new NotFoundException("No any product with "+id);
        }
       return productResponseDto(products.get());
    }
    @Override
    public List<Product>getAll()throws NotFoundException{
        List<Product> products=productRepository.findAll();
        if(products.isEmpty()){
            throw new NotFoundException("There is no any product");
        }
        return products;
    }
    public Product addProduct(Product product) throws NotFoundException {
        if(product==null){
            throw new NotFoundException("there is no data");
        }
      Product p=productRepository.save(product);
        return p;

    }
    public Product deleteProduct(Long id) throws NotFoundException {
        Optional<Product> product=productRepository.findById(id);
        if(product.isEmpty()){
            throw new NotFoundException("No product with id "+id);
        }
        productRepository.deleteById(id);
        return product.get();
    }
    public Product updateProduct(Long id,Product product) throws NotFoundException {
        Optional<Product>produc=productRepository.findById(id);
        if(produc.isEmpty()){
            throw new NotFoundException("No product with id "+id);

        }
        product.setId(id);

        return productRepository.save(product);
    }
    public List<Product> getAllProduct(List<Long>proId) throws NotFoundException {
        List<Product>products=productRepository.findAllById(proId);
        if(products.isEmpty()){
            throw new NotFoundException("product not found");
        }
        return products;

    }
}
