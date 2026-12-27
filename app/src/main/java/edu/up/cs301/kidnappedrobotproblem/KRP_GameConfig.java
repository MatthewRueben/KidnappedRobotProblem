package edu.up.cs301.kidnappedrobotproblem;

import java.util.ArrayList;
import java.util.List;

import edu.up.cs301.game.config.GameConfig;
import edu.up.cs301.game.config.GamePlayerType;

public class KRP_GameConfig extends GameConfig {

    private final List<String> selectedRoomViewNames = new ArrayList<String>();

    public KRP_GameConfig(GameConfig source) {
        super(source); // Call GameConfig's copy constructor.
    }

    public void addRoomViewName(String selectedRoomViewName) {
        this.selectedRoomViewNames.add(selectedRoomViewName);
    }

    public List<String> getSelectedRoomViewNames() { return this.selectedRoomViewNames; }
}
