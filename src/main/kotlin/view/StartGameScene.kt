package view

import tools.aqua.bgw.components.uicomponents.Label
import tools.aqua.bgw.util.Font
import tools.aqua.bgw.core.MenuScene
import tools.aqua.bgw.components.uicomponents.Button
import tools.aqua.bgw.components.uicomponents.TextField
import tools.aqua.bgw.visual.ColorVisual
import java.awt.Color


/**
 * creates everything needed for the menuScene where players can enter their name
 */
class StartGameScene(private var playerCount : Int) : MenuScene (525, 680), Refreshable {

    // Player 1

     private val p1Label = Label(
        width = 100, height = 35,
        posX = 50, posY = 125,
        text = "Player 1:",
        font = Font(fontWeight = Font.FontWeight.BOLD)
    )

     val p1Input: TextField = TextField(
        width = 200, height = 35,
        posX = 150, posY = 125,
        text = listOf("John", "Arya", "Sansa", "Brandon", "Robb", "Rickon").random()
    ).apply {
        onKeyTyped = {
            startButton.isDisabled = lessThanTwoPlayers()
        }
    }

    // Player 2

    private val p2Label = Label(
        width = 100, height = 35,
        posX = 50, posY = 170,
        text = "Player 2:",
        font = Font(fontWeight = Font.FontWeight.BOLD)
    )
     val p2Input: TextField = TextField(
        width = 200, height = 35,
        posX = 150, posY = 170,
        text = listOf("Rhaenyra", "Daemon", "Viserys", "Alicent", "Otto", "Rhaenys").random()
    ).apply {
        onKeyTyped = {
            startButton.isDisabled = lessThanTwoPlayers()
        }
    }

    // Player 3

    private val p3Label = Label(
        width = 100, height = 35,
        posX = 50, posY = 215,
        text = "Player 3:",
        font = Font(fontWeight = Font.FontWeight.BOLD)
    )
     val p3Input: TextField = TextField(
        width = 200, height = 35,
        posX = 150, posY = 215,
        text = ""
    ).apply {
        onKeyTyped = {
            startButton.isDisabled = lessThanTwoPlayers()
        }
    }

    // Player 4

     private val p4Label = Label(
        width = 100, height = 35,
        posX = 50, posY = 260,
        text = "Player 4:",
        font = Font(fontWeight = Font.FontWeight.BOLD)
    )
     val p4Input: TextField = TextField(
        width = 200, height = 35,
        posX = 150, posY = 260,
        text = ""
    ).apply {
        onKeyTyped = {
            startButton.isDisabled = lessThanTwoPlayers()
        }
    }



    val quitButton = Button(
        width = 140, height = 35,
        posX = 275, posY = 575,
        text = "Back to Menu",
    ).apply {
        visual = ColorVisual(Color(255,0,0))
        font= Font(size = 15, color = Color.WHITE)
    }

     val startButton = Button(
        width = 140, height = 35,
        posX = 105, posY = 575,
        text = "Start"
    ).apply {
        visual = ColorVisual(Color(0,205,0))
         font= Font(size = 15, color = Color.WHITE)

    }


    /**
     * Checks if the user has entered less than
     * 2 player names in the available  fields
     */

    private fun lessThanTwoPlayers(): Boolean {
        return nonEmptyFieldTexts().size<2
    }

    /**
     * Returns a list of non-empty field texts with player names
     */
    private fun nonEmptyFieldTexts() : List<String> {
        var fields= listOf<TextField>()
        when(playerCount){
            2->  fields= listOf(p1Input, p2Input)
            3->  fields= listOf(p1Input, p2Input,p3Input)
            4->  fields= listOf(p1Input, p2Input,p3Input,p4Input)
        }
        val nonEmpty = mutableListOf<String>()

        for (field in fields) {
            if(field!=null){
                if (field.text.isNotBlank()){
                    nonEmpty.add(field.text.trim())
                }
            }
        }

        return nonEmpty.toList()
    }

    init {
        opacity = 0.9
        addComponents(
            p1Label, p1Input,
            p2Label, p2Input,
            startButton,quitButton
        )
        when(playerCount){
            3-> addComponents( p3Label, p3Input)
            4-> addComponents( p3Label, p3Input,p4Label,p4Input)
        }
    }

}
