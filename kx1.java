package defpackage;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kx1 implements Closeable {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public kx1(sq9 sq9Var) {
        cq1 cq1Var = cq1.d;
        bq1 bq1Var = aq1.a;
        ((vba) bq1Var).getClass();
        ThreadLocal threadLocal = vba.b;
        cq1 cq1Var2 = (cq1) threadLocal.get();
        cq1Var2 = cq1Var2 == null ? cq1Var : cq1Var2;
        cq1Var2 = cq1Var2 == null ? cq1Var : cq1Var2;
        nu3 nu3Var = yq1.a;
        gf8.m(cq1Var2, "context");
        nu3 nu3Var2 = yq1.a;
        cp7 cp7Var = (cp7) cq1Var2.a.a;
        cq1 cq1Var3 = new cq1(cq1Var2, cp7Var == null ? new gb6(new ap7(1, nu3Var2, sq9Var)) : new gb6(cp7Var.a(nu3Var2.hashCode(), nu3Var2, sq9Var, 0)));
        ((vba) bq1Var).getClass();
        cq1 cq1Var4 = (cq1) threadLocal.get();
        cq1Var4 = cq1Var4 == null ? cq1Var : cq1Var4;
        threadLocal.set(cq1Var3);
        this.b = cq1Var4 != null ? cq1Var4 : cq1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                cq1 cq1Var = cq1.d;
                bq1 bq1Var = aq1.a;
                ((vba) bq1Var).getClass();
                ThreadLocal threadLocal = vba.b;
                cq1 cq1Var2 = (cq1) threadLocal.get();
                if (cq1Var2 == null) {
                    cq1Var2 = cq1Var;
                }
                if (cq1Var2 == null) {
                    cq1Var2 = cq1Var;
                }
                cq1 cq1Var3 = (cq1) obj;
                cq1Var2.getClass();
                if (cq1Var3 == null) {
                    j2b.o("toAttach");
                } else {
                    ((vba) bq1Var).getClass();
                    cq1 cq1Var4 = (cq1) threadLocal.get();
                    if (cq1Var4 == null) {
                        cq1Var4 = cq1Var;
                    }
                    if (cq1Var4 != cq1Var2) {
                        vba.a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
                    }
                    if (cq1Var3 == cq1Var) {
                        threadLocal.set(null);
                    } else {
                        threadLocal.set(cq1Var3);
                    }
                }
                break;
            default:
                ((HttpURLConnection) obj).disconnect();
                break;
        }
    }

    public String d() {
        boolean z;
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.b;
        try {
            z = httpURLConnection.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
        }
        if (z) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to fetch ");
            sb.append(httpURLConnection.getURL());
            sb.append(". Failed with ");
            sb.append(httpURLConnection.getResponseCode());
            sb.append("\n");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            sb.append(sb2.toString());
            return sb.toString();
        } catch (IOException e) {
            dz5.c("get error failed ");
            return e.getMessage();
        }
    }

    public kx1(HttpURLConnection httpURLConnection) {
        this.b = httpURLConnection;
    }
}
