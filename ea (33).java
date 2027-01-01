package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ea {
    private com.bytedance.adsdk.zb.sya.ycx.zb dj;
    private com.bytedance.adsdk.zb.sya.ycx.zb lud;
    private com.bytedance.adsdk.zb.sya.ycx.zb sya;
    private com.bytedance.adsdk.zb.sya.ycx.ycx ycx;
    private com.bytedance.adsdk.zb.sya.ycx.zb zb;

    private void zb(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("v")) {
                strNextString.getClass();
                switch (strNextString) {
                    case "Distance":
                        this.dj = dj.ycx(jsonReader, ulVar);
                        break;
                    case "Opacity":
                        this.zb = dj.ycx(jsonReader, ulVar, false);
                        break;
                    case "Direction":
                        this.sya = dj.ycx(jsonReader, ulVar, false);
                        break;
                    case "Shadow Color":
                        this.ycx = dj.ul(jsonReader, ulVar);
                        break;
                    case "Softness":
                        this.lud = dj.ycx(jsonReader, ulVar);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    public jc ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar2;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar3;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    zb(jsonReader, ulVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        com.bytedance.adsdk.zb.sya.ycx.ycx ycxVar = this.ycx;
        if (ycxVar == null || (zbVar = this.zb) == null || (zbVar2 = this.sya) == null || (zbVar3 = this.dj) == null || (zbVar4 = this.lud) == null) {
            return null;
        }
        return new jc(ycxVar, zbVar, zbVar2, zbVar3, zbVar4);
    }
}
