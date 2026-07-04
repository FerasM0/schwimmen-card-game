package service

import entity.*
import kotlin.test.*

/**
 * A test class containing tests for
 * the methods of [PlayerService] class.
 */
class PlayerServiceTest {

    /**
     * Tests if the knock() method
     * correctly marks down that the
     * player has knocked and moves
     * to the next player.
     */
    @Test
    fun knockTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        assert(game.currentPlayer == game.players[0])
        rs.playerService.knock(game.currentPlayer)

        assert(game.currentPlayer == game.players[1])
        assert(game.players[0].hasKnocked)

        println("knockTest() : SUCCESS")
    }

    /**
     * Tests if the swapOneCard() method
     * correctly swaps a card from the player's
     * hand and an open card of their choice.
     */
    @Test
    fun swapOneCardTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        val playerCard = game.players[2].cards[0]
        val openCard = game.tableCards[1]

        rs.playerService.swapOneCard(game.players[2], game.players[2].cards[0], game.tableCards[1])
        assert(game.players[2].cards[0] == openCard)
        assertEquals(game.tableCards[1], playerCard)


        // Checks if updateScore() was called
        val score = Player("")
        for (i in 0 until game.players[2].cards.size) {
            score.cards[i] = game.players[2].cards[i]
        }
        rs.playerService.updateScore(score)
        assertEquals(score.points, game.players[2].points)

    }

    /**
     * Tests if the swapAllCards() method
     * correctly swaps cards from the player's
     * hand and open cards on the table.
     */
    @Test
    fun swapAllCardsTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        val playerCards = game.players[1].cards.clone()
        val openCards = game.tableCards.clone()

        rs.playerService.swapAllCards(game.players[1])
        assert(game.players[1].cards.contentEquals(openCards))
        assert(game.tableCards.contentEquals(playerCards))


        // Checks if updateScore() was called
        val scoreClone = Player("")
        for (i in 0 until game.players[1].cards.size) {
            scoreClone.cards[i] = game.players[1].cards[i]
        }
        rs.playerService.updateScore(scoreClone)
        assert(scoreClone.points == game.players[1].points)

    }

    /**
     * Tests if the pass() method correctly
     * lets the player skip their turn and
     * correctly reacts when passCounter
     * reaches the number of players.
     */
    @Test
    fun passTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        // 20 cards available
        val toBeAssigned = arrayOf(game.drawStack[0], game.drawStack[1], game.drawStack[2])
        for (i in game.players.indices) {
            rs.playerService.pass()

            if (i != game.players.size - 1) {
                assert(rs.currentGame.currentPlayer == game.players[i + 1])
                assert(game.players[i].hasPassed)
            }
        }
        assert(rs.currentGame.currentPlayer == game.players[0])
        assert(!game.players[(game.players.size - 1)].hasPassed)
        assert(game.tableCards.contentEquals(toBeAssigned))

        // 17 cards available
        for (i in 1..15) {
            rs.currentGame.drawStack.removeLast()
        }

        // 2 cards available
        val winners = game.players.clone()
        winners.sortByDescending { player -> player.points }

        for (i in game.players.indices) {
            rs.playerService.pass()
        }

        assert(game.players.contentEquals(winners))

    }

    /**
     * Tests if updateScore() correctly
     * recalculates the passed
     * player's current score.
     */
    @Test
    fun updateScoreTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        // All values same
        val cardSuits = CardSuit.getAllSuits().toMutableList()
        for (i in 0..2) {
            game.players[0].cards[i] = SwimCard(cardSuits.last(), CardValue.JACK)
            cardSuits.removeLast()
        }
        rs.playerService.updateScore(game.players[0])
        assert(game.players[0].points == 30.5)

        // All suits different, different values
        game.players[0].cards[2] = SwimCard(CardSuit.CLUBS, CardValue.SEVEN)
        rs.playerService.updateScore(game.players[0])
        assert(game.players[0].points == 10.0)

        // Two same suits
        game.players[0].cards[1] = SwimCard(CardSuit.CLUBS, CardValue.JACK)
        rs.playerService.updateScore(game.players[0])
        assert(game.players[0].points == 17.0)

        // Three same suits
        game.players[0].cards[0] = SwimCard(CardSuit.CLUBS, CardValue.JACK)
        rs.playerService.updateScore(game.players[0])
        assert(game.players[0].points == 27.0)
    }

    /**
     * Tests if the nextPlayer() method
     * correctly iterates through the
     * players array using playerIndex
     */
    @Test
    fun nextPlayerTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        for (i in 0 until game.players.size) {
            assert(rs.currentGame.currentPlayer == game.players[i])
            rs.playerService.nextPlayer()
        }
        assert(rs.currentGame.currentPlayer == game.players[0])

        game.players[1].hasKnocked = true
        val winners = game.players.clone()
        winners.sortByDescending { player -> player.points }

        rs.playerService.nextPlayer()
        assert(game.players.contentEquals(winners))

    }


}