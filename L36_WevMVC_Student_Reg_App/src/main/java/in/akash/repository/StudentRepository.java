package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer>{

}
