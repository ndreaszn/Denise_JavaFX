package org.example;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

public class Controller {

    @FXML private GridPane grid;
    @FXML private Label statusLabel;

    private Model model;
    private Button[] buttons;

    @FXML
    public void initialize() {
        model = new Model();
        buttons = new Button[16];

        for (int i = 0; i < 16; i++) {
            final int index = i;

            Button btn = new Button("?");
            btn.setPrefSize(80, 80);
            btn.setOnAction(e -> onCardClick(index));

            buttons[i] = btn;
            grid.add(btn, i % 4, i / 4);
        }
    }

    private void onCardClick(int index) {
        // if card cant be selected, do nothing
        if (!model.selectCard(index)) return;

        buttons[index].setText(model.getCards().get(index).getSymbol());

        // wait until two cards are selected
        if (!model.hasTwoSelected()) return;

        // disable all buttons while waiting
        for (Button btn : buttons) btn.setDisable(true);

        PauseTransition pause = new PauseTransition(Duration.seconds(1)); // sino no veras la carta que elegiste lol
        pause.setOnFinished(e -> {
            boolean match = model.checkMatch();

            // update all buttons after checking
            for (int i = 0; i < 16; i++) {
                Card card = model.getCards().get(i);
                if (card.isFaceUp()) {
                    buttons[i].setText(card.getSymbol());
                } else {
                    buttons[i].setText("?");
                }
                buttons[i].setDisable(card.isMatched());
            }

            if (match) {
                statusLabel.setText("Parejas encontradas: " + model.getMatchesFound());
            }

            if (model.isGameOver()) {
                statusLabel.setText("Ganaste! 🎉");
            }
        });
        pause.play();
    }
}