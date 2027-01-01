package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fpa extends i68 {
    public int[] a;
    public int b;

    @Override // defpackage.i68
    public final Object a() {
        return new epa(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.i68
    public final void b(int i2) {
        int[] iArr = this.a;
        if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (i2 < length) {
                i2 = length;
            }
            this.a = Arrays.copyOf(iArr, i2);
        }
    }

    @Override // defpackage.i68
    public final int d() {
        return this.b;
    }
}
