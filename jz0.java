package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.android.volley.Request$Priority;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jz0 implements Comparable {
    public final uib a;
    public final int b;
    public final String c;
    public final int d;
    public final Object e;
    public final cv8 f;
    public Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public tv8 f3447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3448i;
    public final boolean j;
    public boolean k;
    public final vz l;
    public hx0 m;
    public pz n;
    public final Object o;
    public final cv8 p;

    public jz0(String str, cv8 cv8Var, cv8 cv8Var2) {
        Uri uri;
        String host;
        this.a = uib.c ? new uib() : null;
        this.e = new Object();
        this.f3448i = true;
        int iHashCode = 0;
        this.j = false;
        this.k = false;
        this.m = null;
        this.b = 1;
        this.c = str;
        this.f = cv8Var2;
        vz vzVar = new vz(3);
        vzVar.b = 2500;
        this.l = vzVar;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.d = iHashCode;
        this.o = new Object();
        this.p = cv8Var;
    }

    public final void a(String str) {
        if (uib.c) {
            this.a.a(Thread.currentThread().getId(), str);
        }
    }

    public final void b(String str) {
        tv8 tv8Var = this.f3447h;
        if (tv8Var != null) {
            synchronized (((HashSet) tv8Var.b)) {
                ((HashSet) tv8Var.b).remove(this);
            }
            synchronized (((ArrayList) tv8Var.j)) {
                try {
                    Iterator it = ((ArrayList) tv8Var.j).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (uib.c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new lu8(0, id, this, str));
            } else {
                this.a.a(id, str);
                this.a.b(toString());
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jz0 jz0Var = (jz0) obj;
        Request$Priority request$Priority = Request$Priority.LOW;
        jz0Var.getClass();
        return this.g.intValue() - jz0Var.g.intValue();
    }

    public final String d() {
        String str = this.c;
        int i2 = this.b;
        if (i2 == 0 || i2 == -1) {
            return str;
        }
        return Integer.toString(i2) + '-' + str;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.e) {
            z = this.j;
        }
        return z;
    }

    public final void f() {
        pz pzVar;
        synchronized (this.e) {
            pzVar = this.n;
        }
        if (pzVar != null) {
            pzVar.e0(this);
        }
    }

    public final void g(h20 h20Var) {
        pz pzVar;
        List list;
        synchronized (this.e) {
            pzVar = this.n;
        }
        if (pzVar != null) {
            hx0 hx0Var = (hx0) h20Var.c;
            if (hx0Var == null || hx0Var.e < System.currentTimeMillis()) {
                pzVar.e0(this);
                return;
            }
            String strD = d();
            synchronized (pzVar) {
                list = (List) ((HashMap) pzVar.a).remove(strD);
            }
            if (list != null) {
                if (vib.a) {
                    vib.c("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strD);
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((mx0) pzVar.b).d.Q((jz0) it.next(), h20Var, null);
                }
            }
        }
    }

    public final h20 h(m07 m07Var) {
        String str;
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        hx0 hx0Var;
        Map map = m07Var.c;
        byte[] bArr = m07Var.b;
        try {
            str = new String(bArr, c94.w(map));
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = (String) map.get(HttpHeaders.DATE);
        long jX = str2 != null ? c94.x(str2) : 0L;
        String str3 = (String) map.get(HttpHeaders.CACHE_CONTROL);
        int i2 = 0;
        if (str3 != null) {
            String[] strArrSplit = str3.split(",", 0);
            z = false;
            j2 = 0;
            j3 = 0;
            j = 0;
            while (i2 < strArrSplit.length) {
                String strTrim = strArrSplit[i2].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    hx0Var = null;
                    return new h20(str, hx0Var);
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j2 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused2) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j3 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z = true;
                }
                i2++;
            }
            i2 = 1;
        } else {
            j = 0;
            z = false;
            j2 = 0;
            j3 = 0;
        }
        String str4 = (String) map.get(HttpHeaders.EXPIRES);
        long jX2 = str4 != null ? c94.x(str4) : j;
        String str5 = (String) map.get(HttpHeaders.LAST_MODIFIED);
        long jX3 = str5 != null ? c94.x(str5) : j;
        String str6 = (String) map.get("ETag");
        if (i2 != 0) {
            long j6 = (j2 * 1000) + jCurrentTimeMillis;
            j4 = j6;
            j5 = z ? j6 : (j3 * 1000) + j6;
        } else {
            j4 = (jX <= j || jX2 < jX) ? j : (jX2 - jX) + jCurrentTimeMillis;
            j5 = j4;
        }
        hx0 hx0Var2 = new hx0();
        hx0Var2.a = bArr;
        hx0Var2.b = str6;
        hx0Var2.f = j4;
        hx0Var2.e = j5;
        hx0Var2.c = jX;
        hx0Var2.d = jX3;
        hx0Var2.g = map;
        hx0Var2.f2967h = m07Var.d;
        hx0Var = hx0Var2;
        return new h20(str, hx0Var);
    }

    public final String toString() {
        String str = "0x" + Integer.toHexString(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(e() ? "[X] " : "[ ] ");
        dv9.x(sb, this.c, " ", str, " ");
        sb.append(Request$Priority.NORMAL);
        sb.append(" ");
        sb.append(this.g);
        return sb.toString();
    }
}
