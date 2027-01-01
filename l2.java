package defpackage;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class l2 implements KSerializer {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        r28 r28Var = (r28) this;
        SerialDescriptor descriptor = r28Var.getDescriptor();
        jl1 jl1VarB = decoder.b(descriptor);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object objD = null;
        while (true) {
            int iT = jl1VarB.t(r28Var.getDescriptor());
            if (iT == -1) {
                if (objD != null) {
                    jl1VarB.c(descriptor);
                    return objD;
                }
                kd4.g((String) ref$ObjectRef.element, "Polymorphic value has not been read for class ");
                return null;
            }
            if (iT != 0) {
                T t = ref$ObjectRef.element;
                if (iT != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) t;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iT);
                    throw new SerializationException(sb.toString());
                }
                if (t == 0) {
                    zg0.p("Cannot read polymorphic value before its type token");
                    return null;
                }
                ref$ObjectRef.element = t;
                objD = jl1VarB.D(r28Var.getDescriptor(), iT, iw6.v(this, jl1VarB, (String) t), null);
            } else {
                ref$ObjectRef.element = jl1VarB.j(r28Var.getDescriptor(), iT);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        KSerializer kSerializerW = iw6.w(this, encoder, obj);
        r28 r28Var = (r28) this;
        SerialDescriptor descriptor = r28Var.getDescriptor();
        kl1 kl1VarB = encoder.b(descriptor);
        kl1VarB.o(r28Var.getDescriptor(), 0, kSerializerW.getDescriptor().h());
        kl1VarB.e(r28Var.getDescriptor(), 1, kSerializerW, obj);
        kl1VarB.c(descriptor);
    }
}
