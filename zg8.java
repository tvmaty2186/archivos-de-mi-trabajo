package defpackage;

import android.os.Handler;
import android.os.Message;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zg8 extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        message.getClass();
        View view = (View) message.obj;
        if (view != null) {
            view.sendAccessibilityEvent(4);
        }
    }
}
