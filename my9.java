package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class my9 extends hw6 implements uj5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final eg0 f3686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fj5 f3687i;
    public final WriteMode j;
    public final uj5[] k;
    public final oc2 l;
    public final kj5 m;
    public boolean n;
    public String o;
    public String p;

    public my9(eg0 eg0Var, fj5 fj5Var, WriteMode writeMode, uj5[] uj5VarArr) {
        eg0Var.getClass();
        this.f3686h = eg0Var;
        this.f3687i = fj5Var;
        this.j = writeMode;
        this.k = uj5VarArr;
        this.l = fj5Var.b;
        this.m = fj5Var.a;
        int iOrdinal = writeMode.ordinal();
        if (uj5VarArr != null) {
            uj5 uj5Var = uj5VarArr[iOrdinal];
            if (uj5Var == null && uj5Var == this) {
                return;
            }
            uj5VarArr[iOrdinal] = this;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void A() {
        this.f3686h.u("null");
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void D(char c) {
        t(String.valueOf(c));
    }

    @Override // defpackage.hw6
    public final void Y(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        int i3 = ly9.$EnumSwitchMapping$0[this.j.ordinal()];
        eg0 eg0Var = this.f3686h;
        boolean z = true;
        if (i3 == 1) {
            if (!eg0Var.a) {
                eg0Var.q(',');
            }
            eg0Var.n();
            return;
        }
        if (i3 == 2) {
            if (eg0Var.a) {
                this.n = true;
                eg0Var.n();
                return;
            }
            if (i2 % 2 == 0) {
                eg0Var.q(',');
                eg0Var.n();
            } else {
                eg0Var.q(':');
                eg0Var.z();
                z = false;
            }
            this.n = z;
            return;
        }
        if (i3 != 3) {
            if (!eg0Var.a) {
                eg0Var.q(',');
            }
            eg0Var.n();
            l55.T(this.f3687i, serialDescriptor);
            t(serialDescriptor.f(i2));
            eg0Var.q(':');
            eg0Var.z();
            return;
        }
        if (i2 == 0) {
            this.n = true;
        }
        if (i2 == 1) {
            eg0Var.q(',');
            eg0Var.z();
            this.n = false;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final oc2 a() {
        return this.l;
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final kl1 b(SerialDescriptor serialDescriptor) {
        uj5 uj5Var;
        serialDescriptor.getClass();
        fj5 fj5Var = this.f3687i;
        WriteMode writeModeZ = ju1.Z(fj5Var, serialDescriptor);
        char c = writeModeZ.begin;
        eg0 eg0Var = this.f3686h;
        if (c != 0) {
            eg0Var.q(c);
            eg0Var.l();
        }
        String str = this.o;
        if (str != null) {
            String strH = this.p;
            if (strH == null) {
                strH = serialDescriptor.h();
            }
            eg0Var.n();
            eg0Var.w(str);
            eg0Var.q(':');
            eg0Var.z();
            t(strH);
            this.o = null;
            this.p = null;
        }
        if (this.j == writeModeZ) {
            return this;
        }
        uj5[] uj5VarArr = this.k;
        return (uj5VarArr == null || (uj5Var = uj5VarArr[writeModeZ.ordinal()]) == null) ? new my9(eg0Var, fj5Var, writeModeZ, uj5VarArr) : uj5Var;
    }

    @Override // defpackage.hw6, defpackage.kl1
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        WriteMode writeMode = this.j;
        if (writeMode.end != 0) {
            eg0 eg0Var = this.f3686h;
            eg0Var.A();
            eg0Var.o();
            eg0Var.q(writeMode.end);
        }
    }

    @Override // defpackage.uj5
    public final fj5 d() {
        return this.f3687i;
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void f(byte b) {
        if (this.n) {
            t(String.valueOf((int) b));
        } else {
            this.f3686h.p(b);
        }
    }

    @Override // defpackage.hw6, defpackage.kl1
    public final void h(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        if (obj != null || this.m.f) {
            super.h(serialDescriptor, i2, kSerializer, obj);
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void i(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        t(serialDescriptor.f(i2));
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final Encoder j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zA = ny9.a(serialDescriptor);
        WriteMode writeMode = this.j;
        fj5 fj5Var = this.f3687i;
        eg0 cl1Var = this.f3686h;
        if (zA) {
            if (!(cl1Var instanceof dl1)) {
                cl1Var = new dl1((m10) cl1Var.b, this.n);
            }
            return new my9(cl1Var, fj5Var, writeMode, null);
        }
        if (serialDescriptor.isInline() && serialDescriptor.equals(rj5.a)) {
            if (!(cl1Var instanceof cl1)) {
                cl1Var = new cl1((m10) cl1Var.b, this.n);
            }
            return new my9(cl1Var, fj5Var, writeMode, null);
        }
        if (this.o != null) {
            this.p = serialDescriptor.h();
        }
        return this;
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void k(short s) {
        if (this.n) {
            t(String.valueOf((int) s));
        } else {
            this.f3686h.v(s);
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void l(boolean z) {
        if (this.n) {
            t(String.valueOf(z));
        } else {
            ((m10) this.f3686h.b).z(String.valueOf(z));
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void m(float f) {
        boolean z = this.n;
        eg0 eg0Var = this.f3686h;
        if (z) {
            t(String.valueOf(f));
        } else {
            ((m10) eg0Var.b).z(String.valueOf(f));
        }
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return;
        }
        throw in7.d(((m10) eg0Var.b).toString(), Float.valueOf(f));
    }

    @Override // defpackage.uj5
    public final void p(b bVar) {
        bVar.getClass();
        if (this.o == null || (bVar instanceof c)) {
            w(sj5.a, bVar);
        } else {
            hw6.s0(this.p, bVar);
            throw null;
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void q(int i2) {
        if (this.n) {
            t(String.valueOf(i2));
        } else {
            this.f3686h.s(i2);
        }
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void t(String str) {
        str.getClass();
        this.f3686h.w(str);
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void u(double d) {
        boolean z = this.n;
        eg0 eg0Var = this.f3686h;
        if (z) {
            t(String.valueOf(d));
        } else {
            ((m10) eg0Var.b).z(String.valueOf(d));
        }
        if (Math.abs(d) <= Double.MAX_VALUE) {
            return;
        }
        throw in7.d(((m10) eg0Var.b).toString(), Double.valueOf(d));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void w(KSerializer kSerializer, Object obj) {
        String strQ;
        kSerializer.getClass();
        fj5 fj5Var = this.f3687i;
        boolean z = kSerializer instanceof l2;
        ClassDiscriminatorMode classDiscriminatorMode = fj5Var.a.j;
        if (!z) {
            int i2 = q28.$EnumSwitchMapping$0[classDiscriminatorMode.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    l2c.g();
                    return;
                } else {
                    c94 kind = kSerializer.getDescriptor().getKind();
                    strQ = (Intrinsics.b(kind, pz9.r) || Intrinsics.b(kind, pz9.u)) ? hw6.Q(fj5Var, kSerializer.getDescriptor()) : null;
                }
            }
        } else if (classDiscriminatorMode != ClassDiscriminatorMode.NONE) {
        }
        if (z) {
            l2 l2Var = (l2) kSerializer;
            if (obj == null) {
                gx8.l("Value for serializer ", ((r28) l2Var).getDescriptor(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            KSerializer kSerializerW = iw6.w(l2Var, this, obj);
            if (strQ != null) {
                if (kSerializer instanceof u79) {
                    SerialDescriptor descriptor = kSerializerW.getDescriptor();
                    descriptor.getClass();
                    if (qhc.m(descriptor).contains(strQ)) {
                        j2b.c();
                        return;
                    }
                }
                hw6.P(kSerializerW.getDescriptor().getKind());
            }
            kSerializer = kSerializerW;
        }
        if (strQ != null) {
            String strH = kSerializer.getDescriptor().h();
            this.o = strQ;
            this.p = strH;
        }
        kSerializer.serialize(this, obj);
    }

    @Override // defpackage.hw6, kotlinx.serialization.encoding.Encoder
    public final void x(long j) {
        if (this.n) {
            t(String.valueOf(j));
        } else {
            this.f3686h.t(j);
        }
    }

    @Override // defpackage.kl1
    public final boolean z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.m.a;
    }
}
