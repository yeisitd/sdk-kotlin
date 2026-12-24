package io.github.suitetecsa.sdk.access.scraper

import io.github.suitetecsa.sdk.access.model.LastConnection
import io.github.suitetecsa.sdk.network.HttpResponse
import kotlin.test.Test
import kotlin.test.assertEquals

class ConnectionInfoParserImplTest {
    private val parser = ConnectionInfoParser.Builder().build()

    @Test
    fun `parse connection information ignores incomplete history rows`() {
        val response = HttpResponse(
            """
            <html><body>
              <table id="sessioninfo"><tbody></tbody></table>
              <table id="sesiontraza">
                <tbody>
                  <tr><td>incomplete</td></tr>
                  <tr><td>from-value</td><td>to-value</td><td>duration-value</td></tr>
                </tbody>
              </table>
            </body></html>
            """.trimIndent().toByteArray()
        )

        val result = parser.parseConnectInformation(response)

        assertEquals(
            listOf(LastConnection("from-value", "duration-value", "to-value")),
            result.lastConnections
        )
    }

    @Test
    fun `parse connection information handles empty history table`() {
        val response = HttpResponse(
            """
            <html><body>
              <table id="sessioninfo"><tbody></tbody></table>
              <table id="sesiontraza"><tbody></tbody></table>
            </body></html>
            """.trimIndent().toByteArray()
        )

        val result = parser.parseConnectInformation(response)

        assertEquals(emptyList(), result.lastConnections)
    }
}
