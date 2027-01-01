package defpackage;

import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zq1 implements KSerializer {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public Object c;
    public final Object d;

    public zq1(c81 c81Var, KSerializer[] kSerializerArr) {
        this.b = c81Var;
        List listAsList = Arrays.asList(kSerializerArr);
        listAsList.getClass();
        this.c = listAsList;
        bc9 bc9Var = bc9.r;
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
        if (StringsKt.V("kotlinx.serialization.ContextualSerializer")) {
            zg0.p("Blank serial names are prohibited");
            throw null;
        }
        if (bc9Var == pz9.r) {
            zg0.p("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            throw null;
        }
        d81 d81Var = new d81("kotlinx.serialization.ContextualSerializer");
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        d81Var.b = emptyList;
        Unit unit = Unit.a;
        this.d = new tq1(new yb9("kotlinx.serialization.ContextualSerializer", bc9Var, d81Var.c.size(), oz.N(serialDescriptorArr), d81Var), c81Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c81 c81Var = (c81) obj;
                decoder.a().g(c81Var, (List) this.c);
                qhc.S(c81Var);
                throw null;
            case 1:
                Enum[] enumArr = (Enum[]) obj;
                int iP = decoder.p(getDescriptor());
                if (iP >= 0 && iP < enumArr.length) {
                    return enumArr[iP];
                }
                throw new SerializationException(iP + " is not among valid " + getDescriptor().h() + " enum values, values size is " + enumArr.length);
            default:
                SerialDescriptor descriptor = getDescriptor();
                jl1 jl1VarB = decoder.b(descriptor);
                int iT = jl1VarB.t(getDescriptor());
                if (iT != -1) {
                    throw new SerializationException(dv9.h("Unexpected index ", iT));
                }
                Unit unit = Unit.a;
                jl1VarB.c(descriptor);
                return obj;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        switch (this.a) {
            case 0:
                return (tq1) this.d;
            case 1:
                return (SerialDescriptor) ((Lazy) this.d).getValue();
            default:
                return (SerialDescriptor) ((Lazy) this.d).getValue();
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                c81 c81Var = (c81) obj2;
                encoder.a().g(c81Var, (List) this.c);
                qhc.S(c81Var);
                throw null;
            case 1:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) obj2;
                int iC = oz.C(enumArr, r5);
                if (iC != -1) {
                    encoder.i(getDescriptor(), iC);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strH = getDescriptor().h();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strH);
                sb.append(", must be one of ");
                sb.append(string);
                throw new SerializationException(sb.toString());
            default:
                obj.getClass();
                encoder.b(getDescriptor()).c(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
            default:
                return super.toString();
        }
    }

    public zq1(Unit unit) {
        unit.getClass();
        this.b = unit;
        this.c = EmptyList.INSTANCE;
        this.d = a.a(LazyThreadSafetyMode.PUBLICATION, new l25(this, 14));
    }

    public zq1(String str, Enum[] enumArr) {
        str.getClass();
        enumArr.getClass();
        this.b = enumArr;
        this.d = a.b(new gr1(22, this, str));
    }
}
