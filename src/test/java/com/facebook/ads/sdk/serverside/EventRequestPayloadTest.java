/**
 * Copyright (c) 2015-present, Facebook, Inc. All rights reserved.
 *
 * <p>You are hereby granted a non-exclusive, worldwide, royalty-free license to use, copy, modify,
 * and distribute this software in source code or binary form for use in connection with the web
 * services and APIs provided by Facebook.
 *
 * <p>As with any software that integrates with the Facebook platform, your use of this software is
 * subject to the Facebook Developer Principles and Policies [http://developers.facebook.com/policy/].
 * This copyright notice shall be included in all copies or substantial portions of the software.
 *
 * <p>THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package com.facebook.ads.sdk.serverside;

import com.facebook.ads.sdk.APIContext;
import com.facebook.capi.sdk.model.PlainDataObject;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * The request context, its Preference and the ParamBuilder built from it are kept on
 * {@link Event} only to fill fields at send time. They must never be serialized into the
 * wire payload: the context carries the site's raw headers and cookies.
 */
public class EventRequestPayloadTest {

    private static final String SITE_COOKIE = "sessionid=SITE-SESSION-SECRET";

    private static Map<String, Object> mapCtx() {
        Map<String, Object> ctx = new HashMap<String, Object>();
        ctx.put("HTTP_HOST", "shop.example.com");
        ctx.put("HTTP_COOKIE", SITE_COOKIE + "; _fbp=fb.1.1700000000000.42");
        ctx.put("HTTP_AUTHORIZATION", "Bearer site-user-token");
        ctx.put("HTTP_REFERER", "https://shop.example.com/p");
        ctx.put("QUERY_STRING", "fbclid=CLICK123");
        ctx.put("REQUEST_URI", "/checkout?fbclid=CLICK123");
        ctx.put("HTTPS", "on");
        return ctx;
    }

    private static PlainDataObject plainCtx() {
        Map<String, List<String>> query = new HashMap<String, List<String>>();
        query.put("fbclid", Collections.singletonList("CLICK123"));
        Map<String, String> cookies = new HashMap<String, String>();
        cookies.put("sessionid", "SITE-SESSION-SECRET");
        return new PlainDataObject("shop.example.com", query, cookies,
            "https://shop.example.com/p", null, "203.0.113.9", "https", "/checkout?fbclid=CLICK123");
    }

    /** Servlet-shaped object (getHeader + getQueryString) whose fields Gson cannot walk. */
    public static class ServletShapedRequest {
        private final ReentrantLock lock = new ReentrantLock();
        private final ServletShapedRequest self = this;

        public String getHeader(String name) {
            return "Host".equals(name) ? "shop.example.com" : null;
        }

        public String getQueryString() {
            return "fbclid=CLICK123";
        }
    }

    private static Event event() {
        return new Event()
            .eventName("Purchase")
            .eventTime(1700000000L)
            .eventId("evt-1")
            .actionSource(ActionSource.website)
            .userData(new UserData().email("joe@example.com").clientIpAddress("203.0.113.9"))
            .customData(new CustomData().currency("usd").value(12.5f));
    }

    private static String payload(Event event) {
        EventRequest request = new EventRequest("123", new APIContext("token", null, null, false));
        request.addDataItem(event);
        String payload = request.getSerializedPayload();
        // execute() / executeAsync() serialize the same list with the same Gson.
        assertEquals(payload, EventRequest.getGson().toJson(request.getData()));
        return payload;
    }

    private static void assertNoContextInPayload(String payload) {
        assertFalse(payload, payload.contains("requestContext"));
        assertFalse(payload, payload.contains("paramBuilder"));
        assertFalse(payload, payload.contains("preference"));
        assertFalse(payload, payload.contains("SITE-SESSION-SECRET"));
        assertFalse(payload, payload.contains("site-user-token"));
    }

    @Test
    public void testMapContextIsNotSerialized() {
        String payload = payload(event().setRequestContext(mapCtx()));
        assertNoContextInPayload(payload);
        assertTrue(payload, payload.contains("\"fbp\":\"fb.1.1700000000000.42."));
    }

    @Test
    public void testPlainDataObjectContextIsNotSerialized() {
        String payload = payload(event().setRequestContext(plainCtx()));
        assertNoContextInPayload(payload);
        assertTrue(payload, payload.contains("\"fbc\":\"fb.1."));
    }

    @Test
    public void testServletShapedContextSerializes() {
        // Before: Gson walked the request object and threw (cycle / JDK module access),
        // so execute() failed for every event with such a context.
        String payload = payload(event().setRequestContext(new ServletShapedRequest()));
        assertNoContextInPayload(payload);
        assertTrue(payload, payload.contains("\"fbc\":\"fb.1."));
    }

    @Test
    public void testOnlyContextFieldsAreDropped() {
        for (Object ctx : Arrays.<Object>asList(mapCtx(), plainCtx())) {
            Event withCtx = event().setRequestContext(ctx);
            String actual = payload(withCtx);

            // Same event with the ParamBuilder-filled values set by hand and no context.
            Event plain = event()
                .eventSourceUrl(withCtx.getEventSourceUrl())
                .referrerUrl(withCtx.getReferrerUrl());
            plain.getUserData().fbc(withCtx.getUserData().getFbc()).fbp(withCtx.getUserData().getFbp());
            assertEquals(payload(plain), actual);
        }
    }
}
