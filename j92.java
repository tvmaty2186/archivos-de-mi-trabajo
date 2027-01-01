package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j92 {
    public final e52 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f3380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3381i;

    public j92() {
        e52 e52Var = new e52(0);
        a(1000, 0, "bufferForPlaybackMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(2000, 0, "bufferForPlaybackAfterRebufferMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, 1000, "minBufferMs", "bufferForPlaybackMs");
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.a = e52Var;
        long jO = jya.O(50000L);
        this.b = jO;
        this.c = jO;
        this.d = jya.O(1000L);
        this.e = jya.O(2000L);
        this.f = -1;
        this.g = jya.O(0L);
        this.f3380h = new HashMap();
        this.f3381i = -1L;
    }

    public static void a(int i2, int i3, String str, String str2) {
        bxb.g(str + " cannot be less than " + str2, i2 >= i3);
    }

    public final int b() {
        Iterator it = this.f3380h.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((i92) it.next()).b;
        }
        return i2;
    }

    public final boolean c(wv5 wv5Var) {
        int i2;
        long j = this.c;
        i92 i92Var = (i92) this.f3380h.get(wv5Var.a);
        i92Var.getClass();
        e52 e52Var = this.a;
        synchronized (e52Var) {
            i2 = e52Var.e * e52Var.c;
        }
        boolean z = i2 >= b();
        long jMin = this.b;
        float f = wv5Var.c;
        if (f > 1.0f) {
            jMin = Math.min(jya.y(jMin, f), j);
        }
        long jMax = Math.max(jMin, 500000L);
        long j2 = wv5Var.b;
        if (j2 < jMax) {
            i92Var.a = !z;
            if (z && j2 < 500000) {
                te6.J0("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || z) {
            i92Var.a = false;
        }
        return i92Var.a;
    }

    public final void d() {
        boolean zIsEmpty = this.f3380h.isEmpty();
        e52 e52Var = this.a;
        if (!zIsEmpty) {
            e52Var.a(b());
            return;
        }
        synchronized (e52Var) {
            if (e52Var.b) {
                e52Var.a(0);
            }
        }
    }
}
