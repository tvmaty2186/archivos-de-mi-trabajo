package defpackage;

import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.unity3d.ads.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ps7 {
    public boolean A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public int a;
    public int b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3907i;
    public long j;
    public boolean l;
    public long o;
    public long t;
    public long u;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int k = Integer.MIN_VALUE;
    public int m = -1;
    public String n = BuildConfig.FLAVOR;
    public int p = 1;
    public int q = 1;
    public PlayBackStatistics$PopupTypes r = PlayBackStatistics$PopupTypes.POPUP_UNKNOWN;
    public String s = "";
    public int v = -1;

    public final void a() {
        if (this.u <= 0 || ((int) this.f3906h) != 0) {
            return;
        }
        j();
    }

    public final void b(int i2) {
        if (this.f3906h <= 0) {
            return;
        }
        if (i2 == 2) {
            this.c++;
        } else if (i2 == 1) {
            this.a++;
        } else if (i2 >= 3) {
            this.b++;
        }
    }

    public final void c() {
        if (this.f3906h <= 0 || ((int) this.j) == 0) {
            return;
        }
        this.t = (System.currentTimeMillis() - this.j) + this.t;
        this.j = 0L;
        if (((int) this.d) == 0) {
            return;
        }
        this.e = (System.currentTimeMillis() - this.d) + this.e;
        this.d = 0L;
    }

    public final void d(String str) {
        if (((int) this.f) == 0) {
            return;
        }
        this.g = (System.currentTimeMillis() - this.f) + this.g;
        this.f = 0L;
    }

    public final void e() {
        if (((int) this.u) == 0 || this.f3906h > 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f3907i = jCurrentTimeMillis;
        this.f3906h = jCurrentTimeMillis - this.u;
    }

    public final long f() {
        if (((int) this.u) == 0 || !os6.a.h()) {
            return 0L;
        }
        return jg8.e(System.currentTimeMillis() - this.u, 0L, 1000000L);
    }

    public final long g() {
        return jg8.e(this.f3906h, 0L, 1000000L);
    }

    public final long h(long j) {
        if (((int) this.f3906h) == 0 || this.f3907i == 0) {
            return -1L;
        }
        if (((int) this.j) != 0) {
            c();
        }
        long jCurrentTimeMillis = ((System.currentTimeMillis() - this.f3907i) - this.t) / 1000;
        if (j != Long.MAX_VALUE && j <= 0) {
            jCurrentTimeMillis = -2;
        }
        if (jCurrentTimeMillis < 0) {
            return -3L;
        }
        return jCurrentTimeMillis;
    }

    public final int i() {
        boolean z = this.x;
        if (z && this.y && this.z) {
            return 1;
        }
        if (z && this.y) {
            return 2;
        }
        if (z && this.z) {
            return 3;
        }
        boolean z2 = this.y;
        if (z2 && this.z) {
            return 4;
        }
        if (z) {
            return -1;
        }
        if (z2) {
            return -2;
        }
        return this.z ? -3 : -4;
    }

    public final void j() {
        this.f3906h = 0L;
        this.f3907i = 0L;
        this.k = Integer.MIN_VALUE;
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.u = System.currentTimeMillis();
        this.t = 0L;
        this.d = 0L;
        this.e = 0L;
        if (this.D == 0) {
            this.D = System.currentTimeMillis();
        }
    }

    public final void k(int i2) {
        if (i2 == 0) {
            this.F = System.currentTimeMillis() - this.E;
            this.E = 0L;
        } else if (i2 == 1) {
            this.E = System.currentTimeMillis();
        } else if (i2 == 2 && this.E == 0) {
            this.E = System.currentTimeMillis();
        }
    }

    public final void l() {
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = 0L;
    }

    public final void m() {
        if (((int) this.f3906h) == 0) {
            return;
        }
        this.f3907i = System.currentTimeMillis();
        this.t = 0L;
    }

    public final void n(PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes) {
        playBackStatistics$PopupTypes.getClass();
        this.r = playBackStatistics$PopupTypes;
    }

    public final void o(int i2, int i3) {
        int i4;
        int i5 = i3 - i2;
        if (i5 == 1) {
            i4 = 1;
        } else {
            i4 = i5 == -1 ? -1 : 8;
        }
        this.p = i4;
        if (this.q != i4 && (i4 == 1 || i4 == -1)) {
            this.p = 9;
        }
        this.q = i4;
    }

    public final void p(int i2) {
        if (this.f3906h <= 0) {
            return;
        }
        this.j = System.currentTimeMillis();
        if (i2 == 2) {
            this.d = System.currentTimeMillis();
        }
    }
}
