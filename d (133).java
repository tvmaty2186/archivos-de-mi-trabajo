package com.aliyun.utils;

import com.cicada.player.utils.Logger;
import com.tiktok.util.UrlConst;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static final String a = "d";
    private static ExecutorService b = Executors.newCachedThreadPool();
    private String d;
    private URLConnection c = null;
    private String e = null;
    private int f = 10000;
    private String g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f497h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f498i = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpURLConnection httpURLConnection;
            try {
                if (d.this.c instanceof HttpsURLConnection) {
                    Logger.i(d.a, "HttpClientHelper stop().... HttpsURLConnection.disconnect ");
                    httpURLConnection = (HttpsURLConnection) d.this.c;
                } else {
                    if (!(d.this.c instanceof HttpURLConnection)) {
                        return;
                    }
                    Logger.i(d.a, "HttpClientHelper stop().... HttpURLConnection.disconnect ");
                    httpURLConnection = (HttpURLConnection) d.this.c;
                }
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Logger.e(d.a, e.getMessage());
            }
        }
    }

    public d(String str) {
        this.d = str;
    }

    private URLConnection a(String str) {
        Proxy proxy;
        try {
            if (this.g != null) {
                try {
                    URL url = new URL(this.g);
                    proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(url.getHost(), url.getPort()));
                } catch (Exception unused) {
                    proxy = null;
                }
            } else {
                proxy = null;
            }
            URL url2 = new URL(str);
            URLConnection uRLConnectionOpenConnection = proxy != null ? url2.openConnection(proxy) : url2.openConnection();
            try {
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    return null;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(this.f);
                httpURLConnection.setReadTimeout(this.f);
            } catch (Exception unused2) {
            }
            return uRLConnectionOpenConnection;
        } catch (Exception unused3) {
            return null;
        }
    }

    private InputStream c() {
        HttpURLConnection httpURLConnection;
        URLConnection uRLConnection = this.c;
        if (uRLConnection instanceof HttpsURLConnection) {
            httpURLConnection = (HttpsURLConnection) uRLConnection;
        } else {
            if (!(uRLConnection instanceof HttpURLConnection)) {
                return null;
            }
            httpURLConnection = (HttpURLConnection) uRLConnection;
        }
        return httpURLConnection.getErrorStream();
    }

    private int d() throws IOException {
        HttpURLConnection httpURLConnection;
        URLConnection uRLConnection = this.c;
        if (uRLConnection instanceof HttpsURLConnection) {
            httpURLConnection = (HttpsURLConnection) uRLConnection;
        } else {
            if (!(uRLConnection instanceof HttpURLConnection)) {
                return 0;
            }
            httpURLConnection = (HttpURLConnection) uRLConnection;
        }
        return httpURLConnection.getResponseCode();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0166 A[Catch: IOException -> 0x016e, TryCatch #8 {IOException -> 0x016e, blocks: (B:114:0x0161, B:116:0x0166, B:118:0x016b), top: B:156:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x016b A[Catch: IOException -> 0x016e, TRY_LEAVE, TryCatch #8 {IOException -> 0x016e, blocks: (B:114:0x0161, B:116:0x0166, B:118:0x016b), top: B:156:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0180  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0191 A[Catch: IOException -> 0x0199, TryCatch #0 {IOException -> 0x0199, blocks: (B:133:0x018c, B:135:0x0191, B:137:0x0196), top: B:152:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0196 A[Catch: IOException -> 0x0199, TRY_LEAVE, TryCatch #0 {IOException -> 0x0199, blocks: (B:133:0x018c, B:135:0x0191, B:137:0x0196), top: B:152:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:140:0x019d  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:152:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x008e A[EDGE_INSN: B:178:0x008e->B:42:0x008e BREAK  A[LOOP:1: B:35:0x007f->B:37:0x0085], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x00fb A[EDGE_INSN: B:179:0x00fb->B:82:0x00fb BREAK  A[LOOP:2: B:75:0x00ea->B:77:0x00f0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a A[Catch: all -> 0x00cd, Exception -> 0x00d2, TRY_LEAVE, TryCatch #16 {Exception -> 0x00d2, all -> 0x00cd, blocks: (B:29:0x0062, B:31:0x006a, B:71:0x00d7), top: B:168:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0085 A[Catch: all -> 0x0089, Exception -> 0x008b, LOOP:1: B:35:0x007f->B:37:0x0085, LOOP_END, TryCatch #18 {Exception -> 0x008b, all -> 0x0089, blocks: (B:34:0x007a, B:35:0x007f, B:37:0x0085, B:42:0x008e), top: B:164:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d7 A[Catch: all -> 0x00cd, Exception -> 0x00d2, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x00d2, all -> 0x00cd, blocks: (B:29:0x0062, B:31:0x006a, B:71:0x00d7), top: B:168:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0 A[Catch: all -> 0x00f4, Exception -> 0x00f9, LOOP:2: B:75:0x00ea->B:77:0x00f0, LOOP_END, TryCatch #15 {Exception -> 0x00f9, all -> 0x00f4, blocks: (B:74:0x00e5, B:75:0x00ea, B:77:0x00f0, B:82:0x00fb, B:84:0x0107), top: B:169:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x012f  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0042, please report this as an issue */
    public String b() throws Throwable {
        URLConnection uRLConnectionA;
        URLConnection uRLConnection;
        String str;
        String str2;
        String[] strArr;
        Throwable th;
        InputStream inputStream;
        Exception e;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        URLConnection uRLConnection2;
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader2;
        InputStreamReader inputStreamReader2;
        Throwable th2;
        URLConnection uRLConnection3;
        HttpURLConnection httpURLConnection2;
        int iD;
        InputStream inputStreamC;
        StringBuilder sb;
        String line;
        URLConnection uRLConnection4;
        HttpURLConnection httpURLConnection3;
        StringBuilder sb2;
        String line2;
        URLConnection uRLConnection5;
        HttpURLConnection httpURLConnection4;
        int i2;
        String[] strArrSplit;
        boolean zStartsWith = this.d.startsWith(UrlConst.HTTPS);
        String str3 = this.d;
        InputStreamReader inputStreamReader3 = null;
        if (!zStartsWith) {
            if (str3.startsWith("http://")) {
                uRLConnectionA = a(this.d);
            } else {
                this.c = null;
            }
            uRLConnection = this.c;
            if (uRLConnection == null) {
                return null;
            }
            str = this.e;
            if (str != null) {
                uRLConnection.setRequestProperty("Referer", str);
            }
            str2 = this.f497h;
            if (str2 != null) {
                this.c.addRequestProperty("User-Agent", str2);
            }
            strArr = this.f498i;
            if (strArr != null) {
                for (String str4 : strArr) {
                    if (str4 != null) {
                        strArrSplit = str4.split(":");
                        if (strArrSplit.length == 2) {
                            this.c.addRequestProperty(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
            }
            try {
                iD = d();
                if (iD == 200) {
                    inputStream = this.c.getInputStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                sb2 = new StringBuilder();
                                while (true) {
                                    line2 = bufferedReader.readLine();
                                    if (line2 != null) {
                                        break;
                                    }
                                    sb2.append(line2);
                                }
                                String string = sb2.toString();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                inputStreamReader.close();
                                bufferedReader.close();
                                uRLConnection5 = this.c;
                                if (uRLConnection5 != null) {
                                    if (uRLConnection5 instanceof HttpURLConnection) {
                                        httpURLConnection4 = (HttpURLConnection) uRLConnection5;
                                    } else if (uRLConnection5 instanceof HttpsURLConnection) {
                                        httpURLConnection4 = (HttpsURLConnection) uRLConnection5;
                                    }
                                    httpURLConnection4.disconnect();
                                }
                                return string;
                            } catch (Exception e2) {
                                e = e2;
                                try {
                                    Logger.d("HttpClientUtil", e.getMessage());
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                            if (inputStreamReader != null) {
                                                inputStreamReader.close();
                                            }
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                        } catch (IOException unused2) {
                                            uRLConnection3 = this.c;
                                            if (uRLConnection3 != null) {
                                                if (uRLConnection3 instanceof HttpURLConnection) {
                                                    httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                                                } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                                    httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                                                }
                                                httpURLConnection2.disconnect();
                                            }
                                            return null;
                                        }
                                    } else {
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    }
                                    uRLConnection3 = this.c;
                                    if (uRLConnection3 != null) {
                                        if (uRLConnection3 instanceof HttpURLConnection) {
                                            httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                                        } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                            httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                                        }
                                        httpURLConnection2.disconnect();
                                    }
                                    return null;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    bufferedReader2 = bufferedReader;
                                    inputStreamReader2 = inputStreamReader;
                                    th = th2;
                                    inputStreamReader3 = inputStreamReader2;
                                    bufferedReader = bufferedReader2;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                            if (inputStreamReader3 != null) {
                                                inputStreamReader3.close();
                                            }
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                        } catch (IOException unused3) {
                                        }
                                    } else {
                                        if (inputStreamReader3 != null) {
                                            inputStreamReader3.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    }
                                    uRLConnection2 = this.c;
                                    if (uRLConnection2 != null) {
                                        throw th;
                                    }
                                    if (!(uRLConnection2 instanceof HttpURLConnection)) {
                                        httpURLConnection = (HttpURLConnection) uRLConnection2;
                                    } else {
                                        if (uRLConnection2 instanceof HttpsURLConnection) {
                                            throw th;
                                        }
                                        httpURLConnection = (HttpsURLConnection) uRLConnection2;
                                    }
                                    httpURLConnection.disconnect();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                inputStreamReader3 = inputStreamReader;
                                th = th4;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bufferedReader = null;
                            Logger.d("HttpClientUtil", e.getMessage());
                            if (inputStream != null) {
                                inputStream.close();
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            } else {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            }
                            uRLConnection3 = this.c;
                            if (uRLConnection3 != null) {
                                if (uRLConnection3 instanceof HttpURLConnection) {
                                    httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                                } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                    httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                                }
                                httpURLConnection2.disconnect();
                            }
                            return null;
                        } catch (Throwable th5) {
                            inputStreamReader3 = inputStreamReader;
                            th = th5;
                            bufferedReader = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        inputStreamReader = null;
                        bufferedReader = null;
                        Logger.d("HttpClientUtil", e.getMessage());
                        if (inputStream != null) {
                            inputStream.close();
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } else {
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        }
                        uRLConnection3 = this.c;
                        if (uRLConnection3 != null) {
                            if (uRLConnection3 instanceof HttpURLConnection) {
                                httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                            } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                            }
                            httpURLConnection2.disconnect();
                        }
                        return null;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = null;
                    }
                } else {
                    inputStreamC = c();
                    try {
                        inputStreamReader2 = new InputStreamReader(inputStreamC);
                        try {
                            bufferedReader2 = new BufferedReader(inputStreamReader2);
                            try {
                                sb = new StringBuilder();
                                while (true) {
                                    line = bufferedReader2.readLine();
                                    if (line != null) {
                                        break;
                                    }
                                    sb.append(line);
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("StatusCode", iD);
                                jSONObject.put("ResponseStr", sb.toString());
                                String string2 = jSONObject.toString();
                                if (inputStreamC != null) {
                                    try {
                                        inputStreamC.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                inputStreamReader2.close();
                                bufferedReader2.close();
                                uRLConnection4 = this.c;
                                if (uRLConnection4 != null) {
                                    if (uRLConnection4 instanceof HttpURLConnection) {
                                        httpURLConnection3 = (HttpURLConnection) uRLConnection4;
                                    } else if (uRLConnection4 instanceof HttpsURLConnection) {
                                        httpURLConnection3 = (HttpsURLConnection) uRLConnection4;
                                    }
                                    httpURLConnection3.disconnect();
                                }
                                return string2;
                            } catch (Exception e5) {
                                e = e5;
                                inputStream = inputStreamC;
                                inputStreamReader = inputStreamReader2;
                                bufferedReader = bufferedReader2;
                                Logger.d("HttpClientUtil", e.getMessage());
                                if (inputStream != null) {
                                    inputStream.close();
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } else {
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                }
                                uRLConnection3 = this.c;
                                if (uRLConnection3 != null) {
                                    if (uRLConnection3 instanceof HttpURLConnection) {
                                        httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                                    } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                        httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                                    }
                                    httpURLConnection2.disconnect();
                                }
                                return null;
                            } catch (Throwable th7) {
                                th2 = th7;
                                inputStream = inputStreamC;
                                th = th2;
                                inputStreamReader3 = inputStreamReader2;
                                bufferedReader = bufferedReader2;
                                if (inputStream != null) {
                                    inputStream.close();
                                    if (inputStreamReader3 != null) {
                                        inputStreamReader3.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } else {
                                    if (inputStreamReader3 != null) {
                                        inputStreamReader3.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                }
                                uRLConnection2 = this.c;
                                if (uRLConnection2 != null) {
                                    throw th;
                                }
                                if (!(uRLConnection2 instanceof HttpURLConnection)) {
                                    httpURLConnection = (HttpURLConnection) uRLConnection2;
                                } else {
                                    if (uRLConnection2 instanceof HttpsURLConnection) {
                                        throw th;
                                    }
                                    httpURLConnection = (HttpsURLConnection) uRLConnection2;
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            inputStream = inputStreamC;
                            inputStreamReader = inputStreamReader2;
                            bufferedReader = null;
                            Logger.d("HttpClientUtil", e.getMessage());
                            if (inputStream != null) {
                                inputStream.close();
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            } else {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            }
                            uRLConnection3 = this.c;
                            if (uRLConnection3 != null) {
                                if (uRLConnection3 instanceof HttpURLConnection) {
                                    httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                                } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                    httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                                }
                                httpURLConnection2.disconnect();
                            }
                            return null;
                        } catch (Throwable th8) {
                            th = th8;
                            inputStream = inputStreamC;
                            bufferedReader = null;
                            inputStreamReader3 = inputStreamReader2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        inputStream = inputStreamC;
                        inputStreamReader = null;
                        bufferedReader = null;
                        Logger.d("HttpClientUtil", e.getMessage());
                        if (inputStream != null) {
                            inputStream.close();
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } else {
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        }
                        uRLConnection3 = this.c;
                        if (uRLConnection3 != null) {
                            if (uRLConnection3 instanceof HttpURLConnection) {
                                httpURLConnection2 = (HttpURLConnection) uRLConnection3;
                            } else if (uRLConnection3 instanceof HttpsURLConnection) {
                                httpURLConnection2 = (HttpsURLConnection) uRLConnection3;
                            }
                            httpURLConnection2.disconnect();
                        }
                        return null;
                    } catch (Throwable th9) {
                        th = th9;
                        inputStream = inputStreamC;
                        bufferedReader = null;
                    }
                }
            } catch (Exception e8) {
                e = e8;
                inputStream = null;
            } catch (Throwable th10) {
                th = th10;
                inputStream = null;
            }
            if (inputStream != null) {
                inputStream.close();
                if (inputStreamReader3 != null) {
                    inputStreamReader3.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } else {
                if (inputStreamReader3 != null) {
                    inputStreamReader3.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
            uRLConnection2 = this.c;
            if (uRLConnection2 != null) {
                throw th;
            }
            if (!(uRLConnection2 instanceof HttpURLConnection)) {
                httpURLConnection = (HttpURLConnection) uRLConnection2;
            } else {
                if (uRLConnection2 instanceof HttpsURLConnection) {
                    throw th;
                }
                httpURLConnection = (HttpsURLConnection) uRLConnection2;
            }
            httpURLConnection.disconnect();
            throw th;
        }
        uRLConnectionA = b(str3);
        this.c = uRLConnectionA;
        uRLConnection = this.c;
        if (uRLConnection == null) {
            return null;
        }
        str = this.e;
        if (str != null) {
            uRLConnection.setRequestProperty("Referer", str);
        }
        str2 = this.f497h;
        if (str2 != null) {
            this.c.addRequestProperty("User-Agent", str2);
        }
        strArr = this.f498i;
        if (strArr != null) {
            while (i2 < r1) {
                if (str4 != null) {
                    strArrSplit = str4.split(":");
                    if (strArrSplit.length == 2) {
                        this.c.addRequestProperty(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }
        iD = d();
        if (iD == 200) {
            inputStream = this.c.getInputStream();
            inputStreamReader = new InputStreamReader(inputStream);
            bufferedReader = new BufferedReader(inputStreamReader);
            sb2 = new StringBuilder();
            while (true) {
                line2 = bufferedReader.readLine();
                if (line2 != null) {
                    break;
                    break;
                }
                sb2.append(line2);
            }
            String string3 = sb2.toString();
            if (inputStream != null) {
                inputStream.close();
            }
            inputStreamReader.close();
            bufferedReader.close();
            uRLConnection5 = this.c;
            if (uRLConnection5 != null) {
                if (uRLConnection5 instanceof HttpURLConnection) {
                    httpURLConnection4 = (HttpURLConnection) uRLConnection5;
                } else if (uRLConnection5 instanceof HttpsURLConnection) {
                    httpURLConnection4 = (HttpsURLConnection) uRLConnection5;
                }
                httpURLConnection4.disconnect();
            }
            return string3;
        }
        inputStreamC = c();
        inputStreamReader2 = new InputStreamReader(inputStreamC);
        bufferedReader2 = new BufferedReader(inputStreamReader2);
        sb = new StringBuilder();
        while (true) {
            line = bufferedReader2.readLine();
            if (line != null) {
                break;
                break;
            }
            sb.append(line);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("StatusCode", iD);
        jSONObject2.put("ResponseStr", sb.toString());
        String string4 = jSONObject2.toString();
        if (inputStreamC != null) {
            inputStreamC.close();
        }
        inputStreamReader2.close();
        bufferedReader2.close();
        uRLConnection4 = this.c;
        if (uRLConnection4 != null) {
            if (uRLConnection4 instanceof HttpURLConnection) {
                httpURLConnection3 = (HttpURLConnection) uRLConnection4;
            } else if (uRLConnection4 instanceof HttpsURLConnection) {
                httpURLConnection3 = (HttpsURLConnection) uRLConnection4;
            }
            httpURLConnection3.disconnect();
        }
        return string4;
        if (inputStream != null) {
            inputStream.close();
            if (inputStreamReader3 != null) {
                inputStreamReader3.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        } else {
            if (inputStreamReader3 != null) {
                inputStreamReader3.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        }
        uRLConnection2 = this.c;
        if (uRLConnection2 != null) {
            throw th;
        }
        if (!(uRLConnection2 instanceof HttpURLConnection)) {
            httpURLConnection = (HttpURLConnection) uRLConnection2;
        } else {
            if (uRLConnection2 instanceof HttpsURLConnection) {
                throw th;
            }
            httpURLConnection = (HttpsURLConnection) uRLConnection2;
        }
        httpURLConnection.disconnect();
        throw th;
    }

    public void e() {
        Logger.d(a, "HttpClientHelper stop().... urlConnection = " + this.c);
        if (this.c != null) {
            b.execute(new a());
        }
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(String str) {
        this.e = str;
    }

    public void e(String str) {
        this.f497h = str;
    }

    public void a(int i2) {
        this.f = i2;
    }

    public void a(String[] strArr) {
        this.f498i = strArr;
    }

    private URLConnection b(String str) {
        Proxy proxy;
        try {
            if (this.g != null) {
                try {
                    URL url = new URL(this.g);
                    proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(url.getHost(), url.getPort()));
                } catch (Exception unused) {
                    proxy = null;
                }
            } else {
                proxy = null;
            }
            URL url2 = new URL(str);
            URLConnection uRLConnectionOpenConnection = proxy != null ? url2.openConnection(proxy) : url2.openConnection();
            try {
                if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
                    return null;
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setConnectTimeout(this.f);
                httpsURLConnection.setReadTimeout(this.f);
            } catch (Exception unused2) {
            }
            return uRLConnectionOpenConnection;
        } catch (Exception unused3) {
            return null;
        }
    }
}
