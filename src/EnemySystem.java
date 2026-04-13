public class EnemySystem {
  private GameConfig config;

  public EnemySystem() {
    this.config = GameConfig.getInstance();
  }

  public void getEnemySpeed() {
    System.out.println("Enemy Speed: " + config.getEnemySpeed());
  }
}
