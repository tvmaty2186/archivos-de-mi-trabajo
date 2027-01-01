package defpackage;

import com.tapjoy.TJKeyValueStorageKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.internal.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class lk5 implements uj5, Encoder, kl1 {
    public final ArrayList a;
    public final fj5 b;
    public final Function1 c;
    public final kj5 d;
    public String e;
    public String f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3570h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lk5(fj5 fj5Var, Function1 function1, int i2) {
        this(fj5Var, function1, (char) 0);
        this.g = i2;
        fj5Var.getClass();
        function1.getClass();
        switch (i2) {
            case 1:
                this(fj5Var, function1, (char) 0);
                this.f3570h = new LinkedHashMap();
                break;
            case 2:
                this(fj5Var, function1, (char) 0);
                this.f3570h = new ArrayList();
                break;
            default:
                this.a.add("primitive");
                break;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void A() {
        String str = (String) CollectionsKt.W(this.a);
        if (str == null) {
            this.c.invoke(JsonNull.INSTANCE);
        } else {
            N(str, JsonNull.INSTANCE);
        }
    }

    @Override // defpackage.kl1
    public final void B(SerialDescriptor serialDescriptor, int i2, float f) {
        serialDescriptor.getClass();
        I(L(serialDescriptor, i2), f);
    }

    @Override // defpackage.kl1
    public final void C(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        N(L(serialDescriptor, i2), rj5.b(Integer.valueOf(i3)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void D(char c) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.c(String.valueOf(c)));
    }

    @Override // defpackage.kl1
    public final void E(j68 j68Var, int i2, char c) {
        j68Var.getClass();
        N(L(j68Var, i2), rj5.c(String.valueOf(c)));
    }

    @Override // defpackage.kl1
    public final void F(SerialDescriptor serialDescriptor, int i2, double d) {
        serialDescriptor.getClass();
        H(d, L(serialDescriptor, i2));
    }

    public final void G(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        this.a.add(L(serialDescriptor, i2));
        if (kSerializer.getDescriptor().b()) {
            w(kSerializer, obj);
        } else if (obj == null) {
            A();
        } else {
            w(kSerializer, obj);
        }
    }

    public final void H(double d, Object obj) {
        String str = (String) obj;
        str.getClass();
        N(str, rj5.b(Double.valueOf(d)));
        this.d.getClass();
        if (Math.abs(d) <= Double.MAX_VALUE) {
            return;
        }
        Double dValueOf = Double.valueOf(d);
        String string = K().toString();
        string.getClass();
        throw new JsonEncodingException(in7.J0(dValueOf, str, string));
    }

    public final void I(Object obj, float f) {
        String str = (String) obj;
        str.getClass();
        N(str, rj5.b(Float.valueOf(f)));
        this.d.getClass();
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return;
        }
        Float fValueOf = Float.valueOf(f);
        String string = K().toString();
        string.getClass();
        throw new JsonEncodingException(in7.J0(fValueOf, str, string));
    }

    public final Encoder J(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (ny9.a(serialDescriptor)) {
            return new d1(this, str);
        }
        if (serialDescriptor.isInline() && serialDescriptor.equals(rj5.a)) {
            return new d1(this, str, serialDescriptor);
        }
        this.a.add(str);
        return this;
    }

    public b K() {
        switch (this.g) {
            case 0:
                b bVar = (b) this.f3570h;
                if (bVar != null) {
                    return bVar;
                }
                zg0.p("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new c((LinkedHashMap) this.f3570h);
            default:
                return new a((ArrayList) this.f3570h);
        }
    }

    public final String L(SerialDescriptor serialDescriptor, int i2) {
        String strValueOf;
        serialDescriptor.getClass();
        int i3 = this.g;
        serialDescriptor.getClass();
        switch (i3) {
            case 2:
                strValueOf = String.valueOf(i2);
                break;
            default:
                fj5 fj5Var = this.b;
                fj5Var.getClass();
                l55.T(fj5Var, serialDescriptor);
                strValueOf = serialDescriptor.f(i2);
                break;
        }
        strValueOf.getClass();
        return strValueOf;
    }

    public final Object M() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        return arrayList.remove(cd1.h(arrayList));
    }

    public void N(String str, b bVar) {
        int i2 = this.g;
        str.getClass();
        bVar.getClass();
        switch (i2) {
            case 0:
                if (str != "primitive") {
                    zg0.p("This output can only consume primitives with 'primitive' tag");
                } else if (((b) this.f3570h) != null) {
                    zg0.p("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                } else {
                    this.f3570h = bVar;
                    this.c.invoke(bVar);
                }
                break;
            case 1:
                ((LinkedHashMap) this.f3570h).put(str, bVar);
                break;
            default:
                ((ArrayList) this.f3570h).add(Integer.parseInt(str), bVar);
                break;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final oc2 a() {
        return this.b.b;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final kl1 b(SerialDescriptor serialDescriptor) {
        lk5 lk5Var;
        serialDescriptor.getClass();
        Function1 b0Var = CollectionsKt.W(this.a) == null ? this.c : new b0(this, 3);
        c94 kind = serialDescriptor.getKind();
        boolean zB = Intrinsics.b(kind, pz9.s);
        fj5 fj5Var = this.b;
        if (zB || (kind instanceof p28)) {
            lk5Var = new lk5(fj5Var, b0Var, 2);
        } else if (Intrinsics.b(kind, pz9.t)) {
            SerialDescriptor serialDescriptorM = ju1.m(serialDescriptor.d(0), fj5Var.b);
            c94 kind2 = serialDescriptorM.getKind();
            if ((kind2 instanceof l68) || Intrinsics.b(kind2, cc9.r)) {
                b0Var.getClass();
                sk5 sk5Var = new sk5(fj5Var, b0Var, 1);
                sk5Var.j = true;
                lk5Var = sk5Var;
            } else {
                if (!fj5Var.a.d) {
                    throw in7.e(serialDescriptorM);
                }
                lk5Var = new lk5(fj5Var, b0Var, 2);
            }
        } else {
            lk5Var = new lk5(fj5Var, b0Var, 1);
        }
        String str = this.e;
        if (str != null) {
            if (lk5Var instanceof sk5) {
                sk5 sk5Var2 = (sk5) lk5Var;
                sk5Var2.N(TJKeyValueStorageKt.KEY, rj5.c(str));
                String strH = this.f;
                if (strH == null) {
                    strH = serialDescriptor.h();
                }
                sk5Var2.N("value", rj5.c(strH));
            } else {
                String strH2 = this.f;
                if (strH2 == null) {
                    strH2 = serialDescriptor.h();
                }
                lk5Var.N(str, rj5.c(strH2));
            }
            this.e = null;
            this.f = null;
        }
        return lk5Var;
    }

    @Override // defpackage.kl1
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (!this.a.isEmpty()) {
            M();
        }
        this.c.invoke(K());
    }

    @Override // defpackage.uj5
    public final fj5 d() {
        return this.b;
    }

    @Override // defpackage.kl1
    public final void e(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        this.a.add(L(serialDescriptor, i2));
        w(kSerializer, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void f(byte b) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.b(Byte.valueOf(b)));
    }

    @Override // defpackage.kl1
    public final void g(j68 j68Var, int i2, byte b) {
        j68Var.getClass();
        N(L(j68Var, i2), rj5.b(Byte.valueOf(b)));
    }

    @Override // defpackage.kl1
    public void h(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        switch (this.g) {
            case 1:
                serialDescriptor.getClass();
                kSerializer.getClass();
                if (obj != null || this.d.f) {
                    G(serialDescriptor, i2, kSerializer, obj);
                }
                break;
            default:
                G(serialDescriptor, i2, kSerializer, obj);
                break;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void i(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        String str = (String) M();
        str.getClass();
        N(str, rj5.c(serialDescriptor.f(i2)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final Encoder j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.W(this.a) == null) {
            return new lk5(this.b, this.c, 0).j(serialDescriptor);
        }
        if (this.e != null) {
            this.f = serialDescriptor.h();
        }
        return J(M(), serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void k(short s) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.b(Short.valueOf(s)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void l(boolean z) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.a(Boolean.valueOf(z)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void m(float f) {
        I(M(), f);
    }

    @Override // defpackage.kl1
    public final void n(SerialDescriptor serialDescriptor, int i2, boolean z) {
        serialDescriptor.getClass();
        N(L(serialDescriptor, i2), rj5.a(Boolean.valueOf(z)));
    }

    @Override // defpackage.kl1
    public final void o(SerialDescriptor serialDescriptor, int i2, String str) {
        serialDescriptor.getClass();
        str.getClass();
        N(L(serialDescriptor, i2), rj5.c(str));
    }

    @Override // defpackage.uj5
    public final void p(b bVar) {
        bVar.getClass();
        if (this.e == null || (bVar instanceof c)) {
            w(sj5.a, bVar);
        } else {
            hw6.s0(this.f, bVar);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void q(int i2) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.b(Integer.valueOf(i2)));
    }

    @Override // defpackage.kl1
    public final void s(SerialDescriptor serialDescriptor, int i2, long j) {
        serialDescriptor.getClass();
        N(L(serialDescriptor, i2), rj5.b(Long.valueOf(j)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void t(String str) {
        str.getClass();
        String str2 = (String) M();
        str2.getClass();
        N(str2, rj5.c(str));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void u(double d) {
        H(d, M());
    }

    @Override // defpackage.kl1
    public final void v(j68 j68Var, int i2, short s) {
        j68Var.getClass();
        N(L(j68Var, i2), rj5.b(Short.valueOf(s)));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void w(KSerializer kSerializer, Object obj) {
        String strQ;
        kSerializer.getClass();
        Object objW = CollectionsKt.W(this.a);
        fj5 fj5Var = this.b;
        if (objW == null) {
            SerialDescriptor serialDescriptorM = ju1.m(kSerializer.getDescriptor(), fj5Var.b);
            if ((serialDescriptorM.getKind() instanceof l68) || serialDescriptorM.getKind() == cc9.r) {
                new lk5(fj5Var, this.c, 0).w(kSerializer, obj);
                return;
            }
        }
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
            this.e = strQ;
            this.f = strH;
        }
        kSerializer.serialize(this, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void x(long j) {
        String str = (String) M();
        str.getClass();
        N(str, rj5.b(Long.valueOf(j)));
    }

    @Override // defpackage.kl1
    public final Encoder y(j68 j68Var, int i2) {
        j68Var.getClass();
        return J(L(j68Var, i2), j68Var.d(i2));
    }

    @Override // defpackage.kl1
    public final boolean z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.d.a;
    }

    public lk5(fj5 fj5Var, Function1 function1, char c) {
        this.a = new ArrayList();
        this.b = fj5Var;
        this.c = function1;
        this.d = fj5Var.a;
    }
}
