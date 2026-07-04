package view

import tools.aqua.bgw.components.uicomponents.Button
import tools.aqua.bgw.components.uicomponents.Label
import tools.aqua.bgw.core.MenuScene
import tools.aqua.bgw.util.Font
import tools.aqua.bgw.visual.ColorVisual
import java.awt.Color
/**
 * [MenuScene] that is used for starting a new game. It is displayed directly at program start or reached
 * when "new game" is clicked after the game is done. Selecting the amount of players leads to the
 * corresponding Player Menu Scene. There is also a [quitButton] to end the program.
 */
class PlayerAmountScene : MenuScene(525, 680), Refreshable {

    private val welcomeLabel = Label(
        width = 300
        , height = 200, posX = 112.5, posY = 135,
        text = "Welcome to Swim!",
        font = Font(size = 30)
    )

    private val selectNumberLabel = Label(
        width = 300, height = 200, posX = 112.5, posY = 200,
        text = "  Select number of\n players to start the\n          game:",
        font = Font(size = 22)
    )

    val p2Button = Button(
        width = 125, height = 150,
        posX = 37.5, posY = 400,
        text = "2",
        font = Font(size=35)
    ).apply {
        visual = ColorVisual(Color(140, 140, 140))
    }
    val p3Button = Button(
        width = 125, height = 150,
        posX = 200, posY = 400,
        text = "3",
        font = Font(size=35)
    ).apply {
        visual = ColorVisual(Color(140, 140, 140))
    }
    val p4Button = Button(
        width = 125, height = 150,
        posX = 362.5, posY = 400,
        text = "4",
        font = Font(size=35)
    ).apply {
        visual = ColorVisual(Color(140, 140, 140))
    }

     val quitButton = Button(
        width = 140, height = 35,
        posX = 192.5, posY = 575,
        text = "Quit"
    ).apply {
        visual = ColorVisual(Color(255,0,0))
    }

    init {
        opacity = 0.9
        addComponents(

            welcomeLabel,selectNumberLabel,
            quitButton, p2Button,
            p3Button,p4Button,
        )
    }
}