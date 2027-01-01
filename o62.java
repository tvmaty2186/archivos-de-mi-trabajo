package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o62 implements l2a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ o62(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.l2a
    public final Object get() {
        int i2;
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                int iMin = Math.min(((ActivityManager) obj).getMemoryClass() * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, Integer.MAX_VALUE);
                if (iMin < 33554432) {
                    i2 = 4194304;
                } else {
                    i2 = iMin < 67108864 ? 6291456 : iMin / 4;
                }
                return new sg6(i2, 256, Integer.MAX_VALUE, Integer.MAX_VALUE);
            default:
                Context context = ((mv2) obj).j;
                context.getClass();
                return context.getApplicationContext().getCacheDir();
        }
    }
}
