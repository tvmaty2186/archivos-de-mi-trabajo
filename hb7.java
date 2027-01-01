package defpackage;

import com.tapjoy.c0;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMVideoMeasurer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hb7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hb7(Object obj, float f, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                OMVideoMeasurer.onMediaVolumeChanged$lambda$15((OMVideoMeasurer) obj, f);
                break;
            default:
                ((c0) obj).a(f);
                break;
        }
    }
}
