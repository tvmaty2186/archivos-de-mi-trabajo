package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bm9 extends lda {
    public static final Object n = new Object();
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f370i;
    public final boolean j;
    public final Object k;
    public final ud6 l;
    public final ld6 m;

    static {
        sp3 sp3Var = new sp3();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListOf = ImmutableList.of();
        kd6 kd6Var = new kd6();
        pd6 pd6Var = pd6.a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new nd6(uri, null, null, list, null, immutableListOf, C.TIME_UNSET);
        }
        sp3Var.a();
        kd6Var.a();
        ce6 ce6Var = ce6.B;
    }

    public bm9(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, nl4 nl4Var, ud6 ud6Var, ld6 ld6Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.f369h = z;
        this.f370i = z2;
        this.j = z3;
        this.k = nl4Var;
        ud6Var.getClass();
        this.l = ud6Var;
        this.m = ld6Var;
    }

    @Override // defpackage.lda
    public final int b(Object obj) {
        return n != obj ? -1 : 0;
    }

    @Override // defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        bxb.i(i2, 1);
        Object obj = z ? n : null;
        long j = -this.f;
        gdaVar.getClass();
        gdaVar.h(null, obj, 0, this.d, j, rd.c, false);
        return gdaVar;
    }

    @Override // defpackage.lda
    public final int h() {
        return 1;
    }

    @Override // defpackage.lda
    public final Object l(int i2) {
        bxb.i(i2, 1);
        return n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r1
      0x002c: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        long j2;
        bxb.i(i2, 1);
        long j3 = this.g;
        boolean z = this.f370i;
        if (!z || this.j || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.e;
            if (j4 != C.TIME_UNSET) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        Object obj = ida.p;
        idaVar.b(this.l, this.k, this.b, this.c, C.TIME_UNSET, this.f369h, z, this.m, j2, this.e, 0, this.f);
        return idaVar;
    }

    @Override // defpackage.lda
    public final int o() {
        return 1;
    }
}
