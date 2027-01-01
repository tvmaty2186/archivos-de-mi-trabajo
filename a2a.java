package defpackage;

import io.bidmachine.media3.common.b;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a2a implements cha {
    public final cha a;
    public final x1a b;
    public z1a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f18h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19i;
    public int d = 0;
    public int e = 0;
    public byte[] f = jya.c;
    public final gl7 c = new gl7();

    public a2a(cha chaVar, x1a x1aVar) {
        this.a = chaVar;
        this.b = x1aVar;
    }

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        if (this.g == null) {
            this.a.a(gl7Var, i2, i3);
            return;
        }
        e(i2);
        gl7Var.e(this.f, this.e, i2);
        this.e += i2;
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) throws EOFException {
        if (this.g == null) {
            return this.a.b(q12Var, i2, z);
        }
        e(i2);
        int i3 = q12Var.read(this.f, this.e, i2);
        if (i3 != -1) {
            this.e += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // defpackage.cha
    public final void c(long j, int i2, int i3, int i4, aha ahaVar) {
        int i5;
        if (this.g == null) {
            this.a.c(j, i2, i3, i4, ahaVar);
            return;
        }
        bxb.g("DRM on subtitles is not supported", ahaVar == null);
        int i6 = (this.e - i4) - i3;
        try {
            i5 = i6;
            try {
                this.g.j(this.f, i5, i3, y1a.c, new n52(this, j, i2));
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (!this.f19i) {
                    throw runtimeException;
                }
                te6.K0("Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e2) {
            e = e2;
            i5 = i6;
        }
        int i7 = i5 + i3;
        this.d = i7;
        if (i7 == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // defpackage.cha
    public final void d(b bVar) {
        bVar.n.getClass();
        String str = bVar.n;
        bxb.h(rk6.i(str) == 3);
        boolean zEquals = bVar.equals(this.f18h);
        x1a x1aVar = this.b;
        if (!zEquals) {
            this.f18h = bVar;
            this.g = x1aVar.c(bVar) ? x1aVar.m(bVar) : null;
        }
        z1a z1aVar = this.g;
        cha chaVar = this.a;
        if (z1aVar == null) {
            chaVar.d(bVar);
            return;
        }
        mx3 mx3VarA = bVar.a();
        mx3VarA.m = rk6.p("application/x-media3-cues");
        mx3VarA.j = str;
        mx3VarA.r = Long.MAX_VALUE;
        mx3VarA.I = x1aVar.l(bVar);
        dv9.t(mx3VarA, chaVar);
    }

    public final void e(int i2) {
        int length = this.f.length;
        int i3 = this.e;
        if (length - i3 >= i2) {
            return;
        }
        int i4 = i3 - this.d;
        int iMax = Math.max(i4 * 2, i2 + i4);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i4);
        this.d = 0;
        this.e = i4;
        this.f = bArr2;
    }
}
