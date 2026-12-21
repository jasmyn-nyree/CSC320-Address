package spaceshooter;

import ijava.graphics.Application;
import ijava.graphics.Button;
import ijava.graphics.CircleButton;
import ijava.graphics.Font;
import ijava.graphics.GraphicsContext;
import ijava.graphics.LabelNode;
import ijava.graphics.input.Touch;
import java.util.Set;

public class Main extends Application {

  int highscore = 0;
  public static Main instance;
  LabelNode scoreLabel;

  public Main() {
    if (instance == null) {
      instance = this;
    }
    Font f = Font.systemFont("Helvetica", 32);
    Button b = new CircleButton(relativePoint(0.5f, 0.5f), 50, "Start", f);
    addChild(b);
    b.touchUpInside = this::startPressed;
    scoreLabel = new LabelNode(relativePoint(0.5f, 0.4f), "", f);
    addChild(scoreLabel);
    addChild(new LabelNode(relativePoint(0.5f, 0.3f), "Space Shooter Demo", f));

    setHighscore(0);
  }

  public void setHighscore(int highscore) {
    this.highscore = highscore;
    scoreLabel.setText("High Score: " + highscore);
  }

  private void startPressed(Button b) {
    System.out.println("Starting game");
    var game = new SpaceShooter();
    Application.set(game);
  }

  public static void main(String[] args) throws Exception {
    var instance = new Main();
    Application.run(instance);
  }
}
