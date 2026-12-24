package io.github.suitetecsa.sdk.access.scraper

import io.github.suitetecsa.sdk.network.HttpResponse
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FormParserImplTest {
    private val parser = FormParser.Builder().build()

    @Test
    fun `parse login form extracts action and named input values`() {
        val response = HttpResponse(
            """
            <html><body>
              <form class="form" action="/login">
                <input name="username" value="test-user">
                <input name="CSRFHW" value="csrf-token">
                <input value="ignored">
              </form>
            </body></html>
            """.trimIndent().toByteArray()
        )

        val result = parser.parseLoginForm(response)

        assertEquals("/login", result.key)
        assertEquals(
            mapOf("username" to "test-user", "CSRFHW" to "csrf-token"),
            result.value
        )
    }

    @Test
    fun `parse login form reports missing expected form`() {
        val response = HttpResponse("<html><body>No login form</body></html>".toByteArray())

        val exception = assertFailsWith<IllegalStateException> {
            parser.parseLoginForm(response)
        }

        assertEquals("The response does not contain the expected login form.", exception.message)
    }

    @Test
    fun `parse action form reports missing action form`() {
        val response = HttpResponse("<html><body><form>No action</form></body></html>".toByteArray())

        val exception = assertFailsWith<IllegalStateException> {
            parser.parseActionForm(response)
        }

        assertEquals(
            "The response does not contain a form with an action attribute.",
            exception.message
        )
    }
}
