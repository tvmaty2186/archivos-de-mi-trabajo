package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ok5 implements KSerializer {

    @NotNull
    private final KSerializer tSerializer;

    public ok5(ih4 ih4Var) {
        this.tSerializer = ih4Var;
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(@NotNull Decoder decoder) {
        Decoder kk5Var;
        decoder.getClass();
        pj5 pj5VarG = yk7.g(decoder);
        b bVarR = pj5VarG.r();
        fj5 fj5VarD = pj5VarG.d();
        KSerializer kSerializer = this.tSerializer;
        b bVarTransformDeserialize = transformDeserialize(bVarR);
        fj5VarD.getClass();
        kSerializer.getClass();
        bVarTransformDeserialize.getClass();
        if (bVarTransformDeserialize instanceof c) {
            kk5Var = new pk5(fj5VarD, (c) bVarTransformDeserialize, (String) null, 12);
        } else if (bVarTransformDeserialize instanceof a) {
            kk5Var = new qk5(fj5VarD, (a) bVarTransformDeserialize);
        } else {
            if (!(bVarTransformDeserialize instanceof zj5) && !bVarTransformDeserialize.equals(JsonNull.INSTANCE)) {
                l2c.g();
                return null;
            }
            kk5Var = new kk5(fj5VarD, (d) bVarTransformDeserialize, null);
        }
        return kk5Var.z(kSerializer);
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(@NotNull Encoder encoder, Object obj) {
        encoder.getClass();
        uj5 uj5VarH = yk7.h(encoder);
        fj5 fj5VarD = uj5VarH.d();
        KSerializer kSerializer = this.tSerializer;
        fj5VarD.getClass();
        kSerializer.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        new lk5(fj5VarD, new oq(1, ref$ObjectRef), 1).w(kSerializer, obj);
        T t = ref$ObjectRef.element;
        if (t != 0) {
            uj5VarH.p(transformSerialize((b) t));
        } else {
            Intrinsics.h("result");
            throw null;
        }
    }

    public abstract b transformDeserialize(b bVar);

    @NotNull
    public b transformSerialize(@NotNull b bVar) {
        bVar.getClass();
        return bVar;
    }
}
