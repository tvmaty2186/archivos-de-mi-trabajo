package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w61 {
    public final dha a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4456i;
    public int j;
    public long[] k;
    public int[] l;

    public w61(int i2, int i3, long j, int i4, dha dhaVar) {
        boolean z = true;
        if (i3 != 1 && i3 != 2) {
            z = false;
        }
        jna.d(z);
        this.d = j;
        this.e = i4;
        this.a = dhaVar;
        int i5 = (((i2 % 10) + 48) << 8) | ((i2 / 10) + 48);
        this.b = (i3 == 2 ? 1667497984 : 1651965952) | i5;
        this.c = i3 == 2 ? i5 | 1650720768 : -1;
        this.k = new long[512];
        this.l = new int[512];
    }

    public final r99 a(int i2) {
        return new r99((this.d / ((long) this.e)) * ((long) this.l[i2]), this.k[i2]);
    }

    public final l99 b(long j) {
        int i2 = (int) (j / (this.d / ((long) this.e)));
        int iD = iya.d(this.l, i2, true, true);
        if (this.l[iD] == i2) {
            r99 r99VarA = a(iD);
            return new l99(r99VarA, r99VarA);
        }
        r99 r99VarA2 = a(iD);
        int i3 = iD + 1;
        return i3 < this.k.length ? new l99(r99VarA2, a(i3)) : new l99(r99VarA2, r99VarA2);
    }
}
