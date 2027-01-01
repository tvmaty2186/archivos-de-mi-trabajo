package defpackage;

import com.facebook.common.internal.ImmutableSet;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class og0 {
    public static final ImmutableSet m = ImmutableSet.of((Object[]) new String[]{"id", "uri_source"});
    public static final Object n = new Object();
    public final ut4 a;
    public final String b;
    public final d88 c;
    public final Object d;
    public final ImageRequest$RequestLevel e;
    public final HashMap f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Priority f3805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3806i;
    public boolean j;
    public final ArrayList k;
    public final jt4 l;

    public og0(ut4 ut4Var, String str, String str2, d88 d88Var, Object obj, ImageRequest$RequestLevel imageRequest$RequestLevel, boolean z, boolean z2, Priority priority, jt4 jt4Var) {
        this.a = ut4Var;
        this.b = str;
        HashMap map = new HashMap();
        this.f = map;
        map.put("id", str);
        map.put("uri_source", ut4Var == null ? "null-request" : ut4Var.b);
        this.c = d88Var;
        this.d = obj == null ? n : obj;
        this.e = imageRequest$RequestLevel;
        this.g = z;
        this.f3805h = priority;
        this.f3806i = z2;
        this.j = false;
        this.k = new ArrayList();
        this.l = jt4Var;
    }

    public static void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pg0) obj).b();
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pg0) obj).c();
        }
    }

    public static void d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pg0) obj).d();
        }
    }

    public final void a(pg0 pg0Var) {
        boolean z;
        synchronized (this) {
            this.k.add(pg0Var);
            z = this.j;
        }
        if (z) {
            pg0Var.a();
        }
    }

    public final void e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.j) {
                arrayList = null;
            } else {
                this.j = true;
                arrayList = new ArrayList(this.k);
            }
        }
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((pg0) obj).a();
        }
    }

    public final synchronized boolean f() {
        return this.f3806i;
    }

    public final synchronized boolean g() {
        return this.g;
    }

    public final void h(Object obj, String str) {
        if (m.contains(str)) {
            return;
        }
        this.f.put(str, obj);
    }

    public final void i(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            h(entry.getValue(), (String) entry.getKey());
        }
    }

    public final void j(String str, String str2) {
        HashMap map = this.f;
        map.put("origin", str);
        map.put("origin_sub", str2);
    }
}
