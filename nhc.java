package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nhc extends rhc {
    public nhc(int i2, int i3, Bundle bundle) {
        super(i2, i3, bundle);
    }

    @Override // defpackage.rhc
    public final void a(Bundle bundle) {
        if (!bundle.getBoolean("ack", false)) {
            c(new zzt(4, "Invalid response to one way request", null));
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
        }
        this.b.setResult(null);
    }

    @Override // defpackage.rhc
    public final boolean b() {
        return true;
    }
}
