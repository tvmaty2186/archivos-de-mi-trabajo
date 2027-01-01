package com.bykv.vk.openvk.ycx.ycx.ycx.ul;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class dj {
    public static int ycx(File file) throws Throwable {
        Throwable th;
        if (file == null || !file.exists()) {
            return -1;
        }
        long length = file.length();
        long j = 0;
        if (length <= 0) {
            return -1;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                int i2 = 8;
                try {
                    byte[] bArr = new byte[8];
                    long j2 = 0;
                    while (fileInputStream2.read(bArr) == i2) {
                        int i3 = i2;
                        long j3 = j;
                        long j4 = ((((long) bArr[1]) & 255) << 16) | ((((long) bArr[0]) & 255) << 24) | ((((long) bArr[2]) & 255) << i3) | (((long) bArr[3]) & 255);
                        if (bArr[4] != 109 || bArr[5] != 111 || bArr[6] != 111 || bArr[7] != 118) {
                            long j5 = j4 - 8;
                            if (j5 > j3 && fileInputStream2.skip(j5) < j5) {
                                break;
                            }
                            j2 += j4;
                            i2 = i3;
                            j = j3;
                        } else {
                            break;
                        }
                    }
                    int i4 = (int) ((j2 * 100.0f) / length);
                    try {
                        fileInputStream2.close();
                        return i4;
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
                        return i4;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 139);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e3) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
                        }
                    }
                    return -1;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Exception e4) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoT86MT/pSgweCJ0PeIoYKqGDIjg==", 148);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    private static String ycx(int i2) {
        for (Field field : MediaCodecInfo.CodecProfileLevel.class.getFields()) {
            String name = field.getName();
            if (field.getType() == Integer.TYPE && name.contains("HEVC")) {
                try {
                    if (field.getInt(null) == i2) {
                        return name;
                    }
                } catch (IllegalAccessException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5vSaKSuuFXNJRohCtLQ==", 83);
                }
            }
        }
        return String.valueOf(i2);
    }

    public static JSONArray ycx() {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        HashSet hashSet = new HashSet();
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder() && (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias())) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if (str.equals("video/hevc") && (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/hevc")) != null) {
                        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                            hashSet.add(ycx(codecProfileLevel.level));
                        }
                    }
                }
            }
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray;
    }

    public static int ycx(String str) {
        MediaExtractor mediaExtractor = null;
        try {
            MediaExtractor mediaExtractor2 = new MediaExtractor();
            try {
                mediaExtractor2.setDataSource(str);
                int trackCount = mediaExtractor2.getTrackCount();
                for (int i2 = 0; i2 < trackCount; i2++) {
                    MediaFormat trackFormat = mediaExtractor2.getTrackFormat(i2);
                    String string = trackFormat.getString("mime");
                    if (string != null && ("video/avc".equals(string) || "video/hevc".equals(string))) {
                        if (trackFormat.containsKey(AppLovinEventTypes.USER_COMPLETED_LEVEL)) {
                            int integer = trackFormat.getInteger(AppLovinEventTypes.USER_COMPLETED_LEVEL);
                            mediaExtractor2.release();
                            return integer;
                        }
                    }
                }
                mediaExtractor2.release();
                return -1;
            } catch (Throwable th) {
                th = th;
                mediaExtractor = mediaExtractor2;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "becpkAyYbMSPTtJomBis", "XOs5uDPoRcKWT9s=", 179);
                if (mediaExtractor == null) {
                    return -1;
                }
                mediaExtractor.release();
                return -1;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
