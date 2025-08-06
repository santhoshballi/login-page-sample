package utils


import pdi.jwt._
import java.time._
import java.time.Instant
import java.time.temporal.ChronoUnit
import scala.util.{Try,Success,Failure}

object JwtUtil {
  private val secretKey = "your_secret_key"
  private val algo = JwtAlgorithm.HS256

  def createToken(username:String):String ={
    val claim = JwtClaim(
      subject = Some(username),
      issuedAt = Some(Instant.now.plus(1,ChronoUnit.HOURS).getEpochSecond)
    )
    Jwt.encode(claim,secretKey,algo)
  }

  def validateToken(token:String): Boolean = {
    Jwt.isValid(token,secretKey,Seq(algo))
  }
  def decodeUsername(token:String):Option[String] = {
    Jwt.decode(token,secretKey,Seq(algo)).toOption.flatMap(_.subject)
  }

}
