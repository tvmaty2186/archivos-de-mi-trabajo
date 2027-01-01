package defpackage;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class emb implements cmb, dmb {
    public final /* synthetic */ int a = 0;
    public final int b;
    public long c;
    public int d;
    public long e;
    public final Object f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2696i;

    public emb(fi3 fi3Var, cha chaVar, hmb hmbVar, String str, int i2) throws ParserException {
        this.f = fi3Var;
        this.g = chaVar;
        this.f2695h = hmbVar;
        int i3 = hmbVar.a;
        int i4 = hmbVar.b;
        int i5 = (hmbVar.d * i3) / 8;
        int i6 = hmbVar.c;
        if (i6 != i5) {
            throw ParserException.createForMalformedContainer("Expected block size: " + i5 + "; got: " + i6, null);
        }
        int i7 = i4 * i5;
        int i8 = i7 * 8;
        int iMax = Math.max(i5, i7 / 10);
        this.b = iMax;
        mx3 mx3Var = new mx3();
        mx3Var.l = rk6.p("audio/wav");
        mx3Var.m = rk6.p(str);
        mx3Var.f3678h = i8;
        mx3Var.f3679i = i8;
        mx3Var.n = iMax;
        mx3Var.C = i3;
        mx3Var.D = i4;
        mx3Var.E = i2;
        this.f2696i = new b(mx3Var);
    }

    @Override // defpackage.cmb, defpackage.dmb
    public final void a(int i2, long j) {
        int i3 = this.a;
        Object obj = this.f2696i;
        Object obj2 = this.g;
        Object obj3 = this.f2695h;
        Object obj4 = this.f;
        switch (i3) {
            case 0:
                ((fi3) obj4).f(new imb((hmb) obj3, 1, i2, j));
                ((cha) obj2).d((b) obj);
                break;
            default:
                ((gi3) obj4).h(new jmb((hmb) obj3, 1, i2, j));
                ((dha) obj2).b((ox3) obj);
                break;
        }
    }

    @Override // defpackage.cmb, defpackage.dmb
    public final void b(long j) {
        switch (this.a) {
            case 0:
                this.c = j;
                this.d = 0;
                this.e = 0L;
                break;
            default:
                this.c = j;
                this.d = 0;
                this.e = 0L;
                break;
        }
    }

    @Override // defpackage.cmb
    public boolean c(di3 di3Var, long j) {
        Object obj;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            obj = this.g;
            if (j2 <= 0 || (i2 = this.d) >= (i3 = this.b)) {
                break;
            }
            int iB = ((cha) obj).b(di3Var, (int) Math.min(i3 - i2, j2), true);
            if (iB == -1) {
                j2 = 0;
            } else {
                this.d += iB;
                j2 -= (long) iB;
            }
        }
        hmb hmbVar = (hmb) this.f2695h;
        int i4 = hmbVar.c;
        int i5 = this.d / i4;
        if (i5 > 0) {
            long j3 = this.c;
            long j4 = this.e;
            long j5 = hmbVar.b;
            int i6 = jya.a;
            long jW = j3 + jya.W(j4, 1000000L, j5, RoundingMode.DOWN);
            int i7 = i5 * i4;
            int i8 = this.d - i7;
            ((cha) obj).c(jW, 1, i7, i8, null);
            this.e += (long) i5;
            this.d = i8;
        }
        return j2 <= 0;
    }

    @Override // defpackage.dmb
    public boolean d(ei3 ei3Var, long j) {
        Object obj;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            obj = this.g;
            if (j2 <= 0 || (i2 = this.d) >= (i3 = this.b)) {
                break;
            }
            int iA = ((dha) obj).a(ei3Var, (int) Math.min(i3 - i2, j2), true);
            if (iA == -1) {
                j2 = 0;
            } else {
                this.d += iA;
                j2 -= (long) iA;
            }
        }
        hmb hmbVar = (hmb) this.f2695h;
        int i4 = hmbVar.c;
        int i5 = this.d / i4;
        if (i5 > 0) {
            long jD = this.c + iya.D(this.e, 1000000L, hmbVar.b);
            int i6 = i5 * i4;
            int i7 = this.d - i6;
            ((dha) obj).c(jD, 1, i6, i7, null);
            this.e += (long) i5;
            this.d = i7;
        }
        return j2 <= 0;
    }

    public emb(gi3 gi3Var, dha dhaVar, hmb hmbVar, String str, int i2) throws com.google.android.exoplayer2.ParserException {
        this.f = gi3Var;
        this.g = dhaVar;
        this.f2695h = hmbVar;
        int i3 = hmbVar.a;
        int i4 = hmbVar.b;
        int i5 = (hmbVar.d * i3) / 8;
        int i6 = hmbVar.c;
        if (i6 == i5) {
            int i7 = i4 * i5;
            int i8 = i7 * 8;
            int iMax = Math.max(i5, i7 / 10);
            this.b = iMax;
            nx3 nx3Var = new nx3();
            nx3Var.k = str;
            nx3Var.f = i8;
            nx3Var.g = i8;
            nx3Var.l = iMax;
            nx3Var.x = i3;
            nx3Var.y = i4;
            nx3Var.z = i2;
            this.f2696i = new ox3(nx3Var);
            return;
        }
        throw com.google.android.exoplayer2.ParserException.createForMalformedContainer("Expected block size: " + i5 + "; got: " + i6, null);
    }
}
