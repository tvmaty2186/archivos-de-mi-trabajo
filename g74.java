package defpackage;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g74 {
    public static final g74 g = new g74(4201, 4096, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g74 f2834h = new g74(1033, 1024, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g74 f2835i = new g74(67, 64, 1);
    public static final g74 j = new g74(19, 16, 1);
    public static final g74 k = new g74(285, 256, 0);
    public static final g74 l = new g74(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 256, 1);
    public final int[] a;
    public final int[] b;
    public final h74 c;
    public final int d;
    public final int e;
    public final int f;

    public g74(int i2, int i3, int i4) {
        this.e = i2;
        this.d = i3;
        this.f = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new h74(this, new int[]{0});
    }

    public final int a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.d - 1)];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GF(0x");
        sb.append(Integer.toHexString(this.e));
        sb.append(',');
        return v10.g(sb, this.d, ')');
    }
}
