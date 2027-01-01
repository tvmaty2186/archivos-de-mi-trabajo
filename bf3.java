package defpackage;

import android.content.Context;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bf3 {
    public final Context a;
    public final g5a b;
    public final r20 c;
    public final r20 d;
    public final r20 e;
    public final r20 f;
    public Looper g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c20 f337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f338i;
    public final boolean j;
    public final p99 k;
    public final long l;
    public final long m;
    public final h92 n;
    public final long o;
    public final long p;
    public boolean q;
    public final boolean r;
    public boolean s;

    public bf3(Context context) {
        r20 r20Var = new r20(context, 2);
        r20 r20Var2 = new r20(context, 4);
        r20 r20Var3 = new r20(context, 6);
        r20 r20Var4 = new r20(context, 8);
        context.getClass();
        this.a = context;
        this.c = r20Var;
        this.d = r20Var2;
        this.e = r20Var3;
        this.f = r20Var4;
        int i2 = iya.a;
        Looper looperMyLooper = Looper.myLooper();
        this.g = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f337h = c20.g;
        this.f338i = 1;
        this.j = true;
        this.k = p99.c;
        this.l = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.m = 15000L;
        this.n = new h92(iya.y(20L), iya.y(500L), 1);
        this.b = g5a.a;
        this.o = 500L;
        this.p = 2000L;
        this.r = true;
    }
}
