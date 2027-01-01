package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class oby {
    public static com.bytedance.adsdk.zb.sya.zb.pmi ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        int i2;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        com.bytedance.adsdk.zb.sya.ycx.dj djVar = null;
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar = null;
        com.bytedance.adsdk.zb.sya.ycx.ycx ycxVarUl = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx = null;
        com.bytedance.adsdk.zb.sya.zb.pmi.ycx ycxVar = null;
        com.bytedance.adsdk.zb.sya.zb.pmi.zb zbVar2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            int i3 = 1;
            switch (strNextName) {
                case "c":
                    ycxVarUl = dj.ul(jsonReader, ulVar);
                    continue;
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.getClass();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                zbVarYcx2 = dj.ycx(jsonReader, ulVar);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.getClass();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                i2 = 1;
                                ulVar.ycx(true);
                                arrayList.add(zbVarYcx2);
                                i3 = i2;
                                break;
                            case "o":
                                zbVar = zbVarYcx2;
                                i3 = 1;
                                break;
                            default:
                                i2 = 1;
                                i3 = i2;
                                break;
                        }
                    }
                    int i4 = i3;
                    jsonReader.endArray();
                    if (arrayList.size() != i4) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                case "o":
                    djVar = dj.zb(jsonReader, ulVar);
                    continue;
                    break;
                case "w":
                    zbVarYcx = dj.ycx(jsonReader, ulVar);
                    continue;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "lc":
                    ycxVar = com.bytedance.adsdk.zb.sya.zb.pmi.ycx.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "lj":
                    zbVar2 = com.bytedance.adsdk.zb.sya.zb.pmi.zb.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (djVar == null) {
            djVar = new com.bytedance.adsdk.zb.sya.ycx.dj(Collections.singletonList(new com.bytedance.adsdk.zb.ul.ycx(100)));
        }
        return new com.bytedance.adsdk.zb.sya.zb.pmi(strNextString, zbVar, arrayList, ycxVarUl, djVar, zbVarYcx, ycxVar, zbVar2, fNextDouble, zNextBoolean);
    }
}
