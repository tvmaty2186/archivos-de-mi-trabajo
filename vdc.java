package defpackage;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vdc {
    public Long A;
    public Long B;
    public long C;
    public String D;
    public int E;
    public int F;
    public long G;
    public String H;
    public byte[] I;
    public int J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public long P;
    public String Q;
    public boolean R;
    public long S;
    public long T;
    public final oec a;
    public final String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4380i;
    public String j;
    public long k;
    public String l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;
    public String q;
    public Boolean r;
    public long s;
    public ArrayList t;
    public String u;
    public boolean v;
    public long w;
    public long x;
    public int y;
    public boolean z;

    public vdc(oec oecVar, String str) {
        Preconditions.checkNotNull(oecVar);
        Preconditions.checkNotEmpty(str);
        this.a = oecVar;
        this.b = str;
        gec gecVar = oecVar.j;
        oec.e(gecVar);
        gecVar.I();
    }

    public final void A(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.f, str);
        this.f = str;
    }

    public final void B(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.O != j;
        this.O = j;
    }

    public final void C(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.R |= !Objects.equals(this.d, str);
        this.d = str;
    }

    public final void D(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.M != j;
        this.M = j;
    }

    public final void E(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.Q, str);
        this.Q = str;
    }

    public final void F(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.L != j;
        this.L = j;
    }

    public final void G(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.e, str);
        this.e = str;
    }

    public final void H(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.P != j;
        this.P = j;
    }

    public final void I(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.K != j;
        this.K = j;
    }

    public final void J(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.n != j;
        this.n = j;
    }

    public final void K(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.s != j;
        this.s = j;
    }

    public final void L(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.T != j;
        this.T = j;
    }

    public final void M(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.m != j;
        this.m = j;
    }

    public final long N() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.s;
    }

    public final void O(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.G != j;
        this.G = j;
    }

    public final void P(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.f4380i != j;
        this.f4380i = j;
    }

    public final void Q(long j) {
        Preconditions.checkArgument(j >= 0);
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.g != j;
        this.g = j;
    }

    public final void R(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.f4379h != j;
        this.f4379h = j;
    }

    public final void S(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.x != j;
        this.x = j;
    }

    public final void T(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.w != j;
        this.w = j;
    }

    public final Boolean U() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.r;
    }

    public final void a(long j) {
        oec oecVar = this.a;
        gec gecVar = oecVar.j;
        odc odcVar = oecVar.f3800i;
        oec.e(gecVar);
        gecVar.I();
        long j2 = this.g + j;
        String str = this.b;
        if (j2 > 2147483647L) {
            oec.e(odcVar);
            odcVar.j.b("Bundle index overflow. appId", odc.O(str));
            j2 = j - 1;
        }
        long j3 = this.G + 1;
        if (j3 > 2147483647L) {
            oec.e(odcVar);
            odcVar.j.b("Delivery index overflow. appId", odc.O(str));
            j3 = 0;
        }
        this.R = true;
        this.g = j2;
        this.G = j3;
    }

    public final void b(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.R |= !Objects.equals(this.q, str);
        this.q = str;
    }

    public final void c(List list) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        if (Objects.equals(this.t, list)) {
            return;
        }
        this.R = true;
        this.t = list != null ? new ArrayList(list) : null;
    }

    public final String d() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.q;
    }

    public final String e() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        String str = this.Q;
        E(null);
        return str;
    }

    public final String f() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.b;
    }

    public final String g() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.c;
    }

    public final String h() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.j;
    }

    public final String i() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.f;
    }

    public final String j() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.d;
    }

    public final String k() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.H;
    }

    public final String l() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.D;
    }

    public final boolean m() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.R;
    }

    public final boolean n() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.v;
    }

    public final int o() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.J;
    }

    public final void p(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.k != j;
        this.k = j;
    }

    public final void q(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.c, str);
        this.c = str;
    }

    public final void r(boolean z) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.o != z;
        this.o = z;
    }

    public final void s(int i2) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.F != i2;
        this.F = i2;
    }

    public final void t(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.C != j;
        this.C = j;
    }

    public final void u(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.l, str);
        this.l = str;
    }

    public final void v(int i2) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.E != i2;
        this.E = i2;
    }

    public final void w(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.S != j;
        this.S = j;
    }

    public final void x(String str) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= !Objects.equals(this.j, str);
        this.j = str;
    }

    public final long y() {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        return this.k;
    }

    public final void z(long j) {
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.I();
        this.R |= this.N != j;
        this.N = j;
    }
}
