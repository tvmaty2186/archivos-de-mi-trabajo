package com.bytedance.adsdk.zb.lud;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    public static com.bytedance.adsdk.zb.sya.ycx.lud ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(hf.ycx(jsonReader, ulVar));
            }
            jsonReader.endArray();
            thx.ycx(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.zb.ul.ycx(uh.zb(jsonReader, com.bytedance.adsdk.zb.lt.lt.ycx())));
        }
        return new com.bytedance.adsdk.zb.sya.ycx.lud(arrayList);
    }

    public static com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> zb(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.zb.sya.ycx.lud ludVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "k":
                    ludVarYcx = ycx(jsonReader, ulVar);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        zbVarYcx = dj.ycx(jsonReader, ulVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        zbVarYcx2 = dj.ycx(jsonReader, ulVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            ulVar.ycx("Lottie doesn't support expressions.");
        }
        return ludVarYcx != null ? ludVarYcx : new com.bytedance.adsdk.zb.sya.ycx.jw(zbVarYcx, zbVarYcx2);
    }
}
