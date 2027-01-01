package defpackage;

import io.bidmachine.ads.networks.adaptiverendering.measurer.OMVideoMeasurer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class gb7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ OMVideoMeasurer b;

    public /* synthetic */ gb7(OMVideoMeasurer oMVideoMeasurer, int i2) {
        this.a = i2;
        this.b = oMVideoMeasurer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        OMVideoMeasurer oMVideoMeasurer = this.b;
        switch (i2) {
            case 0:
                OMVideoMeasurer.onMediaFirstQuartile$lambda$3(oMVideoMeasurer);
                break;
            case 1:
                OMVideoMeasurer.onMediaResumed$lambda$13(oMVideoMeasurer);
                break;
            case 2:
                OMVideoMeasurer.onMediaSkipped$lambda$17(oMVideoMeasurer);
                break;
            case 3:
                OMVideoMeasurer.onMediaPaused$lambda$11(oMVideoMeasurer);
                break;
            case 4:
                OMVideoMeasurer.onMediaThirdQuartile$lambda$7(oMVideoMeasurer);
                break;
            case 5:
                OMVideoMeasurer.onMediaMidpoint$lambda$5(oMVideoMeasurer);
                break;
            default:
                OMVideoMeasurer.onMediaCompleted$lambda$9(oMVideoMeasurer);
                break;
        }
    }
}
