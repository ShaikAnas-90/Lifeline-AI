package com.lifelineai.specification;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;

import com.lifelineai.model.entity.Doctor;

import jakarta.persistence.criteria.Predicate;

public final class DoctorSpecification {

    private DoctorSpecification() {
    }

    public static Specification<Doctor> filterDoctors(
            String specialization,
            UUID hospitalId,
            Boolean available,
            String search) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (specialization != null && !specialization.isBlank()) {
                predicates.add(
                        criteriaBuilder.equal(
                                criteriaBuilder.lower(root.get("specialization")),
                                specialization.toLowerCase()
                        )
                );
            }

            if (hospitalId != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("hospital").get("id"),
                                hospitalId
                        )
                );
            }

            if (available != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("availableStatus"),
                                available
                        )
                );
            }

            if (search != null && !search.isBlank()) {

                String keyword = "%" + search.toLowerCase() + "%";

                Predicate name =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("fullName")),
                                keyword);

                Predicate email =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("email")),
                                keyword);

                Predicate phone =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("phoneNumber")),
                                keyword);

                Predicate specializationPredicate =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("specialization")),
                                keyword);

                predicates.add(
                        criteriaBuilder.or(
                                name,
                                email,
                                phone,
                                specializationPredicate
                        )
                );
            }

            query.orderBy(
                    criteriaBuilder.asc(root.get("fullName"))
            );

            return criteriaBuilder.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}