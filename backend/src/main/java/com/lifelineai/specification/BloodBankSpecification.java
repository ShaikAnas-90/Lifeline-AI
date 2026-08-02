package com.lifelineai.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.lifelineai.model.entity.BloodBank;

import jakarta.persistence.criteria.Predicate;

public final class BloodBankSpecification {

    private BloodBankSpecification() {
    }

    public static Specification<BloodBank> filterBloodBanks(
            String city,
            String bloodGroup,
            Boolean available,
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

            if (bloodGroup != null && !bloodGroup.isBlank()) {
                predicates.add(
                        criteriaBuilder.equal(
                                criteriaBuilder.lower(root.get("bloodGroup")),
                                bloodGroup.toLowerCase()
                        )
                );
            }

            if (available != null) {

    if (available) {
        predicates.add(
                criteriaBuilder.greaterThan(
                        root.get("unitsAvailable"),
                        0
                )
        );
    } else {
        predicates.add(
                criteriaBuilder.equal(
                        root.get("unitsAvailable"),
                        0
                )
        );
    }
}

            if (search != null && !search.isBlank()) {

                String keyword = "%" + search.toLowerCase() + "%";

                Predicate name =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("name")),
                                keyword);

                Predicate cityPredicate =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("city")),
                                keyword);

                Predicate bloodGroupPredicate =
                        criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("bloodGroup")),
                                keyword);
                Predicate addressPredicate =
        criteriaBuilder.like(
                criteriaBuilder.lower(root.get("address")),
                keyword);

                predicates.add(
                        criteriaBuilder.or(
        name,
        cityPredicate,
        addressPredicate,
        bloodGroupPredicate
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