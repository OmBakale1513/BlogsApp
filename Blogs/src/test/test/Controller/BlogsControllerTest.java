package Controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.repo.Blogs;
import com.example.demo.service.BlogsService;

public class BlogsControllerTest {
	@Autowired
	private MockMvc mockMvc;
	
	@MockBean
	private BlogsService blogsService;
	
	@Test
	@DisplayName("Unit-Test Get/blogs")
	void testGetAllBlogs() throws Exception{
		Blogs blog1= new Blogs();
		blog1.setId(1L);
		blog1.setTitle("Blogs 1");
		blog1.setContent("Content 1");
		blog1.setAuthor("Om");
		
		Blogs blog2 = new Blogs();
		blog1.setId(1L);
		blog1.setTitle("Blogs 2");
		blog1.setContent("Content 2");
		blog1.setAuthor("Nithya");
		
		List<Blogs> blogs = Arrays.asList(blog1,blog2);
		when(blogsService.getall()).thenReturn(blogs);
		
		mockMvc.perform(get("/blogs"))
			.andExpect(status().isOk());
		
		verify(blogsService,times(1)).getall();
		
	}

}
