package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import defpackage.my5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzvz {
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            int iZzc = zzc(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(i2, i3, (int) d));
            boolean z = true;
            if (iZzc == 1 && zzwa.zza == null) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 37) {
                    z = false;
                } else {
                    int iZzb = zzb(true);
                    if (i4 < 35 ? !(zzb(false) != 2 || iZzb == 1) : iZzb != 1) {
                        z = false;
                    }
                }
                zzwa.zza = Boolean.valueOf(z);
                if (zzwa.zza.booleanValue()) {
                }
            }
            return iZzc;
        }
        return 0;
    }

    private static int zzb(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            zzt zztVar = new zzt();
            zztVar.zzo("video/avc");
            zzv zzvVarZzQ = zztVar.zzQ();
            if (zzvVarZzQ.zzp != null) {
                List listZzc = zzwp.zzc(zzwh.zzb, zzvVarZzQ, z, false);
                for (int i2 = 0; i2 < listZzc.size(); i2++) {
                    if (((zzvy) listZzc.get(i2)).zzd != null && (videoCapabilities = ((zzvy) listZzc.get(i2)).zzd.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        return zzc(supportedPerformancePoints, new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60));
                    }
                }
            }
        } catch (zzwj unused) {
        }
        return 0;
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (my5.f(list.get(i2)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
