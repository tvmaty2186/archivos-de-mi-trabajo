package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fx0 extends my3 {
    public final /* synthetic */ gx0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx0(fq9 fq9Var, gx0 gx0Var) {
        super(fq9Var);
        this.b = gx0Var;
    }

    @Override // defpackage.my3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.d.close();
        super.close();
    }
}
