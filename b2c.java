package defpackage;

import android.content.Context;
import io.bidmachine.BidMachineSharedPreferenceKt;
import io.bidmachine.SessionManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b2c implements SessionManager.Observer {
    public Context a;
    public int b;
    public String c;

    @Override // io.bidmachine.SessionManager.Observer
    public final void onSessionEvent(SessionManager.Status status) {
        Context context;
        status.getClass();
        if (status == SessionManager.Status.START && (context = this.a) != null) {
            BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
            BidMachineSharedPreferenceKt.decreaseBMIFVTtlSessionCountRemaining$default(bidMachineSharedPreferenceKt, context, 0, 2, null);
            int i2 = this.b;
            if (i2 <= 0 || bidMachineSharedPreferenceKt.getBMIFVTtlSessionCountRemaining(context) > 0) {
                return;
            }
            this.c = bidMachineSharedPreferenceKt.generateBMIFV(context, i2);
        }
    }
}
