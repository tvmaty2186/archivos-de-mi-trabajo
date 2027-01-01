package androidx.media3.common.audio;

import defpackage.d30;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final d30 inputAudioFormat;

    public AudioProcessor$UnhandledAudioFormatException(String str, d30 d30Var) {
        super(str + " " + d30Var);
    }

    public AudioProcessor$UnhandledAudioFormatException(d30 d30Var) {
        this("Unhandled input format:", d30Var);
    }
}
