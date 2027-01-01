package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zcc {
    public static final Object f = new Object();
    public final String a;
    public final ycc b;
    public final Object c;
    public final Object d = new Object();
    public volatile Object e = null;

    public zcc(String str, Object obj, ycc yccVar) {
        this.a = str;
        this.c = obj;
        this.b = yccVar;
    }

    public final Object a(Object obj) {
        synchronized (this.d) {
        }
        if (obj != null) {
            return obj;
        }
        if (yzb.s == null) {
            return this.c;
        }
        synchronized (f) {
            try {
                if (gc1.p()) {
                    return this.e == null ? this.c : this.e;
                }
                try {
                    Iterator it = vbc.a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        zcc zccVar = (zcc) it.next();
                        if (gc1.p()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            ycc yccVar = zccVar.b;
                            if (yccVar != null) {
                                objZza = yccVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f) {
                            zccVar.e = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                ycc yccVar2 = this.b;
                if (yccVar2 == null) {
                    return this.c;
                }
                try {
                    return yccVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
