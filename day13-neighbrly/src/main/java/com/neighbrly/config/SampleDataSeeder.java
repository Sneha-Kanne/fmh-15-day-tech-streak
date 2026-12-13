
package com.neighbrly.config;

import com.neighbrly.model.Issue;
import com.neighbrly.repository.IssueRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class SampleDataSeeder {

    private static final String WATER_IMAGE =
        "https://static.toiimg.com/thumb/msid-57338848%2Cwidth-1280%2Cheight-720%2Cresizemode-72/57338848.jpg";

    private static final String PARK_IMAGE =
        "https://hyderabadmail.com/wp-content/uploads/2026/06/Indira-Park-damaged-playground-equipment2.jpg";

    @Bean
    ApplicationRunner seedSampleReports(IssueRepository repository) {
        return args -> {

            for (Issue issue : repository.findAll()) {
                if ("Water pipe leakage".equalsIgnoreCase(issue.getTitle())) {
                    issue.setDescription(
                        "A damaged drinking-water pipeline is wasting water and flooding the road."
                    );
                    issue.setImageData(WATER_IMAGE);
                    repository.save(issue);
                }

                if ("Damaged park bench".equalsIgnoreCase(issue.getTitle())
                    || "Damaged playground equipment at Indira Park"
                    .equalsIgnoreCase(issue.getTitle())) {

                    issue.setTitle("Damaged playground equipment at Indira Park");
                    issue.setDescription(
                        "Broken slides and playground equipment at Indira Park need repair."
                    );
                    issue.setCategory("Public Spaces");
                    issue.setLocation("Indira Park, Hyderabad");
                    issue.setImageData(PARK_IMAGE);
                    repository.save(issue);
                }
            }

            Set<String> existing = repository.findAll().stream()
                .map(issue -> issue.getTitle().toLowerCase())
                .collect(Collectors.toSet());

            List<Issue> samples = List.of(
                create("Broken streetlight near park",
                    "Streetlight is not working, leaving the area poorly lit.",
                    "Electricity", "Kukatpally",
                    "https://hyderabadmail.com/wp-content/uploads/2024/12/Untitled-design-10-1.jpg"),

                create("Broken streetlight at Necklace Road",
                    "A dysfunctional streetlight needs attention.",
                    "Electricity", "Necklace Road",
                    "https://static.toiimg.com/thumb/msid-84398059,imgsize-687525,width-400,height-225,resizemode-72/2.jpg"),

                create("Garbage accumulation on Miyapur Road",
                    "Garbage accumulation is affecting commuters and residents.",
                    "Waste Management", "Miyapur-Bachupally Road",
                    "https://static.toiimg.com/thumb/msid-132057900,imgsize-3229237,width-400,height-225,resizemode-75/vocal-for-local-4jpg.jpg"),

                create("Potholes in Pragathi Nagar",
                    "Road potholes are creating difficulties for commuters.",
                    "Roads & Infrastructure", "Pragathi Nagar",
                    "https://hyderabadmail.com/wp-content/uploads/2025/04/Pothole-related-accidents-raise-concerns-among-Pragathi-Nagar-residents.jpeg"),

                create("Stormwater drainage issue",
                    "Drainage issues need attention in the residential area.",
                    "Water & Sanitation", "KRCR Colony",
                    "https://hyderabadmail.com/wp-content/uploads/2024/06/KRCR-Colony-residents-demand-drainage-issues.jpg"),

                create("Damaged playground equipment at Indira Park",
                    "Broken slides and playground equipment at Indira Park need repair.",
                    "Public Spaces", "Indira Park, Hyderabad",
                    PARK_IMAGE)
            );

            List<Issue> missing = samples.stream()
                .filter(issue -> !existing.contains(issue.getTitle().toLowerCase()))
                .toList();

            if (!missing.isEmpty()) {
                repository.saveAll(missing);
                System.out.println("Added " + missing.size() + " sample reports.");
            }

            System.out.println("Updated Hyderabad water and Indira Park photos.");
        };
    }

    private Issue create(String title, String description, String category,
                         String location, String imageUrl) {
        Issue issue = new Issue();
        issue.setTitle(title);
        issue.setDescription(description);
        issue.setCategory(category);
        issue.setLocation(location);
        issue.setImageData(imageUrl);
        return issue;
    }
}
