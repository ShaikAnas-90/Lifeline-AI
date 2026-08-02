package com.lifelineai.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.lifelineai.model.entity.Hospital;

import jakarta.persistence.criteria.Predicate;

public final class HospitalSpecification {

    private HospitalSpecification() {
    }

    public static Specification<Hospital> filterHospitals(
            String city,
            Boolean emergencyAvailable,
            Boolean open24Hours,
            String search) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (city != null && !city.isBlank()) {
                predicates.add(
                        criteriaBuilder.equal(
                                criteriaBuilder.lower(root.get("city")),
                                city.toLowerCase()
                        )
                );
            }

            if (emergencyAvailable != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("emergencyAvailable"),
                                emergencyAvailable
                        )
                );
            }

            if (open24Hours != null) {
                predicates.add(
                        criteriaBuilder.equal(
                                root.get("open24Hours"),
                                open24Hours
                        )
                );
            }

            if (search != null && !search.isBlank()) {

                String keyword = "%" + search.toLowerCase() + "%";

                Predicate name =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("name")),
                                keyword);

                Predicate address =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("address")),
                                keyword);

                Predicate cityPredicate =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("city")),
                                keyword);

                predicates.add(
                        criteriaBuilder.or(
                                name,
                                address,
                                cityPredicate
                        )
                );
            }

            query.orderBy(
                    criteriaBuilder.asc(root.get("name"))
            );

            return criteriaBuilder.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}