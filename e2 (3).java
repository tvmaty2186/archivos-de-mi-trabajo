package com.tapjoy.internal;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.tapjoy.TapjoyLog;
import defpackage.dv9;
import defpackage.l8c;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e2 {
    /* JADX WARN: Code duplicated, block: B:81:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.StringBuilder] */
    public static f2 a(String str, String str2, HashMap map, String str3, String str4) throws Throwable {
        ?? r1 = str2;
        ?? r8 = 0;
        f2 f2Var = new f2(0, null, null, 0L, 0L, null);
        StringBuilder sb = new StringBuilder();
        try {
            try {
                TapjoyLog.d("http " + (str4 == null ? "get" : "post") + ": " + str + r1);
                ?? sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(r1);
                URLConnection uRLConnectionOpenConnection = new URL(sb2.toString()).openConnection();
                uRLConnectionOpenConnection.getClass();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_MIN_BUFFER_MS);
                    httpURLConnection.setReadTimeout(30000);
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    if (str4 != null) {
                        httpURLConnection.setRequestMethod("POST");
                        TapjoyLog.d("Content-Type: " + str3 + " Content: " + str4);
                        httpURLConnection.setRequestProperty("Content-Type", str3);
                        httpURLConnection.setRequestProperty("Connection", "close");
                        httpURLConnection.setDoOutput(true);
                        byte[] bytes = str4.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                        try {
                            outputStreamWriter.write(str4);
                            Unit unit = Unit.a;
                            outputStreamWriter.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                l8c.b(outputStreamWriter, th);
                                throw th2;
                            }
                        }
                    }
                    httpURLConnection.connect();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            sb.append('\n');
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                l8c.b(bufferedReader, th3);
                                throw th4;
                            }
                        }
                    }
                    Unit unit2 = Unit.a;
                    bufferedReader.close();
                    f2 f2Var2 = new f2(httpURLConnection.getResponseCode(), sb.toString(), httpURLConnection.getResponseCode() == 302 ? httpURLConnection.getHeaderField(HttpHeaders.LOCATION) : null, httpURLConnection.getDate(), httpURLConnection.getExpiration(), httpURLConnection.getHeaderFields());
                    httpURLConnection.disconnect();
                    f2Var = f2Var2;
                } catch (Exception e) {
                    e = e;
                    r1 = httpURLConnection;
                    TapjoyLog.e("Exception: " + e.getMessage());
                    if (r1 != 0) {
                        try {
                            sb.setLength(0);
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(r1.getErrorStream()));
                            while (true) {
                                try {
                                    String line2 = bufferedReader2.readLine();
                                    if (line2 == null) {
                                        break;
                                    }
                                    sb.append(line2);
                                    sb.append('\n');
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        l8c.b(bufferedReader2, th5);
                                        throw th6;
                                    }
                                }
                            }
                            Unit unit3 = Unit.a;
                            bufferedReader2.close();
                            f2Var.b = sb.toString();
                        } catch (Exception e2) {
                            TapjoyLog.e("Exception trying to get error code/content: " + e2.getMessage());
                        }
                    }
                    if (r1 != 0) {
                        r1.disconnect();
                    }
                }
            } catch (Exception e3) {
                e = e3;
                r1 = 0;
            } catch (Throwable th7) {
                th = th7;
                if (r8 != 0) {
                    r8.disconnect();
                }
                throw th;
            }
            int i2 = f2Var.a;
            String str5 = f2Var.b;
            TapjoyLog.d("Response status: " + i2 + " size: " + (str5 != null ? Integer.valueOf(str5.length()) : null));
            String str6 = f2Var.c;
            if (str6 != null && str6.length() > 0) {
                TapjoyLog.i("redirectURL: " + f2Var.c);
            }
            return f2Var;
        } catch (Throwable th8) {
            th = th8;
            r8 = r1;
            if (r8 != 0) {
                r8.disconnect();
            }
            throw th;
        }
    }

    public static f2 a(String str, HashMap map, String str2) {
        str.getClass();
        return a(str, "", map, "application/json;charset=utf-8", str2);
    }

    public static String a(Map map) {
        String strK = "";
        if (map == null) {
            return "";
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (strK.length() > 0) {
                strK = strK.concat("&");
            }
            strK = dv9.k(strK, str, "=", str2);
        }
        return strK;
    }
}
