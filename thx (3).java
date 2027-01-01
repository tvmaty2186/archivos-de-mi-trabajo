package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import defpackage.zg0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class thx {
    private static final Map<Integer, ycx<?, ?>> ycx = new ConcurrentHashMap();

    public static ycx<?, ?> ycx(Context context, int i2) {
        ycx<?, ?> ycxVarZb;
        Map<Integer, ycx<?, ?>> map = ycx;
        ycx<?, ?> ycxVar = map.get(Integer.valueOf(i2));
        if (ycxVar != null) {
            return ycxVar;
        }
        synchronized (thx.class) {
            try {
                ycxVarZb = map.get(Integer.valueOf(i2));
                if (ycxVarZb == null) {
                    ycxVarZb = zb(context, i2);
                    map.put(Integer.valueOf(i2), ycxVarZb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ycxVarZb;
    }

    private static ycx<?, ?> zb(Context context, int i2) {
        if (i2 == 7) {
            return new pmi(context);
        }
        if (i2 == 8) {
            return new ul(context);
        }
        zg0.p("Unsupported ad type: ".concat(String.valueOf(i2)));
        return null;
    }
}
