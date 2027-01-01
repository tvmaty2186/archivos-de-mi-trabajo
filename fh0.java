package defpackage;

import android.os.SystemClock;
import io.bidmachine.media3.common.b;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class fh0 implements fg3 {
    public final uga a;
    public final int b;
    public final int[] c;
    public final b[] d;
    public final long[] e;
    public int f;

    public fh0(uga ugaVar, int[] iArr) {
        b[] bVarArr;
        int i2 = 0;
        int i3 = 1;
        bxb.m(iArr.length > 0);
        ugaVar.getClass();
        this.a = ugaVar;
        int length = iArr.length;
        this.b = length;
        this.d = new b[length];
        int i4 = 0;
        while (true) {
            int length2 = iArr.length;
            bVarArr = this.d;
            if (i4 >= length2) {
                break;
            }
            bVarArr[i4] = ugaVar.d[iArr[i4]];
            i4++;
        }
        Arrays.sort(bVarArr, new u(i3));
        this.c = new int[this.b];
        while (true) {
            int i5 = this.b;
            if (i2 >= i5) {
                this.e = new long[i5];
                return;
            } else {
                this.c[i2] = ugaVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // defpackage.fg3
    public final boolean d(int i2, long j) {
        return this.e[i2] > j;
    }

    @Override // defpackage.fg3
    public final int e(b bVar) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.d[i2] == bVar) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            fh0 fh0Var = (fh0) obj;
            if (this.a.equals(fh0Var.a) && Arrays.equals(this.c, fh0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fg3
    public int evaluateQueueSize(long j, List list) {
        return list.size();
    }

    @Override // defpackage.fg3
    public final boolean g(int i2, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zD = d(i2, jElapsedRealtime);
        int i3 = 0;
        while (i3 < this.b && !zD) {
            zD = (i3 == i2 || d(i3, jElapsedRealtime)) ? false : true;
            i3++;
        }
        if (!zD) {
            return false;
        }
        long[] jArr = this.e;
        long j2 = jArr[i2];
        int i4 = jya.a;
        long j3 = jElapsedRealtime + j;
        if (((j ^ j3) & (jElapsedRealtime ^ j3)) < 0) {
            j3 = Long.MAX_VALUE;
        }
        jArr[i2] = Math.max(j2, j3);
        return true;
    }

    @Override // defpackage.fg3
    public final b getFormat(int i2) {
        return this.d[i2];
    }

    @Override // defpackage.fg3
    public final int getIndexInTrackGroup(int i2) {
        return this.c[i2];
    }

    @Override // defpackage.fg3
    public final b getSelectedFormat() {
        return this.d[getSelectedIndex()];
    }

    @Override // defpackage.fg3
    public final int getSelectedIndexInTrackGroup() {
        return this.c[getSelectedIndex()];
    }

    @Override // defpackage.fg3
    public final uga getTrackGroup() {
        return this.a;
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    @Override // defpackage.fg3
    public final int indexOf(int i2) {
        for (int i3 = 0; i3 < this.b; i3++) {
            if (this.c[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // defpackage.fg3
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.fg3
    public void disable() {
    }

    @Override // defpackage.fg3
    public void enable() {
    }

    @Override // defpackage.fg3
    public final void c(boolean z) {
    }

    @Override // defpackage.fg3
    public void onPlaybackSpeed(float f) {
    }
}
