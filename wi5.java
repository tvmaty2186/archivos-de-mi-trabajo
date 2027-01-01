package defpackage;

import com.facebook.common.internal.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class wi5 {
    public static final ImmutableList a;

    static {
        ImmutableList immutableListOf = ImmutableList.of((Object[]) new Integer[]{2, 7, 4, 5});
        immutableListOf.getClass();
        a = immutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(l09 l09Var, o83 o83Var) {
        o83Var.getClass();
        o83Var.s();
        Integer numValueOf = Integer.valueOf(o83Var.d);
        ImmutableList immutableList = a;
        int iIndexOf = immutableList.indexOf(numValueOf);
        int i2 = 0;
        if (iIndexOf < 0) {
            zg0.p("Only accepts inverted exif orientations");
            return 0;
        }
        int i3 = l09Var.a;
        if (i3 != -1) {
            if (i3 == -1) {
                j2b.h("Rotation is set to use EXIF");
                return 0;
            }
            i2 = i3;
        }
        E e = immutableList.get(((i2 / 90) + iIndexOf) % immutableList.size());
        e.getClass();
        return ((Number) e).intValue();
    }

    public static final int b(l09 l09Var, o83 o83Var) {
        int i2;
        l09Var.getClass();
        o83Var.getClass();
        int i3 = l09Var.a;
        if (i3 != -2) {
            o83Var.s();
            int i4 = o83Var.c;
            if (i4 == 90 || i4 == 180 || i4 == 270) {
                o83Var.s();
                i2 = o83Var.c;
            } else {
                i2 = 0;
            }
            if (i3 == -1) {
                return i2;
            }
            if (i3 != -1) {
                return (i3 + i2) % 360;
            }
            j2b.h("Rotation is set to use EXIF");
        }
        return 0;
    }

    public static final int c(l09 l09Var, dw8 dw8Var, o83 o83Var, boolean z) {
        int i2;
        int i3;
        o83Var.getClass();
        if (z && dw8Var != null) {
            int iB = b(l09Var, o83Var);
            o83Var.s();
            int iA = a.contains(Integer.valueOf(o83Var.d)) ? a(l09Var, o83Var) : 0;
            boolean z2 = iB == 90 || iB == 270 || iA == 5 || iA == 7;
            if (z2) {
                o83Var.s();
                i2 = o83Var.f;
            } else {
                o83Var.s();
                i2 = o83Var.e;
            }
            if (z2) {
                o83Var.s();
                i3 = o83Var.e;
            } else {
                o83Var.s();
                i3 = o83Var.f;
            }
            float f = i2;
            float f2 = i3;
            float fMax = Math.max(dw8Var.a / f, dw8Var.b / f2);
            if (f * fMax > 2048.0f) {
                fMax = 2048.0f / f;
            }
            if (f2 * fMax > 2048.0f) {
                fMax = 2048.0f / f2;
            }
            int i4 = (int) ((fMax * 8.0f) + 0.6666667f);
            if (i4 <= 8) {
                if (i4 < 1) {
                    return 1;
                }
                return i4;
            }
        }
        return 8;
    }
}
