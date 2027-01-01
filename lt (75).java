package com.bytedance.adsdk.zb.lud;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class lt {
    public static com.bytedance.adsdk.zb.sya.zb.zb ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar, int i2) throws IOException {
        boolean z = i2 == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> ryVarZb = null;
        com.bytedance.adsdk.zb.sya.ycx.lt ltVarSya = null;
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
                case "s":
                    ltVarSya = dj.sya(jsonReader, ulVar);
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
        return new com.bytedance.adsdk.zb.sya.zb.zb(strNextString, ryVarZb, ltVarSya, z, zNextBoolean);
    }
}
