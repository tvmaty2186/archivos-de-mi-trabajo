package defpackage;

import android.graphics.Color;
import com.google.common.primitives.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class it9 {
    public final String a;
    public final int b;
    public final Integer c;
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3325i;
    public final int j;

    public it9(String str, int i2, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        this.a = str;
        this.b = i2;
        this.c = num;
        this.d = num2;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.f3324h = z3;
        this.f3325i = z4;
        this.j = i3;
    }

    public static int a(String str) {
        try {
            int i2 = Integer.parseInt(str.trim());
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i2;
                default:
                    te6.J0("Ignoring unknown alignment: " + str);
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    public static boolean b(String str) {
        try {
            int i2 = Integer.parseInt(str);
            return i2 == 1 || i2 == -1;
        } catch (NumberFormatException e) {
            te6.K0("Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            bxb.h(j <= 4294967295L);
            return Integer.valueOf(Color.argb(a.b(((j >> 24) & 255) ^ 255), a.b(j & 255), a.b((j >> 8) & 255), a.b((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            te6.K0("Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }
}
