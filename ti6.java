package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ti6 implements ke6, ie6 {
    public final ke6[] a;
    public final IdentityHashMap b;
    public final yy5 c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public ie6 f;
    public xga g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ke6[] f4207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ab6 f4208i;

    public ti6(yy5 yy5Var, long[] jArr, ke6... ke6VarArr) {
        this.c = yy5Var;
        this.a = ke6VarArr;
        yy5Var.getClass();
        this.f4208i = new ab6(new qb9[0], 14);
        this.b = new IdentityHashMap();
        this.f4207h = new ke6[0];
        for (int i2 = 0; i2 < ke6VarArr.length; i2++) {
            long j = jArr[i2];
            if (j != 0) {
                this.a[i2] = new qi6(ke6VarArr[i2], j);
            }
        }
    }

    @Override // defpackage.ie6
    public final void a(ke6 ke6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(ke6Var);
        if (arrayList.isEmpty()) {
            ke6[] ke6VarArr = this.a;
            int i2 = 0;
            for (ke6 ke6Var2 : ke6VarArr) {
                i2 += ke6Var2.getTrackGroups().a;
            }
            vga[] vgaVarArr = new vga[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < ke6VarArr.length; i4++) {
                xga trackGroups = ke6VarArr[i4].getTrackGroups();
                int i5 = trackGroups.a;
                int i6 = 0;
                while (i6 < i5) {
                    vga vgaVarA = trackGroups.a(i6);
                    vga vgaVar = new vga(i4 + ":" + vgaVarA.b, vgaVarA.d);
                    this.e.put(vgaVar, vgaVarA);
                    vgaVarArr[i3] = vgaVar;
                    i6++;
                    i3++;
                }
            }
            this.g = new xga(vgaVarArr);
            ie6 ie6Var = this.f;
            ie6Var.getClass();
            ie6Var.a(this);
        }
    }

    @Override // defpackage.ke6
    public final void b(long j) {
        for (ke6 ke6Var : this.f4207h) {
            ke6Var.b(j);
        }
    }

    @Override // defpackage.ie6
    public final void c(qb9 qb9Var) {
        ie6 ie6Var = this.f;
        ie6Var.getClass();
        ie6Var.c(this);
    }

    @Override // defpackage.qb9
    public final boolean continueLoading(long j) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.f4208i.continueLoading(j);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((ke6) arrayList.get(i2)).continueLoading(j);
        }
        return false;
    }

    @Override // defpackage.ke6
    public final long d(gg3[] gg3VarArr, boolean[] zArr, x49[] x49VarArr, boolean[] zArr2, long j) {
        HashMap map;
        IdentityHashMap identityHashMap;
        ke6[] ke6VarArr;
        int[] iArr = new int[gg3VarArr.length];
        int[] iArr2 = new int[gg3VarArr.length];
        int i2 = 0;
        while (true) {
            int length = gg3VarArr.length;
            map = this.e;
            identityHashMap = this.b;
            ke6VarArr = this.a;
            if (i2 >= length) {
                break;
            }
            x49 x49Var = x49VarArr[i2];
            Integer num = x49Var == null ? null : (Integer) identityHashMap.get(x49Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            iArr2[i2] = -1;
            gg3 gg3Var = gg3VarArr[i2];
            if (gg3Var != null) {
                vga vgaVar = (vga) map.get(gg3Var.getTrackGroup());
                vgaVar.getClass();
                for (int i3 = 0; i3 < ke6VarArr.length; i3++) {
                    int iIndexOf = ke6VarArr[i3].getTrackGroups().b.indexOf(vgaVar);
                    if (iIndexOf < 0) {
                        iIndexOf = -1;
                    }
                    if (iIndexOf != -1) {
                        iArr2[i2] = i3;
                        break;
                    }
                }
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = gg3VarArr.length;
        x49[] x49VarArr2 = new x49[length2];
        x49[] x49VarArr3 = new x49[gg3VarArr.length];
        gg3[] gg3VarArr2 = new gg3[gg3VarArr.length];
        ArrayList arrayList = new ArrayList(ke6VarArr.length);
        long j2 = j;
        int i4 = 0;
        while (i4 < ke6VarArr.length) {
            int i5 = 0;
            while (i5 < gg3VarArr.length) {
                x49VarArr3[i5] = iArr[i5] == i4 ? x49VarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    gg3 gg3Var2 = gg3VarArr[i5];
                    gg3Var2.getClass();
                    vga vgaVar2 = (vga) map.get(gg3Var2.getTrackGroup());
                    vgaVar2.getClass();
                    gg3VarArr2[i5] = new pi6(gg3Var2, vgaVar2);
                } else {
                    gg3VarArr2[i5] = null;
                }
                i5++;
                iArr = iArr;
                iArr2 = iArr2;
            }
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            ArrayList arrayList2 = arrayList;
            x49[] x49VarArr4 = x49VarArr3;
            int i6 = i4;
            long jD = ke6VarArr[i4].d(gg3VarArr2, zArr, x49VarArr4, zArr2, j2);
            if (i6 == 0) {
                j2 = jD;
            } else if (jD != j2) {
                j2b.h("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i7 = 0; i7 < gg3VarArr.length; i7++) {
                if (iArr4[i7] == i6) {
                    x49 x49Var2 = x49VarArr4[i7];
                    x49Var2.getClass();
                    x49VarArr2[i7] = x49VarArr4[i7];
                    identityHashMap.put(x49Var2, Integer.valueOf(i6));
                    z = true;
                } else if (iArr3[i7] == i6) {
                    jna.h(x49VarArr4[i7] == null);
                }
            }
            if (z) {
                arrayList2.add(ke6VarArr[i6]);
            }
            i4 = i6 + 1;
            arrayList = arrayList2;
            x49VarArr3 = x49VarArr4;
            iArr = iArr3;
            iArr2 = iArr4;
        }
        System.arraycopy(x49VarArr2, 0, x49VarArr, 0, length2);
        ke6[] ke6VarArr2 = (ke6[]) arrayList.toArray(new ke6[0]);
        this.f4207h = ke6VarArr2;
        this.c.getClass();
        this.f4208i = new ab6(ke6VarArr2, 14);
        return j2;
    }

    @Override // defpackage.qb9
    public final long getBufferedPositionUs() {
        return this.f4208i.getBufferedPositionUs();
    }

    @Override // defpackage.qb9
    public final long getNextLoadPositionUs() {
        return this.f4208i.getNextLoadPositionUs();
    }

    @Override // defpackage.ke6
    public final xga getTrackGroups() {
        xga xgaVar = this.g;
        xgaVar.getClass();
        return xgaVar;
    }

    @Override // defpackage.qb9
    public final boolean isLoading() {
        return this.f4208i.isLoading();
    }

    @Override // defpackage.ke6
    public final long j(long j, p99 p99Var) {
        ke6[] ke6VarArr = this.f4207h;
        return (ke6VarArr.length > 0 ? ke6VarArr[0] : this.a[0]).j(j, p99Var);
    }

    @Override // defpackage.ke6
    public final void maybeThrowPrepareError() {
        for (ke6 ke6Var : this.a) {
            ke6Var.maybeThrowPrepareError();
        }
    }

    @Override // defpackage.ke6
    public final void r(ie6 ie6Var, long j) {
        this.f = ie6Var;
        ArrayList arrayList = this.d;
        ke6[] ke6VarArr = this.a;
        Collections.addAll(arrayList, ke6VarArr);
        for (ke6 ke6Var : ke6VarArr) {
            ke6Var.r(this, j);
        }
    }

    @Override // defpackage.ke6
    public final long readDiscontinuity() {
        long j;
        ke6 ke6Var;
        ke6[] ke6VarArr = this.f4207h;
        int length = ke6VarArr.length;
        long j2 = C.TIME_UNSET;
        long j3 = -9223372036854775807L;
        int i2 = 0;
        while (i2 < length) {
            ke6 ke6Var2 = ke6VarArr[i2];
            long discontinuity = ke6Var2.readDiscontinuity();
            if (discontinuity == j2) {
                j = j2;
                if (j3 != j && ke6Var2.seekToUs(j3) != j3) {
                    j2b.h("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                ke6[] ke6VarArr2 = this.f4207h;
                int length2 = ke6VarArr2.length;
                int i3 = 0;
                while (true) {
                    j = j2;
                    if (i3 >= length2 || (ke6Var = ke6VarArr2[i3]) == ke6Var2) {
                        break;
                    }
                    if (ke6Var.seekToUs(discontinuity) != discontinuity) {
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

    @Override // defpackage.qb9
    public final void reevaluateBuffer(long j) {
        this.f4208i.reevaluateBuffer(j);
    }

    @Override // defpackage.ke6
    public final long seekToUs(long j) {
        long jSeekToUs = this.f4207h[0].seekToUs(j);
        int i2 = 1;
        while (true) {
            ke6[] ke6VarArr = this.f4207h;
            if (i2 >= ke6VarArr.length) {
                return jSeekToUs;
            }
            if (ke6VarArr[i2].seekToUs(jSeekToUs) != jSeekToUs) {
                j2b.h("Unexpected child seekToUs result.");
                return 0L;
            }
            i2++;
        }
    }
}
