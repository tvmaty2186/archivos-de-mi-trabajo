package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class nji {
    public static com.bytedance.adsdk.zb.sya.zb.uh ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.zb.uh.ycx ycxVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx2 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    zbVarYcx2 = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "m":
                    ycxVarYcx = com.bytedance.adsdk.zb.sya.zb.uh.ycx.ycx(jsonReader.nextInt());
                    break;
                case "o":
                    zbVarYcx3 = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "s":
                    zbVarYcx = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.zb.sya.zb.uh(strNextString, ycxVarYcx, zbVarYcx, zbVarYcx2, zbVarYcx3, zNextBoolean);
    }
}
