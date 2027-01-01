package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.tapjoy.TJDeviceNetworkKt;
import com.tiktok.util.UrlConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi {
    public static boolean dj(Context context) {
        return sya(context) == 4;
    }

    public static boolean fby(Context context) {
        if (context == null) {
            return false;
        }
        int iSya = sya(context);
        return iSya == 2 || iSya == 3 || iSya == 4 || iSya == 5 || iSya == 6;
    }

    public static boolean lt(Context context) {
        return sya(context) == 6;
    }

    public static boolean lud(Context context) {
        return sya(context) == 5;
    }

    public static int sya(Context context) {
        return hf.ycx(context, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public static String ul(Context context) {
        int iSya = sya(context);
        if (iSya == 2) {
            return "2g";
        }
        if (iSya == 3) {
            return "3g";
        }
        if (iSya == 4) {
            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
        }
        if (iSya != 5) {
            return iSya != 6 ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : "5g";
        }
        return "4g";
    }

    public static boolean ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith(UrlConst.HTTPS);
    }

    public static int zb(Context context) {
        int iSya = sya(context);
        if (iSya == 1) {
            return 0;
        }
        if (iSya == 4) {
            return 1;
        }
        if (iSya == 5) {
            return 4;
        }
        if (iSya != 6) {
            return iSya;
        }
        return 6;
    }

    public static boolean ycx(Context context) {
        return sya(context) != 0;
    }
}
