package defpackage;

import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class il6 extends rr4 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public il6(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        super(MlltFrame.ID);
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || il6.class != obj.getClass()) {
            return false;
        }
        il6 il6Var = (il6) obj;
        return this.b == il6Var.b && this.c == il6Var.c && this.d == il6Var.d && Arrays.equals(this.e, il6Var.e) && Arrays.equals(this.f, il6Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
