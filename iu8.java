package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class iu8 extends ku8 implements k02 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final da9 f3328h;

    public iu8(b bVar, ImmutableList immutableList, da9 da9Var, ArrayList arrayList, List list, List list2) {
        super(bVar, immutableList, da9Var, arrayList, list, list2);
        this.f3328h = da9Var;
    }

    @Override // defpackage.k02
    public final hg8 A(long j) {
        return this.f3328h.h(this, j);
    }

    @Override // defpackage.k02
    public final boolean M() {
        return this.f3328h.i();
    }

    @Override // defpackage.k02
    public final long O(long j, long j2) {
        return this.f3328h.b(j, j2);
    }

    @Override // defpackage.ku8
    public final String a() {
        return null;
    }

    @Override // defpackage.k02
    public final long c(long j, long j2) {
        return this.f3328h.e(j, j2);
    }

    @Override // defpackage.ku8
    public final hg8 d() {
        return null;
    }

    @Override // defpackage.k02
    public final long e(long j, long j2) {
        return this.f3328h.c(j, j2);
    }

    @Override // defpackage.k02
    public final long g(long j, long j2) {
        da9 da9Var = this.f3328h;
        if (da9Var.f != null) {
            return C.TIME_UNSET;
        }
        long jB = da9Var.b(j, j2) + da9Var.c(j, j2);
        return (da9Var.e(jB, j) + da9Var.g(jB)) - da9Var.f2607i;
    }

    @Override // defpackage.k02
    public final long getTimeUs(long j) {
        return this.f3328h.g(j);
    }

    @Override // defpackage.k02
    public final long k(long j, long j2) {
        return this.f3328h.f(j, j2);
    }

    @Override // defpackage.k02
    public final long o(long j) {
        return this.f3328h.d(j);
    }

    @Override // defpackage.k02
    public final long v() {
        return this.f3328h.d;
    }

    @Override // defpackage.ku8
    public final k02 b() {
        return this;
    }
}
