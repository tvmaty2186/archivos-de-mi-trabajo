package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class tb6 {
    public static void a(l30 l30Var, @Nullable Object obj) {
        w52 w52Var;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        j62 j62Var = (j62) l30Var;
        if (audioDeviceInfo == null) {
            w52Var = null;
        } else {
            j62Var.getClass();
            w52Var = new w52(audioDeviceInfo);
        }
        j62Var.Y = w52Var;
        AudioTrack audioTrack = j62Var.u;
        if (audioTrack != null) {
            u52.a(audioTrack, w52Var);
        }
    }
}
