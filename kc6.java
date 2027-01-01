package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kc6 implements ic6, jc6 {
    public final /* synthetic */ int a = 1;
    public final int b;
    public MediaCodecInfo[] c;

    public kc6(boolean z, boolean z2, boolean z3) {
        this.b = (z || z2 || z3) ? 1 : 0;
    }

    @Override // defpackage.ic6
    public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        switch (this.a) {
            case 0:
                break;
        }
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // defpackage.ic6
    public final boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        switch (this.a) {
            case 0:
                break;
        }
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // defpackage.ic6
    public final int getCodecCount() {
        switch (this.a) {
            case 0:
                if (this.c == null) {
                    this.c = new MediaCodecList(this.b).getCodecInfos();
                }
                break;
            default:
                if (this.c == null) {
                    this.c = new MediaCodecList(this.b).getCodecInfos();
                }
                break;
        }
        return this.c.length;
    }

    @Override // defpackage.ic6
    public final MediaCodecInfo getCodecInfoAt(int i2) {
        switch (this.a) {
            case 0:
                if (this.c == null) {
                    this.c = new MediaCodecList(this.b).getCodecInfos();
                }
                break;
            default:
                if (this.c == null) {
                    this.c = new MediaCodecList(this.b).getCodecInfos();
                }
                break;
        }
        return this.c[i2];
    }

    @Override // defpackage.ic6
    public final boolean secureDecodersExplicit() {
        switch (this.a) {
        }
        return true;
    }

    public kc6(boolean z, boolean z2) {
        this.b = (z || z2) ? 1 : 0;
    }
}
