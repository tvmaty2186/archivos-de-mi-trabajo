package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class iv5 implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                pv5 pv5Var = (pv5) obj;
                for (nv5 nv5Var : pv5Var.d) {
                    lv5 lv5Var = pv5Var.c;
                    if (!nv5Var.d && nv5Var.c) {
                        yp3 yp3VarB = nv5Var.b.b();
                        nv5Var.b = new xp3(0);
                        nv5Var.c = false;
                        lv5Var.a(nv5Var.a, yp3VarB);
                    }
                    if (pv5Var.b.a.hasMessages(1)) {
                        break;
                    }
                }
                break;
            default:
                y52 y52Var = (y52) obj;
                for (ov5 ov5Var : (CopyOnWriteArraySet) y52Var.e) {
                    mv5 mv5Var = (mv5) y52Var.d;
                    if (!ov5Var.d && ov5Var.c) {
                        zp3 zp3VarC = ov5Var.b.c();
                        ov5Var.b = new xp3(1);
                        ov5Var.c = false;
                        mv5Var.g(ov5Var.a, zp3VarC);
                    }
                    if (((n5a) y52Var.c).a.hasMessages(0)) {
                        break;
                    }
                }
                break;
        }
        return true;
    }
}
