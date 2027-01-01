package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u98 {
    public final Uri a;
    public final gw9 b;
    public final mna c;
    public final aa8 d;
    public final pm1 e;
    public volatile boolean g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4274i;
    public f22 j;
    public v49 k;
    public boolean l;
    public final /* synthetic */ aa8 m;
    public final sp3 f = new sp3(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4273h = true;

    public u98(aa8 aa8Var, Uri uri, c22 c22Var, mna mnaVar, aa8 aa8Var2, pm1 pm1Var) {
        this.m = aa8Var;
        this.a = uri;
        this.b = new gw9(c22Var);
        this.c = mnaVar;
        this.d = aa8Var2;
        this.e = pm1Var;
        fw5.b.getAndIncrement();
        this.j = a(0L);
    }

    public final f22 a(long j) {
        Map map = Collections.EMPTY_MAP;
        String str = this.m.f45i;
        Map map2 = aa8.M;
        Uri uri = this.a;
        jna.j(uri, "The uri must be set.");
        return new f22(uri, 1, null, map2, j, -1L, str, 6);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.b():void");
    }
}
