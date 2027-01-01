package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class bd1 extends k0 {
    public final KSerializer a;

    public bd1(KSerializer kSerializer) {
        this.a = kSerializer;
    }

    @Override // defpackage.k0
    public void f(jl1 jl1Var, int i2, Object obj) {
        i(i2, obj, jl1Var.D(getDescriptor(), i2, this.a, null));
    }

    public abstract void i(int i2, Object obj, Object obj2);

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        kl1 kl1VarR = encoder.r(descriptor);
        Iterator itC = c(obj);
        for (int i2 = 0; i2 < iD; i2++) {
            kl1VarR.e(getDescriptor(), i2, this.a, itC.next());
        }
        kl1VarR.c(descriptor);
    }
}
