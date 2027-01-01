package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fl6 {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i2) {
        return Math.max(0, Math.min(255, i2));
    }

    public static int d(float f, float f2) {
        int i2 = (int) f;
        int i3 = (int) f2;
        int i4 = i2 / i3;
        int i5 = i2 % i3;
        if (!((i2 ^ i3) >= 0) && i5 != 0) {
            i4--;
        }
        return i2 - (i3 * i4);
    }

    public static void e(eh9 eh9Var, Path path) {
        Path path2;
        path.reset();
        PointF pointF = eh9Var.b;
        ArrayList arrayList = eh9Var.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            xw1 xw1Var = (xw1) arrayList.get(i2);
            PointF pointF3 = xw1Var.a;
            PointF pointF4 = xw1Var.b;
            PointF pointF5 = xw1Var.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i2++;
            path = path2;
        }
        Path path3 = path;
        if (eh9Var.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return y02.a(f2, f, f3, f);
    }

    public static void g(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2, zl5 zl5Var) {
        if (xl5Var.a(i2, zl5Var.getName())) {
            String name = zl5Var.getName();
            xl5 xl5Var3 = new xl5(xl5Var2);
            xl5Var3.a.add(name);
            xl5 xl5Var4 = new xl5(xl5Var3);
            xl5Var4.b = zl5Var;
            arrayList.add(xl5Var4);
        }
    }
}
