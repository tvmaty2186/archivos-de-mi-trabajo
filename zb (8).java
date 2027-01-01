package com.bytedance.sdk.openadsdk.sya;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.tn;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static volatile zb ycx;
    private final tn<com.bytedance.sdk.openadsdk.dj.ycx> zb = pmi.sya();

    private zb() {
    }

    public static zb ycx() {
        if (ycx == null) {
            synchronized (zb.class) {
                try {
                    if (ycx == null) {
                        ycx = new zb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public void ycx(@NonNull String str, List<FilterWord> list, String str2) {
        ycx(str, list, null, null, str2);
    }

    public void ycx(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        this.zb.ycx(str, list, jSONObject, str2, str3);
    }
}
