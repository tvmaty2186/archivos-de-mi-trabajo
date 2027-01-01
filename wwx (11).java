package com.bytedance.adsdk.ycx;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wwx {
    public static xkz ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "toNumber":
                return new uh();
            case "toString":
                return new htf();
            case "formatDecimal":
                return new jw();
            case "modArray":
                return new syc();
            case "find":
                return new ul();
            case "join":
                return new ry();
            case "size":
                return new dy();
            case "includes":
                return new jc();
            case "chunk":
                return new ycx();
            case "exist":
                return new lt();
            case "slice":
                return new wie();
            case "split":
                return new pmi();
            case "decodeUrl":
                return new sya();
            case "formatCurrency":
                return new fby();
            case "translate":
                return new thx();
            case "compactFormatCurrency":
                return new zb();
            case "encodeUrl":
                return new lud();
            case "isDigit":
                return new ea();
            case "isEmpty":
                return new ok();
            default:
                return null;
        }
    }

    public static Object ycx(com.bytedance.adsdk.ycx.zb.ycx.ycx ycxVar) {
        xkz xkzVarYcx;
        if (ycxVar == null || (xkzVarYcx = ycx(ycxVar.ycx())) == null) {
            return null;
        }
        return xkzVarYcx.ycx(null, ycxVar.zb());
    }
}
