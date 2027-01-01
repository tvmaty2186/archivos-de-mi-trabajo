package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y07 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ y07(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int i2 = this.a;
        Object obj = this.b;
        boolean z = true;
        switch (i2) {
            case 0:
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                if (overrideNetworkType != 3 && overrideNetworkType != 4 && overrideNetworkType != 5) {
                    z = false;
                }
                ((a17) obj).n(z ? 10 : 5);
                break;
            default:
                int overrideNetworkType2 = telephonyDisplayInfo.getOverrideNetworkType();
                if (overrideNetworkType2 != 3 && overrideNetworkType2 != 4 && overrideNetworkType2 != 5) {
                    z = false;
                }
                b17.a(z ? 10 : 5, (b17) obj);
                break;
        }
    }
}
