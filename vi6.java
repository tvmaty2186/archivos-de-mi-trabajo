package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.y1;
import io.bidmachine.media3.exoplayer.source.MergingMediaSource$IllegalMergeException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vi6 extends tl1 {
    public static final ud6 s;
    public final af0[] k;
    public final ArrayList l;
    public final lda[] m;
    public final ArrayList n;
    public final k05 o;
    public int p;
    public long[][] q;
    public MergingMediaSource$IllegalMergeException r;

    static {
        sp3 sp3Var = new sp3();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList.of();
        kd6 kd6Var = new kd6();
        s = new ud6("MergingMediaSource", new id6(sp3Var), null, new ld6(kd6Var), ce6.B, pd6.a);
    }

    public vi6(af0... af0VarArr) {
        k05 k05Var = new k05(7);
        this.k = af0VarArr;
        this.o = k05Var;
        this.n = new ArrayList(Arrays.asList(af0VarArr));
        this.p = -1;
        this.l = new ArrayList(af0VarArr.length);
        for (int i2 = 0; i2 < af0VarArr.length; i2++) {
            this.l.add(new ArrayList());
        }
        this.m = new lda[af0VarArr.length];
        this.q = new long[0][];
        new HashMap();
        rv.k(8, "expectedKeys");
        new y1(0).c().X();
    }

    @Override // defpackage.af0
    public final je6 b(xe6 xe6Var, e52 e52Var, long j) {
        af0[] af0VarArr = this.k;
        int length = af0VarArr.length;
        je6[] je6VarArr = new je6[length];
        lda[] ldaVarArr = this.m;
        int iB = ldaVarArr[0].b(xe6Var.a);
        for (int i2 = 0; i2 < length; i2++) {
            xe6 xe6VarA = xe6Var.a(ldaVarArr[i2].l(iB));
            je6VarArr[i2] = af0VarArr[i2].b(xe6VarA, e52Var, j - this.q[iB][i2]);
            ((List) this.l.get(i2)).add(new ui6(xe6VarA, je6VarArr[i2]));
        }
        return new si6(this.o, this.q[iB], je6VarArr);
    }

    @Override // defpackage.af0
    public final ud6 h() {
        af0[] af0VarArr = this.k;
        return af0VarArr.length > 0 ? af0VarArr[0].h() : s;
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void j() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.r;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.j();
    }

    @Override // defpackage.af0
    public final void l(m62 m62Var) {
        this.j = m62Var;
        this.f4210i = jya.o(null);
        int i2 = 0;
        while (true) {
            af0[] af0VarArr = this.k;
            if (i2 >= af0VarArr.length) {
                return;
            }
            x(Integer.valueOf(i2), af0VarArr[i2]);
            i2++;
        }
    }

    @Override // defpackage.af0
    public final void n(je6 je6Var) {
        si6 si6Var = (si6) je6Var;
        int i2 = 0;
        while (true) {
            af0[] af0VarArr = this.k;
            if (i2 >= af0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((ui6) list.get(i3)).b.equals(je6Var)) {
                    list.remove(i3);
                    break;
                }
            }
            af0 af0Var = af0VarArr[i2];
            boolean z = si6Var.b[i2];
            je6[] je6VarArr = si6Var.a;
            af0Var.n(z ? ((uca) je6VarArr[i2]).a : je6VarArr[i2]);
            i2++;
        }
    }

    @Override // defpackage.tl1, defpackage.af0
    public final void p() {
        super.p();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.af0
    public final void s(ud6 ud6Var) {
        this.k[0].s(ud6Var);
    }

    @Override // defpackage.tl1
    public final xe6 t(Object obj, xe6 xe6Var) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(iIntValue);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((ui6) list.get(i2)).a.equals(xe6Var)) {
                return ((ui6) ((List) arrayList.get(0)).get(i2)).a;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [io.bidmachine.media3.exoplayer.source.MergingMediaSource$IllegalMergeException] */
    @Override // defpackage.tl1
    public final void w(Object obj, af0 af0Var, lda ldaVar) {
        Integer num = (Integer) obj;
        if (this.r != null) {
            return;
        }
        final int i2 = 0;
        if (this.p == -1) {
            this.p = ldaVar.h();
        } else if (ldaVar.h() != this.p) {
            this.r = new IOException(i2) { // from class: io.bidmachine.media3.exoplayer.source.MergingMediaSource$IllegalMergeException
                public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
                public final int reason;

                {
                    this.reason = i2;
                }
            };
            return;
        }
        int length = this.q.length;
        lda[] ldaVarArr = this.m;
        if (length == 0) {
            this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.p, ldaVarArr.length);
        }
        ArrayList arrayList = this.n;
        arrayList.remove(af0Var);
        ldaVarArr[num.intValue()] = ldaVar;
        if (arrayList.isEmpty()) {
            m(ldaVarArr[0]);
        }
    }
}
