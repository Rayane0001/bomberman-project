package fr.univartois.butinfo.r304.bomberman.model.movables.bomb.special_bombs;

import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.map.Cell;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.IBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.collectibles.ICollectible;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;

import static fr.univartois.butinfo.r304.bomberman.model.movables.bomb.Bomb.BOMB_LIFESPAN;
import static java.lang.System.currentTimeMillis;

/**
 * Classe abstraite représentant un décorateur pour les bombes dans le jeu Bomberman.
 * Implémente l'interface {@link IBomb}, qui hérite de {@link IMovable}.
 * Permet de modifier ou d'étendre le comportement des bombes décorées.
 */
public abstract class AbstractBombDecorator implements IBomb {

    /**
     * Instance du gestionnaire de sprites.
     */
    protected ISpriteStore spritestore = SpriteStore.getInstance();

    /**
     * La bombe décorée.
     */
    protected Bomb bomb;

    /**
     * Le temps auquel la bombe a été déposée.
     */
    private long timeWhenDropped;

    /**
     * Constructeur permettant d'initialiser le décorateur avec une bombe spécifique.
     *
     * @param bomb La bombe à décorer.
     */
    protected AbstractBombDecorator(Bomb bomb) {
        this.bomb = bomb;
    }

    /**
     * Dépose la bombe sur une cellule spécifique et enregistre l'heure à laquelle elle est déposée.
     *
     * @param cell La cellule où la bombe est déposée.
     */
    @Override
    public void drop(Cell cell) {
        setTimeWhenDropped(currentTimeMillis());

        int x = cell.getColumn() * cell.getWidth();
        int y = cell.getRow() * cell.getHeight();

        setX(x);
        setY(y);

        bomb.getGame().addMovable(this);
    }

    /**
     * Gère les déplacements de la bombe et déclenche l'explosion si le temps est écoulé.
     *
     * @param timeDelta Le temps écoulé depuis le dernier appel à cette méthode (en millisecondes).
     * @return Toujours true, car la bombe ne se déplace pas mais peut exploser.
     */
    @Override
    public boolean move(long timeDelta) {
        long elapsedTime = currentTimeMillis() - timeWhenDropped;
        if (elapsedTime > BOMB_LIFESPAN) {
            explode();
        }
        return true;
    }

    /**
     * Explose la bombe décorée et supprime le décorateur.
     */
    public void explode() {
        bomb.explode();
        bomb.getGame().removeMovable(this);
    }

    /**
     * Définit le moment où la bombe a été déposée.
     *
     * @param time L'heure en millisecondes.
     */
    @Override
    public void setTimeWhenDropped(long time) {
        this.timeWhenDropped = time;
    }

    /**
     * Définit le sprite de la bombe.
     *
     * @param sprite Le sprite à associer à la bombe.
     */
    @Override
    public void setSprite(Sprite sprite) {
        bomb.setSprite(sprite);
    }

    /**
     * Retourne le sprite de la bombe.
     *
     * @return Le sprite actuel de la bombe.
     */
    @Override
    public Sprite getSprite() {
        return bomb.getSprite();
    }

    // Méthodes déléguées à la bombe décorée

    @Override
    public int getExplosionSize() {
        return bomb.getExplosionSize();
    }

    @Override
    public Sprite getBombSprite() {
        return bomb.getBombSprite();
    }

    @Override
    public int getWidth() {
        return bomb.getWidth();
    }

    @Override
    public int getHeight() {
        return bomb.getHeight();
    }

    @Override
    public void setX(int xPosition) {
        bomb.setX(xPosition);
    }

    @Override
    public int getX() {
        return bomb.getX();
    }

    @Override
    public DoubleProperty getXProperty() {
        return bomb.getXProperty();
    }

    @Override
    public void setY(int yPosition) {
        bomb.setY(yPosition);
    }

    @Override
    public int getY() {
        return bomb.getY();
    }

    @Override
    public DoubleProperty getYProperty() {
        return bomb.getYProperty();
    }

    @Override
    public void consume() {
        bomb.consume();
    }

    @Override
    public boolean isConsumed() {
        return bomb.isConsumed();
    }

    @Override
    public BooleanProperty isConsumedProperty() {
        return bomb.isConsumedProperty();
    }

    @Override
    public void setHorizontalSpeed(double speed) {
        bomb.setHorizontalSpeed(speed);
    }

    @Override
    public double getHorizontalSpeed() {
        return bomb.getHorizontalSpeed();
    }

    @Override
    public void setVerticalSpeed(double speed) {
        bomb.setVerticalSpeed(speed);
    }

    @Override
    public double getVerticalSpeed() {
        return bomb.getVerticalSpeed();
    }

    @Override
    public ObjectProperty<Sprite> getSpriteProperty() {
        return bomb.getSpriteProperty();
    }

    @Override
    public boolean isCollidingWith(IMovable other) {
        return bomb.isCollidingWith(other);
    }

    @Override
    public void collidedWith(IMovable other) {
        bomb.collidedWith(other);
    }

    @Override
    public void hitEnemy() {
        bomb.hitEnemy();
    }

    @Override
    public IMovable self() {
        return this;
    }

    @Override
    public void setBombSprite(Sprite sprite) {
        bomb.setBombSprite(sprite);
    }

    @Override
    public void setExplosionSize(int size) {
        bomb.setExplosionSize(size);
    }

    @Override
    public void hitBonus(ICollectible collectible) {
        bomb.hitBonus(collectible);
    }
}
