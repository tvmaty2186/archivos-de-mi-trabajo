package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.google.api.client.http.HttpResponseException;
import io.opencensus.trace.MessageEvent$Type;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jm4 {
    public static final String s;
    public bm4 a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public swa f3410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final sm4 f3411i;
    public String j;
    public k74 k;
    public hw1 n;
    public dk5 o;
    public final dm4 b = new dm4();
    public final dm4 c = new dm4();
    public final int d = 10;
    public final int e = 16384;
    public final boolean f = true;
    public final boolean g = true;
    public int l = 20000;
    public final int m = 20000;
    public final boolean p = true;
    public boolean q = true;
    public final k53 r = mf7.c;

    static {
        String property = "unknown-version";
        try {
            InputStream resourceAsStream = jm4.class.getResourceAsStream("/com/google/api/client/http/google-http-client.properties");
            if (resourceAsStream != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(resourceAsStream);
                    property = properties.getProperty("google-http-client.version");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException unused) {
        }
        s = yz0.h("Google-HTTP-Java-Client/", property, " (gzip)");
    }

    public jm4(sm4 sm4Var) {
        this.f3411i = sm4Var;
        d(null);
    }

    public static void a(sq9 sq9Var, String str, String str2) {
        if (str2 != null) {
            sq9Var.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x02be  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:119:0x0306  */
    /* JADX WARN: Code duplicated, block: B:121:0x0319  */
    /* JADX WARN: Code duplicated, block: B:124:0x0327  */
    /* JADX WARN: Code duplicated, block: B:125:0x032a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0358  */
    /* JADX WARN: Code duplicated, block: B:130:0x0359 A[Catch: all -> 0x03de, IOException -> 0x03e0, TryCatch #4 {IOException -> 0x03e0, blocks: (B:127:0x0348, B:131:0x035c, B:168:0x03d4, B:170:0x03da, B:175:0x03e2, B:130:0x0359), top: B:188:0x0348, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0371 A[Catch: all -> 0x037a, TryCatch #3 {all -> 0x037a, blocks: (B:134:0x0369, B:136:0x0371, B:138:0x0375, B:143:0x037f, B:146:0x038b, B:148:0x038e), top: B:186:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0375 A[Catch: all -> 0x037a, TryCatch #3 {all -> 0x037a, blocks: (B:134:0x0369, B:136:0x0371, B:138:0x0375, B:143:0x037f, B:146:0x038b, B:148:0x038e), top: B:186:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x037c  */
    /* JADX WARN: Code duplicated, block: B:148:0x038e A[Catch: all -> 0x037a, TRY_LEAVE, TryCatch #3 {all -> 0x037a, blocks: (B:134:0x0369, B:136:0x0371, B:138:0x0375, B:143:0x037f, B:146:0x038b, B:148:0x038e), top: B:186:0x0369 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0392  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c2 A[LOOP:0: B:22:0x0065->B:164:0x03c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x0397 A[EDGE_INSN: B:191:0x0397->B:153:0x0397 BREAK  A[LOOP:0: B:22:0x0065->B:164:0x03c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:57:0x015f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0200  */
    /* JADX WARN: Code duplicated, block: B:73:0x0223  */
    /* JADX WARN: Code duplicated, block: B:75:0x022d  */
    /* JADX WARN: Code duplicated, block: B:80:0x023e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0253 A[LOOP:2: B:83:0x024d->B:85:0x0253, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x026e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0272  */
    /* JADX WARN: Code duplicated, block: B:92:0x0275  */
    /* JADX WARN: Code duplicated, block: B:94:0x027b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0291  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x02be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x02d8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final om4 b() throws IOException {
        StringBuilder sbN;
        StringBuilder sb;
        String strK;
        dm4 dm4Var;
        boolean z;
        Integer num;
        dm4 dm4Var2;
        HashSet hashSet;
        int i2;
        swa wj1Var;
        Object obj;
        boolean z2;
        kx1 kx1Var;
        rha rhaVarA;
        String headerField;
        boolean z3;
        int i3;
        hw1 hw1Var;
        boolean zHandleResponse;
        em4 em4Var;
        String strA;
        String str;
        swa swaVar;
        long j;
        String strConcat;
        mv0 mv0Var;
        String key;
        dm4 dm4Var3;
        Object value;
        yk3 yk3VarA;
        String str2;
        Iterator it;
        byte b = 0;
        xz8.i(this.d >= 0);
        int i4 = this.d;
        this.j.getClass();
        this.k.getClass();
        k53 k53Var = this.r;
        String str3 = mf7.b;
        k53Var.getClass();
        cq1 cq1Var = cq1.d;
        ((vba) aq1.a).getClass();
        cq1 cq1Var2 = (cq1) vba.b.get();
        if (cq1Var2 == null) {
            cq1Var2 = cq1Var;
        }
        if (cq1Var2 != null) {
            cq1Var = cq1Var2;
        }
        nu3 nu3Var = yq1.a;
        gf8.m(cq1Var, "context");
        nu3Var.getClass();
        cp7 cp7Var = (cp7) cq1Var.a.a;
        Object objB = cp7Var == null ? null : cp7Var.b(nu3Var.hashCode(), 0, nu3Var);
        if (objB == null) {
            objB = null;
        }
        if (((sq9) objB) == null) {
            rn0 rn0Var = rn0.c;
        }
        gf8.m(str3, "name");
        rn0 rn0Var2 = rn0.c;
        om4 om4Var = null;
        while (true) {
            rn0Var2.getClass();
            gf8.m(sq9.b, "attributes");
            if (om4Var != null) {
                om4Var.c();
            }
            bm4 bm4Var = this.a;
            if (bm4Var != null) {
                bm4Var.intercept(this);
            }
            String strBuild = this.k.build();
            a(rn0Var2, "http.method", this.j);
            a(rn0Var2, "http.host", this.k.getHost());
            a(rn0Var2, "http.path", this.k.getRawPath());
            a(rn0Var2, "http.url", strBuild);
            sm4 sm4Var = this.f3411i;
            String str4 = this.j;
            dz6 dz6Var = (dz6) sm4Var;
            dz6Var.getClass();
            mq5.k(Arrays.binarySearch(dz6.c, str4) >= 0 ? 1 : b, "HTTP method %s not supported", str4);
            URL url = new URL(strBuild);
            Proxy proxy = (Proxy) dz6Var.b.b;
            HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
            httpURLConnection.setRequestMethod(str4);
            q53 q53Var = new q53(httpURLConnection);
            Logger logger = sm4.a;
            byte b2 = (this.f && logger.isLoggable(Level.CONFIG)) ? (byte) 1 : b;
            try {
                try {
                    try {
                        try {
                            if (b2 != 0) {
                                sbN = js1.n("-------------- REQUEST  --------------");
                                String str5 = wy9.a;
                                sbN.append(str5);
                                sbN.append(this.j);
                                sbN.append(' ');
                                sbN.append(strBuild);
                                sbN.append(str5);
                                if (this.g) {
                                    sb = new StringBuilder("curl -v --compressed");
                                    if (!this.j.equals("GET")) {
                                        sb.append(" -X ");
                                        sb.append(this.j);
                                    }
                                }
                                strK = this.b.k();
                                if (strK == null) {
                                    dm4 dm4Var4 = this.b;
                                    String str6 = s;
                                    dm4Var4.s(str6);
                                    a(rn0Var2, "http.user_agent", str6);
                                } else {
                                    StringBuilder sbS = ij6.s(strK, " ");
                                    sbS.append(s);
                                    this.b.s(sbS.toString());
                                }
                                dm4Var = this.b;
                                if (dm4Var != null) {
                                    z = 1;
                                } else {
                                    z = b;
                                }
                                xz8.j(z, "headers should not be null.");
                                if (mf7.e != null || mf7.f == null || rn0Var2 == rn0.c) {
                                    num = null;
                                } else {
                                    gb1 gb1Var = mf7.e;
                                    tq9 tq9Var = rn0Var2.a;
                                    num = null;
                                    k53 k53Var2 = mf7.f;
                                    gb1Var.getClass();
                                    xz8.o(tq9Var, "spanContext");
                                    xz8.o(k53Var2, "setter");
                                    xz8.o(dm4Var, "carrier");
                                    StringBuilder sb2 = new StringBuilder();
                                    char[] cArr = new char[32];
                                    pk0.b(cArr, b);
                                    pk0.b(cArr, 16);
                                    sb2.append(new String(cArr));
                                    sb2.append('/');
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                    byte[] bArr = new byte[8];
                                    bArr[7] = b;
                                    bArr[6] = b;
                                    bArr[5] = b;
                                    bArr[4] = b;
                                    bArr[3] = b;
                                    bArr[2] = b;
                                    bArr[1] = b;
                                    bArr[b] = b;
                                    byteBufferAllocate.put(bArr);
                                    sb2.append(c94.I(10, byteBufferAllocate.getLong(b)));
                                    sb2.append(";o=0");
                                    dm4Var.l("X-Cloud-Trace-Context", sb2.toString());
                                }
                                dm4Var2 = this.b;
                                hashSet = new HashSet();
                                for (Map.Entry<String, Object> entry : dm4Var2.entrySet()) {
                                    key = entry.getKey();
                                    int i5 = i4;
                                    dm4Var3 = dm4Var2;
                                    mq5.k(hashSet.add(key), "multiple headers of the same name (headers are case insensitive): %s", key);
                                    value = entry.getValue();
                                    if (value == null) {
                                        yk3VarA = dm4Var3.getClassInfo().a(key);
                                        if (yk3VarA != null) {
                                            key = yk3VarA.d;
                                        }
                                        str2 = key;
                                        Class<?> cls = value.getClass();
                                        if (!(value instanceof Iterable) || cls.isArray()) {
                                            it = tv.K(value).iterator();
                                            while (it.hasNext()) {
                                                dm4.a(logger, sbN, sb, q53Var, str2, it.next());
                                            }
                                        } else {
                                            dm4.a(logger, sbN, sb, q53Var, str2, value);
                                        }
                                    }
                                    i4 = i5;
                                    dm4Var2 = dm4Var3;
                                }
                                i2 = i4;
                                this.b.s(strK);
                                wj1Var = this.f3410h;
                                obj = wj1Var;
                                if (wj1Var != 0) {
                                    em4Var = wj1Var.a;
                                    if (em4Var == null) {
                                        str = num;
                                    } else {
                                        strA = em4Var.a();
                                    }
                                    if (b2 != 0) {
                                        str = strA;
                                        Logger logger2 = sm4.a;
                                        Level level = Level.CONFIG;
                                        wj1Var = new wj1(wj1Var, logger2, this.e);
                                    }
                                    str = strA;
                                    swaVar = this.f3410h;
                                    if (swaVar.b == -1) {
                                        mv0Var = new mv0(0);
                                        try {
                                            swaVar.writeTo(mv0Var);
                                            mv0Var.close();
                                            swaVar.b = mv0Var.b;
                                        } catch (Throwable th) {
                                            mv0Var.close();
                                            throw th;
                                        }
                                    }
                                    j = swaVar.b;
                                    if (b2 != 0) {
                                        if (str != 0) {
                                            strConcat = "Content-Type: ".concat(str);
                                            sbN.append(strConcat);
                                            sbN.append(wy9.a);
                                            if (sb != null) {
                                                sb.append(" -H '" + strConcat + "'");
                                            }
                                        }
                                        if (j >= 0) {
                                            sbN.append("Content-Length: " + j);
                                            sbN.append(wy9.a);
                                        }
                                    }
                                    if (sb != null) {
                                        sb.append(" -d '@-'");
                                    }
                                    q53Var.c = str;
                                    q53Var.b = j;
                                    q53Var.d = wj1Var;
                                    obj = wj1Var;
                                }
                                if (b2 != 0) {
                                    logger.config(sbN.toString());
                                    if (sb != null) {
                                        sb.append(" -- '");
                                        sb.append(strBuild.replaceAll("'", "'\"'\"'"));
                                        sb.append("'");
                                        if (obj != null) {
                                            sb.append(" << $$$");
                                        }
                                        logger.config(sb.toString());
                                    }
                                }
                                if (i2 > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                int i6 = this.l;
                                int i7 = this.m;
                                HttpURLConnection httpURLConnection2 = (HttpURLConnection) q53Var.e;
                                httpURLConnection2.setReadTimeout(i7);
                                httpURLConnection2.setConnectTimeout(i6);
                                this.r.getClass();
                                kx1Var = new kx1(rn0Var2);
                                mf7.b(rn0Var2, MessageEvent$Type.SENT);
                                rhaVarA = q53Var.a();
                                headerField = ((HttpURLConnection) rhaVarA.d).getHeaderField(HttpHeaders.CONTENT_LENGTH);
                                if (headerField == null) {
                                    Long.parseLong(headerField);
                                }
                                mf7.b(rn0Var2, MessageEvent$Type.RECEIVED);
                                om4Var = new om4(this, rhaVarA);
                                kx1Var.close();
                                if (d94.F(om4Var.f)) {
                                    z3 = false;
                                } else {
                                    hw1Var = this.n;
                                    if (hw1Var != null) {
                                        zHandleResponse = hw1Var.handleResponse(this, om4Var, z2);
                                    } else {
                                        zHandleResponse = false;
                                    }
                                    if (!zHandleResponse && c(om4Var.f, this.c)) {
                                        zHandleResponse = true;
                                    }
                                    z3 = z2 & zHandleResponse;
                                    if (z3) {
                                        om4Var.c();
                                    }
                                }
                                i3 = i2 - 1;
                                if (!z3) {
                                    break;
                                }
                                i4 = i3;
                                b = 0;
                            } else {
                                sbN = null;
                            }
                            if (d94.F(om4Var.f)) {
                                hw1Var = this.n;
                                if (hw1Var != null) {
                                    zHandleResponse = hw1Var.handleResponse(this, om4Var, z2);
                                } else {
                                    zHandleResponse = false;
                                }
                                if (!zHandleResponse) {
                                    zHandleResponse = true;
                                }
                                z3 = z2 & zHandleResponse;
                                if (z3) {
                                    om4Var.c();
                                }
                            } else {
                                z3 = false;
                            }
                            i3 = i2 - 1;
                            if (!z3) {
                                break;
                                break;
                            }
                            i4 = i3;
                            b = 0;
                        } catch (Throwable th2) {
                            ((HttpURLConnection) om4Var.e.d).disconnect();
                            om4Var.c();
                            throw th2;
                        }
                        om4Var = new om4(this, rhaVarA);
                        kx1Var.close();
                    } catch (Throwable th3) {
                        cz6 cz6VarF = rhaVarA.f();
                        if (cz6VarF != null) {
                            cz6VarF.close();
                        }
                        throw th3;
                    }
                    rhaVarA = q53Var.a();
                    headerField = ((HttpURLConnection) rhaVarA.d).getHeaderField(HttpHeaders.CONTENT_LENGTH);
                    if (headerField == null) {
                        Long.parseLong(headerField);
                    }
                    mf7.b(rn0Var2, MessageEvent$Type.RECEIVED);
                } catch (IOException e) {
                    mf7.a(num);
                    throw e;
                }
            } catch (Throwable th4) {
                kx1Var.close();
                throw th4;
            }
            sb = null;
            strK = this.b.k();
            if (strK == null) {
                dm4 dm4Var5 = this.b;
                String str7 = s;
                dm4Var5.s(str7);
                a(rn0Var2, "http.user_agent", str7);
            } else {
                StringBuilder sbS2 = ij6.s(strK, " ");
                sbS2.append(s);
                this.b.s(sbS2.toString());
            }
            dm4Var = this.b;
            if (dm4Var != null) {
                z = 1;
            } else {
                z = b;
            }
            xz8.j(z, "headers should not be null.");
            if (mf7.e != null) {
                num = null;
            } else {
                num = null;
            }
            dm4Var2 = this.b;
            hashSet = new HashSet();
            while (r8.hasNext()) {
                key = entry.getKey();
                int i8 = i4;
                dm4Var3 = dm4Var2;
                mq5.k(hashSet.add(key), "multiple headers of the same name (headers are case insensitive): %s", key);
                value = entry.getValue();
                if (value == null) {
                    yk3VarA = dm4Var3.getClassInfo().a(key);
                    if (yk3VarA != null) {
                        key = yk3VarA.d;
                    }
                    str2 = key;
                    Class<?> cls2 = value.getClass();
                    if (value instanceof Iterable) {
                        it = tv.K(value).iterator();
                        while (it.hasNext()) {
                            dm4.a(logger, sbN, sb, q53Var, str2, it.next());
                        }
                    } else {
                        it = tv.K(value).iterator();
                        while (it.hasNext()) {
                            dm4.a(logger, sbN, sb, q53Var, str2, it.next());
                        }
                    }
                }
                i4 = i8;
                dm4Var2 = dm4Var3;
            }
            i2 = i4;
            this.b.s(strK);
            wj1Var = this.f3410h;
            obj = wj1Var;
            if (wj1Var != 0) {
                em4Var = wj1Var.a;
                if (em4Var == null) {
                    str = num;
                } else {
                    strA = em4Var.a();
                }
                if (b2 != 0) {
                    str = strA;
                    Logger logger3 = sm4.a;
                    Level level2 = Level.CONFIG;
                    wj1Var = new wj1(wj1Var, logger3, this.e);
                }
                str = strA;
                swaVar = this.f3410h;
                if (swaVar.b == -1) {
                    mv0Var = new mv0(0);
                    swaVar.writeTo(mv0Var);
                    mv0Var.close();
                    swaVar.b = mv0Var.b;
                }
                j = swaVar.b;
                if (b2 != 0) {
                    if (str != 0) {
                        strConcat = "Content-Type: ".concat(str);
                        sbN.append(strConcat);
                        sbN.append(wy9.a);
                        if (sb != null) {
                            sb.append(" -H '" + strConcat + "'");
                        }
                    }
                    if (j >= 0) {
                        sbN.append("Content-Length: " + j);
                        sbN.append(wy9.a);
                    }
                }
                if (sb != null) {
                    sb.append(" -d '@-'");
                }
                q53Var.c = str;
                q53Var.b = j;
                q53Var.d = wj1Var;
                obj = wj1Var;
            }
            if (b2 != 0) {
                logger.config(sbN.toString());
                if (sb != null) {
                    sb.append(" -- '");
                    sb.append(strBuild.replaceAll("'", "'\"'\"'"));
                    sb.append("'");
                    if (obj != null) {
                        sb.append(" << $$$");
                    }
                    logger.config(sb.toString());
                }
            }
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i9 = this.l;
            int i10 = this.m;
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) q53Var.e;
            httpURLConnection3.setReadTimeout(i10);
            httpURLConnection3.setConnectTimeout(i9);
            this.r.getClass();
            kx1Var = new kx1(rn0Var2);
            mf7.b(rn0Var2, MessageEvent$Type.SENT);
        }
        mf7.a(Integer.valueOf(om4Var.f));
        if (!this.q || d94.F(om4Var.f)) {
            return om4Var;
        }
        try {
            throw new HttpResponseException(om4Var);
        } catch (Throwable th5) {
            ((HttpURLConnection) om4Var.e.d).disconnect();
            om4Var.c();
            throw th5;
        }
    }

    public final boolean c(int i2, dm4 dm4Var) {
        String strJ = dm4Var.j();
        if (!this.p) {
            return false;
        }
        if (i2 != 307 && i2 != 308) {
            switch (i2) {
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        if (strJ == null) {
            return false;
        }
        this.k = new k74(this.k.toURL(strJ));
        if (i2 == 303) {
            d("GET");
            this.f3410h = null;
        }
        dm4 dm4Var2 = this.b;
        dm4Var2.m(null);
        dm4Var2.n();
        dm4Var2.p();
        dm4Var2.o();
        dm4Var2.r();
        dm4Var2.q();
        return true;
    }

    public final void d(String str) {
        xz8.i(str == null || em4.f.matcher(str).matches());
        this.j = str;
    }
}
