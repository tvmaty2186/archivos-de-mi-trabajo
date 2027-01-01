package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class gy9 {
    public final /* synthetic */ int a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2897i;
    public final Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;

    public gy9(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.j = new bd7(1);
                this.n = new ee6(23);
                break;
            default:
                this.j = new bd7(0);
                this.n = new ah6(18);
                break;
        }
    }

    public void a(long j) {
        switch (this.a) {
            case 0:
                this.d = j;
                break;
            default:
                this.d = j;
                break;
        }
    }

    public abstract long b(gl7 gl7Var);

    public abstract long c(hl7 hl7Var);

    public abstract boolean d(gl7 gl7Var, long j, ah6 ah6Var);

    public abstract boolean e(hl7 hl7Var, long j, ee6 ee6Var);

    public void f(boolean z) {
        switch (this.a) {
            case 0:
                if (z) {
                    this.n = new ah6(18);
                    this.c = 0L;
                    this.e = 0;
                } else {
                    this.e = 1;
                }
                this.b = -1L;
                this.d = 0L;
                break;
            default:
                if (z) {
                    this.n = new ee6(23);
                    this.c = 0L;
                    this.e = 0;
                } else {
                    this.e = 1;
                }
                this.b = -1L;
                this.d = 0L;
                break;
        }
    }
}
