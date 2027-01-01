package com.bytedance.adsdk.zb.lud;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class kgy implements dc<com.bytedance.adsdk.zb.sya.zb.xkz> {
    public static final kgy ycx = new kgy();

    private kgy() {
    }

    @Override // com.bytedance.adsdk.zb.lud.dc
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.zb.sya.zb.xkz zb(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listYcx = null;
        List<PointF> listYcx2 = null;
        List<PointF> listYcx3 = null;
        boolean zNextBoolean = false;
        while (true) {
            if (!jsonReader.hasNext()) {
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listYcx2 = uh.ycx(jsonReader, f);
                    break;
                case "o":
                    listYcx3 = uh.ycx(jsonReader, f);
                    break;
                case "v":
                    listYcx = uh.ycx(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listYcx == null || listYcx2 == null || listYcx3 == null) {
            zg0.p("Shape data was missing information.");
            return null;
        }
        if (listYcx.isEmpty()) {
            return new com.bytedance.adsdk.zb.sya.zb.xkz(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listYcx.size();
        PointF pointF = listYcx.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 1; i2 < size; i2++) {
            PointF pointF2 = listYcx.get(i2);
            int i3 = i2 - 1;
            arrayList.add(new com.bytedance.adsdk.zb.sya.ycx(com.bytedance.adsdk.zb.lt.lud.ycx(listYcx.get(i3), listYcx3.get(i3)), com.bytedance.adsdk.zb.lt.lud.ycx(pointF2, listYcx2.get(i2)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listYcx.get(0);
            int i4 = size - 1;
            arrayList.add(new com.bytedance.adsdk.zb.sya.ycx(com.bytedance.adsdk.zb.lt.lud.ycx(listYcx.get(i4), listYcx3.get(i4)), com.bytedance.adsdk.zb.lt.lud.ycx(pointF3, listYcx2.get(0)), pointF3));
        }
        return new com.bytedance.adsdk.zb.sya.zb.xkz(pointF, zNextBoolean, arrayList);
    }
}
