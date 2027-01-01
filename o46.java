package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o46 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ q46 b;

    public /* synthetic */ o46(q46 q46Var, int i2) {
        this.a = i2;
        this.b = q46Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        q46 q46Var = this.b;
        switch (i2) {
            case 0:
                int i3 = q46Var.p;
                if (i3 != 0) {
                    int i4 = i3 - 1;
                    q46Var.p = i4;
                    if (i4 == 0) {
                        q46Var.m = false;
                        q46Var.a.removeCallbacks(q46Var.w);
                        q46Var.d();
                        q46Var.o = null;
                        q46Var.n = "unavailable";
                        q46Var.j = null;
                    }
                }
                break;
            default:
                int i5 = q46Var.p + 1;
                q46Var.p = i5;
                if (i5 == 1) {
                    q46Var.m = true;
                    if (q46Var.q) {
                        q46Var.h();
                        if (!Intrinsics.b(q46Var.n, "unavailable")) {
                            q46Var.a.postDelayed(q46Var.w, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
