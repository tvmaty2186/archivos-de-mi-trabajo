package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class oty {
    public static com.bytedance.adsdk.zb.sya.zb.jw ycx(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.zb.jw.ycx ycxVarYcx = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    ycxVarYcx = com.bytedance.adsdk.zb.sya.zb.jw.ycx.ycx(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.zb.sya.zb.jw(strNextString, ycxVarYcx, zNextBoolean);
    }
}
