package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vga implements ku0 {
    public static final gx8 f = new gx8(27);
    public final int a;
    public final String b;
    public final int c;
    public final ox3[] d;
    public int e;

    public vga(String str, ox3... ox3VarArr) {
        jna.d(ox3VarArr.length > 0);
        this.b = str;
        this.d = ox3VarArr;
        this.a = ox3VarArr.length;
        int iF = qk6.f(ox3VarArr[0].l);
        this.c = iF == -1 ? qk6.f(ox3VarArr[0].k) : iF;
        String str2 = ox3VarArr[0].c;
        str2 = (str2 == null || str2.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str2;
        int i2 = ox3VarArr[0].e | 16384;
        for (int i3 = 1; i3 < ox3VarArr.length; i3++) {
            String str3 = ox3VarArr[i3].c;
            if (!str2.equals((str3 == null || str3.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str3)) {
                a(i3, "languages", ox3VarArr[0].c, ox3VarArr[i3].c);
                return;
            } else {
                if (i2 != (ox3VarArr[i3].e | 16384)) {
                    a(i3, "role flags", Integer.toBinaryString(ox3VarArr[0].e), Integer.toBinaryString(ox3VarArr[i3].e));
                    return;
                }
            }
        }
    }

    public static void a(int i2, String str, String str2, String str3) {
        hw6.X("TrackGroup", "", new IllegalStateException(qub.e(i2, str3, "' (track ", ")", dv9.o("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '"))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vga.class == obj.getClass()) {
            vga vgaVar = (vga) obj;
            if (this.b.equals(vgaVar.b) && Arrays.equals(this.d, vgaVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = y02.d(527, 31, this.b) + Arrays.hashCode(this.d);
        }
        return this.e;
    }
}
