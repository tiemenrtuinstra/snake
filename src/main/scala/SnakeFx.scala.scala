
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.scene.Scene
import scalafx.scene.paint.Color.{White, Green}
import scalafx.scene.shape.Rectangle

object SnakeFx extends JFXApp3:
  override def start(): Unit =
    stage = new PrimaryStage {
      title = "Snake"
      width = 600
      height = 600
      scene = new Scene {
        fill = White
        content = new Rectangle {
          x = 50
          y = 75
          width = 25
          height = 25
          fill = Green
        }
      }
    }