package Game;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Techs {
    public final String id;
    public final String name_tech;
    public final int cost;
    public final String description;
    public final List<String> unlocksIds;
    public final Map<String, Double> effects;
    public boolean researched;
    public final String typ;
    public final int delay;

    public Techs(String id, String name_tech, int cost, String description,List<String> unlocksIds, Map<String, Double> effects, boolean researched, String typ, int delay) {
        this.id = id;
        this.name_tech = name_tech;
        this.cost = cost;
        this.description = description;
        this.unlocksIds = List.copyOf(unlocksIds);
        this.effects = Collections.unmodifiableMap(effects);
        this.researched = researched;
        this.typ = typ;
        this.delay = delay;
    }

    public static final List<Techs> techChain = List.of(
            new Techs("tech_001",
                    "Nuclear engine",
                    10000,
                    "Unlocks the nuclear engine",
                    List.of("tech_001a", "tech_001b"),
                    Map.of(),
                    false,
                    "engine",
                    100
            ),
            new Techs("tech_001a",
                    "Nuclear engine efficiency",
                    50000,
                    "+20% efficiency on nuclear engine",
                    List.of(),
                    Map.of("efficiency_nuclear", 0.2),
                    false,
                    "engine_efficiency",
                    150
            ),
            new Techs("tech_001b",
                    "Nuclear engine fuel efficiency",
                    50000,
                    "+2% fuel efficiency on nuclear engine",
                    List.of(),
                    Map.of("fuel_efficiency_nuclear", 0.02),
                    false,
                    "engine_fuel_efficiency",
                    150
            ),
            new Techs("tech_002",
                    "Coal engine",
                    500,
                    "Unlocks the coal engine",
                    List.of("tech_002a", "tech_002b"),
                    Map.of(),
                    true,
                    "engine",
                    50
            ),
            new Techs("tech_002a",
                    "Coal engine efficiency",
                    5000,
                    "20% efficiency on coal engine",
                    List.of(),
                    Map.of("efficiency_coal", 0.2),
                    false,
                    "engine_efficiency",
                    70
            ),
            new Techs("tech_002b",
                    "Coal engine fuel efficiency",
                    5000,
                    "2% fuel efficiency on coal engine",
                    List.of(),
                    Map.of("fuel_efficiency_coal", 0.02),
                    false,
                    "engine_fuel_efficiency",
                    70
            ),
            new Techs("tech_003",
                    "Coal tank",
                    250,
                    "Unlocks the coal tank for fuel",
                    List.of(),
                    Map.of(),
                    true,
                    "fuel_tank",
                    30
            )
    );
    public static Techs getById(String id) {
        return techChain.stream()
                .filter(t -> t.id.equals(id))
                .findFirst()
                .orElse(null);
    }
    /*

     */

    public static List<Techs> getEngineDone() {
        return techChain.stream()
                .filter(t -> t.typ.equals("engine") && t.researched)
                .toList();
    }

    public static List<Techs> getTanksDone() {
        return techChain.stream()
                .filter(t -> t.typ.equals("fuel_tank") && t.researched)
                .toList();
    }

    public static boolean isAvailable(Techs tech) {
        boolean hasParent = techChain.stream()
                .anyMatch(t -> t.unlocksIds.stream()
                        .filter(id -> !id.isEmpty())
                        .anyMatch(id -> id.equals(tech.id)));

        if (!hasParent) return true;

        return techChain.stream()
                .filter(t -> t.unlocksIds.contains(tech.id))
                .anyMatch(t -> t.researched);
    }

    public static List<Techs> getNoDone() {
        return techChain.stream()
                .filter(t -> {
                    boolean notResearched = !t.researched;
                    boolean available = isAvailable(t);
                    System.out.println(t.name_tech + " | notResearched: " + notResearched + " | available: " + available);
                    return notResearched && available;
                })
                .toList();
    }

    public static boolean isResearched(String id) {
        return techChain.stream()
                .anyMatch(t -> t.id.equals(id) && t.researched);
    }

    @Override
    public String toString() {
        return name_tech;
    }
}
