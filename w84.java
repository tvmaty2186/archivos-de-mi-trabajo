package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w84 {
    public final au9 a;
    public final Handler b;
    public final ArrayList c;
    public final mv8 d;
    public final mn0 e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public wu8 f4471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u84 f4472i;
    public boolean j;
    public u84 k;
    public Bitmap l;
    public u84 m;
    public int n;
    public int o;
    public int p;

    public w84(a aVar, au9 au9Var, int i2, int i3, Bitmap bitmap) {
        mn0 mn0Var = aVar.a;
        h94 h94Var = aVar.c;
        mv8 mv8VarD = a.d(h94Var.getBaseContext());
        wu8 wu8VarH = a.d(h94Var.getBaseContext()).h().a(((rv8) ((rv8) ((rv8) new rv8().h(pv2.b)).F()).z(true)).t(i2, i3));
        this.c = new ArrayList();
        this.d = mv8VarD;
        Handler handler = new Handler(Looper.getMainLooper(), new v84(this, 0));
        this.e = mn0Var;
        this.b = handler;
        this.f4471h = wu8VarH;
        this.a = au9Var;
        c(csa.b, bitmap);
    }

    public final void a() {
        int i2;
        int i3;
        if (!this.f || this.g) {
            return;
        }
        u84 u84Var = this.m;
        if (u84Var != null) {
            this.m = null;
            b(u84Var);
            return;
        }
        this.g = true;
        au9 au9Var = this.a;
        x84 x84Var = au9Var.l;
        int i4 = x84Var.c;
        if (i4 <= 0 || (i3 = au9Var.k) < 0) {
            i2 = 0;
        } else {
            i2 = (i3 < 0 || i3 >= i4) ? -1 : ((t84) x84Var.e.get(i3)).f4182i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i2);
        int i5 = (au9Var.k + 1) % au9Var.l.c;
        au9Var.k = i5;
        this.k = new u84(this.b, i5, jUptimeMillis);
        wu8 wu8VarR = this.f4471h.a((rv8) new rv8().y(new tb7(Double.valueOf(Math.random())))).R(au9Var);
        wu8VarR.L(this.k, null, wu8VarR, lu0.g);
    }

    public final void b(u84 u84Var) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, u84Var).sendToTarget();
            return;
        }
        if (!this.f) {
            this.m = u84Var;
            return;
        }
        if (u84Var.g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.c(bitmap);
                this.l = null;
            }
            u84 u84Var2 = this.f4472i;
            this.f4472i = u84Var;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                q84 q84Var = (q84) arrayList.get(size);
                Object callback = q84Var.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    q84Var.stop();
                    q84Var.invalidateSelf();
                } else {
                    q84Var.invalidateSelf();
                    w84 w84Var = (w84) q84Var.a.b;
                    u84 u84Var3 = w84Var.f4472i;
                    if ((u84Var3 != null ? u84Var3.e : -1) == w84Var.a.l.c - 1) {
                        q84Var.f++;
                    }
                    int i2 = q84Var.g;
                    if (i2 != -1 && q84Var.f >= i2) {
                        q84Var.stop();
                    }
                }
            }
            if (u84Var2 != null) {
                handler.obtainMessage(2, u84Var2).sendToTarget();
            }
        }
        a();
    }

    public final void c(via viaVar, Bitmap bitmap) {
        in7.q(viaVar, "Argument must not be null");
        in7.q(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.f4471h = this.f4471h.a(new rv8().C(viaVar, true));
        this.n = hya.A(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }
}
