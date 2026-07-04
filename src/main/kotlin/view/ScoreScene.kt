package view

import entity.Player
import service.RootService
import tools.aqua.bgw.components.uicomponents.Button
import tools.aqua.bgw.components.uicomponents.Label
import tools.aqua.bgw.core.MenuScene
import tools.aqua.bgw.util.Font
import tools.aqua.bgw.visual.ColorVisual
import java.awt.Color
/**
 * menu scene that shows the score list and the winning player/s when the game ends
 */

class ScoreScene (private val rootService: RootService) : MenuScene(525, 680), Refreshable {

    private val p1Score = Label(width = 300, height = 35, posX = 55, posY = 225,
        font = Font(fontWeight = Font.FontWeight.BOLD))
    private val p2Score = Label(width = 300, height = 35, posX = 55, posY = 270,
        font = Font(fontWeight = Font.FontWeight.BOLD))
     val p3Score = Label(width = 300, height = 35, posX = 55, posY = 315,
        font = Font(fontWeight = Font.FontWeight.BOLD))
     val p4Score = Label(width = 300, height = 35, posX = 55, posY = 360,
        font = Font(fontWeight = Font.FontWeight.BOLD))

    private val gameResult = Label(width = 350, height = 60, posX = 65, posY =150,
        font = Font(size = 18, fontWeight = Font.FontWeight.BOLD))

    val quitButton = Button(
        width = 140, height = 35,
        posX = 275, posY = 575,
        text = "Quit",
    ).apply {
        visual = ColorVisual(Color(255,0,0))
        font= Font(size = 15, color = Color.WHITE)
    }

    val newGameButton = Button(
        width = 140, height = 35,
        posX = 105, posY = 575,
        text = "New Game"
    ).apply {
        visual = ColorVisual(Color(0,205,0))
        font= Font(size = 15, color = Color.WHITE)

    }



    private fun scoreString(player : Player): String {
        return "${player.name} : ${player.points} points."
    }

    override fun refreshAfterGameOver() {
        val game = rootService.currentGame

        p1Score.text = scoreString(game.players[0])
        p2Score.text = scoreString(game.players[1])
        if (game.players.size >= 3)
            p3Score.text = scoreString(game.players[2])
        if (game.players.size == 4)
            p4Score.text = scoreString(game.players[3])

        val winners = mutableListOf(game.players[0].name)
        for (i in 1 until game.players.size) {
            if (game.players[i].points == game.players[0].points)
                winners.add(game.players[i].name)
            else break
        }

        var winnerString = winners[0]
        for (i in 1 until winners.size) {
            winnerString += if (i < winners.size - 1)
                ", ${winners[i]}" else " and ${winners[i]}"
        }

        gameResult.text = when {
            winners.size > 1 -> "Congrats $winnerString \n             You Won!"
            else -> "Congrats $winnerString You Won!"
        }

    }
    init {
        opacity = 0.9
        addComponents( p1Score, p2Score, p3Score, p4Score,
            gameResult,  quitButton, newGameButton)
    }

}