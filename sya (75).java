package com.bytedance.sdk.openadsdk.core.xkz.sya;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.do3;
import defpackage.ij6;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static boolean dj = false;
    private static SimpleDateFormat ycx;

    @NonNull
    private final Map<zb, String> sya;

    @NonNull
    private final List<String> zb;

    public sya(@NonNull List<String> list, tn tnVar) {
        int iAn;
        this.zb = list;
        HashMap map = new HashMap();
        this.sya = map;
        map.put(zb.CACHEBUSTING, sya());
        map.put(zb.TIMESTAMP, zb());
        map.put(zb.APPBUNDLE, pmi.ycx().getPackageName());
        zb zbVar = zb.PLAYERSTATE;
        map.put(zbVar, "");
        if (tnVar != null && ((iAn = tnVar.an()) == 3 || iAn == 7 || iAn == 8)) {
            map.put(zbVar, "fullscreen");
        }
        map.put(zb.SERVERSIDE, MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }

    @NonNull
    private String sya() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String zb() {
        if (ycx == null) {
            ycx = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", Locale.getDefault());
        }
        String str = ycx.format(new Date());
        if (!dj) {
            return str;
        }
        int iHf = oby.hf();
        if (iHf >= 0) {
            return iHf < 10 ? do3.e(iHf, str, "+0") : do3.e(iHf, str, Marker.ANY_NON_NULL_MARKER);
        }
        if (iHf > -10) {
            StringBuilder sbS = ij6.s(str, "-0");
            sbS.append(-iHf);
            return sbS.toString();
        }
        return str + iHf;
    }

    @NonNull
    public List<String> ycx() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.zb) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (zb zbVar : zb.values()) {
                    String str = this.sya.get(zbVar);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = zbVar == zb.__MRC_IMPRESSION_ID__ ? strReplaceAll.replaceAll(zbVar.name(), str) : strReplaceAll.replaceAll("\\[" + zbVar.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    @NonNull
    public sya zb(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, C.UTF8_NAME);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J804lGxA==", "be8+gS69atWPYtJRnBSy", "TOc5nSKvesKUf8VU", 146);
            }
            this.sya.put(zb.ASSETURI, str);
        }
        return this;
    }

    @NonNull
    private String zb(long j) {
        return String.format(Locale.getDefault(), "%02d:%02d:%02d.%03d", Long.valueOf(j / 3600000), Long.valueOf((j / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) % 60), Long.valueOf((j / 1000) % 60), Long.valueOf(j % 1000));
    }

    @NonNull
    public sya ycx(@Nullable com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar) {
        if (ycxVar != null) {
            this.sya.put(zb.ERRORCODE, ycxVar.ycx());
        }
        return this;
    }

    @NonNull
    public sya ycx(@Nullable long j) {
        if (j >= 0) {
            String strZb = zb(j);
            if (!TextUtils.isEmpty(strZb)) {
                this.sya.put(zb.CONTENTPLAYHEAD, strZb);
            }
        }
        return this;
    }

    public sya ycx(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.sya.put(zb.__MRC_IMPRESSION_ID__, str);
        }
        return this;
    }
}
