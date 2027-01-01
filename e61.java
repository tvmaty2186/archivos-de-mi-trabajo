package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.OnFailureListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e61 implements k02, di3, ei3, fi3, gi3, OnFailureListener {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public e61(ei3 ei3Var, long j) {
        this.a = 6;
        this.c = ei3Var;
        jna.d(ei3Var.getPosition() >= j);
        this.b = j;
    }

    @Override // defpackage.k02
    public hg8 A(long j) {
        t61 t61Var = (t61) this.c;
        int i2 = (int) j;
        return new hg8(null, t61Var.c[i2], t61Var.b[i2]);
    }

    @Override // defpackage.k02
    public boolean M() {
        return true;
    }

    @Override // defpackage.k02
    public long O(long j, long j2) {
        return ((t61) this.c).a;
    }

    @Override // defpackage.di3, defpackage.ei3
    public int a(int i2, int i3, byte[] bArr) {
        switch (this.a) {
            case 5:
                return ((di3) this.c).a(i2, i3, bArr);
            default:
                return ((ei3) this.c).a(i2, i3, bArr);
        }
    }

    @Override // defpackage.di3, defpackage.ei3
    public void advancePeekPosition(int i2) {
        switch (this.a) {
            case 5:
                ((di3) this.c).advancePeekPosition(i2);
                break;
            default:
                ((ei3) this.c).advancePeekPosition(i2);
                break;
        }
    }

    @Override // defpackage.k02
    public long c(long j, long j2) {
        return ((t61) this.c).d[(int) j];
    }

    @Override // defpackage.k02
    public long e(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.fi3
    public void endTracks() {
        switch (this.a) {
            case 7:
                ((fi3) this.c).endTracks();
                break;
            default:
                ((gi3) this.c).endTracks();
                break;
        }
    }

    @Override // defpackage.fi3
    public void f(m99 m99Var) {
        ((fi3) this.c).f(new ku9(this, m99Var, m99Var));
    }

    @Override // defpackage.k02
    public long g(long j, long j2) {
        return C.TIME_UNSET;
    }

    @Override // defpackage.di3, defpackage.ei3
    public long getLength() {
        long length;
        long j;
        switch (this.a) {
            case 5:
                length = ((di3) this.c).getLength();
                j = this.b;
                break;
            default:
                length = ((ei3) this.c).getLength();
                j = this.b;
                break;
        }
        return length - j;
    }

    @Override // defpackage.di3, defpackage.ei3
    public long getPeekPosition() {
        long peekPosition;
        long j;
        switch (this.a) {
            case 5:
                peekPosition = ((di3) this.c).getPeekPosition();
                j = this.b;
                break;
            default:
                peekPosition = ((ei3) this.c).getPeekPosition();
                j = this.b;
                break;
        }
        return peekPosition - j;
    }

    @Override // defpackage.di3, defpackage.ei3
    public long getPosition() {
        long position;
        long j;
        switch (this.a) {
            case 5:
                position = ((di3) this.c).getPosition();
                j = this.b;
                break;
            default:
                position = ((ei3) this.c).getPosition();
                j = this.b;
                break;
        }
        return position - j;
    }

    @Override // defpackage.k02
    public long getTimeUs(long j) {
        return ((t61) this.c).e[(int) j] - this.b;
    }

    @Override // defpackage.gi3
    public void h(n99 n99Var) {
        ((gi3) this.c).h(new lu9(this, n99Var));
    }

    @Override // defpackage.k02
    public long k(long j, long j2) {
        return jya.e(((t61) this.c).e, j + this.b, true);
    }

    public void l(int i2) {
        if (i2 < 64) {
            this.b &= ~(1 << i2);
            return;
        }
        e61 e61Var = (e61) this.c;
        if (e61Var != null) {
            e61Var.l(i2 - 64);
        }
    }

    public int m(int i2) {
        e61 e61Var = (e61) this.c;
        if (e61Var == null) {
            long j = this.b;
            return i2 >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i2) - 1) & j);
        }
        if (i2 < 64) {
            return Long.bitCount(((1 << i2) - 1) & this.b);
        }
        return Long.bitCount(this.b) + e61Var.m(i2 - 64);
    }

    public void n() {
        if (((e61) this.c) == null) {
            this.c = new e61();
        }
    }

    @Override // defpackage.k02
    public long o(long j) {
        return ((t61) this.c).a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        mdc mdcVar = (mdc) this.c;
        mdcVar.c.set(this.b);
    }

    public boolean p(int i2) {
        if (i2 < 64) {
            return ((1 << i2) & this.b) != 0;
        }
        n();
        return ((e61) this.c).p(i2 - 64);
    }

    @Override // defpackage.di3, defpackage.ei3
    public boolean peekFully(byte[] bArr, int i2, int i3, boolean z) {
        switch (this.a) {
            case 5:
                return ((di3) this.c).peekFully(bArr, i2, i3, z);
            default:
                return ((ei3) this.c).peekFully(bArr, 0, i3, z);
        }
    }

    public void q(int i2, boolean z) {
        if (i2 >= 64) {
            n();
            ((e61) this.c).q(i2 - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i2) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            t(i2);
        } else {
            l(i2);
        }
        if (z2 || ((e61) this.c) != null) {
            n();
            ((e61) this.c).q(0, z2);
        }
    }

    public boolean r(int i2) {
        if (i2 >= 64) {
            n();
            return ((e61) this.c).r(i2 - 64);
        }
        long j = 1 << i2;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        e61 e61Var = (e61) this.c;
        if (e61Var != null) {
            if (e61Var.p(0)) {
                t(63);
            }
            ((e61) this.c).r(0);
        }
        return z;
    }

    @Override // defpackage.q12
    public int read(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 5:
                return ((di3) this.c).read(bArr, i2, i3);
            default:
                return ((ei3) this.c).read(bArr, i2, i3);
        }
    }

    @Override // defpackage.di3, defpackage.ei3
    public boolean readFully(byte[] bArr, int i2, int i3, boolean z) {
        switch (this.a) {
            case 5:
                return ((di3) this.c).readFully(bArr, 0, i3, z);
            default:
                return ((ei3) this.c).readFully(bArr, 0, i3, z);
        }
    }

    @Override // defpackage.di3, defpackage.ei3
    public void resetPeekPosition() {
        switch (this.a) {
            case 5:
                ((di3) this.c).resetPeekPosition();
                break;
            default:
                ((ei3) this.c).resetPeekPosition();
                break;
        }
    }

    public void s() {
        this.b = 0L;
        e61 e61Var = (e61) this.c;
        if (e61Var != null) {
            e61Var.s();
        }
    }

    @Override // defpackage.di3, defpackage.ei3
    public int skip(int i2) {
        switch (this.a) {
            case 5:
                return ((di3) this.c).skip(i2);
            default:
                return ((ei3) this.c).skip(i2);
        }
    }

    @Override // defpackage.di3, defpackage.ei3
    public void skipFully(int i2) {
        switch (this.a) {
            case 5:
                ((di3) this.c).skipFully(i2);
                break;
            default:
                ((ei3) this.c).skipFully(i2);
                break;
        }
    }

    public void t(int i2) {
        if (i2 < 64) {
            this.b |= 1 << i2;
        } else {
            n();
            ((e61) this.c).t(i2 - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((e61) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((e61) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.gi3
    /* JADX INFO: renamed from: track, reason: collision with other method in class */
    public dha mo564track(int i2, int i3) {
        return ((gi3) this.c).mo564track(i2, i3);
    }

    public void u(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
            this.b = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.b) {
            Exception exc2 = (Exception) this.c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.c;
            this.c = null;
            throw exc3;
        }
    }

    @Override // defpackage.k02
    public long v() {
        return 0L;
    }

    @Override // defpackage.fi3
    public cha track(int i2, int i3) {
        return ((fi3) this.c).track(i2, i3);
    }

    @Override // defpackage.di3, defpackage.ei3
    public void peekFully(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 5:
                ((di3) this.c).peekFully(bArr, i2, i3);
                break;
            default:
                ((ei3) this.c).peekFully(bArr, i2, i3);
                break;
        }
    }

    public /* synthetic */ e61(int i2, long j, Object obj) {
        this.a = i2;
        this.b = j;
        this.c = obj;
    }

    public e61(Clock clock) {
        this.a = 10;
        Preconditions.checkNotNull(clock);
        this.c = clock;
    }

    @Override // defpackage.di3, defpackage.ei3
    public void readFully(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 5:
                ((di3) this.c).readFully(bArr, i2, i3);
                break;
            default:
                ((ei3) this.c).readFully(bArr, i2, i3);
                break;
        }
    }

    public e61(di3 di3Var, long j) {
        this.a = 5;
        this.c = di3Var;
        bxb.h(di3Var.getPosition() >= j);
        this.b = j;
    }

    public e61(Context context, String str, long j) {
        this.a = 3;
        b72 b72Var = new b72(23, context, str);
        this.b = j;
        this.c = b72Var;
    }

    public e61(t61 t61Var, long j) {
        this.a = 1;
        this.c = t61Var;
        this.b = j;
    }

    public e61() {
        this.a = 0;
        this.b = 0L;
    }
}
