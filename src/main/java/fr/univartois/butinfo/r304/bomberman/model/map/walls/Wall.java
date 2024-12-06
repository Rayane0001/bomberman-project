/**
 * Ce logiciel est distribué à des fins éducatives.
 * <br/>
 * Il est fourni "tel quel", sans garantie d’aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d’adéquation
 * à un usage particulier et d’absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d’auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d’un contrat, d’un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d’autres éléments du logiciel.
 * <br/>
 * (c) 2022-2024 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.bomberman.model.map.walls;

import fr.univartois.butinfo.r304.bomberman.model.BombermanGame;
import fr.univartois.butinfo.r304.bomberman.model.movables.collectibles.BonusFactory;
import fr.univartois.butinfo.r304.bomberman.model.movables.collectibles.ICollectible;
import fr.univartois.butinfo.r304.bomberman.model.map.walls.state.*;
import fr.univartois.butinfo.r304.bomberman.view.Sprite;


/**
 * La classe {@link Wall} représente un mur de briques sur la carte du jeu.
 * Il s'agit d'un élément qui ne peut pas être traversé, mais qui peut être détruit par
 * une explosion.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class Wall {

    /**
     * Le sprite représentant ce mur sur la carte.
     */
    private Sprite sprite;
    private IWallState state;
    private ICollectible bonus; // Le bonus associé au mur, peut être null.

    /**
     * Crée une nouvelle instance de Wall.
     *
     * @param state l'état du mur
     */
    public Wall(IWallState state) {
        this.state = state;
        this.sprite = this.state.getSprite();
    }

    public Wall() {
        this(new IntactWallState());
    }

    /**
     * Donne le sprite représentant ce mur sur la carte.
     *
     * @return Le sprite représentant ce mur sur la carte.
     */
    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public void nextState() {
        state = state.next();
        if (state != null) {
            setSprite(state.getSprite());
        }
    }

    public IWallState getState() {
        return state;
    }

    // Génère un bonus aléatoire lorsqu'un mur est détruit
    public void generateBonus(BombermanGame game, double x, double y) {
        this.bonus = BonusFactory.generateRandomBonus(game, x, y);
    }

    // Retourne le bonus associé au mur (si disponible)
    public ICollectible getBonus() {
        return bonus;
    }
}