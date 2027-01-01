package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g20 extends BroadcastReceiver implements Runnable {
    public final mf3 a;
    public final Handler b;
    public final /* synthetic */ hm9 c;

    public g20(hm9 hm9Var, Handler handler, mf3 mf3Var) {
        this.c = hm9Var;
        this.b = handler;
        this.a = mf3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.b) {
            this.a.a.V(-1, 3, false);
        }
    }
}
