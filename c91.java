package defpackage;

import android.graphics.PointF;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c91 {
    static {
        new PointF(0.5f, 0.7f);
    }

    public static PointF a(y81 y81Var, b91 b91Var) {
        y81Var.getClass();
        Long l = y81Var.c;
        return b91Var.e(l != null ? new Random(l.longValue()) : new Random(), y81Var);
    }
}
