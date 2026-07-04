package view

import entity.CardSuit
import entity.CardValue
import service.CardImageLoader
import service.RootService
import tools.aqua.bgw.animation.FlipAnimation
import tools.aqua.bgw.components.container.LinearLayout
import tools.aqua.bgw.components.gamecomponentviews.CardView
import tools.aqua.bgw.components.uicomponents.Button
import tools.aqua.bgw.components.uicomponents.Label
import tools.aqua.bgw.core.Alignment
import tools.aqua.bgw.core.BoardGameScene
import tools.aqua.bgw.util.Font
import tools.aqua.bgw.visual.ColorVisual
import tools.aqua.bgw.visual.ImageVisual
import java.awt.Color
/**
 * this class creates all the visual objects needed for playing the game,
 * and it's associated functions including
 * Refreshables
 */

class GameScene(private val rootService: RootService, private val playerCount: Int) :
    BoardGameScene(1920, 1080, background = ColorVisual(0, 100, 0)), Refreshable {

    private val cardImageLoader = CardImageLoader()

    private val drawStack: CardView = CardView(
        height = 0,
        width = 0,
        posX = 905,
        posY = 280,
        back = ImageVisual(cardImageLoader.backImage),
        front = ImageVisual(
           cardImageLoader.frontImageFor(
               CardSuit.DIAMONDS,
               CardValue.ACE
           )
           )
    )

    private var openCards: LinearLayout<CardView> = LinearLayout(
        height = 190,
        width = 300,
        posX = 810,
        posY = 500,
        spacing = -30,
        alignment = Alignment.BOTTOM_CENTER,
        visual = ColorVisual(0, 100, 0)
    )

    private var currentPlayerCards: LinearLayout<CardView> = LinearLayout(
        height = 190,
        width = 750,
        posX = 585,
        posY = 740,
        spacing = -20,
        alignment = Alignment.BOTTOM_CENTER,
        visual = ColorVisual(0, 100, 0)
    )


    var plCurrentLabel = Label(
        width = 100, height = 35,
        posX = 600, posY = 740,
        text = ""
    ).apply {
        font = Font(size = 20, color = Color.WHITE)
    }
    private var playerTopCards: LinearLayout<CardView> = LinearLayout<CardView>(
        height = 190,
        width = 750,
        posX = 585,
        posY = 40,
        spacing = -30,
        alignment = Alignment.TOP_CENTER,
        visual = ColorVisual(0, 100, 0)
    ).apply {
        rotation = 180.0
    }

    var plTopLabel = Label(
        width = 100, height = 35,
        posX = 1235,
        posY = 180,
        text = ""
    ).apply {
        font = Font(size = 20, color = Color.WHITE)
    }

    private var playerLeftHand: LinearLayout<CardView> = LinearLayout<CardView>(
        height = 190,
        width = 750,
        posX = -200,
        posY = 420,
        spacing = -30,
        alignment = Alignment.CENTER,
        visual = ColorVisual(0, 100, 0)
    ).apply {
        rotation = 90.0
    }

    var plLeftLabel = Label(
        width = 100, height = 35,
        posX = 150,
        posY = 260,
        text = ""
    ).apply {
        font = Font(size = 20, color = Color.WHITE)
    }

    private var playerRightHand: LinearLayout<CardView> = LinearLayout<CardView>(
        height = 190,
        width = 750,
        posX = 1320,
        posY = 420,
        spacing = -30,
        alignment = Alignment.CENTER,
        visual = ColorVisual(0, 100, 0)
    ).apply {
        rotation = 270.0
    }

    var plRightLabel = Label(
        width = 100, height = 35,
        posX = 1630,
        posY = 745,
        text = ""
    ).apply {
        font = Font(size = 20, color = Color.WHITE)
    }


    var passButton = Button(
        posX = 485,
        posY = 970,
        width = 200,
        height = 50,
        text = "Pass",
    ).apply {
        visual = ColorVisual(Color(0, 205, 0))

        turnOnButton(this)
    }

    var knockButton = Button(
        posX = 735,
        posY = 970,
        width = 200,
        height = 50,
        text = "Knock",
    ).apply {
        visual = ColorVisual(Color(0, 205, 0))
        font = Font(size = 15, color = Color.WHITE)

    }

    private var swapOneButton = Button(
        posX = 985,
        posY = 970,
        width = 200,
        height = 50,
        text = "Swap One",
    ).apply {
        visual = ColorVisual(Color(0, 205, 0))
        onMouseClicked = {
            rootService.let { rs ->

                var playerCardToSwapIndex: Int
                var playerCardToSwap = rs.currentGame.currentPlayer.cards[0]

                val currentPlayer = rs.currentGame.currentPlayer
                val playerCards = listOf(
                    currentPlayerCards.components[0],
                    currentPlayerCards.components[1],
                    currentPlayerCards.components[2]
                )
                val middleCards = listOf(openCards.components[0], openCards.components[1], openCards.components[2])

                for (card in playerCards) {
                    card.onMouseClicked = {
                        card.reposition(card.posX, card.posY - 30)
                        playerCardToSwapIndex = playerCards.indexOf(card)
                        playerCardToSwap = rs.currentGame.currentPlayer.cards[playerCardToSwapIndex]

                        for (i in 0..2) {
                            playerCards[i].isDisabled = true
                            middleCards[i].isDisabled = false
                        }
                    }
                }
                for (card in middleCards) {
                    card.onMouseClicked = {
                        val middleCardToSwapIndex = middleCards.indexOf(card)
                        val middleCardToSwap = rs.currentGame.tableCards[middleCardToSwapIndex]
                        for (otherCard in middleCards) {
                            otherCard.isDisabled = true
                        }
                        rs.playerService.swapOneCard(currentPlayer, playerCardToSwap, middleCardToSwap)
                    }
                }
                turnOffButton(passButton)
                turnOffButton(knockButton)
                turnOffButton(this)
                turnOffButton(swapAllButton)
                openCards.components[0].isDisabled = true
                openCards.components[1].isDisabled = true
                openCards.components[2].isDisabled = true

                for (card in playerCards) {
                    card.isDisabled = false
                }
            }
        }
        turnOnButton(this)
    }

    var swapAllButton = Button(
        posX = 1235,
        posY = 970,
        width = 200,
        height = 50,
        text = "Swap All",
    ).apply {
        visual = ColorVisual(Color(0, 205, 0))

        turnOnButton(this)
    }

    /**
     * turns off the given Button
     */
    fun turnOffButton(button: Button) {
        button.isDisabled = true
        button.visual = ColorVisual(Color(190, 190, 190))
    }
    /**
     * turns on  the given Button
     */
    fun turnOnButton(button: Button) {
        button.isDisabled = false
        button.visual = ColorVisual(Color(0, 205, 0))
        button.apply { font = Font(size = 15, color = Color.WHITE) }
    }

    /**
     * initializes the PlayerHandCards visuals
     */
    fun initializePlayerHands() {
        val game = rootService.currentGame
        val currentPlayerIndex = game.players.indexOf(game.currentPlayer)
        currentPlayerCards.removeAll(currentPlayerCards.components)
        playerLeftHand.removeAll(playerLeftHand.components)
        playerRightHand.removeAll(playerRightHand.components)
        playerTopCards.removeAll(playerTopCards.components)
        for (i in 0 until game.players.size) {
            for (j in 0..2) {
                val frontVisual = ImageVisual(
                    cardImageLoader.frontImageFor(
                        game.players[i].cards[j].suit,
                        game.players[i].cards[j].value
                    )
                )
                val backVisual = ImageVisual(cardImageLoader.backImage)

                val cardView = CardView(0, 0, 130, 200, frontVisual, backVisual)
                if (i == currentPlayerIndex) {
                    cardView.flip()
                    currentPlayerCards.add(cardView)
                } else if (i == (currentPlayerIndex + 1) % game.players.size && playerCount > 2) {
                    playerRightHand.add(cardView)
                } else if (i == (currentPlayerIndex + 2) % game.players.size && playerCount > 3) {
                    playerTopCards.add(cardView)
                } else if (playerCount > 2) {
                    playerLeftHand.add(cardView)
                } else {
                    playerTopCards.add(cardView)
                }
            }
        }
    }

    /**
     * refreshes the tableCard visuals
     */

    fun refreshMiddleCards () {
        val tableCards = rootService.currentGame.tableCards
        openCards.removeAll(openCards.components)


        val middleCard0 = CardView(
            height = 200, width = 130,
            front = ImageVisual(cardImageLoader.frontImageFor(tableCards[0].suit, tableCards[0].value)),
            back = ImageVisual(cardImageLoader.backImage),
        )

        val middleCard1 = CardView(
            height = 200, width = 130,
            front = ImageVisual(cardImageLoader.frontImageFor(tableCards[1].suit, tableCards[1].value)),
            back = ImageVisual(cardImageLoader.backImage),
        )

        val middleCard2 = CardView(
            height = 200, width = 130,
            front = ImageVisual(cardImageLoader.frontImageFor(tableCards[2].suit, tableCards[2].value)),
            back = ImageVisual(cardImageLoader.backImage),
        )
        openCards.addAll(middleCard0,middleCard1,middleCard2)
        openCards.components[0].flip()
        openCards.components[1].flip()
        openCards.components[2].flip()
    }

    /**
     * refreshes the tableCards after being swapped
     */
    override fun refreshAfterCardSwap() {
        refreshMiddleCards()
        turnOnButton(swapOneButton)
        turnOnButton(swapAllButton)
        turnOnButton(passButton)
        turnOnButton(knockButton)
    }

    /**
     * refreshes the tableCards and drawStack after new ones were drawn
     */
    override fun refreshAfterNewTableCards() {
        refreshMiddleCards()
    }

    /**
     * changes the objects so that player 2's cards and name are on the lower side now and flipped
     */
    override fun refreshAfterTurnSwap() {
        when (playerCount) {
            2 -> {
                val temp = plCurrentLabel.text
                plCurrentLabel.text = plTopLabel.text
                plTopLabel.text = temp

            }
            3 -> {
                val temp = plCurrentLabel.text
                plCurrentLabel.text = plRightLabel.text
                plRightLabel.text = plLeftLabel.text
                plLeftLabel.text = temp
            }
            4 -> {
                val temp = plCurrentLabel.text
                plCurrentLabel.text = plRightLabel.text
                plRightLabel.text = plTopLabel.text
                plTopLabel.text = plLeftLabel.text
                plLeftLabel.text = temp
            }
        }

        initializePlayerHands()
        for (i in 0 until currentPlayerCards.components.size) {
            playAnimation(
                FlipAnimation(
                    gameComponentView = currentPlayerCards.components[i],
                    fromVisual = currentPlayerCards.components[i].backVisual,
                    toVisual = currentPlayerCards.components[i].frontVisual,
                    duration = 270
                )
            )
        }
    }

    init {
        addComponents(
            currentPlayerCards, swapOneButton,
            swapAllButton, passButton,
            knockButton, openCards,
            plCurrentLabel, drawStack

        )
        when (playerCount) {
            2 -> {
                addComponents(
                    playerTopCards, plTopLabel
                )
            }
            3 -> {
                addComponents(
                    playerLeftHand, playerRightHand,
                    plLeftLabel, plRightLabel
                )
            }
            4 -> {
                addComponents(
                    playerLeftHand, playerRightHand,
                    plLeftLabel, plRightLabel,
                    playerTopCards, plTopLabel
                )
            }
        }


    }


}