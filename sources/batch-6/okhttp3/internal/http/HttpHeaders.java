package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.c;
import okio.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class HttpHeaders {
    private static final f QUOTED_STRING_DELIMITERS = f.l("\"\\");
    private static final f TOKEN_DELIMITERS = f.l("\t ,=");

    public static long contentLength(Response response) {
        return contentLength(response.headers());
    }

    public static boolean hasVaryAll(Response response) {
        return hasVaryAll(response.headers());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0088 */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:61:0x007d */
    private static void parseChallengeHeader(List<Challenge> list, c cVar) {
        String token;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipWhitespaceAndCommas(cVar);
                    token2 = readToken(cVar);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipWhitespaceAndCommas = skipWhitespaceAndCommas(cVar);
                String token3 = readToken(cVar);
                if (token3 == null) {
                    if (cVar.t()) {
                        list.add(new Challenge(token2, (Map<String, String>) Collections.emptyMap()));
                        return;
                    }
                    return;
                }
                int iSkipAll = skipAll(cVar, (byte) 61);
                boolean zSkipWhitespaceAndCommas2 = skipWhitespaceAndCommas(cVar);
                if (zSkipWhitespaceAndCommas || !(zSkipWhitespaceAndCommas2 || cVar.t())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + skipAll(cVar, (byte) 61);
                    while (true) {
                        if (token3 == null) {
                            token3 = readToken(cVar);
                            if (skipWhitespaceAndCommas(cVar)) {
                                break;
                            }
                            iSkipAll2 = skipAll(cVar, (byte) 61);
                            if (iSkipAll2 == 0) {
                                break;
                            }
                            if (iSkipAll2 <= 1 || skipWhitespaceAndCommas(cVar)) {
                                return;
                            }
                            if (cVar.t() && cVar.j(0L) == 34) {
                                token = readQuotedString(cVar);
                            } else {
                                token = readToken(cVar);
                            }
                            if (token != null || ((String) linkedHashMap.put(token3, token)) != null) {
                                return;
                            }
                            if (skipWhitespaceAndCommas(cVar) && !cVar.t()) {
                                return;
                            } else {
                                token3 = null;
                            }
                        } else {
                            if (iSkipAll2 == 0) {
                                break;
                                break;
                            }
                            if (iSkipAll2 <= 1) {
                                return;
                            }
                            if (cVar.t()) {
                                token = readToken(cVar);
                            } else {
                                token = readToken(cVar);
                            }
                            if (token != null) {
                                return;
                            }
                            if (skipWhitespaceAndCommas(cVar)) {
                            }
                            token3 = null;
                        }
                    }
                    list.add(new Challenge(token2, linkedHashMap));
                    token2 = token3;
                } else {
                    list.add(new Challenge(token2, (Map<String, String>) Collections.singletonMap(null, token3 + repeat('=', iSkipAll))));
                }
            }
        }
    }

    private static int skipAll(c cVar, byte b) {
        int i = 0;
        while (!cVar.t() && cVar.j(0L) == b) {
            i++;
            cVar.readByte();
        }
        return i;
    }

    private static boolean skipWhitespaceAndCommas(c cVar) {
        boolean z = false;
        while (!cVar.t()) {
            byte bJ = cVar.j(0L);
            if (bJ != 44) {
                if (bJ != 32 && bJ != 9) {
                    break;
                }
                cVar.readByte();
            } else {
                cVar.readByte();
                z = true;
            }
        }
        return z;
    }

    private static Set<String> varyFields(Response response) {
        return varyFields(response.headers());
    }

    public static Headers varyHeaders(Response response) {
        return varyHeaders(response.networkResponse().request().headers(), response.headers());
    }

    public static long contentLength(Headers headers) {
        return stringToLong(headers.get("Content-Length"));
    }

    public static boolean hasVaryAll(Headers headers) {
        return varyFields(headers).contains("*");
    }

    public static List<Challenge> parseChallenges(Headers headers, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < headers.size(); i++) {
            if (str.equalsIgnoreCase(headers.name(i))) {
                parseChallengeHeader(arrayList, new c().G(headers.value(i)));
            }
        }
        return arrayList;
    }

    private static String readToken(c cVar) {
        try {
            long jQ = cVar.q(TOKEN_DELIMITERS);
            if (jQ == -1) {
                jQ = cVar.m0();
            }
            if (jQ != 0) {
                return cVar.j0(jQ);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static void receiveHeaders(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.parseAll(httpUrl, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(httpUrl, all);
    }

    private static String repeat(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    private static long stringToLong(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Set<String> varyFields(Headers headers) {
        Set<String> setEmptySet = Collections.emptySet();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(headers.name(i))) {
                String strValue = headers.value(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strValue.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    private HttpHeaders() {
    }

    public static boolean hasBody(Response response) {
        if (response.request().method().equals("HEAD")) {
            return false;
        }
        int iCode = response.code();
        if (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && contentLength(response) == -1 && !"chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            return false;
        }
        return true;
    }

    public static int parseSeconds(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private static String readQuotedString(c cVar) {
        if (cVar.readByte() == 34) {
            c cVar2 = new c();
            while (true) {
                long jQ = cVar.q(QUOTED_STRING_DELIMITERS);
                if (jQ == -1) {
                    return null;
                }
                if (cVar.j(jQ) == 34) {
                    cVar2.write(cVar, jQ);
                    cVar.readByte();
                    return cVar2.i0();
                }
                if (cVar.m0() == jQ + 1) {
                    return null;
                }
                cVar2.write(cVar, jQ);
                cVar.readByte();
                cVar2.write(cVar, 1L);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static int skipUntil(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int skipWhitespace(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static boolean varyMatches(Response response, Headers headers, Request request) {
        for (String str : varyFields(response)) {
            if (!Util.equal(headers.values(str), request.headers(str))) {
                return false;
            }
        }
        return true;
    }

    public static Headers varyHeaders(Headers headers, Headers headers2) {
        Set<String> setVaryFields = varyFields(headers2);
        if (setVaryFields.isEmpty()) {
            return new Headers.Builder().build();
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (setVaryFields.contains(strName)) {
                builder.add(strName, headers.value(i));
            }
        }
        return builder.build();
    }
}
