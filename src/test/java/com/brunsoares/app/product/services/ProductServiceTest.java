package com.brunsoares.app.product.services;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.brunsoares.app.product.Product;
import com.brunsoares.app.product.enums.StatusProduct;
import com.brunsoares.app.product.interfaces.ProductImpl;
import com.brunsoares.app.product.interfaces.ProductPersistence;

/**
 * Testes unitários para a classe ProductService.
 *
 * A classe delega a persistencia para um ProductPersistence e envolve qualquer
 * excecao de validacao ou de persistencia em um RuntimeException.
 */
public class ProductServiceTest {

    private final String PRODUCT_ID = "123";
    private final String PRODUCT_NAME = "Product 1";
    private final double PRODUCT_PRICE = 10.0;

    private ProductService productService;
    private ProductPersistence productPersistence;

    @Before
    public void setUp() {
        this.productPersistence = mock(ProductPersistence.class);
        this.productService = new ProductService(this.productPersistence);
    }

    @Test
    public void shouldGetProduct() {
        ProductImpl product = mock(ProductImpl.class);
        when(this.productPersistence.get(this.PRODUCT_ID)).thenReturn(product);

        ProductImpl result = this.productService.get(this.PRODUCT_ID);

        assertEquals(product, result);
        verify(this.productPersistence).get(eq(this.PRODUCT_ID));
    }

    @Test
    public void shouldNotCreateProductWhenNameIsInvalid() {
        try {
            this.productService.create("", this.PRODUCT_PRICE);
            fail("Expected RuntimeException because the name is required");
        } catch (RuntimeException e) {
            assertEquals("Name is required", e.getCause().getMessage());
        }
    }

    @Test
    public void shouldNotCreateProductWhenNameIsNull() {
        try {
            this.productService.create(null, this.PRODUCT_PRICE);
            fail("Expected RuntimeException because the name is required");
        } catch (RuntimeException e) {
            assertEquals("Name is required", e.getCause().getMessage());
        }
    }

    @Test
    public void shouldNotCreateProductWhenPriceIsNegative() {
        try {
            this.productService.create(this.PRODUCT_NAME, -1.0);
            fail("Expected RuntimeException because the price must be non-negative");
        } catch (RuntimeException e) {
            assertEquals("Price must be greater than or equal to zero", e.getCause().getMessage());
        }
    }

    @Test
    public void shouldNotCreateProductWhenPersistenceThrows() {
        RuntimeException persistenceException = new RuntimeException("Database error");
        when(this.productPersistence.save(any(ProductImpl.class))).thenThrow(persistenceException);

        try {
            this.productService.create(this.PRODUCT_NAME, this.PRODUCT_PRICE);
            fail("Expected RuntimeException because persistence threw an exception");
        } catch (RuntimeException e) {
            assertEquals(persistenceException.getMessage(), e.getCause().getMessage());
        }
    }

    @Test
    public void shouldCreateProduct() {
        ProductImpl savedProduct = mock(ProductImpl.class);
        when(this.productPersistence.save(any(ProductImpl.class))).thenReturn(savedProduct);

        ProductImpl result = this.productService.create(this.PRODUCT_NAME, this.PRODUCT_PRICE);

        assertEquals(savedProduct, result);
        verify(this.productPersistence).save(any(ProductImpl.class));
    }

    @Test
    public void shouldSaveProduct() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, this.PRODUCT_PRICE);
        ProductImpl savedProduct = mock(ProductImpl.class);
        when(this.productPersistence.save(any(ProductImpl.class))).thenReturn(savedProduct);

        ProductImpl result = this.productService.save(product);

        assertEquals(savedProduct, result);
        verify(this.productPersistence).save(any(ProductImpl.class));
    }

    @Test
    public void shouldNotSaveProductWhenPriceIsNegative() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, -1.0);

        try {
            this.productService.save(product);
            fail("Expected RuntimeException because the price must be non-negative");
        } catch (RuntimeException e) {
            assertEquals("java.lang.Exception: Price must be greater than or equal to zero", e.getMessage());
        }
    }

    @Test
    public void shouldNotSaveProductWhenPersistenceThrows() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, this.PRODUCT_PRICE);
        RuntimeException persistenceException = new RuntimeException("Database error");
        when(this.productPersistence.save(any(ProductImpl.class))).thenThrow(persistenceException);

        try {
            this.productService.save(product);
            fail("Expected RuntimeException because persistence threw an exception");
        } catch (RuntimeException e) {
            assertEquals("java.lang.RuntimeException: " + persistenceException.getMessage(), e.getMessage());
        }
    }

    @Test
    public void shouldEnableProduct() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, this.PRODUCT_PRICE);
        ProductImpl savedProduct = mock(ProductImpl.class);
        when(this.productPersistence.save(any(ProductImpl.class))).thenReturn(savedProduct);

        ProductImpl result = this.productService.enable(product);

        assertEquals(savedProduct, result);
        assertEquals(StatusProduct.ENABLED, product.getStatus());
        verify(this.productPersistence).save(any(ProductImpl.class));
    }

    @Test
    public void shouldNotEnableProductWhenPriceIsZero() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, 0.0);

        try {
            this.productService.enable(product);
            fail("Expected RuntimeException because the price must be greater than zero to enable the product");
        } catch (RuntimeException e) {
            assertEquals("Price must be greater than zero to enable the product", e.getCause().getMessage());
        }
        assertTrue(product.getStatus() == StatusProduct.DISABLED);
    }

    @Test
    public void shouldNotEnableProductWhenPersistenceThrows() {
        ProductImpl product = new Product(this.PRODUCT_ID, this.PRODUCT_NAME, this.PRODUCT_PRICE);
        RuntimeException persistenceException = new RuntimeException("Database error");
        when(this.productPersistence.save(any(ProductImpl.class))).thenThrow(persistenceException);

        try {
            this.productService.enable(product);
            fail("Expected RuntimeException because persistence threw an exception");
        } catch (RuntimeException e) {
            assertEquals(persistenceException.getMessage(), e.getCause().getMessage());
        }
    }
}