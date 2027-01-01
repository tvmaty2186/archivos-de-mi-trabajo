package defpackage;

import android.net.Uri;
import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.hls.a;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qj4 {
    public final j82 a;
    public final b22 b;
    public final b22 c;
    public final si5 d;
    public final Uri[] e;
    public final b[] f;
    public final m82 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uga f3974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f3975i;
    public final zx7 k;
    public boolean l;
    public BehindLiveWindowException n;
    public Uri o;
    public boolean p;
    public fg3 q;
    public boolean s;
    public final a j = new a();
    public byte[] m = jya.c;
    public long r = C.TIME_UNSET;

    public qj4(j82 j82Var, m82 m82Var, Uri[] uriArr, b[] bVarArr, h9c h9cVar, m62 m62Var, si5 si5Var, List list, zx7 zx7Var) {
        this.a = j82Var;
        this.g = m82Var;
        this.e = uriArr;
        this.f = bVarArr;
        this.d = si5Var;
        this.f3975i = list;
        this.k = zx7Var;
        b22 b22VarCreateDataSource = ((z12) h9cVar.b).createDataSource();
        this.b = b22VarCreateDataSource;
        if (m62Var != null) {
            b22VarCreateDataSource.d(m62Var);
        }
        this.c = ((z12) h9cVar.b).createDataSource();
        this.f3974h = new uga("", bVarArr);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < uriArr.length; i2++) {
            if ((bVarArr[i2].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        uga ugaVar = this.f3974h;
        int[] iArrF = com.google.common.primitives.a.f(arrayList);
        oj4 oj4Var = new oj4(ugaVar, iArrF);
        oj4Var.g = oj4Var.e(ugaVar.d[iArrF[0]]);
        this.q = oj4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final lb6[] a(rj4 rj4Var, long j) {
        List listOf;
        qj4 qj4Var = this;
        rj4 rj4Var2 = rj4Var;
        int iA = rj4Var2 == null ? -1 : qj4Var.f3974h.a(rj4Var2.d);
        int length = qj4Var.q.length();
        lb6[] lb6VarArr = new lb6[length];
        boolean z = false;
        int i2 = 0;
        while (i2 < length) {
            int indexInTrackGroup = qj4Var.q.getIndexInTrackGroup(i2);
            Uri uri = qj4Var.e[indexInTrackGroup];
            m82 m82Var = qj4Var.g;
            if (m82Var.c(uri)) {
                ak4 ak4VarA = m82Var.a(z, uri);
                ak4VarA.getClass();
                long j2 = ak4VarA.f74h - m82Var.n;
                Pair pairC = qj4Var.c(rj4Var2, indexInTrackGroup != iA ? true : z, ak4VarA, j2, j);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j3 = ak4VarA.k;
                ImmutableList immutableList = ak4VarA.s;
                ImmutableList immutableList2 = ak4VarA.r;
                int i3 = (int) (jLongValue - j3);
                if (i3 < 0 || immutableList2.size() < i3) {
                    listOf = ImmutableList.of();
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i3 < immutableList2.size()) {
                        if (iIntValue != -1) {
                            xj4 xj4Var = (xj4) immutableList2.get(i3);
                            if (iIntValue == 0) {
                                arrayList.add(xj4Var);
                            } else if (iIntValue < xj4Var.m.size()) {
                                ImmutableList immutableList3 = xj4Var.m;
                                arrayList.addAll(immutableList3.subList(iIntValue, immutableList3.size()));
                            }
                            i3++;
                        }
                        arrayList.addAll(immutableList2.subList(i3, immutableList2.size()));
                        iIntValue = 0;
                    }
                    if (ak4VarA.n != C.TIME_UNSET) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < immutableList.size()) {
                            arrayList.addAll(immutableList.subList(iIntValue, immutableList.size()));
                        }
                    }
                    listOf = Collections.unmodifiableList(arrayList);
                }
                lb6VarArr[i2] = new nj4(j2, listOf);
            } else {
                lb6VarArr[i2] = lb6.l9;
            }
            i2++;
            qj4Var = this;
            rj4Var2 = rj4Var;
            z = false;
        }
        return lb6VarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(rj4 rj4Var) {
        int i2 = rj4Var.o;
        if (i2 == -1) {
            return 1;
        }
        ak4 ak4VarA = this.g.a(false, this.e[this.f3974h.a(rj4Var.d)]);
        ak4VarA.getClass();
        ImmutableList immutableList = ak4VarA.r;
        int i3 = (int) (rj4Var.j - ak4VarA.k);
        if (i3 < 0) {
            return 1;
        }
        ImmutableList immutableList2 = i3 < immutableList.size() ? ((xj4) immutableList.get(i3)).m : ak4VarA.s;
        if (i2 >= immutableList2.size()) {
            return 2;
        }
        vj4 vj4Var = (vj4) immutableList2.get(i2);
        if (vj4Var.m) {
            return 0;
        }
        return Objects.equals(Uri.parse(e94.J(ak4VarA.a, vj4Var.a)), rj4Var.b.a) ? 1 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair c(rj4 rj4Var, boolean z, ak4 ak4Var, long j, long j2) {
        boolean z2 = true;
        int i2 = -1;
        if (rj4Var != null) {
            long jA = rj4Var.j;
            int i3 = rj4Var.o;
            if (!z) {
                if (!rj4Var.H) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i3));
                }
                if (i3 == -1) {
                    jA = rj4Var.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i3 != -1 ? i3 + 1 : -1));
            }
        }
        long j3 = ak4Var.u;
        ImmutableList immutableList = ak4Var.s;
        long j4 = ak4Var.k;
        ImmutableList immutableList2 = ak4Var.r;
        long j5 = j3 + j;
        if (rj4Var != null && !this.p) {
            j2 = rj4Var.g;
        }
        if (!ak4Var.o && j2 >= j5) {
            return new Pair(Long.valueOf(j4 + ((long) immutableList2.size())), -1);
        }
        long j6 = j2 - j;
        Long lValueOf = Long.valueOf(j6);
        if (this.g.m && rj4Var != null) {
            z2 = false;
        }
        int iC = jya.c(immutableList2, lValueOf, z2);
        long j7 = ((long) iC) + j4;
        if (iC >= 0) {
            xj4 xj4Var = (xj4) immutableList2.get(iC);
            ImmutableList immutableList3 = j6 < xj4Var.e + xj4Var.c ? xj4Var.m : immutableList;
            for (int i4 = 0; i4 < immutableList3.size(); i4++) {
                vj4 vj4Var = (vj4) immutableList3.get(i4);
                if (j6 < vj4Var.e + vj4Var.c) {
                    if (!vj4Var.l) {
                        break;
                    }
                    j7 += immutableList3 == immutableList ? 1L : 0L;
                    i2 = i4;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j7), Integer.valueOf(i2));
    }

    public final mj4 d(Uri uri, int i2, boolean z) {
        if (uri == null) {
            return null;
        }
        a aVar = this.j;
        byte[] bArr = (byte[]) aVar.a.remove(uri);
        if (bArr != null) {
            return null;
        }
        e22 e22Var = new e22(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        b bVar = this.f[i2];
        int selectionReason = this.q.getSelectionReason();
        Object selectionData = this.q.getSelectionData();
        byte[] bArr2 = this.m;
        mj4 mj4Var = new mj4(this.c, e22Var, 3, bVar, selectionReason, selectionData, C.TIME_UNSET, C.TIME_UNSET);
        if (bArr2 == null) {
            bArr2 = jya.c;
        }
        mj4Var.j = bArr2;
        return mj4Var;
    }
}
