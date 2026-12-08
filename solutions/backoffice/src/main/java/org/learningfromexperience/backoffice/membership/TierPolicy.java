package org.learningfromexperience.backoffice.membership;

import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

/** A member's tier: the first configured tier whose minimum points the member has reached. */
@Component
public class TierPolicy {

    private final MembershipProperties properties;

    public TierPolicy(MembershipProperties properties) {
        this.properties = properties;
    }

    public String tierFor(int points) {
        // Fix for the membership-tier scenario: check the highest tier first, whatever order the configuration lists
        // them in. In the configured order, 1,000 points matched SILVER (from 500) before GOLD was checked.
        List<MembershipProperties.Tier> highestFirst = properties.tiers().stream()
                .sorted(Comparator.comparingInt(MembershipProperties.Tier::minimumPoints).reversed())
                .toList();
        for (MembershipProperties.Tier tier : highestFirst) {
            if (points >= tier.minimumPoints()) {
                return tier.name();
            }
        }
        return "NONE";
    }
}
