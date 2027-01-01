package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m20 extends AudioDeviceCallback {
    public final /* synthetic */ o20 a;

    public m20(o20 o20Var) {
        this.a = o20Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        o20 o20Var = this.a;
        o20Var.a(k20.b(o20Var.a, o20Var.f3775i, o20Var.f3774h));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        o20 o20Var = this.a;
        if (jya.k(audioDeviceInfoArr, o20Var.f3774h)) {
            o20Var.f3774h = null;
        }
        o20Var.a(k20.b(o20Var.a, o20Var.f3775i, o20Var.f3774h));
    }
}
