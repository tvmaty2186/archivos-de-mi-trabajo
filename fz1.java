package defpackage;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fz1 implements q7a {
    public final int a;
    public final int b;
    public nu8 c;

    public fz1(int i2) {
        if (!hya.U(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            zg0.p("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
            throw null;
        }
        this.a = Integer.MIN_VALUE;
        this.b = Integer.MIN_VALUE;
    }

    @Override // defpackage.q7a
    public final void d(nu8 nu8Var) {
        this.c = nu8Var;
    }

    @Override // defpackage.q7a
    public final void f(a aVar) throws Throwable {
        aVar.l(this.a, this.b);
    }

    @Override // defpackage.q7a
    public final nu8 getRequest() {
        return this.c;
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
    }

    @Override // defpackage.yr5
    public final void onStart() {
    }

    @Override // defpackage.yr5
    public final void onStop() {
    }

    @Override // defpackage.q7a
    public final void a(a aVar) {
    }

    @Override // defpackage.q7a
    public final void g(Drawable drawable) {
    }

    @Override // defpackage.q7a
    public void i(Drawable drawable) {
    }
}
