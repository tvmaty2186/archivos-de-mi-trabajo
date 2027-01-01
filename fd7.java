package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.MainActivity;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fd7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile fd7 f2760i;
    public ny2 a;
    public pz b;
    public zr0 c;
    public ly2 d;
    public iy4 e;
    public mz2 f;
    public k05 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f2761h;

    public fd7(Context context, ny2 ny2Var, pz pzVar, zr0 zr0Var, ly2 ly2Var, k05 k05Var, iy4 iy4Var, mz2 mz2Var) {
        this.f2761h = context;
        this.a = ny2Var;
        this.b = pzVar;
        this.c = zr0Var;
        this.d = ly2Var;
        this.g = k05Var;
        this.e = iy4Var;
        this.f = mz2Var;
        try {
            zr0Var = (zr0) zr0Var.getClass().getMethod("createRemitSelf", null).invoke(zr0Var, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        Objects.toString(zr0Var);
        ny2Var.f3767i = zr0Var;
    }

    public static void b(fd7 fd7Var) {
        if (f2760i != null) {
            zg0.p("OkDownload must be null.");
            return;
        }
        synchronized (fd7.class) {
            try {
                if (f2760i != null) {
                    throw new IllegalArgumentException("OkDownload must be null.");
                }
                f2760i = fd7Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static fd7 c() {
        if (f2760i == null) {
            synchronized (fd7.class) {
                try {
                    if (f2760i == null) {
                        MainActivity mainActivity = l8c.f3547i;
                        if (mainActivity == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f2760i = new fd7(mainActivity).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2760i;
    }

    public fd7 a() {
        ly2 rz2Var;
        zr0 zr0Var;
        if (this.a == null) {
            this.a = new ny2();
        }
        if (this.b == null) {
            this.b = new pz(20);
        }
        if (this.c == null) {
            try {
                zr0Var = (zr0) Class.forName("com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnSQLite").getDeclaredConstructor(Context.class).newInstance(this.f2761h);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                zr0Var = new zr0();
            }
            this.c = zr0Var;
        }
        if (this.d == null) {
            try {
                rz2Var = (ly2) xy2.class.getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                rz2Var = new rz2();
            }
            this.d = rz2Var;
        }
        if (this.g == null) {
            this.g = new k05(9);
        }
        if (this.e == null) {
            this.e = new iy4(16);
        }
        if (this.f == null) {
            mz2 mz2Var = new mz2();
            mz2Var.a = null;
            mz2Var.b = null;
            this.f = mz2Var;
        }
        fd7 fd7Var = new fd7(this.f2761h, this.a, this.b, this.c, this.d, this.g, this.e, this.f);
        Objects.toString(this.c);
        Objects.toString(this.d);
        return fd7Var;
    }

    public fd7(Context context) {
        this.f2761h = context.getApplicationContext();
    }
}
