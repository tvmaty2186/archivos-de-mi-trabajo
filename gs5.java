package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gs5 implements yr5 {
    public final /* synthetic */ qr5 a;
    public final /* synthetic */ j72 b;

    public gs5(j72 j72Var, qr5 qr5Var) {
        this.b = j72Var;
        this.a = qr5Var;
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
        ((HashMap) this.b.b).remove(this.a);
    }

    @Override // defpackage.yr5
    public final void onStart() {
    }

    @Override // defpackage.yr5
    public final void onStop() {
    }
}
