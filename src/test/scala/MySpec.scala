import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class MySpec extends AnyFlatSpec with Matchers {

  behavior of "this test"

  it should "test something" in {
    assert(Set.empty.isEmpty)
    val one = 1
    one should be(1)
  }
}