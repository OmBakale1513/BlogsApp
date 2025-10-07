package Service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.repo.Blogs;
import com.example.demo.repo.BlogsRepository;
import com.example.demo.service.BlogsService;

@SpringBootTest
@Transactional
class BlogsServiceIntegrationTest {

    @Autowired
    private BlogsService blogsService;

    @Autowired
    private BlogsRepository blogsRepository;

    @Test
    @DisplayName("Integration-Test create blog")
    void testCreateBlog() {
        Blogs blog = new Blogs();
        blog.setTitle("Create Blog");
        blog.setAuthor("om");
        blog.setContent("Content for create test");

        Blogs saved = blogsService.addblogs(blog);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Create Blog");
    }

    @Test
    @DisplayName("Integration-Test get blog by id")
    void testGetBlogById()  {
        Blogs blog = new Blogs();
        blog.setTitle("GetById Blog");
        blog.setAuthor("om");
        blog.setContent("Content for getById test");

        Blogs saved = blogsService.addblogs(blog);
        
    }

    @Test
    @DisplayName("Integration-Test get all blogs")
    void testGetAllBlogs() {
        Blogs blog1 = new Blogs();
        blog1.setTitle("Blog One");
        blog1.setAuthor("om");
        blog1.setContent("Content One");

        Blogs blog2 = new Blogs();
        blog2.setTitle("Blog Two");
        blog2.setAuthor("om");
        blog2.setContent("Content Two");

        blogsService.addblogs(blog1);
        blogsService.addblogs(blog2);

        List<Blogs> allBlogs = blogsService.getall();
        assertThat(allBlogs).hasSizeGreaterThanOrEqualTo(2);
  
    }

   
    @Test
    @DisplayName("Integration-Test delete all blogs")
    void testDeleteAllBlogs() {
        Blogs blog1 = new Blogs();
        blog1.setTitle("Blog One");
        blog1.setAuthor("om");
        blog1.setContent("Content One");

        Blogs blog2 = new Blogs();
        blog2.setTitle("Blog Two");
        blog2.setAuthor("om");
        blog2.setContent("Content Two");

        blogsService.addblogs(blog1);
        blogsService.addblogs(blog2);

        blogsService.deleteAll();

        List<Blogs> allBlogs = blogsService.getall();
        assertThat(allBlogs).isEmpty();
    }
}