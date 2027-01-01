package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class de1 {
    public final ParcelableSnapshotMutableState a;
    public final ParcelableSnapshotMutableState b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f2619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f2620i;
    public final ParcelableSnapshotMutableState j;
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;
    public final ParcelableSnapshotMutableState m;

    public de1(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z) {
        kd1 kd1Var = new kd1(j);
        ck6 ck6Var = ck6.e;
        this.a = e.f(kd1Var, ck6Var);
        this.b = e.f(new kd1(j2), ck6Var);
        this.c = e.f(new kd1(j3), ck6Var);
        this.d = e.f(new kd1(j4), ck6Var);
        this.e = e.f(new kd1(j5), ck6Var);
        this.f = e.f(new kd1(j6), ck6Var);
        this.g = e.f(new kd1(j7), ck6Var);
        this.f2619h = e.f(new kd1(j8), ck6Var);
        this.f2620i = e.f(new kd1(j9), ck6Var);
        this.j = e.f(new kd1(j10), ck6Var);
        this.k = e.f(new kd1(j11), ck6Var);
        this.l = e.f(new kd1(j12), ck6Var);
        this.m = e.f(Boolean.valueOf(z), ck6Var);
    }

    public final long a() {
        return ((kd1) this.k.getValue()).a;
    }

    public final long b() {
        return ((kd1) this.a.getValue()).a;
    }

    public final long c() {
        return ((kd1) this.f.getValue()).a;
    }

    public final boolean d() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final String toString() {
        return "Colors(primary=" + ((Object) kd1.h(b())) + ", primaryVariant=" + ((Object) kd1.h(((kd1) this.b.getValue()).a)) + ", secondary=" + ((Object) kd1.h(((kd1) this.c.getValue()).a)) + ", secondaryVariant=" + ((Object) kd1.h(((kd1) this.d.getValue()).a)) + ", background=" + ((Object) kd1.h(((kd1) this.e.getValue()).a)) + ", surface=" + ((Object) kd1.h(c())) + ", error=" + ((Object) kd1.h(((kd1) this.g.getValue()).a)) + ", onPrimary=" + ((Object) kd1.h(((kd1) this.f2619h.getValue()).a)) + ", onSecondary=" + ((Object) kd1.h(((kd1) this.f2620i.getValue()).a)) + ", onBackground=" + ((Object) kd1.h(((kd1) this.j.getValue()).a)) + ", onSurface=" + ((Object) kd1.h(a())) + ", onError=" + ((Object) kd1.h(((kd1) this.l.getValue()).a)) + ", isLight=" + d() + ')';
    }
}
