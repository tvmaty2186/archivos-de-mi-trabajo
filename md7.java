package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.b;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class md7 extends sa2 {
    public final jd7 m;
    public final ExecutorService n;
    public final lx0 o;

    public md7(jd7 jd7Var) {
        ExecutorService executorServiceA = jd7Var.a.a();
        this.m = jd7Var;
        this.n = executorServiceA;
        this.o = new lx0(false, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    }

    public static final void X(md7 md7Var, fy0 fy0Var, Exception exc, ee6 ee6Var) {
        if (!fy0Var.getCanceled()) {
            ee6Var.v(exc);
            return;
        }
        pk3 pk3Var = (pk3) ee6Var.b;
        og0 og0Var = pk3Var.b;
        og0Var.c.g(og0Var, "NetworkFetchProducer");
        pk3Var.a.c();
    }

    @Override // defpackage.sa2
    public final void M(pk3 pk3Var) {
        ld7 ld7Var = (ld7) pk3Var;
        ld7Var.getClass();
        ld7Var.f3555h = SystemClock.elapsedRealtime();
    }

    @Override // defpackage.sa2
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void s(ld7 ld7Var, ee6 ee6Var) {
        ld7Var.getClass();
        ld7Var.f = SystemClock.elapsedRealtime();
        og0 og0Var = ld7Var.b;
        Uri uri = og0Var.a.b;
        uri.getClass();
        try {
            mu8 mu8Var = new mu8();
            mu8Var.h(uri.toString());
            mu8Var.d();
            lx0 lx0Var = this.o;
            if (lx0Var != null) {
                mu8Var.c(lx0Var);
            }
            dw0 dw0Var = og0Var.a.j;
            if (dw0Var != null) {
                Lazy lazy = dw0.c;
                mu8Var.a("Range", String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{ol4.x(dw0Var.a), ol4.x(dw0Var.b)}, 2)));
            }
            Z(ld7Var, ee6Var, mu8Var.b());
        } catch (Exception e) {
            ee6Var.v(e);
        }
    }

    public final void Z(ld7 ld7Var, ee6 ee6Var, ou8 ou8Var) {
        ld7Var.getClass();
        jd7 jd7Var = this.m;
        jd7Var.getClass();
        RealCall realCall = new RealCall(jd7Var, ou8Var, false);
        ld7Var.b.a(new wm4(2, realCall, this));
        realCall.enqueue(new i93(ld7Var, this, ee6Var, false, 27));
    }

    @Override // defpackage.sa2
    public final pk3 m(jd0 jd0Var, og0 og0Var) {
        jd0Var.getClass();
        og0Var.getClass();
        return new ld7(jd0Var, og0Var);
    }

    @Override // defpackage.sa2
    public final Map x(pk3 pk3Var, int i2) {
        ld7 ld7Var = (ld7) pk3Var;
        ld7Var.getClass();
        return b.h(new Pair("queue_time", String.valueOf(ld7Var.g - ld7Var.f)), new Pair("fetch_time", String.valueOf(ld7Var.f3555h - ld7Var.g)), new Pair("total_time", String.valueOf(ld7Var.f3555h - ld7Var.f)), new Pair(CampaignEx.JSON_KEY_IMAGE_SIZE, String.valueOf(i2)));
    }
}
