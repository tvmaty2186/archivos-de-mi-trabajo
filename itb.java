package defpackage;

import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class itb {
    public static final ktb b;
    public final ktb a;

    static {
        ctb atbVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            atbVar = new btb();
        } else {
            atbVar = i2 >= 29 ? new atb() : new zsb();
        }
        b = atbVar.b().a.a().a.b().a.c();
    }

    public itb(@NonNull ktb ktbVar) {
        this.a = ktbVar;
    }

    @NonNull
    public ktb a() {
        return this.a;
    }

    @NonNull
    public ktb b() {
        return this.a;
    }

    @NonNull
    public ktb c() {
        return this.a;
    }

    @Nullable
    public sw2 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof itb)) {
            return false;
        }
        itb itbVar = (itb) obj;
        return o() == itbVar.o() && n() == itbVar.n() && lb0.u(k(), itbVar.k()) && lb0.u(i(), itbVar.i()) && lb0.u(e(), itbVar.e());
    }

    @NonNull
    public wy4 f(int i2) {
        return wy4.e;
    }

    @NonNull
    public wy4 g(int i2) {
        if ((i2 & 8) == 0) {
            return wy4.e;
        }
        zg0.p("Unable to query the maximum insets for IME");
        return null;
    }

    @NonNull
    public wy4 h() {
        return k();
    }

    public int hashCode() {
        return lb0.F(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    @NonNull
    public wy4 i() {
        return wy4.e;
    }

    @NonNull
    public wy4 j() {
        return k();
    }

    @NonNull
    public wy4 k() {
        return wy4.e;
    }

    @NonNull
    public wy4 l() {
        return k();
    }

    @NonNull
    public ktb m(int i2, int i3, int i4, int i5) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i2) {
        return true;
    }

    public void d(@NonNull View view) {
    }

    public void q(wy4[] wy4VarArr) {
    }

    public void r(@Nullable ktb ktbVar) {
    }

    public void s(wy4 wy4Var) {
    }
}
