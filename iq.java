package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class iq {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3319i;
    public final long j;

    public iq(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, long j, long j2, long j3, long j4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = j;
        this.f3318h = j2;
        this.f3319i = j3;
        this.j = j4;
    }

    public final boolean a() {
        return c() || this.e;
    }

    public final boolean b() {
        return this.a || this.b || this.d;
    }

    public final boolean c() {
        return b() || this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        return this.a == iqVar.a && this.b == iqVar.b && this.c == iqVar.c && this.d == iqVar.d && this.e == iqVar.e && this.f == iqVar.f && this.g == iqVar.g && this.f3318h == iqVar.f3318h && this.f3319i == iqVar.f3319i && this.j == iqVar.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + y02.c(y02.c(y02.c(qub.a(qub.a(qub.a(qub.a(qub.a(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.f3318h), 31, this.f3319i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmCollectionOptions(javaCrash=");
        sb.append(this.a);
        sb.append(", nativeCrash=");
        sb.append(this.b);
        sb.append(", anr=");
        sb.append(this.c);
        sb.append(", oom=");
        sb.append(this.d);
        sb.append(", lag=");
        sb.append(this.e);
        sb.append(", lagReports=");
        sb.append(this.f);
        sb.append(", lagNotifyMs=");
        sb.append(this.g);
        sb.append(", lagReportMs=");
        sb.append(this.f3318h);
        sb.append(", freezeMs=");
        sb.append(this.f3319i);
        sb.append(", sampleIntervalMs=");
        return js1.j(sb, this.j, ')');
    }

    public /* synthetic */ iq() {
        this(false, false, false, false, false, false, 250L, 1000L, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, 50L);
    }
}
