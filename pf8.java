package defpackage;

import com.crazymaple.im.core.ConnectStatus;
import com.crazymaple.im.core.IMMessage;
import com.crazymaple.im.core.MsgReceiveListener;
import com.newleaf.app.android.victor.performance.a;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pf8 implements MsgReceiveListener {
    public final /* synthetic */ rf8 a;

    public pf8(rf8 rf8Var) {
        this.a = rf8Var;
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final /* bridge */ void onAppBackground() {
        MsgReceiveListener.DefaultImpls.onAppBackground(this);
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final /* bridge */ void onAppForeground() {
        MsgReceiveListener.DefaultImpls.onAppForeground(this);
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final void onConnectStatus(ConnectStatus connectStatus) {
        rf8 rf8Var = this.a;
        CopyOnWriteArraySet copyOnWriteArraySet = rf8Var.f;
        connectStatus.getClass();
        int i2 = of8.$EnumSwitchMapping$0[connectStatus.ordinal()];
        if (i2 == 1) {
            if (rf8Var.e == 2) {
                return;
            }
            rf8Var.e = 2;
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((q36) it.next()).getClass();
            }
            return;
        }
        if (i2 == 2) {
            rf8Var.e = 1;
            Iterator it2 = copyOnWriteArraySet.iterator();
            while (it2.hasNext()) {
                ((q36) it2.next()).getClass();
            }
            return;
        }
        if (i2 == 3) {
            rf8Var.e = 3;
            Iterator it3 = copyOnWriteArraySet.iterator();
            while (it3.hasNext()) {
                ((q36) it3.next()).getClass();
                rv.C("MainActivity_IM_LOG", "RSIMSDKListener onConnectFailed code=1001, error=connect failed");
            }
            return;
        }
        if (i2 != 4 && i2 != 5) {
            l2c.g();
            return;
        }
        rf8Var.e = 3;
        Iterator it4 = copyOnWriteArraySet.iterator();
        while (it4.hasNext()) {
            ((q36) it4.next()).getClass();
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final /* bridge */ void onDisconnected(int i2, String str) {
        MsgReceiveListener.DefaultImpls.onDisconnected(this, i2, str);
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final /* bridge */ void onReceiveACK(String str, String str2) {
        MsgReceiveListener.DefaultImpls.onReceiveACK(this, str, str2);
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final void onReceiveMessage(Object obj) {
        obj.getClass();
        IMMessage iMMessage = obj instanceof IMMessage ? (IMMessage) obj : null;
        if (iMMessage == null) {
            return;
        }
        Objects.toString(obj);
        sf8.a(iMMessage);
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((p36) it.next()).getClass();
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final /* bridge */ void onReceiveNotificationACK(String str, String str2) {
        MsgReceiveListener.DefaultImpls.onReceiveNotificationACK(this, str, str2);
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public final void onReceiveNotificationMessage(Object obj) {
        obj.getClass();
        IMMessage iMMessage = obj instanceof IMMessage ? (IMMessage) obj : null;
        if (iMMessage == null) {
            return;
        }
        tf8 tf8VarA = sf8.a(iMMessage);
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((p36) it.next()).getClass();
            String strA = tf8VarA.a();
            if (Intrinsics.b(strA, "redpoint")) {
                eq8.a.d(tf8VarA.b());
            } else if (Intrinsics.b(strA, "log_upload")) {
                a.a();
            }
        }
    }
}
