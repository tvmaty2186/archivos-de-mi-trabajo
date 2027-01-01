package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sh7 {
    public final v a;
    public int b = Integer.MIN_VALUE;
    public final Rect c = new Rect();

    public sh7(v vVar) {
        this.a = vVar;
    }

    public static sh7 a(v vVar, int i2) {
        if (i2 == 0) {
            return new m(vVar);
        }
        if (i2 == 1) {
            return new n(vVar);
        }
        zg0.p("invalid orientation");
        return null;
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return l() - this.b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i2);
}
