package com.fittrack.repository; import com.fittrack.entity.Member; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface MemberRepository extends JpaRepository<Member,Long>{ Optional<Member> findByEmail(String email); List<Member> findByStatus(String status); }
