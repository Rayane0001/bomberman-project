package fr.univartois.butinfo.r304.bomberman.model.movables;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IBomb;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.playerstate.NormalPlayerState;
import fr.univartois.butinfo.r304.bomberman.view.SpriteStore;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.IntegerBinding;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * La classe {@link Player} représente le personnage joueur dans le jeu.
 * Elle gère les points de vie, le score, les bombes et l'état temporaire d'invulnérabilité du joueur.
 */
public class Player extends AbstractMovable {

    // Attributs
    private final ObservableList<IBomb> bombs = FXCollections.observableArrayList();
    private final IntegerProperty score;
    private final IntegerProperty lives;

    public static final int COOLDOWN_TIME = 3000; // 3 secondes où le joueur ne peut pas être blessé après s'être fait toucher
    public static final int INVULNERABILITY_TIME = 3 * COOLDOWN_TIME; // 9 secondes pour un bonus d'invincibilité

    private IPlayerState state;
    /**
     * Crée une nouvelle instance de {@link Player}.
     *
     * @param game               Le jeu auquel appartient le joueur.
     * @param xPosition          La position initiale en x.
     * @param yPosition          La position initiale en y.
     */
    public Player(BombermanGame game, double xPosition, double yPosition, int lives) {
        super(game, xPosition, yPosition, SpriteStore.getInstance().getSprite("guy"));
        this.score = new SimpleIntegerProperty(0);
        this.lives = new SimpleIntegerProperty(lives);
        this.state = new NormalPlayerState(this);
    }

    // Méthodes

    /**
     * Retourne la propriété des vies du joueur.
     *
     * @return La propriété des vies.
     */
    public IntegerProperty getLivesProperty() {
        return lives;
    }

    /**
     * Retourne la propriété du score du joueur.
     *
     * @return La propriété du score.
     */
    public IntegerProperty getScoreProperty() {
        return score;
    }

    /**
     * Ajoute des points au score du joueur.
     *
     * @param points Le nombre de points à ajouter.
     */
    public void addScore(int points) {
        this.score.set(this.score.get() + points);
    }

    /**
     * Retourne la propriété des bombes du joueur.
     *
     * @return La propriété des bombes.
     */
    public IntegerBinding getBombsProperty() {
        return Bindings.size(this.bombs);
    }

    /**
     * Ajoute une bombe à la liste des bombes du joueur.
     *
     * @param bomb La bombe à ajouter.
     */
    public void addBomb(IBomb bomb) {
        bombs.add(bomb);
    }

    /**
     * Ajoute une liste de bombes à la liste des bombes du joueur.
     *
     * @param bomb La liste de bombes à ajouter.
     */
    public void addBomb(List<IBomb> bomb) {
        bombs.addAll(bomb);
    }

    /**
     * Retourne la liste des bombes du joueur.
     *
     * @return La liste des bombes.
     */
    public ObservableList<IBomb> getBombs() {
        return bombs;
    }

    /**
     * Retourne la position en x du joueur.
     *
     * @return La position en x du joueur.
     */
    public double getXPosition() {
        return getX();
    }

    /**
     * Retourne la position en y du joueur.
     *
     * @return La position en y du joueur.
     */
    public double getYPosition() {
        return getY();
    }

    /**
     * Retourne le score du joueur.
     *
     * @return Le score du joueur.
     */
    public int getScore() {
        return score.get();
    }

    /**
     * Retourne les vies restantes du joueur.
     *
     * @return Les vies du joueur.
     */
    public int getLives() {
        return lives.get();
    }

    /**
     * Retourne l'état actuel du joueur.
     * @return L'état du joueur.
     */
    public IPlayerState getState() {
        return state;
    }

    /**
     * Change l'état du joueur.
     * J'en profite pour mettre à jour le sprite du joueur.
     *
     * @param next L'état du joueur à changer à l'étape suivante.
     */
    public void setState(IPlayerState next) {
        this.state = next;
        setSprite(this.state.getSprite());
    }

    /**
     * Réduit les points de vie du joueur.
     * Si les points de vie tombent à zéro ou en dessous, la partie se termine.
     *
     * @param points Le nombre de points de vie à retirer.
     */
    public void decreaseLives(int points) {
        this.lives.set(this.lives.get() - points);
        if (lives.get() <= 0) {
            game.playerIsDead();
        }
    }

    /**
     * L'explosion affecte le joueur en lui infligeant des dégâts.
     */
    @Override
    public void explode() {
        takeDamage();
    }

    /**
     * Le joueur est frappé par un ennemi, ce qui lui inflige des dégâts.
     */
    @Override
    public void hitEnemy() {
        takeDamage();
    }

    /**
     * Le joueur collecte un bonus.
     *
     * @param collectible Le bonus collecté.
     */
    @Override
    public void hitBonus(ICollectible collectible) {
        collectible.applyEffect(this);
    }

    /**
     * Gère la collision avec un autre objet mobile.
     *
     * @param other L'autre objet mobile.
     */
    @Override
    public void collidedWith(IMovable other) {
        // Aucune action spécifique pour la collision.
    }

    /**
     * Applique des dommages au joueur en fonction de son invulnérabilité temporaire.
     */
    public void takeDamage() {
        setState(this.state.hurt());
    }

    /**
     * Méthode appelée lors que le joueur prend un bonus d'invincibilité.
     */
    public void protect() {
        setState(this.state.protect());
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }



}
