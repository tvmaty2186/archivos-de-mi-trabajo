package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kk5 extends c1 {
    public final b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(fj5 fj5Var, b bVar, String str) {
        super(fj5Var, str);
        fj5Var.getClass();
        bVar.getClass();
        this.f = bVar;
        this.a.add("primitive");
    }

    @Override // defpackage.c1
    public final b F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f;
        }
        zg0.p("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.c1
    public final b T() {
        return this.f;
    }

    @Override // defpackage.jl1
    public final int t(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return 0;
    }
}
