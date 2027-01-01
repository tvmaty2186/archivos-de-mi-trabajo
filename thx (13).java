package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class thx {
    public static <T> List<com.bytedance.adsdk.zb.ul.ycx<T>> ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar, float f, dc<T> dcVar, boolean z) throws IOException {
        JsonReader jsonReader2;
        com.bytedance.adsdk.zb.ul ulVar2;
        float f2;
        dc<T> dcVar2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            ulVar.ycx("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    com.bytedance.adsdk.zb.ul ulVar3 = ulVar;
                    float f3 = f;
                    dc<T> dcVar3 = dcVar;
                    boolean z3 = z;
                    com.bytedance.adsdk.zb.ul.ycx ycxVarYcx = htf.ycx(jsonReader3, ulVar3, f3, dcVar3, false, z3);
                    jsonReader2 = jsonReader3;
                    ulVar2 = ulVar3;
                    f2 = f3;
                    dcVar2 = dcVar3;
                    z2 = z3;
                    arrayList.add(ycxVarYcx);
                } else {
                    jsonReader2 = jsonReader;
                    ulVar2 = ulVar;
                    f2 = f;
                    dcVar2 = dcVar;
                    z2 = z;
                    while (jsonReader2.hasNext()) {
                        arrayList.add(htf.ycx(jsonReader2, ulVar2, f2, dcVar2, true, z2));
                    }
                }
                jsonReader2.endArray();
                jsonReader = jsonReader2;
                ulVar = ulVar2;
                f = f2;
                dcVar = dcVar2;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(htf.ycx(jsonReader4, ulVar, f, dcVar, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.endObject();
        ycx(arrayList);
        return arrayList;
    }

    public static <T> void ycx(List<? extends com.bytedance.adsdk.zb.ul.ycx<T>> list) {
        int i2;
        T t;
        int size = list.size();
        int i3 = 0;
        while (true) {
            i2 = size - 1;
            if (i3 >= i2) {
                break;
            }
            com.bytedance.adsdk.zb.ul.ycx<T> ycxVar = list.get(i3);
            i3++;
            com.bytedance.adsdk.zb.ul.ycx<T> ycxVar2 = list.get(i3);
            ycxVar.ul = Float.valueOf(ycxVar2.lt);
            if (ycxVar.zb == null && (t = ycxVar2.ycx) != null) {
                ycxVar.zb = t;
                if (ycxVar instanceof com.bytedance.adsdk.zb.ycx.zb.jw) {
                    ((com.bytedance.adsdk.zb.ycx.zb.jw) ycxVar).ycx();
                }
            }
        }
        com.bytedance.adsdk.zb.ul.ycx<T> ycxVar3 = list.get(i2);
        if ((ycxVar3.ycx == null || ycxVar3.zb == null) && list.size() > 1) {
            list.remove(ycxVar3);
        }
    }
}
