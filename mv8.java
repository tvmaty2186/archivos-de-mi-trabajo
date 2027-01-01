package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class mv8 implements ComponentCallbacks2, yr5 {
    public static final rv8 k = (rv8) ((rv8) new rv8().f(Bitmap.class)).o();
    public static final rv8 l = (rv8) ((rv8) new rv8().f(q84.class)).o();
    public static final rv8 m = (rv8) ((rv8) ((rv8) new rv8().h(pv2.c)).v(Priority.LOW)).z(true);
    public final a a;
    public final Context b;
    public final pr5 c;
    public final hm9 d;
    public final qv8 e;
    public final t7a f;
    public final gi5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mn1 f3671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f3672i;
    public rv8 j;

    public mv8(a aVar, pr5 pr5Var, qv8 qv8Var, Context context) {
        rv8 rv8Var;
        hm9 hm9Var = new hm9(7);
        h36 h36Var = aVar.f;
        this.f = new t7a();
        gi5 gi5Var = new gi5(this, 21);
        this.g = gi5Var;
        this.a = aVar;
        this.c = pr5Var;
        this.e = qv8Var;
        this.d = hm9Var;
        this.b = context;
        Context applicationContext = context.getApplicationContext();
        lv8 lv8Var = new lv8(this, hm9Var);
        h36Var.getClass();
        mn1 x62Var = pq1.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0 ? new x62(applicationContext, lv8Var) : new xa7();
        this.f3671h = x62Var;
        if (hya.T()) {
            hya.I().post(gi5Var);
        } else {
            pr5Var.i(this);
        }
        pr5Var.i(x62Var);
        this.f3672i = new CopyOnWriteArrayList(aVar.c.e);
        h94 h94Var = aVar.c;
        synchronized (h94Var) {
            try {
                if (h94Var.j == null) {
                    h94Var.j = (rv8) h94Var.d.build().o();
                }
                rv8Var = h94Var.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        u(rv8Var);
        synchronized (aVar.g) {
            try {
                if (aVar.g.contains(this)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                aVar.g.add(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public wu8 c(Class cls) {
        return new wu8(this.a, this, cls, this.b);
    }

    public wu8 h() {
        return c(Bitmap.class).a(k);
    }

    public wu8 j() {
        return c(Drawable.class);
    }

    public wu8 k() {
        return c(q84.class).a(l);
    }

    public final void l(q7a q7aVar) {
        if (q7aVar == null) {
            return;
        }
        boolean zV = v(q7aVar);
        nu8 request = q7aVar.getRequest();
        if (zV) {
            return;
        }
        a aVar = this.a;
        synchronized (aVar.g) {
            try {
                ArrayList arrayList = aVar.g;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        if (request != null) {
                            q7aVar.d(null);
                            request.clear();
                            return;
                        }
                        return;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((mv8) obj).v(q7aVar)) {
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wu8 m() {
        return c(File.class).a(m);
    }

    public wu8 n(Drawable drawable) {
        return j().O(drawable);
    }

    public wu8 o(File file) {
        return j().P(file);
    }

    @Override // defpackage.yr5
    public final synchronized void onDestroy() {
        try {
            this.f.onDestroy();
            ArrayList arrayListG = hya.G(this.f.a);
            int size = arrayListG.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListG.get(i3);
                i3++;
                l((q7a) obj);
            }
            this.f.a.clear();
            hm9 hm9Var = this.d;
            ArrayList arrayListG2 = hya.G((Set) hm9Var.c);
            int size2 = arrayListG2.size();
            while (i2 < size2) {
                Object obj2 = arrayListG2.get(i2);
                i2++;
                hm9Var.a((nu8) obj2);
            }
            ((HashSet) hm9Var.d).clear();
            this.c.m(this);
            this.c.m(this.f3671h);
            hya.I().removeCallbacks(this.g);
            a aVar = this.a;
            synchronized (aVar.g) {
                if (!aVar.g.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                aVar.g.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.yr5
    public final synchronized void onStart() {
        t();
        this.f.onStart();
    }

    @Override // defpackage.yr5
    public final synchronized void onStop() {
        s();
        this.f.onStop();
    }

    public wu8 p(Integer num) {
        return j().Q(num);
    }

    public wu8 q(Object obj) {
        return j().R(obj);
    }

    public wu8 r(String str) {
        return j().S(str);
    }

    public final synchronized void s() {
        hm9 hm9Var = this.d;
        hm9Var.b = true;
        ArrayList arrayListG = hya.G((Set) hm9Var.c);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            nu8 nu8Var = (nu8) obj;
            if (nu8Var.isRunning()) {
                nu8Var.pause();
                ((HashSet) hm9Var.d).add(nu8Var);
            }
        }
    }

    public final synchronized void t() {
        hm9 hm9Var = this.d;
        int i2 = 0;
        hm9Var.b = false;
        ArrayList arrayListG = hya.G((Set) hm9Var.c);
        int size = arrayListG.size();
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            nu8 nu8Var = (nu8) obj;
            if (!nu8Var.e() && !nu8Var.isRunning()) {
                nu8Var.j();
            }
        }
        ((HashSet) hm9Var.d).clear();
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    public synchronized void u(rv8 rv8Var) {
        this.j = (rv8) ((rv8) rv8Var.clone()).b();
    }

    public final synchronized boolean v(q7a q7aVar) {
        nu8 request = q7aVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.a(request)) {
            return false;
        }
        this.f.a.remove(q7aVar);
        q7aVar.d(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
    }
}
