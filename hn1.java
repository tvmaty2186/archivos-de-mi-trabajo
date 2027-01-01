package defpackage;

import android.database.SQLException;
import androidx.room.coroutines.a;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.view.ExpandTextView3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hn1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hn1(Object obj, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                a aVar = (a) this.c;
                String str = this.b ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                aVar.b.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                aVar.a.d(sb);
                try {
                    l8c.x(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    int i2 = aVar.g;
                    if (i2 == 1) {
                        throw e;
                    }
                    if (i2 == 2) {
                        e.printStackTrace();
                    }
                    return Unit.a;
                }
            case 1:
                ExpandTextView3 expandTextView3 = (ExpandTextView3) this.c;
                expandTextView3.r = this.b;
                expandTextView3.requestLayout();
                expandTextView3.invalidate();
                Function1 function1 = expandTextView3.t;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(expandTextView3.r));
                }
                return Unit.a;
            case 2:
                q46 q46Var = (q46) this.c;
                boolean z = this.b;
                q46Var.q = z;
                q46Var.a.removeCallbacks(q46Var.w);
                if (q46Var.m && z) {
                    q46Var.h();
                    if (!Intrinsics.b(q46Var.n, "unavailable")) {
                        q46Var.a.postDelayed(q46Var.w, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                    }
                } else if (!z) {
                    q46Var.d();
                    q46Var.l++;
                    q46Var.j = null;
                    q46Var.l++;
                    q46Var.r = 0;
                }
                return Unit.a;
            default:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.c;
                boolean z2 = this.b;
                int i3 = PlayerContainerView2.m0;
                playerContainerView2.i0(z2);
                return Unit.a;
        }
    }
}
