package defpackage;

import com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.y1;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wi6 extends ul1 {
    public static final td6 r;
    public final bf0[] k;
    public final kda[] l;
    public final ArrayList m;
    public final yy5 n;
    public int o;
    public long[][] p;
    public MergingMediaSource$IllegalMergeException q;

    static {
        fd6 fd6Var = new fd6();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList.of();
        r = new td6("MergingMediaSource", new jd6(fd6Var), null, new md6(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f), be6.G, qd6.c);
    }

    public wi6(bf0... bf0VarArr) {
        yy5 yy5Var = new yy5(7);
        this.k = bf0VarArr;
        this.n = yy5Var;
        this.m = new ArrayList(Arrays.asList(bf0VarArr));
        this.o = -1;
        this.l = new kda[bf0VarArr.length];
        this.p = new long[0][];
        new HashMap();
        rv.k(8, "expectedKeys");
        new y1(0).c().X();
    }

    @Override // defpackage.bf0
    public final ke6 a(ye6 ye6Var, e52 e52Var, long j) {
        bf0[] bf0VarArr = this.k;
        int length = bf0VarArr.length;
        ke6[] ke6VarArr = new ke6[length];
        kda[] kdaVarArr = this.l;
        int iB = kdaVarArr[0].b(ye6Var.a);
        for (int i2 = 0; i2 < length; i2++) {
            ke6VarArr[i2] = bf0VarArr[i2].a(ye6Var.b(kdaVarArr[i2].l(iB)), e52Var, j - this.p[iB][i2]);
        }
        return new ti6(this.n, this.p[iB], ke6VarArr);
    }

    @Override // defpackage.bf0
    public final td6 g() {
        bf0[] bf0VarArr = this.k;
        return bf0VarArr.length > 0 ? bf0VarArr[0].g() : r;
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void i() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.q;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.i();
    }

    @Override // defpackage.bf0
    public final void k(n62 n62Var) {
        this.j = n62Var;
        this.f4301i = iya.j(null);
        int i2 = 0;
        while (true) {
            bf0[] bf0VarArr = this.k;
            if (i2 >= bf0VarArr.length) {
                return;
            }
            v(Integer.valueOf(i2), bf0VarArr[i2]);
            i2++;
        }
    }

    @Override // defpackage.bf0
    public final void m(ke6 ke6Var) {
        ti6 ti6Var = (ti6) ke6Var;
        int i2 = 0;
        while (true) {
            bf0[] bf0VarArr = this.k;
            if (i2 >= bf0VarArr.length) {
                return;
            }
            bf0 bf0Var = bf0VarArr[i2];
            ke6 ke6Var2 = ti6Var.a[i2];
            if (ke6Var2 instanceof qi6) {
                ke6Var2 = ((qi6) ke6Var2).a;
            }
            bf0Var.m(ke6Var2);
            i2++;
        }
    }

    @Override // defpackage.ul1, defpackage.bf0
    public final void o() {
        super.o();
        Arrays.fill(this.l, (Object) null);
        this.o = -1;
        this.q = null;
        ArrayList arrayList = this.m;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.ul1
    public final ye6 r(Object obj, ye6 ye6Var) {
        if (((Integer) obj).intValue() == 0) {
            return ye6Var;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException] */
    @Override // defpackage.ul1
    public final void u(Object obj, bf0 bf0Var, kda kdaVar) {
        Integer num = (Integer) obj;
        if (this.q != null) {
            return;
        }
        final int i2 = 0;
        if (this.o == -1) {
            this.o = kdaVar.h();
        } else if (kdaVar.h() != this.o) {
            this.q = new IOException(i2) { // from class: com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException
                public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
                public final int reason;

                {
                    this.reason = i2;
                }
            };
            return;
        }
        int length = this.p.length;
        kda[] kdaVarArr = this.l;
        if (length == 0) {
            this.p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.o, kdaVarArr.length);
        }
        ArrayList arrayList = this.m;
        arrayList.remove(bf0Var);
        kdaVarArr[num.intValue()] = kdaVar;
        if (arrayList.isEmpty()) {
            l(kdaVarArr[0]);
        }
    }
}
