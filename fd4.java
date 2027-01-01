package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fd4 {
    public final cha a;
    public final boolean b;
    public final boolean c;
    public final b31 f;
    public byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2759i;
    public long j;
    public long l;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public ed4 m = new ed4();
    public ed4 n = new ed4();
    public boolean k = false;
    public boolean o = false;

    public fd4(cha chaVar, boolean z, boolean z2) {
        this.a = chaVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[128];
        this.g = bArr;
        this.f = new b31(0, 0, 4, bArr);
        ed4 ed4Var = this.n;
        ed4Var.b = false;
        ed4Var.a = false;
    }
}
