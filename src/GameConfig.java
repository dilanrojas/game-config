public class GameConfig {
  private static GameConfig instance;
  private int difficulty;
  private int lives;
  private int enemySpeed;

  GameConfig() {
    this.difficulty = 1;
    this.lives = 3;
    this.enemySpeed = 1;
  }

  public static GameConfig getInstance() {
    if (instance == null) {
      instance = new GameConfig();
    }

    return instance;
  }

  public void setDifficulty(int difficulty) {
    this.difficulty = difficulty;
  }

  public void setEnemySpeed(int enemySpeed) {
    this.enemySpeed = enemySpeed;
  }

  public static void setInstance(GameConfig instance) {
    GameConfig.instance = instance;
  }

  public int getDifficulty() {
    return difficulty;
  }

  public int getEnemySpeed() {
    return enemySpeed;
  }

  public int getLives() {
    return lives;
  }

  public void setLives(int lives) {
    this.lives = lives;
  }

  public void showGameConfig() {
    System.out.println("Difficulty: " + difficulty + "\nEnemySpeed: " + enemySpeed + "\nLives: " + lives);
  }
}
