package defpackage;

import android.media.AudioTrack;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u52 {
    public static void a(AudioTrack audioTrack, @Nullable w52 w52Var) {
        audioTrack.setPreferredDevice(w52Var == null ? null : w52Var.a);
    }
}
