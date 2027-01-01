package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a72 {
    public final qw5 a;
    public final ve9 b;
    public final int[] c;
    public final int d;
    public final b22 e;
    public final long f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qx7 f36h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y62[] f37i;
    public fg3 j;
    public a02 k;
    public int l;
    public BehindLiveWindowException m;
    public boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public a72(j82 j82Var, qw5 qw5Var, a02 a02Var, ve9 ve9Var, int i2, int[] iArr, fg3 fg3Var, int i3, b22 b22Var, long j, int i4, boolean z, ArrayList arrayList, qx7 qx7Var) {
        b bVar;
        ku8 ku8Var;
        bi3 y24Var;
        nu0 nu0Var;
        this.a = qw5Var;
        this.k = a02Var;
        this.b = ve9Var;
        this.c = iArr;
        this.j = fg3Var;
        this.d = i3;
        this.e = b22Var;
        this.l = i2;
        this.f = j;
        this.g = i4;
        qx7 qx7Var2 = qx7Var;
        this.f36h = qx7Var2;
        long jC = a02Var.c(i2);
        ArrayList arrayListA = a();
        this.f37i = new y62[fg3Var.length()];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.f37i.length) {
            ku8 ku8Var2 = (ku8) arrayListA.get(fg3Var.getIndexInTrackGroup(i6));
            nh0 nh0VarZ = ve9Var.Z(ku8Var2.b);
            y62[] y62VarArr = this.f37i;
            nh0 nh0Var = nh0VarZ == null ? (nh0) ku8Var2.b.get(i5) : nh0VarZ;
            b bVar2 = ku8Var2.a;
            j82Var.getClass();
            String str = bVar2.m;
            if (rk6.n(str)) {
                if (j82Var.b) {
                    y24Var = new r1a(j82Var.a.m(bVar2), bVar2);
                } else {
                    nu0Var = null;
                    ku8Var = ku8Var2;
                    y62VarArr = y62VarArr;
                }
                nu0 nu0Var2 = nu0Var;
                long j2 = jC;
                int i7 = i6;
                y62VarArr[i7] = new y62(j2, ku8Var, nh0Var, nu0Var2, 0L, ku8Var.b());
                i6 = i7 + 1;
                qx7Var2 = qx7Var;
                jC = j2;
                i5 = 0;
            } else {
                if (str != null && (str.startsWith("video/webm") || str.startsWith(MimeTypes.AUDIO_WEBM) || str.startsWith(MimeTypes.APPLICATION_WEBM) || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    ku8Var = ku8Var2;
                    bVar = bVar2;
                    y24Var = new t96(j82Var.a, j82Var.b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    y24Var = new oo0(1);
                } else if (Objects.equals(str, "image/png")) {
                    y24Var = new oo0((byte) 0, 1);
                } else {
                    int i8 = z ? 4 : 0;
                    bVar = bVar2;
                    ku8Var = ku8Var2;
                    y24Var = new y24(j82Var.a, j82Var.b ? i8 : i8 | 32, null, arrayList, qx7Var2);
                }
                nu0Var = new nu0(y24Var, i3, bVar);
                nu0 nu0Var3 = nu0Var;
                long j3 = jC;
                int i9 = i6;
                y62VarArr[i9] = new y62(j3, ku8Var, nh0Var, nu0Var3, 0L, ku8Var.b());
                i6 = i9 + 1;
                qx7Var2 = qx7Var;
                jC = j3;
                i5 = 0;
            }
            ku8Var = ku8Var2;
            bVar = bVar2;
            nu0Var = new nu0(y24Var, i3, bVar);
            nu0 nu0Var4 = nu0Var;
            long j4 = jC;
            int i10 = i6;
            y62VarArr[i10] = new y62(j4, ku8Var, nh0Var, nu0Var4, 0L, ku8Var.b());
            i6 = i10 + 1;
            qx7Var2 = qx7Var;
            jC = j4;
            i5 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.k.a(this.l).c;
        ArrayList arrayList = new ArrayList();
        for (int i2 : this.c) {
            arrayList.addAll(((mf) list.get(i2)).c);
        }
        return arrayList;
    }

    public final y62 b(int i2) {
        y62[] y62VarArr = this.f37i;
        y62 y62Var = y62VarArr[i2];
        nh0 nh0VarZ = this.b.Z(((ku8) y62Var.e).b);
        if (nh0VarZ == null || nh0VarZ.equals((nh0) y62Var.f)) {
            return y62Var;
        }
        y62 y62Var2 = new y62(y62Var.b, (ku8) y62Var.e, nh0VarZ, (nu0) y62Var.d, y62Var.c, (k02) y62Var.g);
        y62VarArr[i2] = y62Var2;
        return y62Var2;
    }
}
