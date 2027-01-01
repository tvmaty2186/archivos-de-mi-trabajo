package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.g0;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$HttpDataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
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
public final class p82 extends ld0 {
    public final int e;
    public final int f;
    public final j72 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j72 f3862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e22 f3863i;
    public HttpURLConnection j;
    public InputStream k;
    public boolean l;
    public int m;
    public long n;
    public long o;

    public p82(int i2, int i3, j72 j72Var) {
        super(true);
        this.e = i2;
        this.f = i3;
        this.g = j72Var;
        this.f3862h = new j72(20);
    }

    @Override // defpackage.b22
    public final void close() {
        try {
            InputStream inputStream = this.k;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e22 e22Var = this.f3863i;
                    int i2 = jya.a;
                    throw new HttpDataSource$HttpDataSourceException(e, e22Var, 2000, 3);
                }
            }
            this.k = null;
            g();
            if (this.l) {
                this.l = false;
                c();
            }
            this.j = null;
            this.f3863i = null;
        } catch (Throwable th) {
            this.k = null;
            g();
            if (this.l) {
                this.l = false;
                c();
            }
            this.j = null;
            this.f3863i = null;
            throw th;
        }
    }

    public final void g() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                te6.c0("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // defpackage.b22
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.j;
        return httpURLConnection == null ? ImmutableMap.of() : new o82(httpURLConnection.getHeaderFields(), 0);
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        e22 e22Var = this.f3863i;
        if (e22Var != null) {
            return e22Var.a;
        }
        return null;
    }

    public final HttpURLConnection h(URL url, int i2, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.e);
        httpURLConnection.setReadTimeout(this.f);
        HashMap map2 = new HashMap();
        j72 j72Var = this.g;
        if (j72Var != null) {
            map2.putAll(j72Var.q());
        }
        map2.putAll(this.f3862h.q());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = an4.a;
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
        int i3 = e22.f2658i;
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

    public final void i(long j, e22 e22Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            InputStream inputStream = this.k;
            int i2 = jya.a;
            int i3 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), e22Var, 2000, 1);
            }
            if (i3 == -1) {
                throw new HttpDataSource$HttpDataSourceException(e22Var, 2008, 1);
            }
            j -= (long) i3;
            b(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:77:0x018f  */
    @Override // defpackage.b22
    public final long j(e22 e22Var) throws HttpDataSource$HttpDataSourceException {
        byte[] bArrB;
        long j;
        long j2;
        long jMax;
        this.f3863i = e22Var;
        this.o = 0L;
        this.n = 0L;
        e();
        try {
            HttpURLConnection httpURLConnectionH = h(new URL(e22Var.a.toString()), e22Var.b, e22Var.c, e22Var.e, e22Var.f, (e22Var.f2659h & 1) == 1, true, e22Var.d);
            long j3 = e22Var.f;
            long j4 = e22Var.e;
            this.j = httpURLConnectionH;
            this.m = httpURLConnectionH.getResponseCode();
            String responseMessage = httpURLConnectionH.getResponseMessage();
            int i2 = this.m;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.m == 416) {
                    String headerField = httpURLConnectionH.getHeaderField("Content-Range");
                    Pattern pattern = an4.a;
                    if (TextUtils.isEmpty(headerField)) {
                        j = -1;
                    } else {
                        Matcher matcher = an4.b.matcher(headerField);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            j = Long.parseLong(strGroup);
                        } else {
                            j = -1;
                        }
                    }
                    if (j4 == j) {
                        this.l = true;
                        f(e22Var);
                        if (j3 != -1) {
                            return j3;
                        }
                        return 0;
                    }
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    bArrB = errorStream != null ? uv0.b(errorStream) : jya.c;
                } catch (IOException unused) {
                    bArrB = jya.c;
                }
                g();
                throw new HttpDataSource$InvalidResponseCodeException(this.m, responseMessage, this.m == 416 ? new DataSourceException(2008) : null, headerFields, e22Var, bArrB);
            }
            httpURLConnectionH.getContentType();
            if (this.m != 200 || j4 == 0) {
                j4 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionH.getHeaderField(HttpHeaders.CONTENT_ENCODING));
            if (zEqualsIgnoreCase) {
                j2 = j4;
                this.n = j3;
            } else if (j3 != -1) {
                this.n = j3;
                j2 = j4;
            } else {
                String headerField2 = httpURLConnectionH.getHeaderField(HttpHeaders.CONTENT_LENGTH);
                String headerField3 = httpURLConnectionH.getHeaderField("Content-Range");
                Pattern pattern2 = an4.a;
                if (TextUtils.isEmpty(headerField2)) {
                    jMax = -1;
                } else {
                    try {
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        te6.b0("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                        jMax = -1;
                    }
                }
                if (TextUtils.isEmpty(headerField3)) {
                    j2 = j4;
                } else {
                    Matcher matcher2 = an4.a.matcher(headerField3);
                    if (matcher2.matches()) {
                        try {
                            String strGroup2 = matcher2.group(2);
                            strGroup2.getClass();
                            long j5 = Long.parseLong(strGroup2);
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            j2 = j4;
                            long j6 = (j5 - Long.parseLong(strGroup3)) + 1;
                            if (jMax < 0) {
                                jMax = j6;
                            } else if (jMax != j6) {
                                try {
                                    te6.J0("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j6);
                                } catch (NumberFormatException unused3) {
                                    te6.b0("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            j2 = j4;
                        }
                    } else {
                        j2 = j4;
                    }
                }
                this.n = jMax != -1 ? jMax - j2 : -1L;
            }
            try {
                this.k = httpURLConnectionH.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.k = new GZIPInputStream(this.k);
                }
                this.l = true;
                f(e22Var);
                try {
                    i(j2, e22Var);
                    return this.n;
                } catch (IOException e) {
                    g();
                    if (e instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e, e22Var, 2000, 1);
                }
            } catch (IOException e2) {
                g();
                throw new HttpDataSource$HttpDataSourceException(e2, e22Var, 2000, 1);
            }
        } catch (IOException e3) {
            g();
            throw HttpDataSource$HttpDataSourceException.createForIOException(e3, e22Var, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.q12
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
                    int i5 = jya.a;
                    i4 = inputStream.read(bArr, i2, i3);
                    if (i4 != -1) {
                        this.o += (long) i4;
                        b(i4);
                        return i4;
                    }
                }
            } else {
                InputStream inputStream2 = this.k;
                int i6 = jya.a;
                i4 = inputStream2.read(bArr, i2, i3);
                if (i4 != -1) {
                    this.o += (long) i4;
                    b(i4);
                    return i4;
                }
            }
            return -1;
        } catch (IOException e) {
            e22 e22Var = this.f3863i;
            int i7 = jya.a;
            throw HttpDataSource$HttpDataSourceException.createForIOException(e, e22Var, 2);
        }
    }
}
