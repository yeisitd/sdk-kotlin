package io.github.suitetecsa.sdk.access.network

import kotlin.test.Test
import kotlin.test.assertEquals

class AccessRouteTest {
    @Test
    fun `disconnect URL encodes query parameter values using UTF-8`() {
        val route = AccessRoute.Disconnect(
            username = "user name+tag",
            wlanUserIp = "192.168.1.10",
            csrfHw = "token&value",
            attributeUUID = "áé/uuid"
        )

        assertEquals(
            "https://secure.etecsa.net:8443//LoginServlet?username=user+name%2Btag" +
                "&wlanuserip=192.168.1.10&CSRFHW=token%26value&ATTRIBUTE_UUID=%C3%A1%C3%A9%2Fuuid",
            route.url
        )
    }
}
