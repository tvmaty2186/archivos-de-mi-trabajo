package com.bytedance.adsdk.zb.lud;

import android.util.JsonReader;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.b;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class fby {
    public static com.bytedance.adsdk.zb.sya.zb.sya ycx(JsonReader jsonReader, com.bytedance.adsdk.zb.ul ulVar) throws IOException {
        com.bytedance.adsdk.zb.sya.zb.sya syaVarYcx;
        String strNextString;
        jsonReader.beginObject();
        byte b = 2;
        int iNextInt = 2;
        while (true) {
            syaVarYcx = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                if (strNextName.equals("ty")) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                b = !strNextString.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strNextString.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strNextString.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strNextString.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strNextString.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strNextString.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strNextString.equals(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT) ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strNextString.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strNextString.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strNextString.equals(b.JSON_KEY_SH) ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strNextString.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strNextString.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strNextString.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strNextString.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                syaVarYcx = lt.ycx(jsonReader, ulVar, iNextInt);
                break;
            case 1:
                syaVarYcx = ifb.ycx(jsonReader, ulVar);
                break;
            case 2:
                syaVarYcx = dy.ycx(jsonReader, ulVar);
                break;
            case 3:
                syaVarYcx = yzp.ycx(jsonReader, ulVar);
                break;
            case 4:
                syaVarYcx = wie.ycx(jsonReader, ulVar);
                break;
            case 5:
                syaVarYcx = oty.ycx(jsonReader);
                ulVar.ycx("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                syaVarYcx = rmf.ycx(jsonReader, ulVar);
                break;
            case 7:
                syaVarYcx = xz.ycx(jsonReader, ulVar);
                break;
            case 8:
                syaVarYcx = aeu.ycx(jsonReader, ulVar);
                break;
            case 9:
                syaVarYcx = dwi.ycx(jsonReader, ulVar);
                break;
            case 10:
                syaVarYcx = av.ycx(jsonReader, ulVar, iNextInt);
                break;
            case 11:
                syaVarYcx = oby.ycx(jsonReader, ulVar);
                break;
            case 12:
                syaVarYcx = nji.ycx(jsonReader, ulVar);
                break;
            case 13:
                syaVarYcx = sya.ycx(jsonReader, ulVar);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return syaVarYcx;
    }
}
