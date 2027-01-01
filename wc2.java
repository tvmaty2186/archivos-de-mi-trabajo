package defpackage;

import android.os.MessageQueue;
import com.newleaf.app.android.victor.cmsrn.b;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wc2 implements MessageQueue.IdleHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        b bVar;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                LinkedList linkedList = (LinkedList) ((b72) obj).b;
                if (linkedList.size() > 0 && (bVar = (b) linkedList.poll()) != null) {
                    bVar.run();
                }
                return !linkedList.isEmpty();
            default:
                x36 x36Var = (x36) obj;
                boolean zC = x36Var.c();
                n36 n36Var = x36Var.a;
                if (!zC || x36Var.l != x36Var.k || !((Boolean) n36Var.invoke()).booleanValue()) {
                    x36Var.f4545i = false;
                    return false;
                }
                x36Var.j = true;
                MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = MainActivityStartupTaskOrchestrator$RunMode.IDLE;
                x36Var.a(mainActivityStartupTaskOrchestrator$RunMode);
                x36Var.j = false;
                x36Var.e();
                boolean z = x36Var.c() && x36Var.l == x36Var.k && x36Var.b(mainActivityStartupTaskOrchestrator$RunMode) != null && ((Boolean) n36Var.invoke()).booleanValue();
                x36Var.f4545i = z;
                return z;
        }
    }
}
