package com.facebook.imageformat;

import com.facebook.appevents.i;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final byte[] b = {-1, -40, -1};
    public static final int c = 3;
    public static final byte[] d = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final int e = 8;
    public static final byte[] f = i.m("GIF87a");
    public static final byte[] g = i.m("GIF89a");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f906i;
    public static final byte[] j;
    public static final int k;
    public static final byte[] l;
    public static final byte[][] m;
    public static final byte[] n;
    public static final byte[] o;
    public static final int p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public final int a;

    static {
        byte[] bArrM = i.m("BM");
        f905h = bArrM;
        f906i = bArrM.length;
        j = new byte[]{0, 0, 1, 0};
        k = 4;
        l = i.m("ftyp");
        m = new byte[][]{i.m("heic"), i.m("heix"), i.m("hevc"), i.m("hevx"), i.m("mif1"), i.m("msf1")};
        n = new byte[]{73, 73, 42, 0};
        o = new byte[]{77, 77, 0, 42};
        p = 4;
        q = new byte[]{3, 0, 8, 0};
        r = i.m("ftyp");
        s = i.m("avif");
    }

    public a() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(c), Integer.valueOf(e), 6, Integer.valueOf(f906i), Integer.valueOf(k), 12, 4, 12};
        if (numArr.length != 0) {
            num = numArr[0];
            int i2 = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num2 = numArr[i2];
                    num = num.compareTo(num2) < 0 ? num2 : num;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } else {
            num = null;
        }
        if (num != null) {
            this.a = num.intValue();
        } else {
            j2b.h("Required value was null.");
            throw null;
        }
    }
}
