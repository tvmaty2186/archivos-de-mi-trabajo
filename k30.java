package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k30 {
    public final Handler a;
    public final mf3 b;

    public /* synthetic */ k30(Handler handler, mf3 mf3Var) {
        this.a = handler;
        this.b = mf3Var;
    }

    public void a(i42 i42Var) {
        synchronized (i42Var) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ae(22, this, i42Var));
        }
    }
}
