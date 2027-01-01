package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import com.alibaba.netspeed.network.Channel$ConnectionType;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ji2 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ j41 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ mi2 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ li2 e;

    public ji2(j41 j41Var, Object obj, mi2 mi2Var, String str, li2 li2Var) {
        this.a = j41Var;
        this.b = obj;
        this.c = mi2Var;
        this.d = str;
        this.e = li2Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        j41 j41Var = this.a;
        Diagnosis.cleanNetReqNum();
        try {
            long networkHandle = network.getNetworkHandle();
            l41 l41VarH = j41.h(network);
            boolean z = l41VarH.b;
            if (!z) {
                Log.b(Diagnosis.TAG, "startDetect can not active cellular");
                return;
            }
            Diagnosis.updateCmdList(j41Var, networkHandle);
            Diagnosis.setCellularNetId(networkHandle);
            Channel$ConnectionType channel$ConnectionTypeA = l55.A(l41VarH.a, l41VarH.c, z);
            String strX = l55.X(channel$ConnectionTypeA);
            JSONObject jSONObjectF = j41.f(network);
            Log.g(Diagnosis.TAG, "######startDetect active " + j41Var + " connection type " + channel$ConnectionTypeA + " with netId: " + networkHandle);
            Diagnosis.fixPrefer((bh2) this.b, j41Var, network);
            Diagnosis.OverLayDetect(this.c, this.d, strX, network.getSocketFactory(), networkHandle, jSONObjectF, this.b, this.e);
        } catch (Throwable th) {
            Log.b(Diagnosis.TAG, "onAvailable exception:" + th.getMessage() + "\n" + th.toString());
        }
    }
}
