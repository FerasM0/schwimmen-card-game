package entity

/**
 * Data class representing a game's player with a given, immutable name,
 * a variable score, an indicator, if the player has knocked, and one if he has passed. A stack
 * of three cards the player has on the hand.
 */
data class Player(val name: String) {

    /**
     * Numerical value used to compare the player's
     * performance in the game with that of others.
     * Based on the suits and values of the player's
     * current cards (see PlayerService.updateScore()
     * for more). The initial value is always zero.
     */
    var points: Double = 0.0

    /**
     * Used to indicate if the player has once knocked in the
     * course of the game. The initial value is always false.
     */
    var hasKnocked: Boolean = false

    /**
     * Used to indicate if the player has passed. It will be
     * used to distribute three new table cards or finish the game.
     * The initial value is always false.
     */

    var hasPassed : Boolean =false
    /**
     * The three cards that the player currently has on the hand, that
     * determine his current score. The initial value is an array of
     * default cards that will be overwritten at the start of the game.
     */
    val cards = Array(3) { SwimCard() }

}