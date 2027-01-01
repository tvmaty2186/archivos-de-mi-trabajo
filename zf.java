package defpackage;

import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zf extends fh0 {
    public final m62 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4729i;
    public final long j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final ImmutableList o;
    public final h5a p;
    public float q;
    public int r;
    public int s;
    public long t;
    public kb6 u;

    public zf(uga ugaVar, int[] iArr, m62 m62Var, long j, long j2, long j3, ImmutableList immutableList) {
        super(ugaVar, iArr);
        if (j3 < j) {
            te6.J0("Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.g = m62Var;
        this.f4728h = j * 1000;
        this.f4729i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = 1279;
        this.l = 719;
        this.m = 0.7f;
        this.n = 0.75f;
        this.o = ImmutableList.copyOf((Collection) immutableList);
        this.p = h5a.a;
        this.q = 1.0f;
        this.s = 0;
        this.t = C.TIME_UNSET;
    }

    public static void i(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ev4 ev4Var = (ev4) arrayList.get(i2);
            if (ev4Var != null) {
                ev4Var.d(new xf(j, jArr[i2]));
            }
        }
    }

    public static long k(List list) {
        if (!list.isEmpty()) {
            kb6 kb6Var = (kb6) l55.E(list);
            long j = kb6Var.g;
            if (j != C.TIME_UNSET) {
                long j2 = kb6Var.f4096h;
                if (j2 != C.TIME_UNSET) {
                    return j2 - j;
                }
            }
        }
        return C.TIME_UNSET;
    }

    @Override // defpackage.fh0, defpackage.fg3
    public final void disable() {
        this.u = null;
    }

    @Override // defpackage.fh0, defpackage.fg3
    public final void enable() {
        this.t = C.TIME_UNSET;
        this.u = null;
    }

    @Override // defpackage.fh0, defpackage.fg3
    public final int evaluateQueueSize(long j, List list) {
        int i2;
        int i3;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.t;
        if (j2 != C.TIME_UNSET && jElapsedRealtime - j2 < 1000 && (list.isEmpty() || ((kb6) l55.E(list)).equals(this.u))) {
            return list.size();
        }
        this.t = jElapsedRealtime;
        this.u = list.isEmpty() ? null : (kb6) l55.E(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jB = jya.B(((kb6) list.get(size - 1)).g - j, this.q);
        long j3 = this.j;
        if (jB >= j3) {
            k(list);
            b bVar = this.d[j(jElapsedRealtime)];
            for (int i4 = 0; i4 < size; i4++) {
                kb6 kb6Var = (kb6) list.get(i4);
                b bVar2 = kb6Var.d;
                if (jya.B(kb6Var.g - j, this.q) >= j3 && bVar2.j < bVar.j && (i2 = bVar2.v) != -1 && i2 <= this.l && (i3 = bVar2.u) != -1 && i3 <= this.k && i2 < bVar.v) {
                    return i4;
                }
            }
        }
        return size;
    }

    @Override // defpackage.fg3
    public final int getSelectedIndex() {
        return this.r;
    }

    @Override // defpackage.fg3
    public final Object getSelectionData() {
        return null;
    }

    @Override // defpackage.fg3
    public final int getSelectionReason() {
        return this.s;
    }

    @Override // defpackage.fg3
    public final void h(long j, long j2, long j3, List list, lb6[] lb6VarArr) {
        long jK;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = this.r;
        if (i2 >= lb6VarArr.length || !lb6VarArr[i2].next()) {
            int length = lb6VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    jK = k(list);
                    break;
                }
                lb6 lb6Var = lb6VarArr[i3];
                if (lb6Var.next()) {
                    jK = lb6Var.a() - lb6Var.e();
                    break;
                }
                i3++;
            }
        } else {
            lb6 lb6Var2 = lb6VarArr[this.r];
            jK = lb6Var2.a() - lb6Var2.e();
        }
        int i4 = this.s;
        if (i4 == 0) {
            this.s = 1;
            this.r = j(jElapsedRealtime);
            return;
        }
        int i5 = this.r;
        int iE = list.isEmpty() ? -1 : e(((kb6) l55.E(list)).d);
        if (iE != -1) {
            i4 = ((kb6) l55.E(list)).e;
            i5 = iE;
        }
        int iJ = j(jElapsedRealtime);
        if (iJ != i5 && !d(i5, jElapsedRealtime)) {
            b[] bVarArr = this.d;
            b bVar = bVarArr[i5];
            b bVar2 = bVarArr[iJ];
            long jMin = this.f4728h;
            if (j3 != C.TIME_UNSET) {
                jMin = Math.min((long) ((jK != C.TIME_UNSET ? j3 - jK : j3) * this.n), jMin);
            }
            int i6 = bVar2.j;
            int i7 = bVar.j;
            if ((i6 > i7 && j2 < jMin) || (i6 < i7 && j2 >= this.f4729i)) {
                iJ = i5;
            }
        }
        if (iJ != i5) {
            i4 = 3;
        }
        this.s = i4;
        this.r = iJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(long j) {
        long j2;
        m62 m62Var = this.g;
        synchronized (m62Var) {
            j2 = m62Var.l;
        }
        long j3 = (long) (j2 * this.m);
        this.g.getClass();
        long j4 = (long) (j3 / this.q);
        if (!this.o.isEmpty()) {
            int i2 = 1;
            while (i2 < this.o.size() - 1 && ((xf) this.o.get(i2)).a < j4) {
                i2++;
            }
            xf xfVar = (xf) this.o.get(i2 - 1);
            xf xfVar2 = (xf) this.o.get(i2);
            long j5 = xfVar.a;
            float f = (j4 - j5) / (xfVar2.a - j5);
            long j6 = xfVar.b;
            j4 = j6 + ((long) (f * (xfVar2.b - j6)));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.b; i4++) {
            if (j == Long.MIN_VALUE || !d(i4, j)) {
                if (this.d[i4].j <= j4) {
                    return i4;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    @Override // defpackage.fh0, defpackage.fg3
    public final void onPlaybackSpeed(float f) {
        this.q = f;
    }
}
