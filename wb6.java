package defpackage;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wb6 {
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
            return 0;
        }
        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i2, i3, (int) d);
        for (int i4 = 0; i4 < supportedPerformancePoints.size(); i4++) {
            if (my5.f(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
