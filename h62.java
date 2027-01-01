package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h62 {
    public final /* synthetic */ int a = 0;
    public final Handler b = new Handler(Looper.myLooper());
    public final Object c = new g62(this, 0);
    public final /* synthetic */ Object d;

    public h62(j62 j62Var) {
        this.d = j62Var;
    }

    public final void a(AudioTrack audioTrack) {
        int i2 = this.a;
        Handler handler = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                audioTrack.unregisterStreamEventCallback((g62) obj);
                handler.removeCallbacksAndMessages(null);
                break;
            default:
                audioTrack.unregisterStreamEventCallback((g62) obj);
                handler.removeCallbacksAndMessages(null);
                break;
        }
    }

    public h62(i62 i62Var) {
        this.d = i62Var;
    }
}
