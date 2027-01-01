package defpackage;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q10 {
    public final /* synthetic */ int a = 1;
    public final int b;
    public int c;
    public int d;
    public long e;
    public final boolean f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3928i;
    public final Object j;

    public q10(hl7 hl7Var, hl7 hl7Var2, boolean z) throws ParserException {
        this.j = hl7Var;
        this.f3928i = hl7Var2;
        this.f = z;
        hl7Var2.A(12);
        this.b = hl7Var2.t();
        hl7Var.A(12);
        this.f3927h = hl7Var.t();
        hw6.O("first_chunk must be 1", hl7Var.d() == 1);
        this.c = -1;
    }

    public final boolean a() {
        int i2 = this.a;
        Object obj = this.f3928i;
        boolean z = this.f;
        int i3 = this.b;
        Object obj2 = this.j;
        switch (i2) {
            case 0:
                hl7 hl7Var = (hl7) obj2;
                int i4 = this.c + 1;
                this.c = i4;
                if (i4 == i3) {
                    return false;
                }
                hl7 hl7Var2 = (hl7) obj;
                this.e = z ? hl7Var2.u() : hl7Var2.r();
                if (this.c == this.g) {
                    this.d = hl7Var.t();
                    hl7Var.B(4);
                    int i5 = this.f3927h - 1;
                    this.f3927h = i5;
                    this.g = i5 > 0 ? hl7Var.t() - 1 : -1;
                }
                return true;
            default:
                gl7 gl7Var = (gl7) obj2;
                int i6 = this.c + 1;
                this.c = i6;
                if (i6 == i3) {
                    return false;
                }
                gl7 gl7Var2 = (gl7) obj;
                this.e = z ? gl7Var2.y() : gl7Var2.v();
                if (this.c == this.g) {
                    this.d = gl7Var.x();
                    gl7Var.G(4);
                    int i7 = this.f3927h - 1;
                    this.f3927h = i7;
                    this.g = i7 > 0 ? gl7Var.x() - 1 : -1;
                }
                return true;
        }
    }

    public q10(gl7 gl7Var, gl7 gl7Var2, boolean z) throws io.bidmachine.media3.common.ParserException {
        this.j = gl7Var;
        this.f3928i = gl7Var2;
        this.f = z;
        gl7Var2.F(12);
        this.b = gl7Var2.x();
        gl7Var.F(12);
        this.f3927h = gl7Var.x();
        te6.R("first_chunk must be 1", gl7Var.g() == 1);
        this.c = -1;
    }
}
