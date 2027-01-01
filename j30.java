package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j30 {
    public final Handler a;
    public final lf3 b;

    public j30(Handler handler, lf3 lf3Var, int i2) {
        switch (i2) {
            case 1:
                if (lf3Var != null) {
                    handler.getClass();
                } else {
                    handler = null;
                }
                this.a = handler;
                this.b = lf3Var;
                break;
            default:
                this.a = handler;
                this.b = lf3Var;
                break;
        }
    }

    public void a(i42 i42Var) {
        synchronized (i42Var) {
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ae(21, this, i42Var));
        }
    }

    public void b(q5b q5bVar) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new iw9(20, this, q5bVar));
        }
    }
}
