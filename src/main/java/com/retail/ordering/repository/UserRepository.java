
package com.retail.ordering.repository;

        import com.retail.ordering.entity.User;
        import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}