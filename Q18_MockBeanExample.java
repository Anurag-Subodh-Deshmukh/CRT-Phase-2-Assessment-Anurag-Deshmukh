// Q18 — @MockBean with @SpringBootTest
// -------------------------------------------------------------
// Concept explanation is in README.txt.
//
// Key difference summary:
//   @Mock       → pure Mockito, no Spring context, used with @ExtendWith(MockitoExtension.class)
//   @MockBean   → Mockito mock registered AS a Spring bean, replaces real bean in context,
//                 used with @SpringBootTest or @WebMvcTest

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

// @SpringBootTest loads the full application context.
// @MockBean replaces the real ProductRepository bean in that context
// with a Mockito mock, so no actual database connection is needed.
@SpringBootTest
class ProductServiceIntegrationTest {

    @Autowired
    private ProductService productService;   // real bean from Spring context

    @MockBean
    private ProductRepository productRepository;  // mock replaces real repo in context

    @Test
    void getById_withMockBean_returnsProduct() {
        Product dummy = new Product();
        dummy.setId(10L);
        dummy.setName("Monitor");

        when(productRepository.findById(10L)).thenReturn(Optional.of(dummy));

        Product result = productService.getById(10L);
        assertNotNull(result);
    }
}
