// Q17 — JUnit 5 + Mockito Unit Test for ProductService.getById()
// --------------------------------------------------------------

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)   // activates @Mock and @InjectMocks without Spring
class ProductServiceTest {

    // (a) @Mock creates a fake ProductRepository — no real DB involved
    @Mock
    private ProductRepository repo;

    // (a) @InjectMocks creates ProductService and injects the mock repo into it
    @InjectMocks
    private ProductService productService;

    @Test
    void getById_shouldReturnProductWithCorrectName() {

        // (b) Stub: when repo.findById(1L) is called, return a sample Product
        Product sampleProduct = new Product();
        sampleProduct.setId(1L);
        sampleProduct.setName("Laptop");

        when(repo.findById(1L)).thenReturn(Optional.of(sampleProduct));

        // Act
        Product result = productService.getById(1L);

        // (c) Assert: the returned product name equals "Laptop"
        assertEquals("Laptop", result.getName());
    }
}
