package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class dv {
    public static com.bytedance.adsdk.zb.sya.zb.fby ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.zb.sya.zb.fby.ycx ycxVar = null;
        com.bytedance.adsdk.zb.sya.ycx.fby fbyVarLud = null;
        com.bytedance.adsdk.zb.sya.ycx.dj djVarZb = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "o":
                    djVarZb = dj.zb(jsonReader, ulVar);
                    break;
                case "pt":
                    fbyVarLud = dj.lud(jsonReader, ulVar);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.getClass();
                    switch (strNextString) {
                        case "a":
                            ycxVar = com.bytedance.adsdk.zb.sya.zb.fby.ycx.MASK_MODE_ADD;
                            break;
                        case "i":
                            ulVar.ycx("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            ycxVar = com.bytedance.adsdk.zb.sya.zb.fby.ycx.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            ycxVar = com.bytedance.adsdk.zb.sya.zb.fby.ycx.MASK_MODE_NONE;
                            break;
                        case "s":
                            ycxVar = com.bytedance.adsdk.zb.sya.zb.fby.ycx.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            ycxVar = com.bytedance.adsdk.zb.sya.zb.fby.ycx.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.zb.sya.zb.fby(ycxVar, fbyVarLud, djVarZb, zNextBoolean);
    }
}
