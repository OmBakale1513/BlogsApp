package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BlogsRepository extends JpaRepository<Blogs,Long> {
	/*
	 * @Query("Select b from Blogs b where b.Author=:Author") List<Blogs>
	 * findBlogsByAuthor(@Param("Author")String Author);
	 */
	/*
	 * @Query("Select b from Blogs b where b.id=:id") List<Blogs>
	 * findById(@Param("id")String Author);
	 */
	
	
}
