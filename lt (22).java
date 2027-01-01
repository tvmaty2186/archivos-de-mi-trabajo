package com.bytedance.sdk.openadsdk.dj;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends ycx {
    public static final SimpleDateFormat sya = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public lt(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.dj.ycx
    public JSONObject dj() {
        return this.zb;
    }
}
