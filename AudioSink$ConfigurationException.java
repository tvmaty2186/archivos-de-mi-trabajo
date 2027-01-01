package io.bidmachine.media3.exoplayer.audio;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final b format;

    public AudioSink$ConfigurationException(Throwable th, b bVar) {
        super(th);
        this.format = bVar;
    }

    public AudioSink$ConfigurationException(String str, b bVar) {
        super(str);
        this.format = bVar;
    }
}
