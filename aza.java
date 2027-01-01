package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class aza implements LifecycleEventObserver {
    public final /* synthetic */ AudioFocusRequest a;
    public final /* synthetic */ qr5 b;

    public aza(AudioFocusRequest audioFocusRequest, qr5 qr5Var) {
        this.a = audioFocusRequest;
        this.b = qr5Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
            AudioManager audioManager = x20.f4537i;
            if (audioManager != null) {
                AudioFocusRequest audioFocusRequest = this.a;
                audioFocusRequest.getClass();
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
            x20.g = null;
            this.b.c(this);
        }
    }
}
