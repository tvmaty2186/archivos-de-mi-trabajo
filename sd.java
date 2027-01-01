package defpackage;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sd implements ku0 {
    public static final sd f = new sd(new qd[0], 0, C.TIME_UNSET, 0);
    public static final qd g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a23 f4117h;
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final qd[] e;

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, C.TIME_UNSET);
        g = new qd(0L, 0, -1, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf, 0L, false);
        f4117h = new a23(25);
    }

    public sd(qd[] qdVarArr, long j, long j2, int i2) {
        this.b = j;
        this.c = j2;
        this.a = qdVarArr.length + i2;
        this.e = qdVarArr;
        this.d = i2;
    }

    public final qd a(int i2) {
        int i3 = this.d;
        return i2 < i3 ? g : this.e[i2 - i3];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sd.class != obj.getClass()) {
            return false;
        }
        sd sdVar = (sd) obj;
        int i2 = iya.a;
        return this.a == sdVar.a && this.b == sdVar.b && this.c == sdVar.c && this.d == sdVar.d && Arrays.equals(this.e, sdVar.e);
    }

    public final int hashCode() {
        return (((((((this.a * 961) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + this.d) * 31) + Arrays.hashCode(this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.b);
        sb.append(", adGroups=[");
        int i2 = 0;
        while (true) {
            qd[] qdVarArr = this.e;
            if (i2 >= qdVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(qdVarArr[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < qdVarArr[i2].e.length; i3++) {
                sb.append("ad(state=");
                int i4 = qdVarArr[i2].e[i3];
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
                sb.append(qdVarArr[i2].f[i3]);
                sb.append(')');
                if (i3 < qdVarArr[i2].e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < qdVarArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }
}
