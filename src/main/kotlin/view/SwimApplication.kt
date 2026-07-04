package view

import service.RootService
import tools.aqua.bgw.core.BoardGameApplication

/**
 * manages the application and starts game scenes
 */


class SwimApplication:  BoardGameApplication("Schwimmen"), Refreshable {

    private val rootService = RootService()


    private val scoreScene = ScoreScene(rootService).apply {
        newGameButton.onMouseClicked = {
            this@SwimApplication.showMenuScene(playerAmountScene)
        }
        quitButton.onMouseClicked = {
            exit()
        }
    }

    private val playerAmountScene = PlayerAmountScene().apply {
        p2Button.onMouseClicked = {
           toStartNew(2)
        }

        p3Button.onMouseClicked = {
            toStartNew(3)
        }

        p4Button.onMouseClicked = {
            toStartNew(4)
        }

        quitButton.onMouseClicked = {
            exit()
        }
    }


    private var gameScene = GameScene(rootService, 2)


    private fun toStartNew(c :Int ){
        val startScene= StartGameScene(c).apply {
            quitButton.onMouseClicked={
                this@SwimApplication.showMenuScene(playerAmountScene)
            }
                    startButton.onMouseClicked={
                    gameScene = GameScene(rootService, c)
                    rootService.addRefreshable(gameScene)
                    gameScene.plCurrentLabel.text = p1Input.text
                    when(c){
                        2->{
                            val playerList: List<String> = listOf(p1Input.text, p2Input.text)
                            rootService.gameService.startGame(playerList)
                            gameScene.plTopLabel.text = p2Input.text
                        }
                        3->{
                            val playerList: List<String> = listOf(p1Input.text, p2Input.text,p3Input.text)
                            rootService.gameService.startGame(playerList)
                            gameScene.plRightLabel.text = p2Input.text
                            gameScene.plLeftLabel.text = p3Input.text
                        }
                        4->{
                            val playerList: List<String> = listOf(p1Input.text, p2Input.text,p3Input.text,p4Input.text)
                            rootService.gameService.startGame(playerList)
                            gameScene.plRightLabel.text = p2Input.text
                            gameScene.plTopLabel.text = p3Input.text
                            gameScene.plLeftLabel.text = p4Input.text
                        }
                    }
                gameScene.initializePlayerHands()
                gameScene.refreshMiddleCards()
                startGame(gameScene)
            }
        }
        this.showMenuScene(startScene)
    }
    /**
     * starts the gameScene
     */

    private fun startGame(gameScene: GameScene){
        this.showGameScene(gameScene)

        gameScene.swapAllButton.onMouseClicked = {
            rootService.playerService.swapAllCards(rootService.currentGame.currentPlayer)
        }

        gameScene.passButton.onMouseClicked = { rootService.playerService.pass() }

        gameScene.knockButton.onMouseClicked = {
            rootService.playerService.knock(rootService.currentGame.currentPlayer)
            gameScene.turnOffButton(gameScene.knockButton)
        }
    }

    override fun refreshAfterStartNewGame() {
        this.hideMenuScene()
    }

    override fun refreshAfterGameOver() {
        this.showMenuScene(scoreScene)
        gameScene.turnOnButton(gameScene.knockButton)
        scoreScene.p3Score.text=""
        scoreScene.p4Score.text=""
    }

    /**
     * initializes the game
     */
    init {
        rootService.addRefreshable(this)
        rootService.addRefreshable(playerAmountScene)
        rootService.addRefreshable(gameScene)
        rootService.addRefreshable(scoreScene)

        this.showGameScene(gameScene)
        this.showMenuScene(playerAmountScene, 0)

    }


}