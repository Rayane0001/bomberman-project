package fr.univartois.butinfo.r304.bomberman.model.movables;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.IMovable;
import fr.univartois.butinfo.r304.bomberman.model.movables.bomb.IBomb;
import fr.univartois.butinfo.r304.bomberman.model.movables.collectibles.ICollectible;
import fr.univartois.butinfo.r304.bomberman.view.ISpriteStore;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;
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

    private long lastHitTime = 0; // Timestamp pour le dernier coup pris
    private static final int COOLDOWN_TIME = 3000; // Durée d'invulnérabilité en ms

    static final ISpriteStore spriteStore = SpriteStore.getInstance();

    private final Sprite originalAppearance = spriteStore.getSprite("guy");
    private final Sprite hurtAppearance = spriteStore.getSprite("guy-hurt");
    private final Sprite invulnerableAppearance = spriteStore.getSprite("invincible-bonus");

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
    }

    // Méthodes

    /**
     * Retourne la durée d'invulnérabilité.
     *
     * @return La durée du cooldown d'invulnérabilité en millisecondes.
     */
    public static int getCooldownTime() {
        return COOLDOWN_TIME;
    }

    /**
     * Définit le dernier timestamp où le joueur a pris un coup.
     *
     * @param time Le timestamp du dernier coup.
     */
    public void setLastHitTime(long time) {
        this.lastHitTime = time;
    }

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
     * Change temporairement l'apparence du joueur en mode invulnérabilité.
     */
    public void setTemporaryInvulnerableAppearance() {
        setSprite(invulnerableAppearance);
    }

    /**
     * Restaure l'apparence originale du joueur.
     */
    public void restoreOriginalAppearance() {
        setSprite(originalAppearance);
    }

    /**
     * Applique des dommages au joueur en fonction de son invulnérabilité temporaire.
     */
    public void takeDamage() {
        long currentTime = System.currentTimeMillis();

        // Si le cooldown est écoulé, le joueur prend des dégâts
        if (currentTime - lastHitTime >= COOLDOWN_TIME) {
            decreaseLives(1);
            lastHitTime = currentTime; // Redémarre le cooldown
            setSprite(hurtAppearance); // Change d'apparence

            // Remet l'apparence originale après le cooldown
            Thread.ofVirtual().start(() -> {
                try {
                    Thread.sleep(COOLDOWN_TIME);
                    setSprite(originalAppearance);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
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
