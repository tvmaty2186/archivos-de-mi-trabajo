package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hi2 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hi2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                j41 j41Var = (j41) obj;
                Diagnosis.cleanNetReqNum();
                try {
                    long networkHandle = network.getNetworkHandle();
                    if (j41.h(network).b) {
                        Diagnosis.updateCmdList(j41Var, networkHandle);
                        Diagnosis.setCellularNetId(networkHandle);
                    } else {
                        Log.b(Diagnosis.TAG, "startDetect can not active cellular");
                    }
                } catch (Throwable th) {
                    Log.b(Diagnosis.TAG, "getCellularNetId onAvailable exception:" + th.getMessage() + "\n" + th.toString());
                    return;
                }
                break;
            case 1:
                rl7.P((rl7) obj, network, true);
                break;
            default:
                hya.I().post(new uz(this, true, 3));
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.a) {
            case 1:
                rl7.P((rl7) this.b, network, false);
                break;
            case 2:
                hya.I().post(new uz(this, false, 3));
                break;
            default:
                super.onLost(network);
                break;
        }
    }
}
