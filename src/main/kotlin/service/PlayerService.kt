package service
import entity.*
/**
 * A service class, used to describe the
 * logic of processing players' actions.
 */
class PlayerService(private val rootService: RootService) : AbstractRefreshingService() {

    /**
     * Marks down that the player has knocked
     * and moves to the next player.
     */
    fun knock(player: Player) {
        player.hasKnocked = true
        resetPass()
        nextPlayer()
    }

    /**
     * Swaps a card from the player's hand
     * and an open card of their choice,
     * updates the player's score and moves
     * to the next player.
     */
    fun swapOneCard(player: Player, handCard: SwimCard, tableCard: SwimCard) {
        val game = rootService.currentGame
        //switch cards
        var index: Int = player.cards.indexOf(handCard)
        player.cards[index] = tableCard
        index = game.tableCards.indexOf(tableCard)
        game.tableCards[index] = handCard

        updateScore(player)
        resetPass()
        onAllRefreshables { refreshAfterCardSwap()}
        nextPlayer()
    }

    /**
     * Swaps cards from the player's hand
     * and the open cards on the table,
     * updates the player's score and moves
     * to the next player.
     */
    fun swapAllCards(player: Player) {
        val game = rootService.currentGame

        for (i in game.tableCards.indices) {
            val temp = game.tableCards[i]
            game.tableCards[i] = player.cards[i]
            player.cards[i] = temp
        }

        updateScore(player)
        resetPass()
        onAllRefreshables { refreshAfterCardSwap() }
        nextPlayer()
    }

    /**
     * Lets the current player skip their turn
     * and refills the open cards stack with
     * new cards, if all players have skipped
     * their turns in a row. If there are no new
     * cards available, the game is finished.
     */
    fun pass() {
        val game = rootService.currentGame
        game.currentPlayer.hasPassed = true
        var allPassed = true
        for(player in game.players){
            if(!player.hasPassed){
                allPassed= false
            }
        }


        if (allPassed) {
            if (!rootService.gameService.enoughCardsLeft()) {
                nextPlayer()
                rootService.gameService.endGame()
                return
            }
            rootService.gameService.renewOpenCards()
            resetPass()
        }

        nextPlayer()

    }

    /**
     * resets hasPassed attributes
     */
    private fun resetPass() {
        rootService.currentGame.currentPlayer.hasPassed = false
    }


    /**
     * Sets playerIndex to the index of the next player,
     * whose turn it is to choose a game action. But, if
     * this player has knocked in the previous round of
     * the game, the game is finished.
     */
    fun nextPlayer() {
        val game = rootService.currentGame

        game.currentPlayer = game.players[(game.players.indexOf(game.currentPlayer) + 1) % game.players.size]


        if (game.currentPlayer.hasKnocked) {
            rootService.gameService.endGame()
        }
        onAllRefreshables { refreshAfterTurnSwap() }
    }

    /**
     * Recalculates the passed
     * player's current score.
     */
    fun updateScore(player: Player) {
        // If all three cards have different suits and the same values, set the score to 30.5.

        var check = true
        for (i in 0..1) {
            if (player.cards[i].value != player.cards[i + 1].value) {
                check = false
            }
        }
        if (check) {
            player.points = 30.5
        }
        // Else add up the values of cards with the same suit to
        // separate sums and set the score to the largest sum.

        else {

            val sums = IntArray(4) { 0 }
            for (card in player.cards) {
                sums[card.suit.ordinal] += card.value.numeric()
            }
            player.points = sums.maxOrNull()!!.toDouble()
        }


    }


}