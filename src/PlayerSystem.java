public class PlayerSystem {
  private GameConfig config;

  public PlayerSystem() {
    this.config = GameConfig.getInstance();
  }

  public void getLives() {
    System.out.println("Lives: " + config.getLives());
  }
}
