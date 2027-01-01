package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jc2 {
    public final j4b a;
    public final h5a b;
    public final q4b c;
    public final ArrayDeque d;
    public final b e;
    public long f;
    public final ol4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f3392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h4b f3393i;

    public jc2(j4b j4bVar, h5a h5aVar) {
        this.a = j4bVar;
        j4bVar.l = h5aVar;
        this.b = h5aVar;
        this.c = new q4b(new j72(this), j4bVar);
        this.d = new ArrayDeque();
        this.e = new b(new mx3());
        this.f = C.TIME_UNSET;
        this.g = ol4.d;
        this.f3392h = new sx(2);
        this.f3393i = new hc2();
    }

    public final void a(long j, long j2) {
        if (j != this.f) {
            q4b q4bVar = this.c;
            dda ddaVar = q4bVar.e;
            long j3 = q4bVar.g;
            ddaVar.a(j3 == C.TIME_UNSET ? 0L : j3 + 1, Long.valueOf(j));
            this.f = j;
        }
    }
}
