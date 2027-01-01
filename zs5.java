package defpackage;

import android.animation.ObjectAnimator;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zs5 extends x3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u31 f4765i = new u31("animationFraction", 15, Float.class);
    public ObjectAnimator c;
    public final gk3 d;
    public final LinearProgressIndicatorSpec e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4766h;

    public zs5(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f = 1;
        this.e = linearProgressIndicatorSpec;
        this.d = new gk3(1);
    }

    public final void A() {
        this.g = true;
        this.f = 1;
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q13 q13Var = (q13) obj;
            LinearProgressIndicatorSpec linearProgressIndicatorSpec = this.e;
            q13Var.c = linearProgressIndicatorSpec.c[0];
            q13Var.d = linearProgressIndicatorSpec.g / 2;
        }
    }

    @Override // defpackage.x3
    public final void c() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // defpackage.x3
    public final void s() {
        A();
    }

    @Override // defpackage.x3
    public final void y() {
        if (this.c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f4765i, 0.0f, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new i5(this, 9));
        }
        A();
        this.c.start();
    }

    @Override // defpackage.x3
    public final void w() {
    }

    @Override // defpackage.x3
    public final void z() {
    }

    @Override // defpackage.x3
    public final void v(rg0 rg0Var) {
    }
}
