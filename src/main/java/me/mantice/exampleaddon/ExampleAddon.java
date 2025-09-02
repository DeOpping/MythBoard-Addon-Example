package me.mantice.exampleaddon;

import me.mantice.exampleaddon.criteria.ExampleCriteriaType;
import me.mantice.mythboard.MythBoardAPI;
import me.mantice.mythboard.addons.MythBoardAddon;
import me.mantice.mythboard.criteria.CriteriaManager;
import me.mantice.mythboard.criteria.CriteriaType;

import java.util.HashSet;
import java.util.Set;

public class ExampleAddon implements MythBoardAddon {

    // A reference to the API
    private MythBoardAPI api;
    // A reference to the CriteriaManager
    private CriteriaManager criteriaManager;
    // A set of our custom criteria to reference
    private Set<CriteriaType> criteria;

    @Override
    public boolean onEnable() {
        // Throws IllegalStateException if the plugin is not enabled yet.
        // But we shouldn't have to worry about that, since we're making an addon, not a plugin,
        // therefore the MythBoard plugin will initialize our addon automatically
        api = MythBoardAPI.getApi();

        // Get the criteria manager, so we can register our own criteria
        criteriaManager = api.getCriteriaManager();

        // Null check, return false to say our addon was not enabled successfully
        if (criteriaManager == null) {
            return false;
        }

        // Now we can register our custom criteria type(s)!

        // Initialize our criteria set
        criteria = new HashSet<>();

        // Add our criteria to the set we made, to reference later
        criteria.add(new ExampleCriteriaType());

        // Loop through the set to register all our criteria
        criteria.forEach(criteria -> criteriaManager.register(criteria, this));

        // And we're done!
        // Return true to signal that your addon was enabled successfully!
        return true;
    }

    @Override
    public void onDisable() {
        // Clean up anything you might need to!
        // Such as unregistering any criteria you registered in the onEnable method!

        // Set the criteria manager again, just in case
        criteriaManager = api.getCriteriaManager();

        // Do nothing if it's null still
        if (criteriaManager == null) {
            return;
        }

        // Loop through our criteria set to unregister all of our criteria
        if (criteria != null) {
            criteria.forEach(criteria -> criteriaManager.unregister(criteria, this));
        }
    }

    @Override
    public String getId() {
        // The id of our addon, must be unique!
        return "example";
    }

    @Override
    public String getName() {
        // The name of our addon, does not need to be unique
        return "Example";
    }

    @Override
    public String getAuthor() {
        // Your username should go here!
        return "Mantice";
    }

}
