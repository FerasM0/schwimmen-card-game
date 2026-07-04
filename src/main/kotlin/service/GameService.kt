package service
import entity.*

/**
 * A service class, used to describe the
 * logic of the game's flow control.
 */
class GameService (private val rootService : RootService) : AbstractRefreshingService() {

    /**
     * Initializes a new game, adds a list of
     * players with passed [playerNames] and
     * randomly distributes cards between the
     * players and the card stack on the table.
     */
    fun startGame (playerNames : List<String>) {
        initializePlayers(playerNames)
        distributeCards()
        onAllRefreshables { refreshAfterStartNewGame()}
    }

    /**
     * Initializes a player list with passed
     * [playerNames], if [playerNames] is valid,
     * and initializes a new game with the list.
     */
    private fun initializePlayers (playerNames : List<String>) {
        if (playerNames.size < 2 || playerNames.size > 4 )
            throw IllegalArgumentException("The required number of players (2-4) is not reached!")

        for (name in playerNames) {
            if (name.isBlank() || playerNames != playerNames.distinct())
                throw IllegalArgumentException(
                    "One or more of the assigned player names are blank! or duplicated!")
        }
        val arr= Array(playerNames.size){i -> Player(playerNames[i])}
        for(i in playerNames.indices){
            arr[i]=Player(playerNames[i])
        }
        rootService.currentGame = Game( arr )
    }

    /**
     * Initializes the unusedCards stack and distributes
     * cards from it to the players and the open card stack
     */
    private fun distributeCards() {
        val game = rootService.currentGame

        for ( suit in CardSuit.getAllSuits() ) {
            for ( value in CardValue.shortDeck() ) {
                game.drawStack.add( SwimCard(suit, value) )
            }
        }
        game.drawStack.shuffle()

        for (player in game.players) {
            for(i in 0 until player.cards.size) {
                player.cards[i] = game.drawStack[0]
                rootService.playerService.updateScore(player)
                game.drawStack.removeAt(0)
            }
        }
        renewOpenCards()
    }

    /**
     * Checks if there are enough cards
     * left in the draw stack to renew
     * the open card stack.
     */
    fun enoughCardsLeft() : Boolean {
        val game = rootService.currentGame
        return game.drawStack.size >= game.tableCards.size
    }

    /**
     * Refreshes the open card stack with cards from
     * the draw pile, if there are enough cards.
     */
    fun renewOpenCards() {
        val game = rootService.currentGame
        if (!enoughCardsLeft())
            throw IndexOutOfBoundsException("There are not " +
                    "enough cards in the draw pile to renew the card stack on the table!")

        for(i in 0 until game.tableCards.size) {
            game.tableCards[i] = game.drawStack[0]
            game.drawStack.removeAt(0)
        }
        onAllRefreshables { refreshAfterNewTableCards()}
    }


    /**
     * Ends the game by breaking the game loop and sorting players
     * in the descending order as to the scores they achieved in the game.
     */
    fun endGame() {

        rootService.currentGame.players.sortByDescending { player -> player.points }
        onAllRefreshables { refreshAfterGameOver()}
    }






}
