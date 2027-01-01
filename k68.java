package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class k68 extends bd1 {
    public final j68 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k68(KSerializer kSerializer) {
        super(kSerializer);
        kSerializer.getClass();
        this.b = new j68(kSerializer.getDescriptor());
    }

    @Override // defpackage.k0
    public final Object a() {
        return (i68) g(j());
    }

    @Override // defpackage.k0
    public final int b(Object obj) {
        i68 i68Var = (i68) obj;
        i68Var.getClass();
        return i68Var.d();
    }

    @Override // defpackage.k0
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.k0, kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    @Override // defpackage.k0
    public final Object h(Object obj) {
        i68 i68Var = (i68) obj;
        i68Var.getClass();
        return i68Var.a();
    }

    @Override // defpackage.bd1
    public final void i(int i2, Object obj, Object obj2) {
        ((i68) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(kl1 kl1Var, Object obj, int i2);

    @Override // defpackage.bd1, kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        j68 j68Var = this.b;
        kl1 kl1VarR = encoder.r(j68Var);
        k(kl1VarR, obj, iD);
        kl1VarR.c(j68Var);
    }
}
