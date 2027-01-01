package defpackage;

import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p20 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ int a;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                x20.k(i2);
                break;
            default:
                x20.k(i2);
                break;
        }
    }

    private final void a(int i2) {
    }
}
