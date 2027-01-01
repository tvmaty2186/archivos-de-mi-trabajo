package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rd {
    public static final rd c = new rd(new pd[0]);
    public static final pd d;
    public final int a;
    public final pd[] b;

    static {
        pd pdVar = new pd(-1, -1, new int[0], new ud6[0], new long[0], new String[0]);
        int[] iArr = pdVar.e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = pdVar.f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, C.TIME_UNSET);
        d = new pd(0, pdVar.b, iArrCopyOf, (ud6[]) Arrays.copyOf(pdVar.d, 0), jArrCopyOf, (String[]) Arrays.copyOf(pdVar.g, 0));
        jya.J(1);
        jya.J(2);
        jya.J(3);
        jya.J(4);
    }

    public rd(pd[] pdVarArr) {
        this.a = pdVarArr.length;
        this.b = pdVarArr;
    }

    public final pd a(int i2) {
        return i2 < 0 ? d : this.b[i2];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rd.class != obj.getClass()) {
            return false;
        }
        rd rdVar = (rd) obj;
        return this.a == rdVar.a && Arrays.equals(this.b, rdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + k5c.b(this.a, 29791, 1, 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i2 = 0;
        while (true) {
            pd[] pdVarArr = this.b;
            if (i2 >= pdVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, ads=[");
            pdVarArr[i2].getClass();
            for (int i3 = 0; i3 < pdVarArr[i2].e.length; i3++) {
                sb.append("ad(state=");
                int i4 = pdVarArr[i2].e[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(pdVarArr[i2].f[i3]);
                sb.append(')');
                if (i3 < pdVarArr[i2].e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < pdVarArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}
