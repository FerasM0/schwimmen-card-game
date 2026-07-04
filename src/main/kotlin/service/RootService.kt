package service
import entity.*
import view.Refreshable
/**
 * A central service class, providing access to the [currentGame],
 *  as well as the methods from [gameService] and [playerService]
 *  classes.
 */
class RootService {
    /**
     * The current game, being played. The initial value
     * is a new game with a list of players that contains one Player
     * with no name, which will be overwritten at the start of the game.
     */

    var currentGame : Game = Game(arrayOf(Player("")))


    /**
     * The [GameService] of the current game, where the
     * logic of the game's flow control is described.
     */
    val gameService : GameService = GameService(this)

    /**
     * The [PlayerService] of the current game, where the
     * logic of processing players' actions is described.
     */
    val playerService : PlayerService = PlayerService(this)

    /**
     * Adds the provided [newRefreshable] to all services connected
     * to this root service
     */
    fun addRefreshable(newRefreshable: Refreshable) {
        playerService.addRefreshable(newRefreshable)
        gameService.addRefreshable(newRefreshable)

    }


}
