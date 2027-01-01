package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vx {
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public static JSONObject a(List list, dt8 dt8Var, String str) throws JSONException {
        Object objH;
        int i2;
        String str2;
        JSONArray jSONArray;
        Iterator it;
        int i3;
        String str3;
        Map mapD;
        int iS;
        String str4;
        String strSubstring;
        String str5 = C.UTF8_NAME;
        String str6 = " ";
        dt8Var.getClass();
        str.getClass();
        yi5 yi5Var = (yi5) CollectionsKt.P(list);
        String str7 = yi5Var.f;
        String str8 = "1.0.0";
        if (str7 == null) {
            str7 = "1.0.0";
        } else {
            if (StringsKt.V(str7)) {
                str7 = null;
            }
            if (str7 == null) {
                str7 = "1.0.0";
            }
        }
        String str9 = yi5Var.g;
        if (str9 == null || StringsKt.V(str9)) {
            str9 = null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = new JSONObject().put("id", str9 == null ? "react-native@".concat(str7) : str9);
        String str10 = dt8Var.c;
        String str11 = dt8Var.a;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("env", str10);
        String str12 = "version";
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("version", str7).put("type", "reactnative");
        if (str9 != null) {
            jSONObjectPut3.put("name", str9);
        }
        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObjectPut3);
        jSONObject.put("user", new JSONObject().put("id", dt8Var.b));
        jSONObject.put("session", new JSONObject().put("id", str11));
        JSONObject jSONObject2 = new JSONObject();
        Lazy lazy = qh2.a;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(r32.v()));
            while (true) {
                i3 = i2;
                Iterator it2 = it;
                str3 = str8;
                if (!it.hasNext()) {
                    break;
                }
                yi5 yi5Var2 = (yi5) it2.next();
                JSONObject jSONObject3 = new JSONObject();
                String str13 = str12;
                String str14 = str5;
                String str15 = str6;
                jSONObject3.put("timestamp", yi5Var2.f4636i);
                StringBuilder sb = new StringBuilder(16);
                int i4 = 0;
                for (int i5 = 16; i4 < i5; i5 = 16) {
                    sb.append("0123456789abcdef".charAt(Random.Default.nextInt(i5)));
                    i4++;
                }
                jSONObject3.put("event_id", do3.j("00-", str11, "-", sb.toString()));
                jSONObject3.put("times", yi5Var2.j);
                jSONObject3.put("event_type", "exception");
                jSONObject3.put("source", yi5Var2.d);
                jSONObject3.put("type", "error");
                jSONObject3.put("name", yi5Var2.a);
                jSONObject3.put("message", yi5Var2.b);
                jSONObject3.put("file", "");
                jSONObject3.put("stack", yi5Var2.c);
                jSONObject3.put("line", "");
                jSONObject3.put("column", "");
                String str16 = yi5Var2.f4635h;
                if (str16 != null) {
                    if (StringsKt.V(str16)) {
                        str16 = null;
                    }
                    if (str16 != null) {
                        jSONObject3.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, new JSONObject().put("id", str16).put("name", str16));
                    }
                }
                jSONArray.put(jSONObject3);
                it = it2;
                i2 = i3;
                str8 = str3;
                str12 = str13;
                str5 = str14;
                str6 = str15;
            }
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Integer num = (Integer) objH;
        i2 = 1;
        if (num != null && num.intValue() == 1) {
            str2 = "WiFi";
        } else if (num != null && num.intValue() == 2) {
            str2 = "2G";
        } else if (num != null && num.intValue() == 3) {
            str2 = "3G";
        } else if (num != null && num.intValue() == 4) {
            str2 = "4G";
        } else {
            str2 = (num != null && num.intValue() == 5) ? "5G" : null;
        }
        if (str2 != null) {
            jSONObject2.put("model", str2);
        }
        jSONObject.put("net", jSONObject2);
        jSONArray = new JSONArray();
        it = list.iterator();
        String str17 = str5;
        String str18 = str6;
        String str19 = str12;
        jSONObject.put("events", jSONArray);
        int iS2 = StringsKt.S(str, '#', 0, 6);
        String strSubstring2 = iS2 >= 0 ? str.substring(0, iS2) : str;
        int iS3 = StringsKt.S(strSubstring2, '?', 0, 6);
        if (iS3 < 0) {
            mapD = b.d();
        } else {
            String strSubstring3 = strSubstring2.substring(iS3 + 1);
            if (strSubstring3.length() == 0) {
                mapD = b.d();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                char[] cArr = new char[i3];
                cArr[0] = '&';
                for (String str20 : StringsKt.d0(strSubstring3, cArr, 6)) {
                    if (str20.length() != 0 && (iS = StringsKt.S(str20, '=', 0, 6)) > 0) {
                        String strSubstring4 = str20.substring(0, iS);
                        String str21 = str18;
                        try {
                            str4 = str17;
                            try {
                                String strDecode = URLDecoder.decode(d.u(strSubstring4, Marker.ANY_NON_NULL_MARKER, str21, false), str4);
                                strDecode.getClass();
                                strSubstring4 = strDecode;
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            str4 = str17;
                        }
                        if (iS < str20.length() - 1) {
                            strSubstring = str20.substring(iS + 1);
                            try {
                                String strDecode2 = URLDecoder.decode(d.u(strSubstring, Marker.ANY_NON_NULL_MARKER, str21, false), str4);
                                strDecode2.getClass();
                                strSubstring = strDecode2;
                            } catch (Exception unused3) {
                            }
                        } else {
                            strSubstring = "";
                        }
                        linkedHashMap.put(strSubstring4, strSubstring);
                        str17 = str4;
                        str18 = str21;
                    }
                }
                mapD = linkedHashMap;
            }
        }
        for (Map.Entry entry : mapD.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        jSONObject.put("_retry", 0);
        jSONObject.put("_v", "cmsrn-js-error@1.0.0");
        Lazy lazy2 = qh2.a;
        Object objPut = new JSONObject().put("type", (String) qh2.d.getValue()).put("brand", (String) qh2.b.getValue()).put("model", (String) qh2.c.getValue()).put("name", (String) qh2.e.getValue());
        objPut.getClass();
        jSONObject.put("device", objPut);
        String str22 = (String) qh2.g.getValue();
        String str23 = !StringsKt.V(str22) ? str22 : null;
        String str24 = str23 == null ? str3 : str23;
        String str25 = (String) qh2.f.getValue();
        Object objPut2 = new JSONObject().put("type", "Android").put(str19, (String) qh2.a.getValue()).put("container", str25 != null ? "cmsrn-".concat(str25) : "cmsrn").put("container_version", str24 + "-" + ((String) qh2.f3965h.getValue()));
        objPut2.getClass();
        jSONObject.put("os", objPut2);
        return jSONObject;
    }
}
