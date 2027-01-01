package defpackage;

import kotlin.text.i;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class qj5 extends te6 {
    public final b1 e;
    public final oc2 f;

    public qj5(b1 b1Var, fj5 fj5Var) {
        fj5Var.getClass();
        this.e = b1Var;
        this.f = fj5Var.b;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final byte E() {
        b1 b1Var = this.e;
        String strL = b1Var.l();
        try {
            return i.a(strL);
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, defpackage.jl1
    public final oc2 a() {
        return this.f;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final long i() {
        b1 b1Var = this.e;
        String strL = b1Var.l();
        try {
            return i.d(strL);
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final short k() {
        b1 b1Var = this.e;
        String strL = b1Var.l();
        try {
            return i.f(strL);
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final int s() {
        b1 b1Var = this.e;
        String strL = b1Var.l();
        try {
            return i.b(strL);
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.jl1
    public final int t(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw new IllegalStateException("unsupported");
    }
}
