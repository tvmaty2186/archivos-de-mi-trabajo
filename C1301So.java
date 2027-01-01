package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.So, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1301So {
    public static int A00(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty() || C1303Sq.A07()) {
            return 0;
        }
        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i2, i3, (int) d);
        for (int i4 = 0; i4 < supportedPerformancePoints.size(); i4++) {
            if (supportedPerformancePoints.get(i4).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
