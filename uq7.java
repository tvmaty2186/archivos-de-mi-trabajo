package defpackage;

import androidx.compose.ui.layout.d;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uq7 {
    public static final tq7 a = new tq7();
    public static LayoutDirection b = LayoutDirection.Ltr;
    public static int c;

    public static void a(vq7 vq7Var, int i2, int i3, float f) {
        vq7Var.getClass();
        long jD = r34.d(i2, i3);
        long jD2 = vq7Var.d();
        int i4 = c05.c;
        vq7Var.j(r34.d(((int) (jD >> 32)) + ((int) (jD2 >> 32)), ((int) (jD & 4294967295L)) + ((int) (jD2 & 4294967295L))), f, null);
    }

    public static /* synthetic */ void b(uq7 uq7Var, vq7 vq7Var, int i2, int i3) {
        uq7Var.getClass();
        a(vq7Var, i2, i3, 0.0f);
    }

    public static void c(vq7 vq7Var, long j, float f) {
        vq7Var.getClass();
        long jD = vq7Var.d();
        int i2 = c05.c;
        vq7Var.j(r34.d(((int) (j >> 32)) + ((int) (jD >> 32)), ((int) (j & 4294967295L)) + ((int) (jD & 4294967295L))), f, null);
    }

    public static /* synthetic */ void d(uq7 uq7Var, vq7 vq7Var, long j) {
        uq7Var.getClass();
        c(vq7Var, j, 0.0f);
    }

    public static void e(uq7 uq7Var, vq7 vq7Var, int i2, int i3) {
        int i4;
        uq7Var.getClass();
        vq7Var.getClass();
        long jD = r34.d(i2, i3);
        if (b == LayoutDirection.Ltr || (i4 = c) == 0) {
            long jD2 = vq7Var.d();
            int i5 = c05.c;
            vq7Var.j(r34.d(((int) (jD >> 32)) + ((int) (jD2 >> 32)), ((int) (jD & 4294967295L)) + ((int) (4294967295L & jD2))), 0.0f, null);
        } else {
            int i6 = i4 - ((int) (vq7Var.c >> 32));
            int i7 = c05.c;
            long jD3 = r34.d(i6 - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            long jD4 = vq7Var.d();
            vq7Var.j(r34.d(((int) (jD3 >> 32)) + ((int) (jD4 >> 32)), ((int) (jD3 & 4294967295L)) + ((int) (4294967295L & jD4))), 0.0f, null);
        }
    }

    public static void f(uq7 uq7Var, vq7 vq7Var) {
        int i2;
        Function1 function1 = d.a;
        uq7Var.getClass();
        vq7Var.getClass();
        function1.getClass();
        long jD = r34.d(0, 0);
        if (b == LayoutDirection.Ltr || (i2 = c) == 0) {
            long jD2 = vq7Var.d();
            int i3 = c05.c;
            vq7Var.j(r34.d(((int) (jD >> 32)) + ((int) (jD2 >> 32)), ((int) (jD & 4294967295L)) + ((int) (jD2 & 4294967295L))), 0.0f, function1);
        } else {
            int i4 = i2 - ((int) (vq7Var.c >> 32));
            int i5 = c05.c;
            long jD3 = r34.d(i4 - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            long jD4 = vq7Var.d();
            vq7Var.j(r34.d(((int) (jD3 >> 32)) + ((int) (jD4 >> 32)), ((int) (jD3 & 4294967295L)) + ((int) (jD4 & 4294967295L))), 0.0f, function1);
        }
    }

    public static void g(uq7 uq7Var, vq7 vq7Var, Function1 function1) {
        uq7Var.getClass();
        vq7Var.getClass();
        function1.getClass();
        long jD = r34.d(0, 0);
        long jD2 = vq7Var.d();
        int i2 = c05.c;
        vq7Var.j(r34.d(((int) (jD >> 32)) + ((int) (jD2 >> 32)), ((int) (jD & 4294967295L)) + ((int) (jD2 & 4294967295L))), 0.0f, function1);
    }

    public static void h(vq7 vq7Var, long j, float f, Function1 function1) {
        vq7Var.getClass();
        function1.getClass();
        long jD = vq7Var.d();
        int i2 = c05.c;
        vq7Var.j(r34.d(((int) (j >> 32)) + ((int) (jD >> 32)), ((int) (j & 4294967295L)) + ((int) (jD & 4294967295L))), f, function1);
    }
}
