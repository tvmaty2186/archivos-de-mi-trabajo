package defpackage;

import kotlin.text.StringsKt;
import kotlin.text.c;
import kotlin.text.i;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ak5 implements KSerializer {
    public static final ak5 a = new ak5();
    public static final p68 b = w34.b("kotlinx.serialization.json.JsonLiteral");

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        b bVarR = yk7.g(decoder).r();
        if (bVarR instanceof zj5) {
            return (zj5) bVarR;
        }
        throw in7.g("Unexpected JSON element, expected JsonLiteral, had " + wq8.a(bVarR.getClass()), bVarR.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        zj5 zj5Var = (zj5) obj;
        zj5Var.getClass();
        yk7.h(encoder);
        boolean z = zj5Var.a;
        String str = zj5Var.c;
        if (z) {
            encoder.t(str);
            return;
        }
        SerialDescriptor serialDescriptor = zj5Var.b;
        if (serialDescriptor != null) {
            encoder.j(serialDescriptor).t(str);
            return;
        }
        Long lW0 = StringsKt.w0(str);
        if (lW0 != null) {
            encoder.x(lW0.longValue());
            return;
        }
        jpa jpaVarE = i.e(str);
        if (jpaVarE != null) {
            long j = jpaVarE.a;
            jpa.b.getClass();
            encoder.j(npa.b).x(j);
            return;
        }
        Double dH = c.h(str);
        if (dH != null) {
            encoder.u(dH.doubleValue());
            return;
        }
        Boolean boolV0 = StringsKt.v0(str);
        if (boolV0 != null) {
            encoder.l(boolV0.booleanValue());
        } else {
            encoder.t(str);
        }
    }
}
