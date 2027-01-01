package io.bidmachine.media3.common.audio;

import defpackage.c30;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final c30 inputAudioFormat;

    public AudioProcessor$UnhandledAudioFormatException(String str, c30 c30Var) {
        super(str + " " + c30Var);
        this.inputAudioFormat = c30Var;
    }

    public AudioProcessor$UnhandledAudioFormatException(c30 c30Var) {
        this("Unhandled input format:", c30Var);
    }
}
