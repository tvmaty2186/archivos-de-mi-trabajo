package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class wie {
    /* JADX WARN: Code duplicated, block: B:54:0x00dd A[PHI: r17
      0x00dd: PHI (r17v12 int) = 
      (r17v1 int)
      (r17v2 int)
      (r17v3 int)
      (r17v4 int)
      (r17v5 int)
      (r17v6 int)
      (r17v7 int)
      (r17v8 int)
      (r17v9 int)
      (r17v10 int)
      (r17v11 int)
      (r17v13 int)
     binds: [B:53:0x00db, B:49:0x00cf, B:45:0x00c2, B:41:0x00b7, B:37:0x00ac, B:33:0x009f, B:29:0x0092, B:25:0x0085, B:21:0x0075, B:17:0x0065, B:13:0x0055, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    public static com.bytedance.adsdk.zb.sya.zb.lt ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        int i2;
        byte b;
        com.bytedance.adsdk.zb.sya.ycx.sya syaVar;
        com.bytedance.adsdk.zb.sya.ycx.lt ltVar;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.bytedance.adsdk.zb.sya.zb.ul ulVar2 = null;
        com.bytedance.adsdk.zb.sya.ycx.sya syaVarYcx = null;
        com.bytedance.adsdk.zb.sya.ycx.lt ltVarSya = null;
        com.bytedance.adsdk.zb.sya.ycx.lt ltVarSya2 = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx = null;
        com.bytedance.adsdk.zb.sya.zb.pmi.ycx ycxVar = null;
        com.bytedance.adsdk.zb.sya.zb.pmi.zb zbVar = null;
        com.bytedance.adsdk.zb.sya.ycx.zb zbVar2 = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.zb.sya.ycx.dj djVarZb = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            String str = strNextString;
            com.bytedance.adsdk.zb.sya.ycx.dj djVar = djVarZb;
            com.bytedance.adsdk.zb.sya.zb.ul ulVar3 = ulVar2;
            switch (strNextName.hashCode()) {
                case 100:
                    i2 = 1;
                    if (!strNextName.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 101:
                    i2 = 1;
                    if (!strNextName.equals("e")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 103:
                    i2 = 1;
                    if (!strNextName.equals("g")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 111:
                    i2 = 1;
                    if (!strNextName.equals("o")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 115:
                    i2 = 1;
                    if (!strNextName.equals("s")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case GZIP_ENCODE_ERROR_VALUE:
                    i2 = 1;
                    if (!strNextName.equals("t")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case JSON_ENCODE_ERROR_VALUE:
                    i2 = 1;
                    if (!strNextName.equals("w")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case 3324:
                    i2 = 1;
                    if (!strNextName.equals("hd")) {
                        b = -1;
                    } else {
                        b = 7;
                    }
                    break;
                case 3447:
                    i2 = 1;
                    if (!strNextName.equals("lc")) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case 3454:
                    i2 = 1;
                    if (!strNextName.equals("lj")) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case 3487:
                    i2 = 1;
                    if (!strNextName.equals("ml")) {
                        b = -1;
                    } else {
                        b = 10;
                    }
                    break;
                case 3519:
                    i2 = 1;
                    if (!strNextName.equals("nm")) {
                        b = -1;
                    } else {
                        b = 11;
                    }
                    break;
                default:
                    b = -1;
                    i2 = 1;
                    break;
            }
            switch (b) {
                case 0:
                    jsonReader = jsonReader;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.bytedance.adsdk.zb.sya.ycx.zb zbVarYcx2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.zb.sya.ycx.sya syaVar2 = syaVarYcx;
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.getClass();
                            com.bytedance.adsdk.zb.sya.ycx.lt ltVar2 = ltVarSya;
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                zbVarYcx2 = dj.ycx(jsonReader, ulVar);
                            } else {
                                jsonReader.skipValue();
                            }
                            syaVarYcx = syaVar2;
                            ltVarSya = ltVar2;
                        }
                        syaVarYcx = syaVarYcx;
                        ltVarSya = ltVarSya;
                        jsonReader.endObject();
                        if (strNextString2.equals("o")) {
                            zbVar2 = zbVarYcx2;
                        } else if (strNextString2.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) || strNextString2.equals("g")) {
                            ulVar.ycx(true);
                            arrayList.add(zbVarYcx2);
                        }
                    }
                    syaVar = syaVarYcx;
                    ltVar = ltVarSya;
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    strNextString = str;
                    djVarZb = djVar;
                    syaVarYcx = syaVar;
                    ulVar2 = ulVar3;
                    ltVarSya = ltVar;
                    break;
                case 1:
                    ltVarSya2 = dj.sya(jsonReader, ulVar);
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 2:
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals(CampaignEx.JSON_KEY_AD_K)) {
                            syaVarYcx = dj.ycx(jsonReader, ulVar, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 3:
                    djVarZb = dj.zb(jsonReader, ulVar);
                    strNextString = str;
                    ulVar2 = ulVar3;
                    break;
                case 4:
                    ltVarSya = dj.sya(jsonReader, ulVar);
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 5:
                    ulVar2 = jsonReader.nextInt() == i2 ? com.bytedance.adsdk.zb.sya.zb.ul.LINEAR : com.bytedance.adsdk.zb.sya.zb.ul.RADIAL;
                    strNextString = str;
                    djVarZb = djVar;
                    break;
                case 6:
                    zbVarYcx = dj.ycx(jsonReader, ulVar);
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 8:
                    ycxVar = com.bytedance.adsdk.zb.sya.zb.pmi.ycx.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 9:
                    zbVar = com.bytedance.adsdk.zb.sya.zb.pmi.zb.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 10:
                    fNextDouble = (float) jsonReader.nextDouble();
                    strNextString = str;
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                case 11:
                    strNextString = jsonReader.nextString();
                    djVarZb = djVar;
                    ulVar2 = ulVar3;
                    break;
                default:
                    jsonReader.skipValue();
                    syaVar = syaVarYcx;
                    ltVar = ltVarSya;
                    strNextString = str;
                    djVarZb = djVar;
                    syaVarYcx = syaVar;
                    ulVar2 = ulVar3;
                    ltVarSya = ltVar;
                    break;
            }
        }
        com.bytedance.adsdk.zb.sya.ycx.dj djVar2 = djVarZb;
        return new com.bytedance.adsdk.zb.sya.zb.lt(strNextString, ulVar2, syaVarYcx, djVar2 == null ? new com.bytedance.adsdk.zb.sya.ycx.dj(Collections.singletonList(new com.bytedance.adsdk.zb.ul.ycx(100))) : djVar2, ltVarSya, ltVarSya2, zbVarYcx, ycxVar, zbVar, fNextDouble, arrayList, zbVar2, zNextBoolean);
    }
}
