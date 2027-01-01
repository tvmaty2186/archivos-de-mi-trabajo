package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uga {
    public final int a;
    public final String b;
    public final int c;
    public final b[] d;
    public int e;

    static {
        jya.J(0);
        jya.J(1);
    }

    public uga(String str, b... bVarArr) {
        bxb.h(bVarArr.length > 0);
        this.b = str;
        this.d = bVarArr;
        this.a = bVarArr.length;
        int i2 = rk6.i(bVarArr[0].n);
        this.c = i2 == -1 ? rk6.i(bVarArr[0].m) : i2;
        String str2 = bVarArr[0].d;
        str2 = (str2 == null || str2.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str2;
        int i3 = bVarArr[0].f | 16384;
        for (int i4 = 1; i4 < bVarArr.length; i4++) {
            String str3 = bVarArr[i4].d;
            if (!str2.equals((str3 == null || str3.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str3)) {
                b(i4, "languages", bVarArr[0].d, bVarArr[i4].d);
                return;
            } else {
                if (i3 != (bVarArr[i4].f | 16384)) {
                    b(i4, "role flags", Integer.toBinaryString(bVarArr[0].f), Integer.toBinaryString(bVarArr[i4].f));
                    return;
                }
            }
        }
    }

    public static void b(int i2, String str, String str2, String str3) {
        te6.c0("TrackGroup", "", new IllegalStateException(qub.e(i2, str3, "' (track ", ")", dv9.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '"))));
    }

    public final int a(b bVar) {
        int i2 = 0;
        while (true) {
            b[] bVarArr = this.d;
            if (i2 >= bVarArr.length) {
                return -1;
            }
            if (bVar == bVarArr[i2]) {
                return i2;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uga.class == obj.getClass()) {
            uga ugaVar = (uga) obj;
            if (this.b.equals(ugaVar.b) && Arrays.equals(this.d, ugaVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.d) + y02.d(527, 31, this.b);
        }
        return this.e;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
