package com.bytedance.adsdk.zb.lud;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class av {
    public static com.bytedance.adsdk.zb.sya.zb.jc ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar, int i2) throws IOException {
        boolean zNextBoolean = false;
        boolean z = i2 == 3;
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.zb.jc.ycx ycxVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> ryVarZb = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx2 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx3 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx4 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx5 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx6 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "p":
                    ryVarZb = ycx.zb(jsonReader, ulVar);
                    break;
                case "r":
                    zbVarYcx2 = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    zbVarYcx3 = dj.ycx(jsonReader, ulVar);
                    break;
                case "is":
                    zbVarYcx5 = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    zbVarYcx4 = dj.ycx(jsonReader, ulVar);
                    break;
                case "os":
                    zbVarYcx6 = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "pt":
                    zbVarYcx = dj.ycx(jsonReader, ulVar, false);
                    break;
                case "sy":
                    ycxVarYcx = com.bytedance.adsdk.zb.sya.zb.jc.ycx.ycx(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.zb.sya.zb.jc(strNextString, ycxVarYcx, zbVarYcx, ryVarZb, zbVarYcx2, zbVarYcx3, zbVarYcx4, zbVarYcx5, zbVarYcx6, zNextBoolean, z);
    }
}
