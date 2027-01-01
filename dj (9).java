package com.bytedance.sdk.openadsdk.tn;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum dj {
    UTF8(26, C.UTF8_NAME);

    private final int[] dj;
    private final String[] lud;
    private static final Map<Integer, dj> zb = new HashMap();
    private static final Map<String, dj> sya = new HashMap();

    static {
        for (dj djVar : values()) {
            if (Charset.isSupported(djVar.name())) {
                for (int i2 : djVar.dj) {
                    zb.put(Integer.valueOf(i2), djVar);
                }
                sya.put(djVar.name(), djVar);
                for (String str : djVar.lud) {
                    sya.put(str, djVar);
                }
            }
        }
    }

    dj(int i2, String... strArr) {
        this.dj = new int[]{i2};
        this.lud = strArr;
    }

    public static dj ycx(Charset charset) {
        return sya.get(charset.name());
    }

    public int ycx() {
        return this.dj[0];
    }
}
