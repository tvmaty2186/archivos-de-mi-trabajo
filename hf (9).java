package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class hf {
    public static com.bytedance.adsdk.zb.ycx.zb.jw ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        return new com.bytedance.adsdk.zb.ycx.zb.jw(ulVar, htf.ycx(jsonReader, ulVar, com.bytedance.adsdk.zb.lt.lt.ycx(), tru.ycx, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
