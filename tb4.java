package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Gravity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tb4 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final Rect c = new Rect();
    public static final Rect d = new Rect();

    public static void a(og9 og9Var, Point point) {
        Rect rect = d;
        c(og9Var, rect);
        int i2 = og9Var.o;
        Rect rect2 = c;
        Gravity.apply(i2, 0, 0, rect, rect2);
        point.set(rect2.left, rect2.top);
    }

    public static void b(Matrix matrix, og9 og9Var, Rect rect) {
        float f = og9Var.f;
        float f2 = og9Var.g;
        RectF rectF = b;
        rectF.set(0.0f, 0.0f, f, f2);
        matrix.mapRect(rectF);
        int iRound = Math.round(rectF.width());
        int iRound2 = Math.round(rectF.height());
        int i2 = og9Var.a;
        int i3 = og9Var.b;
        Rect rect2 = c;
        rect2.set(0, 0, i2, i3);
        Gravity.apply(og9Var.o, iRound, iRound2, rect2, rect);
    }

    public static void c(og9 og9Var, Rect rect) {
        int i2 = og9Var.a;
        int i3 = og9Var.b;
        Rect rect2 = c;
        rect2.set(0, 0, i2, i3);
        int i4 = og9Var.o;
        boolean z = og9Var.e;
        Gravity.apply(i4, z ? og9Var.c : og9Var.a, z ? og9Var.d : og9Var.b, rect2, rect);
    }
}
