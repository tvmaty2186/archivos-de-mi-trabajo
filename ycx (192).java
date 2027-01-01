package com.bytedance.sdk.component.lud.ycx;

import com.bytedance.sdk.component.lud.lud;
import com.bytedance.sdk.component.utils.jc;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements com.bytedance.sdk.component.lud.dj<sya> {
    private Map<String, String> ycx(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    @Override // com.bytedance.sdk.component.lud.dj
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public sya<byte[]> ycx(lud ludVar) throws Throwable {
        InputStream inputStream;
        byte[] byteArray;
        ?? byteArrayOutputStream;
        String message;
        ?? r8;
        InputStream inputStream2 = null;
        Map<String, String> mapYcx = null;
        int i2 = 0;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(ludVar.ycx()).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        while (true) {
                            try {
                                int i3 = inputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                            } catch (MalformedURLException e) {
                                e = e;
                                byteArray = null;
                            } catch (IOException e2) {
                                e = e2;
                                byteArray = null;
                            }
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 69);
                            e.getMessage();
                            message = e.getMessage();
                            r8 = byteArrayOutputStream;
                            jc.ycx(inputStream);
                            jc.ycx(r8);
                            return new sya<>(i2, byteArray, message, mapYcx);
                        }
                        mapYcx = ludVar.zb() ? ycx(httpURLConnection) : null;
                        jc.ycx(inputStream);
                        jc.ycx(byteArrayOutputStream);
                        message = "success";
                    } catch (MalformedURLException e3) {
                        e = e3;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 69);
                        e.getMessage();
                        message = e.getMessage();
                        r8 = byteArrayOutputStream;
                        jc.ycx(inputStream);
                        jc.ycx(r8);
                    } catch (IOException e4) {
                        e = e4;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 74);
                        e.getMessage();
                        message = e.getMessage();
                        r8 = byteArrayOutputStream;
                        jc.ycx(inputStream);
                        jc.ycx(r8);
                    }
                    i2 = 200;
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (MalformedURLException e5) {
                    e = e5;
                    byteArray = null;
                    byteArrayOutputStream = byteArray;
                } catch (IOException e6) {
                    e = e6;
                    byteArray = null;
                    byteArrayOutputStream = byteArray;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 74);
                    e.getMessage();
                    message = e.getMessage();
                    r8 = byteArrayOutputStream;
                    jc.ycx(inputStream);
                    jc.ycx(r8);
                    return new sya<>(i2, byteArray, message, mapYcx);
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    jc.ycx(inputStream2);
                    jc.ycx(0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e7) {
            e = e7;
            inputStream = null;
            byteArray = null;
        } catch (IOException e8) {
            e = e8;
            inputStream = null;
            byteArray = null;
        } catch (Throwable th3) {
            th = th3;
            jc.ycx(inputStream2);
            jc.ycx(0);
            throw th;
        }
        return new sya<>(i2, byteArray, message, mapYcx);
    }
}
