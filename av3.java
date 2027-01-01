package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class av3 implements l73 {
    public final Context a;
    public final oc2 b;
    public final v57 c;
    public final Object d = new Object();
    public Handler e;
    public ThreadPoolExecutor f;
    public ThreadPoolExecutor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f6c f301h;

    public av3(Context context, oc2 oc2Var) {
        abc.q(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = oc2Var;
        this.c = bv3.d;
    }

    @Override // defpackage.l73
    public final void a(f6c f6cVar) {
        synchronized (this.d) {
            this.f301h = f6cVar;
        }
        synchronized (this.d) {
            try {
                if (this.f301h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new gm1(0, "emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                this.f.execute(new qo2(this, 27));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.f301h = null;
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final qv3 c() {
        try {
            v57 v57Var = this.c;
            Context context = this.a;
            oc2 oc2Var = this.b;
            v57Var.getClass();
            m10 m10VarY = sa2.y(context, oc2Var);
            int i2 = m10VarY.b;
            if (i2 != 0) {
                my5.h(ij6.k(i2, "fetchFonts failed (", ")"));
                return null;
            }
            qv3[] qv3VarArr = (qv3[]) m10VarY.c;
            if (qv3VarArr != null && qv3VarArr.length != 0) {
                return qv3VarArr[0];
            }
            my5.h("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            x7c.o("provider not found", e);
            return null;
        }
    }
}
