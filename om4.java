package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class om4 {
    public FilterInputStream a;
    public final String b;
    public final String c;
    public final em4 d;
    public final rha e;
    public final int f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jm4 f3821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3822i;
    public final boolean j;
    public boolean k;

    public om4(jm4 jm4Var, rha rhaVar) {
        StringBuilder sbN;
        this.f3821h = jm4Var;
        dm4 dm4Var = jm4Var.c;
        this.f3822i = jm4Var.e;
        boolean z = jm4Var.f;
        this.j = z;
        this.e = rhaVar;
        HttpURLConnection httpURLConnection = (HttpURLConnection) rhaVar.d;
        this.b = httpURLConnection.getContentEncoding();
        int i2 = rhaVar.b;
        i2 = i2 < 0 ? 0 : i2;
        this.f = i2;
        String str = (String) rhaVar.e;
        this.g = str;
        Logger logger = sm4.a;
        boolean z2 = z && logger.isLoggable(Level.CONFIG);
        em4 em4Var = null;
        if (z2) {
            sbN = js1.n("-------------- RESPONSE --------------");
            String str2 = wy9.a;
            sbN.append(str2);
            String headerField = httpURLConnection.getHeaderField(0);
            headerField = (headerField == null || !headerField.startsWith("HTTP/1.")) ? null : headerField;
            if (headerField != null) {
                sbN.append(headerField);
            } else {
                sbN.append(i2);
                if (str != null) {
                    sbN.append(' ');
                    sbN.append(str);
                }
            }
            sbN.append(str2);
        } else {
            sbN = null;
        }
        dm4Var.b(rhaVar, z2 ? sbN : null);
        String headerField2 = httpURLConnection.getHeaderField("Content-Type");
        headerField2 = headerField2 == null ? dm4Var.getContentType() : headerField2;
        this.c = headerField2;
        if (headerField2 != null) {
            try {
                em4Var = new em4(headerField2);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.d = em4Var;
        if (z2) {
            logger.config(sbN.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [cz6] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.FilterInputStream] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.FilterInputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final InputStream a() throws IOException {
        if (!this.k) {
            ?? F = this.e.f();
            if (F != 0) {
                try {
                    String str = this.b;
                    ?? gZIPInputStream = F;
                    if (str != null) {
                        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
                        if ("gzip".equals(lowerCase)) {
                            gZIPInputStream = new GZIPInputStream(new dp1(F));
                        } else if ("x-gzip".equals(lowerCase)) {
                            gZIPInputStream = F;
                            gZIPInputStream = new GZIPInputStream(new dp1(F));
                        }
                    }
                    gZIPInputStream = F;
                    Logger logger = sm4.a;
                    F = gZIPInputStream;
                    if (this.j && logger.isLoggable(Level.CONFIG)) {
                        F = gZIPInputStream;
                        F = new cn4(gZIPInputStream, logger, this.f3822i);
                    }
                    F = gZIPInputStream;
                    this.a = F;
                } catch (EOFException unused) {
                    F.close();
                } catch (Throwable th) {
                    F.close();
                    throw th;
                }
            }
            this.k = true;
        }
        return this.a;
    }

    public final Charset b() {
        em4 em4Var = this.d;
        if (em4Var != null) {
            if (em4Var.b() != null) {
                return em4Var.b();
            }
            if (MimeTypes.BASE_TYPE_APPLICATION.equals(em4Var.a) && "json".equals(em4Var.b)) {
                return StandardCharsets.UTF_8;
            }
        }
        return StandardCharsets.ISO_8859_1;
    }

    public final void c() {
        cz6 cz6VarF = this.e.f();
        if (cz6VarF != null) {
            cz6VarF.close();
        }
    }

    public final Object d(Class cls) {
        jm4 jm4Var = this.f3821h;
        if (!jm4Var.j.equals("HEAD")) {
            int i2 = this.f;
            if (i2 / 100 != 1 && i2 != 204 && i2 != 304) {
                return jm4Var.o.a(a(), b(), cls);
            }
        }
        c();
        return null;
    }

    public final String e() {
        InputStream inputStreamA = a();
        if (inputStreamA == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = inputStreamA.read(bArr);
                if (i2 == -1) {
                    inputStreamA.close();
                    return byteArrayOutputStream.toString(b().name());
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            inputStreamA.close();
            throw th;
        }
    }
}
