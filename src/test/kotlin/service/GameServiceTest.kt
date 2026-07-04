package service
import entity.*
import kotlin.test.*

/**
 * A test class containing tests for
 * the methods of [GameService] class.
 */
class GameServiceTest {

    /**
     * Checks if the distribution of cards to
     * the passed [cards] array was correct
     */
    private fun uniqueAndLegal(cards : Array<SwimCard>) : Boolean {
        // Each card is unique
        if (!cards.contentEquals(cards.distinct().toTypedArray())) return false
        // Each card is one of the available in the game
        for (card in cards) {
            if (!CardValue.shortDeck().contains(card.value)) return false
            if (!CardSuit.getAllSuits().contains(card.suit)) return false
        }
        return true
    }

    /**
     * Tests if the startGame() method
     * correctly initializes the players
     * and distributes cards to unusedCards,
     * openCards and each player's cards
     */
    @Test
    fun startGameTest() {
        val rs = RootService()

        badCasesTest()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        assert(uniqueAndLegal(game.tableCards))
        val usedCards = game.tableCards.toMutableSet()


        val actualNames = arrayListOf<String>()
        for (player in game.players) {
            actualNames.add(player.name)
        }
        assert(actualNames == playerNames)

        for (player in game.players) {
            assert(uniqueAndLegal(player.cards))
            assert(player.points > 0.0)

            for (card in player.cards) {
                assert(!usedCards.contains(card))
                usedCards.add(card)
            }
        }

        assert(game.drawStack.size == 29 - (3 * playerNames.size))
        assert(uniqueAndLegal(game.drawStack.toTypedArray()))
        for (card in game.drawStack) {
            assert(!usedCards.contains(card))
        }

    }
    /**
     * Tests startGame() method
     * with possible bad cases
     */
    private fun badCasesTest() {
        val rs = RootService()
        // Test with too few players
        val tooFewPlayers = listOf("John")
        assertFailsWith<IllegalArgumentException> ("The minimal number of players (2) is not reached!") {
            rs.gameService.startGame(tooFewPlayers)
        }

        // Test with too many players
        val tooManyPlayers = listOf("John", "Sansa", "Arya", "Brandon", "Geralt")
        assertFailsWith<IllegalArgumentException> ("The maximal number of players (4) is exceeded!") {
            rs.gameService.startGame(tooManyPlayers)
        }

        // Test with at least one empty / whitespace player name
        val playersWithBlanks1 = listOf("John", "Sansa", "Arya", "")
        assertFailsWith<IllegalArgumentException> ("One or more of the assigned player names are blank!") {
            rs.gameService.startGame(playersWithBlanks1)
        }
        val playersWithBlanks2 = listOf("John", "Sansa", "Arya", "   ")
        assertFailsWith<IllegalArgumentException> ("One or more of the assigned player names are blank!") {
            rs.gameService.startGame(playersWithBlanks2)
        }

        // Test with duplicated player names
        val playersWithDuplicates = listOf("John", "Sansa", "Sansa")
        assertFailsWith<IllegalArgumentException> ("One or more of the assigned player names are duplicated!") {
            rs.gameService.startGame(playersWithDuplicates)
        }
    }

    /**
     * Tests if the enoughCardsLeft() method
     * correctly checks if the size of the
     * draw pile is sufficient to fill
     * the open card stack
     */
    @Test
    fun enoughCardsLeftTest() {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)

        // 20 cards available
        assert(rs.gameService.enoughCardsLeft())
        var count=1
        while  (count<=17) {
            rs.currentGame.drawStack.removeLast()
            count++
        }
        // 3 cards available
        assert(rs.gameService.enoughCardsLeft())

        // 2 cards available
        rs.currentGame.drawStack.removeLast()
        assert(!rs.gameService.enoughCardsLeft())

        println("enoughCardsLeftTest() : SUCCESS")
    }

    /**
     * Tests if the renewOpenCards() method
     * correctly refreshes cards in openCards
     * with cards from unusedCards.
     */
    @Test
    fun renewOpenCardsTest () {
        val rs = RootService()

        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)
        val game = rs.currentGame

        // 20 cards available
        var count=1
        while (count<=6) {
            val toBeAssigned = arrayOf(game.drawStack[0], game.drawStack[1], game.drawStack[2])
            rs.gameService.renewOpenCards()

            assert(game.tableCards.contentEquals(toBeAssigned))

            assert(uniqueAndLegal(game.drawStack.toTypedArray()))
            for (card in game.drawStack) {
                assert(!toBeAssigned.toSet().contains(card))
            }
            count++
        }
        // 2 cards available
        assertFailsWith<IndexOutOfBoundsException>("There are not " +
                "enough cards in the draw pile to renew the card stack on the table!") {
            rs.gameService.renewOpenCards()
        }

        println("renewOpenCardsTest() : SUCCESS")
    }


    /**
     * Tests if the endGame() method
     * correctly ends the game by
     * sorting the players array in
     * descending order by their score
     */
    @Test
    fun endGameTest() {
        val rs = RootService()
        val playerNames = listOf("John", "Sansa", "Arya")
        rs.gameService.startGame(playerNames)

        val winners = rs.currentGame.players.clone()
        winners.sortByDescending { player -> player.points }

        rs.gameService.endGame()
        assert(rs.currentGame.players.contentEquals(winners))

        println("endGameTest() : SUCCESS")
    }


}