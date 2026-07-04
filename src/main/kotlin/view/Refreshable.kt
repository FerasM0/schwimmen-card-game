package view

/**
 * This interface provides a mechanism for the service layer classes to communicate
 * to the view classes that certain changes have been made to the entity
 * layer, so that the user interface can be updated accordingly.
 *
 * Default (empty) implementations are provided for all methods, so that implementing
 * UI classes only need to react to events relevant to them.
 *
 * @see service.AbstractRefreshingService
 */
interface Refreshable {

    /**
     * performs refreshes that are necessary after a new game started
     */
    fun refreshAfterStartNewGame() {}

    /**
     * performs refreshes that are necessary after card swap
     */
    fun refreshAfterCardSwap() {}

    /**
     * performs refreshes that are necessary after the next player is called
     */
    fun refreshAfterTurnSwap() {}

    /**
     * performs refreshes that are necessary after new table cards are given out
     */
    fun refreshAfterNewTableCards() {}

    /**
     * performs refreshes that are necessary after the last round was played
     */
    fun refreshAfterGameOver() {}

}
