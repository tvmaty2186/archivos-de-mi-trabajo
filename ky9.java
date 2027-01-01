package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ky9 extends te6 implements pj5 {
    public final fj5 e;
    public final WriteMode f;
    public final b1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oc2 f3537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3538i;
    public dh4 j;
    public final kj5 k;
    public final a l;

    public ky9(fj5 fj5Var, WriteMode writeMode, b1 b1Var, SerialDescriptor serialDescriptor, dh4 dh4Var) {
        writeMode.getClass();
        serialDescriptor.getClass();
        this.e = fj5Var;
        this.f = writeMode;
        this.g = b1Var;
        this.f3537h = fj5Var.b;
        this.f3538i = -1;
        this.j = dh4Var;
        kj5 kj5Var = fj5Var.a;
        this.k = kj5Var;
        this.l = kj5Var.f ? null : new a(serialDescriptor);
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final boolean A() {
        boolean z;
        a aVar = this.l;
        if (!(aVar != null ? aVar.b : false)) {
            b1 b1Var = this.g;
            int iZ = b1Var.z(b1Var.D());
            int length = b1Var.s().length() - iZ;
            if (length >= 4 && iZ != -1) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        if (length <= 4 || iw6.m(b1Var.s().charAt(iZ + 4)) != 0) {
                            b1Var.b = iZ + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i2) == b1Var.s().charAt(iZ + i2)) {
                        i2++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.te6, defpackage.jl1
    public final Object D(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        wj1 wj1Var = (wj1) this.g.c;
        serialDescriptor.getClass();
        kSerializer.getClass();
        boolean z = this.f == WriteMode.MAP && (i2 & 1) == 0;
        if (z) {
            int[] iArr = (int[]) wj1Var.d;
            int i3 = wj1Var.b;
            if (iArr[i3] == -2) {
                ((Object[]) wj1Var.c)[i3] = yy5.c;
            }
        }
        Object objZ = z(kSerializer);
        if (z) {
            int[] iArr2 = (int[]) wj1Var.d;
            int i4 = wj1Var.b;
            if (iArr2[i4] != -2) {
                int i5 = i4 + 1;
                wj1Var.b = i5;
                Object[] objArr = (Object[]) wj1Var.c;
                if (i5 == objArr.length) {
                    int i6 = i5 * 2;
                    wj1Var.c = Arrays.copyOf(objArr, i6);
                    wj1Var.d = Arrays.copyOf((int[]) wj1Var.d, i6);
                }
            }
            Object[] objArr2 = (Object[]) wj1Var.c;
            int i7 = wj1Var.b;
            objArr2[i7] = objZ;
            ((int[]) wj1Var.d)[i7] = -2;
        }
        return objZ;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final byte E() {
        b1 b1Var = this.g;
        long jI = b1Var.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        b1.q(b1Var, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder, defpackage.jl1
    public final oc2 a() {
        return this.f3537h;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final jl1 b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        fj5 fj5Var = this.e;
        WriteMode writeModeZ = ju1.Z(fj5Var, serialDescriptor);
        b1 b1Var = this.g;
        wj1 wj1Var = (wj1) b1Var.c;
        int i2 = wj1Var.b + 1;
        wj1Var.b = i2;
        Object[] objArr = (Object[]) wj1Var.c;
        if (i2 == objArr.length) {
            int i3 = i2 * 2;
            wj1Var.c = Arrays.copyOf(objArr, i3);
            wj1Var.d = Arrays.copyOf((int[]) wj1Var.d, i3);
        }
        ((Object[]) wj1Var.c)[i2] = serialDescriptor;
        b1Var.h(writeModeZ.begin);
        if (b1Var.x() == 4) {
            b1.q(b1Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i4 = jy9.$EnumSwitchMapping$0[writeModeZ.ordinal()];
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            return new ky9(fj5Var, writeModeZ, b1Var, serialDescriptor, this.j);
        }
        return (this.f == writeModeZ && fj5Var.a.f) ? this : new ky9(fj5Var, writeModeZ, b1Var, serialDescriptor, this.j);
    }

    @Override // defpackage.te6, defpackage.jl1
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor.e() == 0 && l55.M(this.e, serialDescriptor)) {
            while (t(serialDescriptor) != -1) {
            }
        }
        b1 b1Var = this.g;
        if (b1Var.F()) {
            in7.u0(b1Var, "");
            throw null;
        }
        b1Var.h(this.f.end);
        wj1 wj1Var = (wj1) b1Var.c;
        int i2 = wj1Var.b;
        int[] iArr = (int[]) wj1Var.d;
        if (iArr[i2] == -2) {
            iArr[i2] = -1;
            wj1Var.b = i2 - 1;
        }
        int i3 = wj1Var.b;
        if (i3 != -1) {
            wj1Var.b = i3 - 1;
        }
    }

    @Override // defpackage.pj5
    public final fj5 d() {
        return this.e;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final long i() {
        return this.g.i();
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final short k() {
        b1 b1Var = this.g;
        long jI = b1Var.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        b1.q(b1Var, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final double l() {
        b1 b1Var = this.g;
        String strL = b1Var.l();
        try {
            double d = Double.parseDouble(strL);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            in7.G0(b1Var, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final char m() {
        b1 b1Var = this.g;
        String strL = b1Var.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        b1.q(b1Var, ij6.h('\'', "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final String o() {
        boolean z = this.k.c;
        b1 b1Var = this.g;
        return z ? b1Var.m() : b1Var.j();
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final int p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return l55.D(serialDescriptor, this.e, o(), " at path ".concat(((wj1) this.g.c).i()));
    }

    @Override // defpackage.pj5
    public final b r() {
        return new kotlinx.serialization.json.internal.b(this.e.a, this.g).b();
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final int s() {
        b1 b1Var = this.g;
        long jI = b1Var.i();
        int i2 = (int) jI;
        if (jI == i2) {
            return i2;
        }
        b1.q(b1Var, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.jl1
    public final int t(SerialDescriptor serialDescriptor) {
        char c;
        b1 b1Var = this.g;
        wj1 wj1Var = (wj1) b1Var.c;
        serialDescriptor.getClass();
        int[] iArr = jy9.$EnumSwitchMapping$0;
        WriteMode writeMode = this.f;
        int i2 = iArr[writeMode.ordinal()];
        char c2 = ':';
        boolean zF = false;
        int i3 = 0;
        zF = false;
        byte b = 1;
        int i4 = -1;
        if (i2 == 2) {
            int i5 = this.f3538i;
            boolean z = i5 % 2 != 0;
            if (!z) {
                b1Var.h(':');
            } else if (i5 != -1) {
                zF = b1Var.F();
            }
            if (b1Var.c()) {
                if (z) {
                    int i6 = this.f3538i;
                    int i7 = b1Var.b;
                    if (i6 == -1) {
                        if (zF) {
                            b1.q(b1Var, "Unexpected leading comma", i7, null, 4);
                            throw null;
                        }
                    } else if (!zF) {
                        b1.q(b1Var, "Expected comma after the key-value pair", i7, null, 4);
                        throw null;
                    }
                }
                i4 = this.f3538i + 1;
                this.f3538i = i4;
            } else if (zF) {
                in7.u0(b1Var, "object");
                throw null;
            }
        } else if (i2 != 4) {
            boolean zF2 = b1Var.F();
            if (b1Var.c()) {
                int i8 = this.f3538i;
                if (i8 != -1 && !zF2) {
                    b1.q(b1Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i4 = i8 + 1;
                this.f3538i = i4;
            } else if (zF2) {
                in7.u0(b1Var, "array");
                throw null;
            }
        } else {
            boolean zF3 = b1Var.F();
            while (true) {
                boolean zC = b1Var.c();
                a aVar = this.l;
                if (zC) {
                    boolean z2 = this.k.c;
                    String strM = z2 ? b1Var.m() : b1Var.e();
                    b1Var.h(c2);
                    fj5 fj5Var = this.e;
                    byte b2 = b;
                    int iC = l55.C(serialDescriptor, fj5Var, strM);
                    if (iC != -3) {
                        if (aVar != null) {
                            q53 q53Var = aVar.a;
                            if (iC < 64) {
                                q53Var.b |= 1 << iC;
                            } else {
                                int i9 = (iC >>> 6) - 1;
                                long[] jArr = (long[]) q53Var.e;
                                jArr[i9] = jArr[i9] | (1 << (iC & 63));
                            }
                        }
                        i4 = iC;
                        break;
                    }
                    if (!l55.M(fj5Var, serialDescriptor)) {
                        dh4 dh4Var = this.j;
                        if (dh4Var == null || !Intrinsics.b(dh4Var.b, strM)) {
                            int i10 = wj1Var.b;
                            int[] iArr2 = (int[]) wj1Var.d;
                            if (iArr2[i10] == -2) {
                                iArr2[i10] = -1;
                                wj1Var.b = i10 - 1;
                            }
                            int i11 = wj1Var.b;
                            if (i11 != -1) {
                                wj1Var.b = i11 - 1;
                            }
                            int iW = StringsKt.W(6, b1Var.E(0, b1Var.b), strM);
                            StringBuilder sbL = v10.l(iW, "Encountered an unknown key '", strM, "' at offset ", " at path: ");
                            sbL.append(wj1Var.i());
                            sbL.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                            sbL.append((Object) in7.A0(b1Var.s(), iW));
                            throw new JsonDecodingException(sbL.toString());
                        }
                        dh4Var.b = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    byte bX = b1Var.x();
                    if (bX == 8 || bX == 6) {
                        while (true) {
                            byte bX2 = b1Var.x();
                            if (bX2 != b2) {
                                c = 6;
                                if (bX2 == 8 || bX2 == 6) {
                                    arrayList.add(Byte.valueOf(bX2));
                                } else {
                                    if (bX2 == 9) {
                                        if (((Number) CollectionsKt.V(arrayList)).byteValue() != 8) {
                                            throw in7.g("found ] instead of } at path: " + wj1Var, b1Var.s(), b1Var.b);
                                        }
                                        hd1.x(arrayList);
                                    } else if (bX2 == 7) {
                                        if (((Number) CollectionsKt.V(arrayList)).byteValue() != 6) {
                                            throw in7.g("found } instead of ] at path: " + wj1Var, b1Var.s(), b1Var.b);
                                        }
                                        hd1.x(arrayList);
                                    } else if (bX2 == 10) {
                                        b1.q(b1Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    c = 6;
                                }
                                b1Var.f();
                                if (arrayList.size() == 0) {
                                    break;
                                }
                            } else if (z2) {
                                b1Var.l();
                            } else {
                                b1Var.e();
                            }
                            b2 = 1;
                        }
                    } else {
                        b1Var.l();
                        c = 6;
                    }
                    zF3 = b1Var.F();
                    c2 = ':';
                    b = 1;
                } else if (!zF3) {
                    if (aVar == null) {
                        break;
                    }
                    q53 q53Var2 = aVar.a;
                    Function2 function2 = (Function2) q53Var2.d;
                    SerialDescriptor serialDescriptor2 = (SerialDescriptor) q53Var2.c;
                    int iE = serialDescriptor2.e();
                    while (true) {
                        long j = q53Var2.b;
                        long j2 = -1;
                        if (j == -1) {
                            if (iE <= 64) {
                                break;
                            }
                            long[] jArr2 = (long[]) q53Var2.e;
                            int length = jArr2.length;
                            loop3: while (i3 < length) {
                                int i12 = i3 + 1;
                                int i13 = i12 * 64;
                                long j3 = jArr2[i3];
                                while (true) {
                                    if (j3 != j2) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j3);
                                        j3 |= 1 << iNumberOfTrailingZeros;
                                        int i14 = iNumberOfTrailingZeros + i13;
                                        if (((Boolean) function2.invoke(serialDescriptor2, Integer.valueOf(i14))).booleanValue()) {
                                            jArr2[i3] = j3;
                                            i4 = i14;
                                            break;
                                        }
                                        j2 = -1;
                                    } else {
                                        jArr2[i3] = j3;
                                        i3 = i12;
                                        j2 = -1;
                                    }
                                }
                            }
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        q53Var2.b |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) function2.invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i4 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    in7.u0(b1Var, "object");
                    throw null;
                }
            }
        }
        if (writeMode != WriteMode.MAP) {
            ((int[]) wj1Var.d)[wj1Var.b] = i4;
        }
        return i4;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final Decoder u(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return ny9.a(serialDescriptor) ? new qj5(this.g, this.e) : this;
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final float v() {
        b1 b1Var = this.g;
        String strL = b1Var.l();
        try {
            float f = Float.parseFloat(strL);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            in7.G0(b1Var, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            b1.q(b1Var, ij6.h('\'', "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.te6, kotlinx.serialization.encoding.Decoder
    public final boolean x() {
        boolean z;
        boolean z2;
        b1 b1Var = this.g;
        int iD = b1Var.D();
        if (iD == b1Var.s().length()) {
            b1.q(b1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (b1Var.s().charAt(iD) == '\"') {
            iD++;
            z = true;
        } else {
            z = false;
        }
        int iZ = b1Var.z(iD);
        if (iZ >= b1Var.s().length() || iZ == -1) {
            b1.q(b1Var, "EOF", 0, null, 6);
            throw null;
        }
        int i2 = iZ + 1;
        int iCharAt = b1Var.s().charAt(iZ) | ' ';
        if (iCharAt == 102) {
            b1Var.d(i2, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                b1.q(b1Var, "Expected valid boolean literal prefix, but had '" + b1Var.l() + '\'', 0, null, 6);
                throw null;
            }
            b1Var.d(i2, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (b1Var.b == b1Var.s().length()) {
            b1.q(b1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (b1Var.s().charAt(b1Var.b) == '\"') {
            b1Var.b++;
            return z2;
        }
        b1.q(b1Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:38:0x011a  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x011a, please report this as an issue */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object z(KSerializer kSerializer) {
        String message;
        fj5 fj5Var = this.e;
        b1 b1Var = this.g;
        wj1 wj1Var = (wj1) b1Var.c;
        kSerializer.getClass();
        try {
            if (!(kSerializer instanceof l2)) {
                return kSerializer.deserialize(this);
            }
            String strQ = hw6.Q(fj5Var, ((r28) ((l2) kSerializer)).getDescriptor());
            String strW = b1Var.w(strQ, this.k.c);
            String strB = null;
            if (strW != null) {
                try {
                    KSerializer kSerializerV = iw6.v((l2) kSerializer, this, strW);
                    dh4 dh4Var = new dh4(2);
                    dh4Var.b = strQ;
                    this.j = dh4Var;
                    return kSerializerV.deserialize(this);
                } catch (SerializationException e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strB0 = StringsKt.b0(StringsKt.q0('\n', message2, message2), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    b1.q(b1Var, strB0, 0, StringsKt.j0('\n', message3, ""), 2);
                    throw null;
                }
            }
            String strQ2 = hw6.Q(fj5Var, ((r28) ((l2) kSerializer)).getDescriptor());
            b bVarR = r();
            String strH = ((r28) ((l2) kSerializer)).getDescriptor().h();
            if (!(bVarR instanceof c)) {
                throw in7.g("Expected " + wq8.a(c.class).getSimpleName() + ", but had " + wq8.a(bVarR.getClass()).getSimpleName() + " as the serialized body of " + strH + " at element: " + wj1Var.i(), bVarR.toString(), -1);
            }
            c cVar = (c) bVarR;
            b bVar = (b) cVar.get(strQ2);
            if (bVar != null) {
                d dVarE = rj5.e(bVar);
                if (!(dVarE instanceof JsonNull)) {
                    strB = dVarE.b();
                }
            }
            try {
                return gf8.N(fj5Var, strQ2, cVar, iw6.v((l2) kSerializer, this, strB));
            } catch (SerializationException e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw in7.g(message4, cVar.toString(), -1);
            }
            message = e.getMessage();
            message.getClass();
            if (StringsKt.M(message, "at path", false)) {
                throw e;
            }
            throw new MissingFieldException(e.getMissingFields(), e.getMessage() + " at path: " + wj1Var.i(), e);
        } catch (MissingFieldException e3) {
            message = e3.getMessage();
            message.getClass();
            if (StringsKt.M(message, "at path", false)) {
                throw e3;
            }
            throw new MissingFieldException(e3.getMissingFields(), e3.getMessage() + " at path: " + wj1Var.i(), e3);
        }
    }
}
