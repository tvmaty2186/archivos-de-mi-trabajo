package com.cicada.player.utils.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Range;
import com.cicada.player.utils.Logger;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import defpackage.js1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MediaCodecUtils {
    private static final String TAG = "MediaCodecUtils";
    private static List<MediaCodecInfo> allDecoders;

    public static synchronized List<MediaCodecInfo> getCodecInfos(String str, boolean z, MediaFormat mediaFormat) {
        ArrayList arrayList;
        try {
            if (allDecoders == null) {
                allDecoders = getDeviceDecodecs();
            }
            arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : allDecoders) {
                String codecMimeType = getCodecMimeType(mediaCodecInfo, str);
                if (codecMimeType != null) {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(codecMimeType);
                    if (isSecureSupport(z, capabilitiesForType, codecMimeType) && isFormatSupport(mediaFormat, capabilitiesForType, codecMimeType)) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    private static String getCodecMimeType(MediaCodecInfo mediaCodecInfo, String str) {
        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
            if (str2.equalsIgnoreCase(str)) {
                return str2;
            }
        }
        return null;
    }

    private static List<MediaCodecInfo> getDeviceDecodecs() {
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder()) {
                arrayList.add(mediaCodecInfo);
            }
        }
        return arrayList;
    }

    private static int getFormatInteger(MediaFormat mediaFormat, String str, int i2) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i2;
    }

    public static synchronized boolean isDolbyAudioSupport() {
        boolean z;
        String str;
        try {
            Logger.i(TAG, "isDolbyAudioSupport begin");
            boolean z2 = false;
            try {
                if (allDecoders == null) {
                    allDecoders = getDeviceDecodecs();
                }
                z = false;
                for (MediaCodecInfo mediaCodecInfo : allDecoders) {
                    try {
                        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                            String str3 = TAG;
                            Logger.i(str3, "decoder mime:" + str2 + ", name:" + mediaCodecInfo.getName());
                            if (!str2.equals("audio/ac4") && str2.equals(MimeTypes.AUDIO_E_AC3)) {
                                if (mediaCodecInfo.getCapabilitiesForType(str2) != null) {
                                    MediaCodecInfo.AudioCapabilities audioCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getAudioCapabilities();
                                    int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
                                    if (supportedSampleRates != null) {
                                        String str4 = new String("");
                                        for (int i2 : supportedSampleRates) {
                                            str4 = (str4 + String.valueOf(i2)) + ", ";
                                        }
                                        Logger.i(TAG, "find dolby decodeer, cap:" + audioCapabilities.getMaxInputChannelCount() + "," + str4);
                                        z = true;
                                    } else {
                                        str = "decoder mime:audio/eac3 getAudioCapabilities is null";
                                    }
                                } else {
                                    str = "decoder mime:audio/eac3 getCapabilitiesForType is null";
                                }
                                Logger.e(str3, str);
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        z2 = z;
                        Logger.e(TAG, "found exception: " + e.getMessage());
                        z = z2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    private static boolean isFormatSupport(MediaFormat mediaFormat, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean zStartsWith = str.startsWith("video");
        boolean zStartsWith2 = str.startsWith("audio");
        boolean z = false;
        if (!zStartsWith) {
            if (!zStartsWith2) {
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                Logger.e(TAG, "audio format not support! audioCapabilities == null");
                return false;
            }
            int formatInteger = getFormatInteger(mediaFormat, "sample-rate", -1);
            int formatInteger2 = getFormatInteger(mediaFormat, "channel-count", -1);
            boolean z2 = formatInteger == -1 || audioCapabilities.isSampleRateSupported(formatInteger);
            int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
            boolean z3 = z2 && (formatInteger2 == -1 || maxInputChannelCount >= formatInteger2);
            if (!z3) {
                String str2 = TAG;
                StringBuilder sbM = js1.m(formatInteger, "audio format not support! sampleRate=", ", supportedSampleRates=");
                sbM.append(Arrays.toString(audioCapabilities.getSupportedSampleRates()));
                sbM.append(", channelCount=");
                sbM.append(formatInteger2);
                sbM.append(", maxInputChannelCount=");
                sbM.append(maxInputChannelCount);
                Logger.e(str2, sbM.toString());
            }
            return z3;
        }
        int formatInteger3 = getFormatInteger(mediaFormat, TJAdUnitConstants.String.WIDTH, -1);
        int formatInteger4 = getFormatInteger(mediaFormat, TJAdUnitConstants.String.HEIGHT, -1);
        if (formatInteger3 <= 0 || formatInteger4 <= 0) {
            return true;
        }
        int iMax = Math.max(formatInteger3, formatInteger4);
        int iMin = Math.min(formatInteger3, formatInteger4);
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            Logger.e(TAG, "video format not support! videoCapabilities == null");
            return false;
        }
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        boolean zContains = supportedWidths.contains(Integer.valueOf(iMax));
        boolean zContains2 = supportedHeights.contains(Integer.valueOf(iMin));
        if (zContains && zContains2) {
            z = true;
        }
        if (!z) {
            String str3 = TAG;
            StringBuilder sbM2 = js1.m(iMax, "video format not support! width[", "] not in widthRange [");
            sbM2.append(supportedWidths.getLower());
            sbM2.append(", ");
            sbM2.append(supportedWidths.getUpper());
            sbM2.append("] or height[");
            sbM2.append(iMin);
            sbM2.append("] not in heightRange[");
            sbM2.append(supportedHeights.getLower());
            sbM2.append(", ");
            sbM2.append(supportedHeights.getUpper());
            sbM2.append("]");
            Logger.e(str3, sbM2.toString());
        }
        if (z) {
            return z;
        }
        Logger.w(TAG, "Still mark isFormatSupported = true, as some devices claim not support but can run actually");
        return true;
    }

    private static boolean isSecureSupport(boolean z, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("secure-playback");
        boolean zIsFeatureRequired = codecCapabilities.isFeatureRequired("secure-playback");
        if (z || !zIsFeatureRequired) {
            return !z || zIsFeatureSupported;
        }
        return false;
    }
}
