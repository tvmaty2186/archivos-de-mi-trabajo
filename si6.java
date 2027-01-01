package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class si6 implements je6, he6 {
    public final je6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final k05 d;
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public he6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public wga f4128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public je6[] f4129i;
    public wl1 j;

    public si6(k05 k05Var, long[] jArr, je6... je6VarArr) {
        this.d = k05Var;
        this.a = je6VarArr;
        k05Var.getClass();
        this.j = new wl1(ImmutableList.of(), ImmutableList.of());
        this.c = new IdentityHashMap();
        this.f4129i = new je6[0];
        this.b = new boolean[je6VarArr.length];
        for (int i2 = 0; i2 < je6VarArr.length; i2++) {
            long j = jArr[i2];
            if (j != 0) {
                this.b[i2] = true;
                this.a[i2] = new uca(je6VarArr[i2], j);
            }
        }
    }

    @Override // defpackage.je6
    public final void b(long j) {
        for (je6 je6Var : this.f4129i) {
            je6Var.b(j);
        }
    }

    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        je6[] je6VarArr = this.f4129i;
        return (je6VarArr.length > 0 ? je6VarArr[0] : this.a[0]).c(j, o99Var);
    }

    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[fg3VarArr.length];
        int[] iArr2 = new int[fg3VarArr.length];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = fg3VarArr.length;
            identityHashMap = this.c;
            if (i3 >= length) {
                break;
            }
            w49 w49Var = w49VarArr[i3];
            Integer num = w49Var == null ? null : (Integer) identityHashMap.get(w49Var);
            iArr[i3] = num == null ? -1 : num.intValue();
            fg3 fg3Var = fg3VarArr[i3];
            if (fg3Var != null) {
                String str = fg3Var.getTrackGroup().b;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        identityHashMap.clear();
        int length2 = fg3VarArr.length;
        w49[] w49VarArr2 = new w49[length2];
        w49[] w49VarArr3 = new w49[fg3VarArr.length];
        fg3[] fg3VarArr2 = new fg3[fg3VarArr.length];
        je6[] je6VarArr = this.a;
        ArrayList arrayList = new ArrayList(je6VarArr.length);
        long j2 = j;
        int i4 = 0;
        while (i4 < je6VarArr.length) {
            int i5 = i2;
            while (i5 < fg3VarArr.length) {
                w49VarArr3[i5] = iArr[i5] == i4 ? w49VarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    fg3 fg3Var2 = fg3VarArr[i5];
                    fg3Var2.getClass();
                    uga ugaVar = (uga) this.f.get(fg3Var2.getTrackGroup());
                    ugaVar.getClass();
                    fg3VarArr2[i5] = new oi6(fg3Var2, ugaVar);
                } else {
                    fg3VarArr2[i5] = null;
                }
                i5++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            je6[] je6VarArr2 = je6VarArr;
            int i6 = i4;
            long jD = je6VarArr2[i4].d(fg3VarArr2, zArr, w49VarArr3, zArr2, j2);
            if (i6 == 0) {
                j2 = jD;
            } else if (jD != j2) {
                j2b.h("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i7 = 0; i7 < fg3VarArr.length; i7++) {
                if (iArr2[i7] == i6) {
                    w49 w49Var2 = w49VarArr3[i7];
                    w49Var2.getClass();
                    w49VarArr2[i7] = w49VarArr3[i7];
                    identityHashMap.put(w49Var2, Integer.valueOf(i6));
                    z = true;
                } else if (iArr3[i7] == i6) {
                    bxb.m(w49VarArr3[i7] == null);
                }
            }
            if (z) {
                arrayList.add(je6VarArr2[i6]);
            }
            i4 = i6 + 1;
            je6VarArr = je6VarArr2;
            iArr = iArr3;
            i2 = 0;
        }
        int i8 = i2;
        System.arraycopy(w49VarArr2, i8, w49VarArr, i8, length2);
        this.f4129i = (je6[]) arrayList.toArray(new je6[i8]);
        AbstractList abstractListC = f1.c(arrayList, new ed6(6));
        this.d.getClass();
        this.j = new wl1(arrayList, abstractListC);
        return j2;
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.g = he6Var;
        ArrayList arrayList = this.e;
        je6[] je6VarArr = this.a;
        Collections.addAll(arrayList, je6VarArr);
        for (je6 je6Var : je6VarArr) {
            je6Var.g(this, j);
        }
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        return this.j.getBufferedPositionUs();
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        return this.j.getNextLoadPositionUs();
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        wga wgaVar = this.f4128h;
        wgaVar.getClass();
        return wgaVar;
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        he6 he6Var = this.g;
        he6Var.getClass();
        he6Var.h(this);
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return this.j.i(zw5Var);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((je6) arrayList.get(i2)).i(zw5Var);
        }
        return false;
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.j.isLoading();
    }

    @Override // defpackage.he6
    public final void l(je6 je6Var) {
        ArrayList arrayList = this.e;
        arrayList.remove(je6Var);
        if (arrayList.isEmpty()) {
            je6[] je6VarArr = this.a;
            int i2 = 0;
            for (je6 je6Var2 : je6VarArr) {
                i2 += je6Var2.getTrackGroups().a;
            }
            uga[] ugaVarArr = new uga[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < je6VarArr.length; i4++) {
                wga trackGroups = je6VarArr[i4].getTrackGroups();
                int i5 = trackGroups.a;
                int i6 = 0;
                while (i6 < i5) {
                    uga ugaVarA = trackGroups.a(i6);
                    b[] bVarArr = new b[ugaVarA.a];
                    for (int i7 = 0; i7 < ugaVarA.a; i7++) {
                        b bVar = ugaVarA.d[i7];
                        mx3 mx3VarA = bVar.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i4);
                        sb.append(":");
                        String str = bVar.a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        mx3VarA.a = sb.toString();
                        bVarArr[i7] = new b(mx3VarA);
                    }
                    uga ugaVar = new uga(i4 + ":" + ugaVarA.b, bVarArr);
                    this.f.put(ugaVar, ugaVarA);
                    ugaVarArr[i3] = ugaVar;
                    i6++;
                    i3++;
                }
            }
            this.f4128h = new wga(ugaVarArr);
            he6 he6Var = this.g;
            he6Var.getClass();
            he6Var.l(this);
        }
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() {
        for (je6 je6Var : this.a) {
            je6Var.maybeThrowPrepareError();
        }
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        long j;
        je6 je6Var;
        je6[] je6VarArr = this.f4129i;
        int length = je6VarArr.length;
        long j2 = C.TIME_UNSET;
        long j3 = -9223372036854775807L;
        int i2 = 0;
        while (i2 < length) {
            je6 je6Var2 = je6VarArr[i2];
            long discontinuity = je6Var2.readDiscontinuity();
            if (discontinuity == j2) {
                j = j2;
                if (j3 != j && je6Var2.seekToUs(j3) != j3) {
                    j2b.h("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                je6[] je6VarArr2 = this.f4129i;
                int length2 = je6VarArr2.length;
                int i3 = 0;
                while (true) {
                    j = j2;
                    if (i3 >= length2 || (je6Var = je6VarArr2[i3]) == je6Var2) {
                        break;
                    }
                    if (je6Var.seekToUs(discontinuity) != discontinuity) {
                        j2b.h("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i3++;
                    j2 = j;
                }
                j3 = discontinuity;
            } else {
                j = j2;
                if (discontinuity != j3) {
                    j2b.h("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i2++;
            j2 = j;
        }
        return j3;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        this.j.reevaluateBuffer(j);
    }

    @Override // defpackage.je6
    public final long seekToUs(long j) {
        long jSeekToUs = this.f4129i[0].seekToUs(j);
        int i2 = 1;
        while (true) {
            je6[] je6VarArr = this.f4129i;
            if (i2 >= je6VarArr.length) {
                return jSeekToUs;
            }
            if (je6VarArr[i2].seekToUs(jSeekToUs) != jSeekToUs) {
                j2b.h("Unexpected child seekToUs result.");
                return 0L;
            }
            i2++;
        }
    }
}
