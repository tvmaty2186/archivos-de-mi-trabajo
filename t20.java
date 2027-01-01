package defpackage;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t20 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ int a = 1;
    public final Handler b;
    public final Object c;

    public t20(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.c = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        int i2 = jya.a;
        this.b = new Handler(looper, null);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i2) {
        int i3 = this.a;
        Handler handler = this.b;
        switch (i3) {
            case 0:
                handler.post(new s20(this, i2, 0));
                break;
            default:
                jya.S(handler, new s20(this, i2, 1));
                break;
        }
    }

    public t20(v20 v20Var, Handler handler) {
        this.c = v20Var;
        this.b = handler;
    }
}
