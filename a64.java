package defpackage;

import android.content.Context;
import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ads.networks.gam.c;
import io.bidmachine.ads.networks.gam.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a64 {
    public final Context b;
    public final y1b c;
    public final String f;
    public final long g;
    public final b7a a = new b7a("GAMLoader");
    public final String d = "GAM";
    public final HashMap e = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y54 f32h = new y54();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f33i = new ArrayList();
    public final WeakHashMap j = new WeakHashMap();
    public final Object k = new Object();
    public final Object l = new Object();

    public a64(Context context, y1b y1bVar, HashMap map, String str, long j) {
        this.b = context;
        this.c = y1bVar;
        this.f = str;
        this.g = j;
        for (AdsFormat adsFormat : AdsFormat.values()) {
            c64 c64Var = (c64) map.get(adsFormat);
            if (c64Var != null) {
                ArrayList arrayList = c64Var.b;
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList, new v54(1));
                    this.e.put(c64Var.a, c64Var);
                }
            }
        }
    }

    public final f a(String str) {
        boolean zContainsValue;
        synchronized (this.k) {
            ArrayList arrayList = this.f33i;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    return null;
                }
                Object obj = arrayList.get(i2);
                i2++;
                f fVar = (f) obj;
                if (fVar.d.a.equals(str)) {
                    synchronized (this.l) {
                        zContainsValue = this.j.containsValue(fVar);
                    }
                    if (!zContainsValue) {
                        return fVar;
                    }
                }
            }
        }
    }

    public final f b(NetworkAdUnit networkAdUnit) {
        f fVar;
        synchronized (this.l) {
            fVar = (f) this.j.get(networkAdUnit);
        }
        return fVar;
    }

    public final boolean c(AdsFormat adsFormat) {
        int i2;
        c64 c64Var = (c64) this.e.get(adsFormat);
        if (c64Var != null) {
            synchronized (this.k) {
                try {
                    ArrayList arrayList = this.f33i;
                    int size = arrayList.size();
                    i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (((f) obj).c == c64Var.a) {
                            i2++;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i2 < c64Var.c) {
                y54 y54Var = this.f32h;
                c cVar = new c(this, c64Var);
                int i4 = y54.d;
                y54Var.getClass();
                try {
                    synchronized (y54Var.c) {
                        try {
                            Map map = (Map) y54Var.b.get(adsFormat);
                            if (map != null && !map.isEmpty()) {
                                return true;
                            }
                            Future<?> futureSubmit = y54Var.a.submit(new be(y54Var, 27, cVar, adsFormat));
                            if (map == null) {
                                map = new HashMap();
                                y54Var.b.put(adsFormat, map);
                            }
                            map.put(cVar.a, futureSubmit);
                            return true;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(f fVar) {
        synchronized (this.k) {
            try {
                if (this.f33i.remove(fVar)) {
                    az5.b(this.a, new x54(fVar, 0));
                }
                f(fVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(NetworkAdUnit networkAdUnit) {
        synchronized (this.l) {
            az5.b(this.a, new w54(networkAdUnit, 0));
            this.j.remove(networkAdUnit);
        }
    }

    public final void f(f fVar) {
        synchronized (this.l) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : this.j.entrySet()) {
                    if (((f) entry.getValue()).equals(fVar)) {
                        arrayList.add((NetworkAdUnit) entry.getKey());
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    e((NetworkAdUnit) obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
