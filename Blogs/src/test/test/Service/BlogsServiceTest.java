package Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.repo.Blogs;
import com.example.demo.repo.BlogsRepository;
import com.example.demo.service.BlogsService;

@ExtendWith(MockitoExtension.class)
class BlogsServiceTest {

    @Mock
    private BlogsRepository blogsRepository;

    @InjectMocks
    private BlogsService blogsService;

    private Blogs blog1;
    private Blogs blog2;

    @BeforeEach
    void setUp() {
        blog1 = new Blogs();
        blog1.setId(1L);
        blog1.setTitle("Test Blog 1");
        blog1.setAuthor("om");
        blog1.setContent("Content 1");

        blog2 = new Blogs();
        blog2.setId(2L);
        blog2.setTitle("Test Blog 2");
        blog2.setAuthor("om");
        blog2.setContent("Content 2");
    }

    @Test
    @DisplayName("Unit-Test getAllBlogs")
    void testGetAllBlogs() {
        when(blogsRepository.findAll()).thenReturn(Arrays.asList(blog1, blog2));

        List<Blogs> blogs = blogsService.getall();

        assertThat(blogs).hasSize(2);
        assertThat(blogs).contains(blog1, blog2);
        verify(blogsRepository, times(1)).findAll();
    }

 

    @Test
    @DisplayName("Unit-Test createBlogs")
    void testCreateBlogs() {
        when(blogsRepository.save(blog1)).thenReturn(blog1);

        Blogs saved = blogsService.addblogs(blog1);

        assertThat(saved).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Test Blog 1");
        verify(blogsRepository, times(1)).save(blog1);
    }


 
}