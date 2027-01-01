package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k92 {
    public final e52 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3466i;

    public k92() {
        e52 e52Var = new e52(1);
        a(2500, 0, "bufferForPlaybackMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, 2500, "minBufferMs", "bufferForPlaybackMs");
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.a = e52Var;
        long jY = iya.y(50000L);
        this.b = jY;
        this.c = jY;
        this.d = iya.y(2500L);
        this.e = iya.y(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.f = -1;
        this.f3465h = C.DEFAULT_VIDEO_BUFFER_SIZE;
        this.g = iya.y(0L);
    }

    public static void a(int i2, int i3, String str, String str2) {
        jna.c(str + " cannot be less than " + str2, i2 >= i3);
    }

    public final void b(boolean z) {
        int i2 = this.f;
        if (i2 == -1) {
            i2 = C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f3465h = i2;
        this.f3466i = false;
        if (z) {
            e52 e52Var = this.a;
            synchronized (e52Var) {
                if (e52Var.b) {
                    e52Var.a(0);
                }
            }
        }
    }

    public final boolean c(long j, float f) {
        int i2;
        long j2 = this.c;
        e52 e52Var = this.a;
        synchronized (e52Var) {
            i2 = e52Var.e * e52Var.c;
        }
        boolean z = i2 >= this.f3465h;
        long jMin = this.b;
        if (f > 1.0f) {
            jMin = Math.min(iya.n(jMin, f), j2);
        }
        if (j < Math.max(jMin, 500000L)) {
            this.f3466i = !z;
            if (z && j < 500000) {
                hw6.u0();
            }
        } else if (j >= j2 || z) {
            this.f3466i = false;
        }
        return this.f3466i;
    }
}
