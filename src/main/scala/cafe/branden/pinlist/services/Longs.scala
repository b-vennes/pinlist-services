package cafe.branden.pinlist.services

object Longs:
  @inline
  def toJava(long: scala.Long): java.lang.Long = long
