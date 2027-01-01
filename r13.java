package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class r13 {
    public final sg0 a;

    public r13(sg0 sg0Var) {
        this.a = sg0Var;
    }

    public abstract void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2);

    public abstract void b(Canvas canvas, Paint paint, int i2, int i3);

    public abstract void c(Canvas canvas, Paint paint, q13 q13Var, int i2);

    public abstract void d(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4);

    public abstract int e();

    public abstract int f();
}
