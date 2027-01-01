package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ry4 implements t12 {
    public final a36 a;

    public ry4(a36 a36Var) {
        this.a = a36Var;
    }

    @Override // defpackage.t12
    public final Class a() {
        return InputStream.class;
    }

    @Override // defpackage.t12
    public final u12 b(Object obj) {
        return new gz6((InputStream) obj, this.a);
    }
}
