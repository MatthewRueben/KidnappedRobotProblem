package edu.up.cs301.kidnappedrobotproblem;

import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;

import java.util.ArrayList;
import java.util.List;

import edu.up.cs301.game.GameMainActivity;
import edu.up.cs301.game.GamePlayer;
import edu.up.cs301.game.LocalGame;
import edu.up.cs301.game.config.GameConfig;
import edu.up.cs301.game.config.GamePlayerType;

/**
 * this is the primary activity for KRP.
 *
 * @author Matthew Rueben
 */
public class KRP_MainActivity extends GameMainActivity {

    // the port number that this game will use when playing over the network
    private static final int PORT_NUMBER = 2278;

    // The views specified by the user on the config screen.
    TableLayout roomViewTable = null;
    ArrayList<TableRow> roomViewTableRows = new ArrayList<TableRow>();

    List<String> selectedRoomViewNames = null;

    /**
     * Create the default configuration for this game:
     * - one human player (that's it).
     *
     * @return
     * 		the new configuration object, representing the default configuration
     */
    @Override
    public GameConfig createDefaultConfig() {

        // Define the allowed player types
        ArrayList<GamePlayerType> playerTypes = new ArrayList<GamePlayerType>();

        playerTypes.add(new GamePlayerType("Local Human Player") {
            public GamePlayer createPlayer(String name) {
                return new KRP_HumanPlayer(name);
            }});

        // Create a game configuration class:
        GameConfig defaultConfig = new GameConfig(playerTypes, 1, 1, "Kidnapped Robot Problem", PORT_NUMBER);
        defaultConfig.addPlayer("Human", 0); // player 1: a human player
        defaultConfig.setRemoteData("Remote Human Player", "", 0);

        return defaultConfig;
    }//createDefaultConfig

    /**
     * create a local game
     *
     * @return
     * 		the local game, a KRP game
     */
    @Override
    public LocalGame createLocalGame() {
        return new KRP_LocalGame();
    }


    @Override
    protected void initStarterGui() {
        super.initStarterGui();

        this.roomViewTable = (TableLayout) findViewById(R.id.roomViewTableLayout);

        View v = findViewById(R.id.addRoomViewButton);
        v.setOnClickListener(this);
    }


    @Override
    public void onClick(View button) {
        super.onClick(button);

        // Since this is "if" instead of "else-if", make sure you don't catch a button in this block that's already caught in super.onClick.
        if (button.getId() == R.id.addRoomViewButton) {
            addRoomView();
            this.roomViewTable.invalidate(); // show the user the change
        }
        else if (button.getId() == R.id.removeRoomViewButton) { // If multiple rows exist, is it *one of* the remove view buttons?
            // Search the existing views to find out which specific remove button got clicked.
            for (int i = 0; i < this.roomViewTableRows.size(); i++) {
                TableRow row = roomViewTableRows.get(i);

                View v = row.findViewById(R.id.removeRoomViewButton); // The one in this particular row.
                if (v == button) {
                    // found it! remove from the layout and the list
                    removeRoomView(row);
                }
            }

        }
    }


    private TableRow addRoomView() {
        TableRow row = (TableRow) getLayoutInflater().inflate(
                R.layout.krp_room_view_list_row, this.roomViewTable, false);

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<CharSequence>(
                this, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        List<String> roomViewNames = RoomViewCatalog.getNames();
        for (String roomViewName : roomViewNames) {
            adapter.add(roomViewName);
        }

        Spinner viewNameSpinner =
                (Spinner) row.findViewById(R.id.roomViewTypeSpinner);
        viewNameSpinner.setAdapter(adapter);

        viewNameSpinner.setSelection(0);

        ImageButton removeButton =
                (ImageButton) row.findViewById(R.id.removeRoomViewButton);
        removeButton.setOnClickListener(this);

        this.roomViewTableRows.add(row);
        roomViewTable.addView(row);

        return row;
    }


    private void removeRoomView(TableRow row) {
        this.roomViewTable.removeView(row);
        this.roomViewTableRows.remove(row);
    }


    @Override
    public GameConfig scrapeData() {
        GameConfig config = super.scrapeData();

        KRP_GameConfig krpConfig = new KRP_GameConfig(config);

        // Retrieve the info for each room view and add to the config.
        for (TableRow row : this.roomViewTableRows) {
            Spinner typeSpinner =
                    (Spinner) row.findViewById(R.id.roomViewTypeSpinner);
            String selectedRoomViewName = (String) typeSpinner.getSelectedItem();

            krpConfig.addRoomViewName(selectedRoomViewName);
        }

        this.selectedRoomViewNames = krpConfig.getSelectedRoomViewNames();

        return krpConfig;
    }


    public List<String> getSelectedRoomViewNames () { return this.selectedRoomViewNames; }
}
