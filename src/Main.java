public class Main {
  public static void main(String[] args) {
    System.out.println("Loaded game configs:");
    GameConfig.getInstance().showGameConfig();

    EnemySystem enemySys = new EnemySystem();
    PlayerSystem playerSys = new PlayerSystem();

    System.out.println();
    lvl1();
    getSettings(enemySys, playerSys);
  }

  private static void configureGame(int difficulty, int lives, int enemySpeed) {
    GameConfig.getInstance().setDifficulty(difficulty);
    GameConfig.getInstance().setLives(lives);
    GameConfig.getInstance().setEnemySpeed(enemySpeed);
  }

  private static void getSettings(EnemySystem s, PlayerSystem p) {
    System.out.println("Loaded setting on Enemy & Player systems:");
    s.getEnemySpeed();
    p.getLives();
  }

  private static void lvl1() {
    configureGame(1, 3, 1);
    System.out.println("Starting level 1...");
  }
}
