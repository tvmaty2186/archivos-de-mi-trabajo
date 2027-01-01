package defpackage;

import android.media.MediaCodecInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface jc6 {
    boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

    boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

    int getCodecCount();

    MediaCodecInfo getCodecInfoAt(int i2);

    boolean secureDecodersExplicit();
}
