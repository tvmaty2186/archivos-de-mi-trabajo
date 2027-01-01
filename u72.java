package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u72 implements l2a {
    public final /* synthetic */ int a;

    @Override // defpackage.l2a
    public final Object get() {
        int i2;
        switch (this.a) {
            case 0:
                int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                if (iMin < 16777216) {
                    i2 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i2 = iMin < 33554432 ? 2097152 : 4194304;
                }
                return new sg6(i2, Integer.MAX_VALUE, i2, i2 / 8);
            case 1:
                return Boolean.FALSE;
            case 2:
                return Boolean.TRUE;
            default:
                return Boolean.FALSE;
        }
    }
}
