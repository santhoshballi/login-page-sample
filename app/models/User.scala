package models

import play.api.libs.json._


case class User(id:Long, username:String , password:String, email:String)

case class LoginRequest(username:String , password:String)
case class SignUpRequest(username:String , password:String , email:String)

object JSONFormats {
  implicit val userFormat: OFormat[User] = Json.format[User]
  implicit val signupFormat:OFormat[SignUpRequest] = Json.format[SignUpRequest]
  implicit val loginFormat:OFormat[LoginRequest] = Json.format[LoginRequest]
}

object User {
  implicit val userFormat: OFormat[User] = Json.format[User]
}