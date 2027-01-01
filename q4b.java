package defpackage;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q4b {
    public final j72 a;
    public final j4b b;
    public final mr0 c = new mr0();
    public final dda d = new dda(0);
    public final dda e = new dda(0);
    public final pc0 f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q5b f3937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3938i;

    public q4b(j72 j72Var, j4b j4bVar) {
        this.a = j72Var;
        this.b = j4bVar;
        pc0 pc0Var = new pc0();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        pc0Var.a = 0;
        pc0Var.b = 0;
        pc0Var.d = new long[iHighestOneBit];
        pc0Var.c = iHighestOneBit - 1;
        this.f = pc0Var;
        this.g = C.TIME_UNSET;
        this.f3937h = q5b.d;
    }

    public final void a(long j, long j2) {
        int iA;
        j72 j72Var = this.a;
        jc2 jc2Var = (jc2) j72Var.c;
        do {
            pc0 pc0Var = this.f;
            int i2 = pc0Var.b;
            if (i2 == 0) {
                return;
            }
            if (i2 == 0) {
                gha.e();
                return;
            }
            long j3 = ((long[]) pc0Var.d)[pc0Var.a];
            Long l = (Long) this.e.f(j3);
            int i3 = 2;
            j4b j4bVar = this.b;
            if (l != null && l.longValue() != this.f3938i) {
                this.f3938i = l.longValue();
                j4bVar.d(2);
            }
            iA = this.b.a(j3, j, j2, this.f3938i, false, false, this.c);
            if (iA == 0 || iA == 1) {
                long jG = pc0Var.g();
                q5b q5bVar = (q5b) this.d.f(jG);
                if (q5bVar != null && !q5bVar.equals(q5b.d) && !q5bVar.equals(this.f3937h)) {
                    this.f3937h = q5bVar;
                    mx3 mx3Var = new mx3();
                    mx3Var.t = q5bVar.a;
                    mx3Var.u = q5bVar.b;
                    mx3Var.m = rk6.p("video/raw");
                    j72Var.b = new b(mx3Var);
                    jc2Var.f3392h.execute(new ic2(j72Var, q5bVar));
                }
                int i4 = j4bVar.e;
                j4bVar.e = 3;
                j4bVar.l.getClass();
                j4bVar.g = jya.O(SystemClock.elapsedRealtime());
                b bVar = (b) j72Var.b;
                b bVar2 = bVar == null ? new b(new mx3()) : bVar;
                h4b h4bVar = jc2Var.f3393i;
                jc2Var.b.getClass();
                h4bVar.c(jG, System.nanoTime(), bVar2, null);
                jc2Var.d.remove().getClass();
                j2b.c();
                return;
            }
            if (iA == 2 || iA == 3) {
                pc0Var.g();
                jc2Var.f3392h.execute(new ic2(j72Var, i3));
                jc2Var.d.remove().getClass();
                j2b.c();
                return;
            }
        } while (iA == 4);
        if (iA == 5) {
            return;
        }
        j2b.h(String.valueOf(iA));
    }
}
