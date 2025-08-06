package controllers

import javax.inject.*
import play.api.mvc.*
import play.api.libs.json.*
import utils.JwtUtil._

import scala.concurrent.{ExecutionContext, Future}
import repository.UserRepository
import models.{LoginRequest, SignUpRequest, User}
import models.JSONFormats.*
import utils.{JwtUtil, PasswordUtil}
import utils.PasswordUtil.*

@Singleton
class AuthController @Inject()(cc: ControllerComponents, userRepo: UserRepository)(implicit ec: ExecutionContext)
  extends AbstractController(cc) {

  def signup = Action(parse.json).async { request =>
    request.body.validate[SignUpRequest].fold(
      errors => Future.successful(BadRequest(Json.obj("error" -> JsError.toJson(errors)))),
      signup => {
        val hashed = hashPassword(signup.password)
        val user = User(0, signup.username, signup.password, signup.email)
        userRepo.findByUsername(user.username).flatMap {
          case Some(_) => Future.successful(Conflict(Json.obj("error" -> "Username already exists")))
          case None =>
            userRepo.create(user).map { created =>
              Ok(Json.obj("message" -> s"User ${created.username} registered successfully"))
            }
        }
      }
    )
  }

  def login = Action(parse.json).async { request =>
    request.body.validate[LoginRequest].fold(
      errors => Future.successful(BadRequest(Json.obj("error" -> JsError.toJson(errors)))),
      login => {
        userRepo.findByUsername(login.username).map {
          case Some(user) if checkPassword(login.password, user.password) =>
            val token = createToken(user.username)
            Ok(Json.obj("message" -> s"Welcome ${user.username}"))
          case _ =>
            Unauthorized(Json.obj("error" -> "Invalid credentials"))
        }
      }
    )
  }

  def protectedRoute: Action[AnyContent] = Action { request =>
    request.headers.get("Authorization") match {
      case Some(token) if JwtUtil.validateToken(token.replace("Bearer ", "")) =>
        Ok(Json.obj("status" -> "success", "message" -> "Access granted to protected route"))

      case _ =>
        Unauthorized(Json.obj("error" -> "Invalid or missing token"))
    }
  }

}

