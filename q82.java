package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.g0;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.common.collect.ImmutableMap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q82 extends md0 {
    public final int e;
    public final int f;
    public final b72 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b72 f3941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f22 f3942i;
    public HttpURLConnection j;
    public InputStream k;
    public boolean l;
    public int m;
    public long n;
    public long o;

    public q82(int i2, int i3, b72 b72Var) {
        super(true);
        this.e = i2;
        this.f = i3;
        this.g = b72Var;
        this.f3941h = new b72(20);
    }

    public static void j(HttpURLConnection httpURLConnection, long j) {
        int i2;
        if (httpURLConnection == null || (i2 = iya.a) < 19 || i2 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    @Override // defpackage.c22
    public final long b(f22 f22Var) throws HttpDataSource$HttpDataSourceException {
        byte[] byteArray;
        long j;
        long jMax;
        this.f3942i = f22Var;
        this.o = 0L;
        this.n = 0L;
        e();
        try {
            URL url = new URL(f22Var.a.toString());
            int i2 = f22Var.b;
            byte[] bArr = f22Var.c;
            long j2 = f22Var.e;
            long j3 = f22Var.f;
            boolean z = false;
            if ((f22Var.f2729h & 1) == 1) {
                z = true;
            }
            HttpURLConnection httpURLConnectionH = h(url, i2, bArr, j2, j3, z, true, f22Var.d);
            long j4 = f22Var.f;
            long j5 = f22Var.e;
            this.j = httpURLConnectionH;
            this.m = httpURLConnectionH.getResponseCode();
            String responseMessage = httpURLConnectionH.getResponseMessage();
            int i3 = this.m;
            if (i3 < 200 || i3 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.m == 416) {
                    String headerField = httpURLConnectionH.getHeaderField("Content-Range");
                    Pattern pattern = bn4.a;
                    if (TextUtils.isEmpty(headerField)) {
                        j = -1;
                    } else {
                        Matcher matcher = bn4.b.matcher(headerField);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            j = Long.parseLong(strGroup);
                        } else {
                            j = -1;
                        }
                    }
                    if (j5 == j) {
                        this.l = true;
                        f(f22Var);
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0;
                    }
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    if (errorStream != null) {
                        int i4 = iya.a;
                        byte[] bArr2 = new byte[4096];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i5 = errorStream.read(bArr2);
                            if (i5 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i5);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                    } else {
                        byteArray = iya.f;
                    }
                } catch (IOException unused) {
                    byteArray = iya.f;
                }
                byte[] bArr3 = byteArray;
                g();
                throw new HttpDataSource$InvalidResponseCodeException(this.m, responseMessage, this.m == 416 ? new DataSourceException(2008) : null, headerFields, f22Var, bArr3);
            }
            httpURLConnectionH.getContentType();
            if (this.m != 200 || j5 == 0) {
                j5 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionH.getHeaderField(HttpHeaders.CONTENT_ENCODING));
            if (zEqualsIgnoreCase || j4 != -1) {
                this.n = j4;
            } else {
                String headerField2 = httpURLConnectionH.getHeaderField(HttpHeaders.CONTENT_LENGTH);
                String headerField3 = httpURLConnectionH.getHeaderField("Content-Range");
                Pattern pattern2 = bn4.a;
                if (TextUtils.isEmpty(headerField2)) {
                    jMax = -1;
                } else {
                    try {
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        hw6.W("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                        jMax = -1;
                    }
                }
                if (!TextUtils.isEmpty(headerField3)) {
                    Matcher matcher2 = bn4.a.matcher(headerField3);
                    if (matcher2.matches()) {
                        try {
                            String strGroup2 = matcher2.group(2);
                            strGroup2.getClass();
                            long j6 = Long.parseLong(strGroup2);
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            long j7 = (j6 - Long.parseLong(strGroup3)) + 1;
                            if (jMax < 0) {
                                jMax = j7;
                            } else if (jMax != j7) {
                                hw6.u0();
                                jMax = Math.max(jMax, j7);
                            }
                        } catch (NumberFormatException unused3) {
                            hw6.W("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                        }
                    }
                }
                this.n = jMax != -1 ? jMax - j5 : -1L;
            }
            try {
                this.k = httpURLConnectionH.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.k = new GZIPInputStream(this.k);
                }
                this.l = true;
                f(f22Var);
                try {
                    k(j5, f22Var);
                    return this.n;
                } catch (IOException e) {
                    g();
                    if (e instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e, f22Var, 2000, 1);
                }
            } catch (IOException e2) {
                g();
                throw new HttpDataSource$HttpDataSourceException(e2, f22Var, 2000, 1);
            }
        } catch (IOException e3) {
            g();
            throw HttpDataSource$HttpDataSourceException.createForIOException(e3, f22Var, 1);
        }
    }

    @Override // defpackage.c22
    public final void close() {
        try {
            InputStream inputStream = this.k;
            if (inputStream != null) {
                long j = this.n;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.o;
                }
                j(this.j, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    f22 f22Var = this.f3942i;
                    int i2 = iya.a;
                    throw new HttpDataSource$HttpDataSourceException(e, f22Var, 2000, 3);
                }
            }
            this.k = null;
            g();
            if (this.l) {
                this.l = false;
                d();
            }
        } catch (Throwable th) {
            this.k = null;
            g();
            if (this.l) {
                this.l = false;
                d();
            }
            throw th;
        }
    }

    public final void g() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                hw6.X("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.j = null;
        }
    }

    @Override // defpackage.c22
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.j;
        return httpURLConnection == null ? ImmutableMap.of() : new o82(httpURLConnection.getHeaderFields(), 1);
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final HttpURLConnection h(URL url, int i2, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.e);
        httpURLConnection.setReadTimeout(this.f);
        HashMap map2 = new HashMap();
        b72 b72Var = this.g;
        if (b72Var != null) {
            map2.putAll(b72Var.D());
        }
        map2.putAll(this.f3941h.D());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = bn4.a;
        if (j == 0 && j2 == -1) {
            string = null;
        } else {
            StringBuilder sbR = ij6.r(j, "bytes=", "-");
            if (j2 != -1) {
                sbR.append((j + j2) - 1);
            }
            string = sbR.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i3 = f22.f2728i;
        if (i2 == 1) {
            str = "GET";
        } else if (i2 == 2) {
            str = "POST";
        } else {
            if (i2 != 3) {
                g0.e();
                return null;
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void k(long j, f22 f22Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            InputStream inputStream = this.k;
            int i2 = iya.a;
            int i3 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), f22Var, 2000, 1);
            }
            if (i3 == -1) {
                throw new HttpDataSource$HttpDataSourceException(f22Var, 2008, 1);
            }
            j -= (long) i3;
            c(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) throws HttpDataSource$HttpDataSourceException {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        try {
            long j = this.n;
            if (j != -1) {
                long j2 = j - this.o;
                if (j2 != 0) {
                    i3 = (int) Math.min(i3, j2);
                    InputStream inputStream = this.k;
                    int i5 = iya.a;
                    i4 = inputStream.read(bArr, i2, i3);
                    if (i4 != -1) {
                        this.o += (long) i4;
                        c(i4);
                        return i4;
                    }
                }
            } else {
                InputStream inputStream2 = this.k;
                int i6 = iya.a;
                i4 = inputStream2.read(bArr, i2, i3);
                if (i4 != -1) {
                    this.o += (long) i4;
                    c(i4);
                    return i4;
                }
            }
            return -1;
        } catch (IOException e) {
            f22 f22Var = this.f3942i;
            int i7 = iya.a;
            throw HttpDataSource$HttpDataSourceException.createForIOException(e, f22Var, 2);
        }
    }
}
