package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v84 implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v84(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                w84 w84Var = (w84) this.b;
                int i2 = message.what;
                if (i2 == 1) {
                    w84Var.b((u84) message.obj);
                    return true;
                }
                if (i2 == 2) {
                    w84Var.d.l((u84) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                ve9 ve9Var = (ve9) this.b;
                so9 so9Var = (so9) message.obj;
                synchronized (ve9Var.b) {
                    if (((so9) ve9Var.d) == so9Var || ((so9) ve9Var.e) == so9Var) {
                        ve9Var.w(so9Var, 2);
                    }
                    break;
                }
                return true;
        }
    }
}
