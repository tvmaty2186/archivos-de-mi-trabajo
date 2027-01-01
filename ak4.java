package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.DrmInitData;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ak4 extends fk4 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f74h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f75i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final DrmInitData q;
    public final ImmutableList r;
    public final ImmutableList s;
    public final ImmutableMap t;
    public final long u;
    public final zj4 v;
    public final ImmutableList w;

    public ak4(int i2, String str, List list, long j, boolean z, long j2, boolean z2, int i3, long j3, int i4, long j4, long j5, boolean z3, boolean z4, boolean z5, DrmInitData drmInitData, List list2, List list3, zj4 zj4Var, Map map, List list4) {
        super(str, list, z3);
        this.d = i2;
        this.f74h = j2;
        this.g = z;
        this.f75i = z2;
        this.j = i3;
        this.k = j3;
        this.l = i4;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = drmInitData;
        this.r = ImmutableList.copyOf((Collection) list2);
        this.s = ImmutableList.copyOf((Collection) list3);
        this.t = ImmutableMap.copyOf(map);
        this.w = ImmutableList.copyOf((Collection) list4);
        if (!list3.isEmpty()) {
            vj4 vj4Var = (vj4) l55.E(list3);
            this.u = vj4Var.e + vj4Var.c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            xj4 xj4Var = (xj4) l55.E(list2);
            this.u = xj4Var.e + xj4Var.c;
        }
        long jMin = C.TIME_UNSET;
        if (j != C.TIME_UNSET) {
            long j6 = this.u;
            jMin = j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j);
        }
        this.e = jMin;
        this.f = j >= 0;
        this.v = zj4Var;
    }

    @Override // defpackage.on3
    public final Object copy(List list) {
        return this;
    }
}
