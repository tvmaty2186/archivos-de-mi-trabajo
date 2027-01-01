package defpackage;

import android.content.Context;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class af3 {
    public final Context a;
    public final h5a b;
    public final r20 c;
    public final r20 d;
    public final r20 e;
    public final r20 f;
    public final Looper g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d20 f59i;
    public final int j;
    public final boolean k;
    public final o99 l;
    public final long m;
    public final long n;
    public final long o;
    public final h92 p;
    public final long q;
    public final long r;
    public final boolean s;
    public boolean t;
    public final String u;

    public af3(Context context) {
        r20 r20Var = new r20(context, 1);
        r20 r20Var2 = new r20(context, 3);
        r20 r20Var3 = new r20(context, 5);
        r20 r20Var4 = new r20(context, 7);
        context.getClass();
        this.a = context;
        this.c = r20Var;
        this.d = r20Var2;
        this.e = r20Var3;
        this.f = r20Var4;
        int i2 = jya.a;
        Looper looperMyLooper = Looper.myLooper();
        this.g = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f59i = d20.c;
        this.j = 1;
        this.k = true;
        this.l = o99.c;
        this.m = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.n = 15000L;
        this.o = 3000L;
        this.p = new h92(jya.O(20L), jya.O(500L), 0);
        this.b = h5a.a;
        this.q = 500L;
        this.r = 2000L;
        this.s = true;
        this.u = "";
        this.f58h = -1000;
        new ql4();
    }
}
