package me.mantice.exampleaddon.criteria;

import me.mantice.mythboard.criteria.CriteriaInstance;
import me.mantice.mythboard.criteria.CriteriaType;

import java.util.Map;

public class ExampleCriteriaType implements CriteriaType {

    @Override
    public String getId() {
        // What we'll put in our scoreboard's config to determine we're using this criteria
        return "EXAMPLE";
    }

    @Override
    public CriteriaInstance create(final Map<String, Object> options) {
        // Now we can get any option from the config for our criteria
        // We're going to get a world name from the config
        final String worldName = (String) options.get("world");

        /*
            This is actually returning an implementation of CriteriaInstance.

            But, since CriteriaInstance only has the one method, which is meets(Player),
            we can return a new implementation using lambda.

            The player is what's passed into the meets method, and inside the brackets is what
            the meets method will check for.

            Of course, you can create your own implementation of the CriteriaInstance in a different class too.
        */
        return player -> {
            // Return false if the world name is not in the config.
            // Or, you can check a fallback world
            // You can do whatever you want in your criteria
            if (worldName == null) {
                return false;
            }

            // Return true if the player is in the world specified in the config
            return player.getWorld().getName().equals(worldName);
        };
    }

}
