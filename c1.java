package defpackage;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class c1 implements pj5, Decoder, jl1 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final fj5 c;
    public final String d;
    public final kj5 e;

    public c1(fj5 fj5Var, String str) {
        this.c = fj5Var;
        this.d = str;
        this.e = fj5Var.a;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean A() {
        return !(G() instanceof JsonNull);
    }

    @Override // defpackage.jl1
    public final Object B(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        this.a.add(S(serialDescriptor, i2));
        Object objZ = (kSerializer.getDescriptor().b() || A()) ? z(kSerializer) : null;
        if (!this.b) {
            U();
        }
        this.b = false;
        return objZ;
    }

    @Override // defpackage.jl1
    public final double C(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return K(S(serialDescriptor, i2));
    }

    @Override // defpackage.jl1
    public final Object D(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        this.a.add(S(serialDescriptor, i2));
        kSerializer.getClass();
        Object objZ = z(kSerializer);
        if (!this.b) {
            U();
        }
        this.b = false;
        return objZ;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte E() {
        return I(U());
    }

    public abstract b F(String str);

    public final b G() {
        b bVarF;
        String str = (String) CollectionsKt.W(this.a);
        return (str == null || (bVarF = F(str)) == null) ? T() : bVarF;
    }

    public final boolean H(Object obj) {
        Boolean bool;
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of boolean at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            zx4 zx4Var = rj5.a;
            String strB = dVar.b();
            String[] strArr = ty9.a;
            strB.getClass();
            if (strB.equalsIgnoreCase("true")) {
                bool = Boolean.TRUE;
            } else {
                bool = strB.equalsIgnoreCase(TJAdUnitConstants.String.FALSE) ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            X(dVar, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(dVar, "boolean", str);
            throw null;
        }
    }

    public final byte I(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of byte at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            long jF = rj5.f(dVar);
            Byte bValueOf = (-128 > jF || jF > 127) ? null : Byte.valueOf((byte) jF);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            X(dVar, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(dVar, "byte", str);
            throw null;
        }
    }

    public final char J(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of char at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            String strB = dVar.b();
            strB.getClass();
            int length = strB.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strB.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(dVar, "char", str);
            throw null;
        }
    }

    public final double K(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of double at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            zx4 zx4Var = rj5.a;
            double d = Double.parseDouble(dVar.b());
            kj5 kj5Var = this.c.a;
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            Double dValueOf = Double.valueOf(d);
            String string = G().toString();
            string.getClass();
            throw in7.f(-1, in7.J0(dValueOf, str, string));
        } catch (IllegalArgumentException unused) {
            X(dVar, "double", str);
            throw null;
        }
    }

    public final float L(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of float at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            zx4 zx4Var = rj5.a;
            float f = Float.parseFloat(dVar.b());
            kj5 kj5Var = this.c.a;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            Float fValueOf = Float.valueOf(f);
            String string = G().toString();
            string.getClass();
            throw in7.f(-1, in7.J0(fValueOf, str, string));
        } catch (IllegalArgumentException unused) {
            X(dVar, "float", str);
            throw null;
        }
    }

    public final Decoder M(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (!ny9.a(serialDescriptor)) {
            this.a.add(str);
            return this;
        }
        b bVarF = F(str);
        String strH = serialDescriptor.h();
        if (bVarF instanceof d) {
            String strB = ((d) bVarF).b();
            fj5 fj5Var = this.c;
            fj5Var.getClass();
            strB.getClass();
            return new qj5(new ry9(strB), fj5Var);
        }
        throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + W(str), bVarF.toString(), -1);
    }

    public final int N(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of int at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            long jF = rj5.f(dVar);
            Integer numValueOf = (-2147483648L > jF || jF > 2147483647L) ? null : Integer.valueOf((int) jF);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            X(dVar, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(dVar, "int", str);
            throw null;
        }
    }

    public final long O(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (bVarF instanceof d) {
            d dVar = (d) bVarF;
            try {
                return rj5.f(dVar);
            } catch (IllegalArgumentException unused) {
                X(dVar, "long", str);
                throw null;
            }
        }
        throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of long at element: " + W(str), bVarF.toString(), -1);
    }

    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of short at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        try {
            long jF = rj5.f(dVar);
            Short shValueOf = (-32768 > jF || jF > 32767) ? null : Short.valueOf((short) jF);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            X(dVar, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(dVar, "short", str);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        b bVarF = F(str);
        if (!(bVarF instanceof d)) {
            throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of string at element: " + W(str), bVarF.toString(), -1);
        }
        d dVar = (d) bVarF;
        if (!(dVar instanceof zj5)) {
            StringBuilder sbO = js1.o("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            sbO.append(W(str));
            throw in7.g(sbO.toString(), G().toString(), -1);
        }
        zj5 zj5Var = (zj5) dVar;
        if (zj5Var.a || this.c.a.c) {
            return zj5Var.c;
        }
        StringBuilder sbO2 = js1.o("String literal for key '", str, "' should be quoted at element: ");
        sbO2.append(W(str));
        sbO2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw in7.g(sbO2.toString(), G().toString(), -1);
    }

    public String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return serialDescriptor.f(i2);
    }

    public final String S(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        String strR = R(serialDescriptor, i2);
        strR.getClass();
        return strR;
    }

    public abstract b T();

    public final Object U() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(cd1.h(arrayList));
        this.b = true;
        return objRemove;
    }

    public final String V() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : CollectionsKt.U(arrayList, ".", "$.", null, null, 60);
    }

    public final String W(String str) {
        str.getClass();
        return V() + '.' + str;
    }

    public final void X(d dVar, String str, String str2) {
        throw in7.g("Failed to parse literal '" + dVar + "' as " + (kotlin.text.d.y(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + W(str2), G().toString(), -1);
    }

    @Override // kotlinx.serialization.encoding.Decoder, defpackage.jl1
    public final oc2 a() {
        return this.c.b;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public jl1 b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        b bVarG = G();
        c94 kind = serialDescriptor.getKind();
        boolean zB = Intrinsics.b(kind, pz9.s);
        fj5 fj5Var = this.c;
        if (zB || (kind instanceof p28)) {
            String strH = serialDescriptor.h();
            if (bVarG instanceof a) {
                return new qk5(fj5Var, (a) bVarG);
            }
            throw in7.g("Expected " + wq8.a(a.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + V(), bVarG.toString(), -1);
        }
        if (!Intrinsics.b(kind, pz9.t)) {
            String strH2 = serialDescriptor.h();
            if (bVarG instanceof c) {
                return new pk5(fj5Var, (c) bVarG, this.d, 8);
            }
            throw in7.g("Expected " + wq8.a(c.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH2 + " at element: " + V(), bVarG.toString(), -1);
        }
        SerialDescriptor serialDescriptorM = ju1.m(serialDescriptor.d(0), fj5Var.b);
        c94 kind2 = serialDescriptorM.getKind();
        if ((kind2 instanceof l68) || Intrinsics.b(kind2, cc9.r)) {
            String strH3 = serialDescriptor.h();
            if (bVarG instanceof c) {
                return new rk5(fj5Var, (c) bVarG);
            }
            throw in7.g("Expected " + wq8.a(c.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH3 + " at element: " + V(), bVarG.toString(), -1);
        }
        if (!fj5Var.a.d) {
            throw in7.e(serialDescriptorM);
        }
        String strH4 = serialDescriptor.h();
        if (bVarG instanceof a) {
            return new qk5(fj5Var, (a) bVarG);
        }
        throw in7.g("Expected " + wq8.a(a.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH4 + " at element: " + V(), bVarG.toString(), -1);
    }

    @Override // defpackage.jl1
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // defpackage.pj5
    public final fj5 d() {
        return this.c;
    }

    @Override // defpackage.jl1
    public final Decoder e(j68 j68Var, int i2) {
        j68Var.getClass();
        return M(S(j68Var, i2), j68Var.d(i2));
    }

    @Override // defpackage.jl1
    public final long f(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return O(S(serialDescriptor, i2));
    }

    @Override // defpackage.jl1
    public final byte g(j68 j68Var, int i2) {
        j68Var.getClass();
        return I(S(j68Var, i2));
    }

    @Override // defpackage.jl1
    public final int h(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return N(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long i() {
        return O(U());
    }

    @Override // defpackage.jl1
    public final String j(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return Q(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final short k() {
        return P(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double l() {
        return K(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char m() {
        return J(U());
    }

    @Override // defpackage.jl1
    public final short n(j68 j68Var, int i2) {
        j68Var.getClass();
        return P(S(j68Var, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final String o() {
        return Q(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        String str = (String) U();
        str.getClass();
        b bVarF = F(str);
        String strH = serialDescriptor.h();
        if (bVarF instanceof d) {
            return l55.D(serialDescriptor, this.c, ((d) bVarF).b(), "");
        }
        throw in7.g("Expected " + wq8.a(d.class).getSimpleName() + ", but had " + wq8.a(bVarF.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + W(str), bVarF.toString(), -1);
    }

    @Override // defpackage.jl1
    public final char q(j68 j68Var, int i2) {
        j68Var.getClass();
        return J(S(j68Var, i2));
    }

    @Override // defpackage.pj5
    public final b r() {
        return G();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int s() {
        return N(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Decoder u(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.W(this.a) != null) {
            return M(U(), serialDescriptor);
        }
        return new kk5(this.c, T(), this.d).u(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float v() {
        return L(U());
    }

    @Override // defpackage.jl1
    public final float w(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return L(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean x() {
        return H(U());
    }

    @Override // defpackage.jl1
    public final boolean y(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return H(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object z(KSerializer kSerializer) {
        kSerializer.getClass();
        if (!(kSerializer instanceof l2)) {
            return kSerializer.deserialize(this);
        }
        fj5 fj5Var = this.c;
        kj5 kj5Var = fj5Var.a;
        r28 r28Var = (r28) ((l2) kSerializer);
        String strQ = hw6.Q(fj5Var, r28Var.getDescriptor());
        b bVarG = G();
        String strH = r28Var.getDescriptor().h();
        if (!(bVarG instanceof c)) {
            throw in7.g("Expected " + wq8.a(c.class).getSimpleName() + ", but had " + wq8.a(bVarG.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + V(), bVarG.toString(), -1);
        }
        c cVar = (c) bVarG;
        b bVar = (b) cVar.get(strQ);
        String strB = null;
        if (bVar != null) {
            d dVarE = rj5.e(bVar);
            if (!(dVarE instanceof JsonNull)) {
                strB = dVarE.b();
            }
        }
        try {
            return gf8.N(fj5Var, strQ, cVar, iw6.v((l2) kSerializer, this, strB));
        } catch (SerializationException e) {
            String message = e.getMessage();
            message.getClass();
            throw in7.g(message, cVar.toString(), -1);
        }
    }
}
