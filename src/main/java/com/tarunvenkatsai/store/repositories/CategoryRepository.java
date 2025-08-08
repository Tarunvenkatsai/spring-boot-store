package com.tarunvenkatsai.store.repositories;

import com.tarunvenkatsai.store.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category,Byte> {
}
