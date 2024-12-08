package fr.univartois.butinfo.r304.bomberman.model.movables.enemy;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.enemy.strategy.MovementStrategy;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import javafx.beans.property.*;

/**
 * La classe {@code AbstractEnemyHPDecorator} est un décorateur qui ajoute des fonctionnalités de gestion des points de vie (HP)
 * à un objet {@code Enemy}.
 * <p>
 * Cette classe permet de modifier le comportement de l'objet {@code Enemy} sans modifier sa structure de base.
 * Elle implémente l'interface {@link IEnemy} et délègue la plupart des appels à l'instance d'{@code Enemy} qu'elle décore.
 * </p>
 */
public abstract class AbstractEnemyHPDecorator implements IEnemy {

  private final Enemy enemy;
  private final BombermanGame game;
  private final IntegerProperty hp;

  /**
   * Constructeur de {@code AbstractEnemyHPDecorator}.
   *
   * @param hp Les points de vie initiaux de l'ennemi.
   * @param game Le jeu auquel l'ennemi appartient.
   * @param enemy L'ennemi auquel les points de vie seront ajoutés.
   */
  protected AbstractEnemyHPDecorator(int hp, BombermanGame game, Enemy enemy) {
    this.hp = new SimpleIntegerProperty(hp);
    this.enemy = enemy;
    this.game = game;
  }

  /**
   * Obtient l'instance de {@code BombermanGame} associée à l'ennemi.
   *
   * @return Le jeu auquel l'ennemi appartient.
   */
  public BombermanGame getGame() {
    return game;
  }

  /**
   * Obtient les points de vie actuels de l'ennemi.
   *
   * @return Le nombre de points de vie.
   */
  public int getHp() {
    return hp.get();
  }

  /**
   * Réduit les points de vie de l'ennemi de 1.
   */
  public void decreaseHp() {
    hp.setValue(hp.getValue() - 1);
  }

  /**
   * Obtient l'ennemi décoré.
   *
   * @return L'instance d'{@code Enemy}.
   */
  public Enemy getEnemy() {
    return enemy;
  }

  // Délégation des méthodes de l'interface IEnemy vers l'instance d'Enemy

  @Override
  public void setMovementStrategy(MovementStrategy movementStrategy) {
    this.enemy.setMovementStrategy(movementStrategy);
  }

  @Override
  public int getWidth() {
    return enemy.getWidth();
  }

  @Override
  public int getHeight() {
    return enemy.getHeight();
  }

  @Override
  public void setX(int xPosition) {
    enemy.setX(xPosition);
  }

  @Override
  public int getX() {
    return enemy.getX();
  }

  @Override
  public DoubleProperty getXProperty() {
    return enemy.getXProperty();
  }

  @Override
  public void setY(int yPosition) {
    enemy.setY(yPosition);
  }

  @Override
  public int getY() {
    return enemy.getY();
  }

  @Override
  public DoubleProperty getYProperty() {
    return enemy.getYProperty();
  }

  @Override
  public void consume() {
    enemy.consume();
  }

  @Override
  public boolean isConsumed() {
    return enemy.isConsumed();
  }

  @Override
  public BooleanProperty isConsumedProperty() {
    return enemy.isConsumedProperty();
  }

  @Override
  public void setHorizontalSpeed(double speed) {
    enemy.setHorizontalSpeed(speed);
  }

  @Override
  public double getHorizontalSpeed() {
    return enemy.getHorizontalSpeed();
  }

  @Override
  public void setVerticalSpeed(double speed) {
    enemy.setVerticalSpeed(speed);
  }

  @Override
  public double getVerticalSpeed() {
    return enemy.getVerticalSpeed();
  }

  @Override
  public void setSprite(Sprite sprite) {
    enemy.setSprite(sprite);
  }

  @Override
  public Sprite getSprite() {
    return enemy.getSprite();
  }

  @Override
  public ObjectProperty<Sprite> getSpriteProperty() {
    return enemy.getSpriteProperty();
  }

  @Override
  public boolean move(long timeDelta) {
    return enemy.move(timeDelta);
  }

  @Override
  public boolean isCollidingWith(IMovable other) {
    return enemy.isCollidingWith(other);
  }

  @Override
  public void collidedWith(IMovable other) {
    enemy.collidedWith(other);
  }

  @Override
  public void hitEnemy() {
    enemy.hitEnemy();
  }

  @Override
  public IMovable self() {
    return enemy;
  }

  @Override
  public boolean isEnemy() {
    return true;
  }
}