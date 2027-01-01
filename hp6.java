package defpackage;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hp6 {
    public boolean a;
    public int b;

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MRAIDOrientationProperties{allowOrientationChange=");
        sb.append(this.a);
        sb.append(", forceOrientation=");
        int i2 = this.b;
        if (i2 == 0) {
            str = TJAdUnitConstants.String.PORTRAIT;
        } else if (i2 != 1) {
            str = i2 != 2 ? "error" : "none";
        } else {
            str = TJAdUnitConstants.String.LANDSCAPE;
        }
        return ij6.i('}', str, sb);
    }
}
