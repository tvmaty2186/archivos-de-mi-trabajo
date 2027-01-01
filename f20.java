package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f20 extends BroadcastReceiver {
    public final lf3 a;
    public final m5a b;
    public final /* synthetic */ h20 c;

    public f20(h20 h20Var, m5a m5aVar, lf3 lf3Var) {
        this.c = h20Var;
        this.b = m5aVar;
        this.a = lf3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.c(new z4(this, 19));
        }
    }
}
