package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.facebook.internal.security.CertificateUtil;
import com.fyber.fairbid.http.connection.HttpConnection;
import java.io.BufferedOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFd1fSDK {
    private final int AFAdRevenueData;

    public AFd1fSDK(int i) {
        this.AFAdRevenueData = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getCurrencyIso4217Code(java.net.HttpURLConnection r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.io.InputStream r11 = r11.getInputStream()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> Lb
            goto L27
        L8:
            r11 = move-exception
            r0 = r1
            goto L65
        Lb:
            r5 = move-exception
            java.io.InputStream r11 = r11.getErrorStream()     // Catch: java.lang.Throwable -> L8
            com.appsflyer.AFLogger r2 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L8
            com.appsflyer.internal.AFg1cSDK r3 = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT     // Catch: java.lang.Throwable -> L8
            java.lang.String r4 = r5.getMessage()     // Catch: java.lang.Throwable -> L8
            if (r4 == 0) goto L1f
            java.lang.String r4 = r5.getMessage()     // Catch: java.lang.Throwable -> L8
            goto L20
        L1f:
            r4 = r0
        L20:
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r2.e(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8
        L27:
            if (r11 != 0) goto L2a
            return r0
        L2a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8
            r0.<init>()     // Catch: java.lang.Throwable -> L8
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> L8
            java.io.BufferedReader r11 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L62
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L62
            r1 = 1
        L3e:
            java.lang.String r3 = r11.readLine()     // Catch: java.lang.Throwable -> L4c
            if (r3 == 0) goto L57
            if (r1 != 0) goto L52
            r1 = 10
            r0.append(r1)     // Catch: java.lang.Throwable -> L4c
            goto L52
        L4c:
            r0 = move-exception
            r1 = r2
            r10 = r0
            r0 = r11
            r11 = r10
            goto L65
        L52:
            r0.append(r3)     // Catch: java.lang.Throwable -> L4c
            r1 = 0
            goto L3e
        L57:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4c
            r2.close()
            r11.close()
            return r0
        L62:
            r11 = move-exception
            r0 = r1
            r1 = r2
        L65:
            if (r1 == 0) goto L6a
            r1.close()
        L6a:
            if (r0 == 0) goto L6f
            r0.close()
        L6f:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1fSDK.getCurrencyIso4217Code(java.net.HttpURLConnection):java.lang.String");
    }

    public final AFe1xSDK<String> AFAdRevenueData(AFd1dSDK aFd1dSDK) {
        HttpURLConnection httpURLConnection;
        byte[] mediationNetwork;
        HttpURLConnection httpURLConnection2;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            mediationNetwork = aFd1dSDK.getMediationNetwork();
            StringBuilder sb = new StringBuilder();
            sb.append(aFd1dSDK.getMonetizationNetwork);
            sb.append(CertificateUtil.DELIMITER);
            sb.append(aFd1dSDK.getRevenue);
            StringBuilder sb2 = new StringBuilder(sb.toString());
            byte[] mediationNetwork2 = aFd1dSDK.getMediationNetwork();
            if (aFd1dSDK.AFAdRevenueData() && mediationNetwork2 != null) {
                try {
                    String str = aFd1dSDK.getRevenue() ? "<encrypted>" : new String(mediationNetwork2, Charset.defaultCharset());
                    sb2.append("\n payload: ");
                    sb2.append(str);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = null;
                    try {
                        AFd1aSDK aFd1aSDK = new AFd1aSDK(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilder sb3 = new StringBuilder("error: ");
                        sb3.append(th);
                        sb3.append("\n took ");
                        sb3.append(aFd1aSDK.getRevenue);
                        sb3.append("ms");
                        String string = sb3.toString();
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK = AFg1cSDK.HTTP_CLIENT;
                        StringBuilder sb4 = new StringBuilder("[");
                        sb4.append(aFd1dSDK.hashCode());
                        sb4.append("] ");
                        sb4.append(string);
                        aFLogger.e(aFg1cSDK, sb4.toString(), th, false, false, false);
                        throw new HttpException(th, aFd1aSDK);
                    } catch (Throwable th2) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th2;
                    }
                }
            }
            for (Map.Entry<String, String> entry : aFd1dSDK.AFAdRevenueData.entrySet()) {
                sb2.append("\n ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
            }
            StringBuilder sb5 = new StringBuilder("[");
            sb5.append(aFd1dSDK.hashCode());
            sb5.append("] ");
            sb5.append((Object) sb2);
            AFLogger.INSTANCE.d(AFg1cSDK.HTTP_CLIENT, sb5.toString());
            httpURLConnection2 = (HttpURLConnection) new URL(aFd1dSDK.getRevenue).openConnection();
            try {
                httpURLConnection2.setRequestMethod(aFd1dSDK.getMonetizationNetwork);
                if (aFd1dSDK.getCurrencyIso4217Code()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFd1dSDK.component2()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        try {
            int i = this.AFAdRevenueData;
            int i2 = aFd1dSDK.component3;
            if (i2 != -1) {
                i = i2;
            }
            httpURLConnection2.setConnectTimeout(i);
            httpURLConnection2.setReadTimeout(i);
            httpURLConnection2.addRequestProperty(HttpConnection.CONTENT_TYPE_HEADER, aFd1dSDK.getRevenue() ? "application/octet-stream" : "application/json");
            for (Map.Entry<String, String> entry2 : aFd1dSDK.AFAdRevenueData.entrySet()) {
                httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
            }
            if (mediationNetwork != null) {
                httpURLConnection2.setDoOutput(true);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(mediationNetwork.length);
                httpURLConnection2.setRequestProperty("Content-Length", sb6.toString());
                try {
                    bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = null;
                }
                try {
                    bufferedOutputStream2.write(mediationNetwork);
                    bufferedOutputStream2.close();
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            }
            boolean z = httpURLConnection2.getResponseCode() / 100 == 2;
            String currencyIso4217Code = aFd1dSDK.getMonetizationNetwork() ? getCurrencyIso4217Code(httpURLConnection2) : "";
            AFd1aSDK aFd1aSDK2 = new AFd1aSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilder sb7 = new StringBuilder("response code:");
            sb7.append(httpURLConnection2.getResponseCode());
            sb7.append(" ");
            sb7.append(httpURLConnection2.getResponseMessage());
            sb7.append("\n body:");
            sb7.append(currencyIso4217Code);
            sb7.append("\n took ");
            sb7.append(aFd1aSDK2.getRevenue);
            sb7.append("ms");
            String string2 = sb7.toString();
            AFLogger aFLogger2 = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK2 = AFg1cSDK.HTTP_CLIENT;
            StringBuilder sb8 = new StringBuilder("[");
            sb8.append(aFd1dSDK.hashCode());
            sb8.append("] ");
            sb8.append(string2);
            aFLogger2.d(aFg1cSDK2, sb8.toString());
            HashMap map = new HashMap(httpURLConnection2.getHeaderFields());
            map.remove(null);
            AFe1xSDK<String> aFe1xSDK = new AFe1xSDK<>(currencyIso4217Code, httpURLConnection2.getResponseCode(), z, map, aFd1aSDK2);
            httpURLConnection2.disconnect();
            return aFe1xSDK;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = httpURLConnection2;
            AFd1aSDK aFd1aSDK3 = new AFd1aSDK(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilder sb32 = new StringBuilder("error: ");
            sb32.append(th);
            sb32.append("\n took ");
            sb32.append(aFd1aSDK3.getRevenue);
            sb32.append("ms");
            String string3 = sb32.toString();
            AFLogger aFLogger3 = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK3 = AFg1cSDK.HTTP_CLIENT;
            StringBuilder sb42 = new StringBuilder("[");
            sb42.append(aFd1dSDK.hashCode());
            sb42.append("] ");
            sb42.append(string3);
            aFLogger3.e(aFg1cSDK3, sb42.toString(), th, false, false, false);
            throw new HttpException(th, aFd1aSDK3);
        }
    }
}