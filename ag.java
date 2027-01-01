package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ag implements gg3 {
    public final vga a;
    public final int b;
    public final int[] c;
    public final ox3[] d;
    public int e;
    public final /* synthetic */ int f;

    public ag(int i2, vga vgaVar, int[] iArr) {
        ox3[] ox3VarArr;
        this.f = i2;
        jna.h(iArr.length > 0);
        vgaVar.getClass();
        ox3[] ox3VarArr2 = vgaVar.d;
        this.a = vgaVar;
        int length = iArr.length;
        this.b = length;
        this.d = new ox3[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            ox3VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            ox3VarArr[i3] = ox3VarArr2[iArr[i3]];
            i3++;
        }
        Arrays.sort(ox3VarArr, new u(2));
        this.c = new int[this.b];
        int i4 = 0;
        while (true) {
            int i5 = this.b;
            if (i4 >= i5) {
                long[] jArr = new long[i5];
                return;
            }
            int[] iArr2 = this.c;
            ox3 ox3Var = this.d[i4];
            int i6 = 0;
            while (true) {
                if (i6 >= ox3VarArr2.length) {
                    i6 = -1;
                    break;
                } else if (ox3Var == ox3VarArr2[i6]) {
                    break;
                } else {
                    i6++;
                }
            }
            iArr2[i4] = i6;
            i4++;
        }
    }

    public static void d(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ev4 ev4Var = (ev4) arrayList.get(i2);
            if (ev4Var != null) {
                ev4Var.d(new yf(j, jArr[i2]));
            }
        }
    }

    @Override // defpackage.gg3
    public void disable() {
        int i2 = this.f;
    }

    @Override // defpackage.gg3
    public void enable() {
        int i2 = this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ag agVar = (ag) obj;
            if (this.a == agVar.a && Arrays.equals(this.c, agVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.gg3
    public final ox3 getFormat(int i2) {
        return this.d[i2];
    }

    @Override // defpackage.gg3
    public final int getIndexInTrackGroup(int i2) {
        return this.c[i2];
    }

    @Override // defpackage.gg3
    public final ox3 getSelectedFormat() {
        return this.d[0];
    }

    @Override // defpackage.gg3
    public final vga getTrackGroup() {
        return this.a;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.e;
    }

    @Override // defpackage.gg3
    public final int indexOf(int i2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            if (this.c[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.gg3
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.gg3
    public void onPlaybackSpeed(float f) {
        int i2 = this.f;
    }

    private final void e() {
    }

    private final void g() {
    }

    public final void f() {
    }

    public final void h() {
    }

    private final void i(float f) {
    }

    public final void j(float f) {
    }
}
