package defpackage;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hf7 extends g87 {
    @Override // defpackage.g87
    public final cvb d() {
        if (!this.a || !((evb) this.c).j.d) {
            return new if7((UUID) this.b, (evb) this.c, (Set) this.d);
        }
        zg0.p("Cannot set backoff criteria on an idle mode job");
        return null;
    }

    @Override // defpackage.g87
    public final g87 g() {
        return this;
    }
}
