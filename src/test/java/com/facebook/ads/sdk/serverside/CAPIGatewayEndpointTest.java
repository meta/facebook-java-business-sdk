/**
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 * All rights reserved.
 * This source code is licensed under the license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.facebook.ads.sdk.serverside;

import com.facebook.ads.sdk.APIContext;
import com.facebook.ads.sdk.APIException;
import org.junit.Rule;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.rules.ExpectedException;
import static org.mockito.Mockito.mock;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

public class CAPIGatewayEndpointTest {
    @Rule
    public final ExpectedException thrown = ExpectedException.none();

    @Test
    public void BuildersAndGettersTest() {
        final CAPIGatewayEndpoint capigIngressRequest = new CAPIGatewayEndpoint("https://example.com", "ACCESS_KEY");
        assertEquals(capigIngressRequest.getEndpoint(), "https://example.com");
        assertFalse(capigIngressRequest.isSendToEndpointOnly());
        capigIngressRequest.setSendToEndpointOnly(true);
        assertTrue(capigIngressRequest.isSendToEndpointOnly());
    }

    @Test
    public void invalidURLTest() {
        thrown.expect(InvalidParameterException.class);
        new CAPIGatewayEndpoint("badDomain", "ACCESS_KEY");
        thrown.expectMessage("URL is in invalid format");
    }

    @Test
    public void filterAllEvents() throws APIException.FailedRequestException {
        final CustomEndpointRequest.Filter filterAllEvents = a -> false;
        final CAPIGatewayEndpoint capigIngressRequest = new CAPIGatewayEndpoint("https://capig-instance.com", "ACCESS_KEY");
        capigIngressRequest.setFilter(filterAllEvents);
        final List<Event> events = new ArrayList();
        final Event event1 = new Event();
        event1.setEventId("1");
        final Event event2 = new Event();
        event2.setEventId("2");
        events.add(event1);
        events.add(event2);
        final CustomEndpointResponse response = capigIngressRequest.sendEvent(mock(APIContext.class), "pixelId", events);
        assertEquals(response.message, "No events to send");
        assertEquals(response.responseCode, null);
    }

    @Test
    public void NormalizeGatewayPostalCodeTest() throws Exception {
        CAPIGatewayEndpoint endpoint =
                new CAPIGatewayEndpoint("https://example.com", "ACCESS_KEY");

        UserData userData = new UserData()
                .countryCode("jp")
                .zipcode("100-0001");

        Event event = new Event().userData(userData);

        java.lang.reflect.Method method =
                CAPIGatewayEndpoint.class.getDeclaredMethod(
                        "createRequest", List.class, String.class);

        method.setAccessible(true);

        okhttp3.Request request = (okhttp3.Request) method.invoke(
                endpoint,
                java.util.Collections.singletonList(event),
                "pixelId");

        okio.Buffer buffer = new okio.Buffer();
        request.body().writeTo(buffer);

        String actual = com.google.gson.JsonParser
                .parseString(buffer.readUtf8())
                .getAsJsonObject()
                .getAsJsonArray("data")
                .get(0)
                .getAsJsonObject()
                .getAsJsonObject("user_data")
                .getAsJsonArray("zp")
                .get(0)
                .getAsString();

        assertEquals(
                com.facebook.ads.utils.ServerSideApiUtil.hash("1000001"),
                actual);
    }

}
