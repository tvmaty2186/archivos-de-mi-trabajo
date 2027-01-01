package com.bytedance.sdk.openadsdk.ok.ycx;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dy extends com.bytedance.sdk.component.ycx.sya<JSONObject, JSONObject> {
    private final WeakReference<kgy> ycx;

    public dy(kgy kgyVar) {
        this.ycx = new WeakReference<>(kgyVar);
    }

    private Pair<Boolean, JSONObject> zb(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        if (!jSONObject.has("cypher") || !jSONObject.has("message")) {
            return new Pair<>(Boolean.FALSE, jSONObject);
        }
        String strYcx = com.bytedance.sdk.openadsdk.core.dv.ycx(jSONObject.optInt("cypher", -1), jSONObject.optString("message"));
        if (TextUtils.isEmpty(strYcx)) {
            z = false;
        } else {
            try {
                JSONObject jSONObject2 = new JSONObject(strYcx);
                z = true;
                jSONObject = jSONObject2;
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "X+suhxqsfeWPTs4=", 335);
                com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, -3, "decryptBody error" + e.getMessage(), null, null);
                z = false;
            }
        }
        return new Pair<>(Boolean.valueOf(z), jSONObject);
    }

    public void ycx(JSONObject jSONObject, com.bytedance.sdk.openadsdk.ry.lt ltVar) {
        JSONArray jSONArrayOptJSONArray;
        String path;
        com.bytedance.sdk.openadsdk.ry.lt ltVar2 = ltVar;
        try {
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString(TJAdUnitConstants.String.METHOD);
            Object objOpt = jSONObject.opt("bodyParams");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
            Boolean boolValueOf = Boolean.TRUE;
            if (jSONObjectOptJSONObject != null) {
                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fallbackUrls");
                if (jSONObjectOptJSONObject.has("encrypt")) {
                    boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("encrypt"));
                }
            } else {
                jSONArrayOptJSONArray = null;
            }
            Boolean bool = boolValueOf;
            Map<String, String> mapYcx = ycx(jSONObjectOptJSONObject2, bool.booleanValue());
            List<String> arrayList = new ArrayList<>();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                arrayList = ycx(jSONArrayOptJSONArray);
            }
            List<String> list = arrayList;
            try {
                path = new URL(strOptString).getPath();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "Ses8gAavfeaEbMVSgT+lPEzhP54=", 209);
                path = "param is null";
            }
            String str = path;
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                if (bool.booleanValue() && objOpt != null && !(objOpt instanceof JSONObject)) {
                    ltVar2.ycx(0, 10001, "bodyParams must be JSONObject when encrypt is true");
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", strOptString, 10001, "bodyParams must be JSONObject when encrypt is true", str, list);
                    return;
                }
                if (!"https".equalsIgnoreCase(zb(strOptString))) {
                    ltVar2.ycx(0, 10001, "non-https url is not allowed");
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", strOptString, 10001, "non-https url is not allowed", str, list);
                    return;
                }
                try {
                    if ("GET".equalsIgnoreCase(strOptString2)) {
                        ycx(strOptString, mapYcx, list, str, bool, ltVar2);
                    } else if ("POST".equalsIgnoreCase(strOptString2)) {
                        try {
                            ycx(strOptString, mapYcx, list, objOpt, bool, str, ltVar);
                        } catch (Exception e2) {
                            e = e2;
                            ltVar2 = ltVar;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "Ses8gAavfeaEbMVSgT+lPEzhP54=", 249);
                            try {
                                ltVar2.ycx(0, 10001, e.getMessage());
                                return;
                            } catch (JSONException e3) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "Ses8gAavfeaEbMVSgT+lPEzhP54=", 252);
                                com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "JSONException: " + e3.getMessage(), null, null);
                                return;
                            }
                        }
                    } else {
                        String strConcat = "unsupported method: ".concat(String.valueOf(strOptString2));
                        ltVar.ycx(0, 10001, strConcat);
                        com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", strOptString, 10001, strConcat, str, list);
                    }
                    return;
                } catch (Exception e4) {
                    e = e4;
                    ltVar2 = ltVar;
                }
            }
            ltVar2.ycx(0, 10001, "null url or method");
            com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", strOptString, 10001, "null url or method", str, list);
        } catch (Exception e5) {
            e = e5;
        }
    }

    public String zb(String str) {
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme != null) {
                return scheme.toLowerCase();
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "XOs5oBGwWsSIT9pc", 306);
            return null;
        }
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, final kgy kgyVar) {
        sycVar.ycx("request", new com.bytedance.sdk.component.ycx.sya.zb() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.1
            @Override // com.bytedance.sdk.component.ycx.sya.zb
            public com.bytedance.sdk.component.ycx.sya ycx() {
                return new dy(kgyVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.ycx.sya
    public void ycx(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy kgyVar = this.ycx.get();
        final JSONObject jSONObject2 = new JSONObject();
        if (kgyVar == null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("net_code", 10001);
            jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, "ttAndroidObject is null");
            jSONObject2.put("code", 0);
            jSONObject2.put("data", jSONObject3);
            ycx(jSONObject2);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "ttAndroidObject is null", null, null);
            return;
        }
        if (jSONObject == null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("net_code", 10001);
            jSONObject4.put(NotificationCompat.CATEGORY_MESSAGE, "params is null");
            jSONObject2.put("code", 0);
            jSONObject2.put("data", jSONObject4);
            ycx(jSONObject2);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "params is null", null, null);
            return;
        }
        if (jSONObject.has("url") && jSONObject.has(TJAdUnitConstants.String.METHOD)) {
            ycx(jSONObject, new com.bytedance.sdk.openadsdk.ry.lt() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.3
                @Override // com.bytedance.sdk.openadsdk.ry.lt
                public void ycx(int i2, int i3, String str, JSONObject jSONObject5, Object obj, int i4) {
                    try {
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("net_code", i3);
                        if (str != null && !str.isEmpty()) {
                            jSONObject6.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        }
                        jSONObject6.put("header", jSONObject5);
                        if (obj != null) {
                            jSONObject6.put("response", obj);
                            jSONObject6.put("decode", i4);
                        }
                        jSONObject2.put("code", i2);
                        jSONObject2.put("data", jSONObject6);
                        dy.this.ycx(jSONObject2);
                        Objects.toString(obj);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLB+8", "VOAfkBKpbNSUa9NumRKjLUj9", 151);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ry.lt
                public void ycx(int i2, int i3, String str) {
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("net_code", i3);
                        jSONObject5.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        jSONObject2.put("code", i2);
                        jSONObject2.put("data", jSONObject5);
                        dy.this.ycx(jSONObject2);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLB+8", "VOAfkBKpbNSUa9N7jRisLV8=", 168);
                    }
                }
            });
            return;
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("net_code", 10001);
        jSONObject5.put(NotificationCompat.CATEGORY_MESSAGE, "url or method is empty");
        jSONObject2.put("code", 0);
        jSONObject2.put("data", jSONObject5);
        ycx(jSONObject2);
        com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "url or method is empty", null, null);
    }

    private Map<String, String> ycx(JSONObject jSONObject, boolean z) {
        HashMap map = new HashMap();
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    String strOptString = jSONObject.optString(next, "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        map.put(next, strOptString);
                    }
                }
            }
        }
        if (z && !map.containsKey("x-pgli18n")) {
            map.put("x-pgli18n", "4");
        }
        return map;
    }

    private List<String> ycx(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if ("https".equalsIgnoreCase(zb(jSONArray.optString(i2)))) {
                    arrayList.add(jSONArray.optString(i2));
                }
            }
        }
        return arrayList;
    }

    private JSONObject ycx(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.core.dv.ycx(PangleEncryptConstant.CryptDataScene.JSB_REQUEST, jSONObject);
    }

    private void ycx(final String str, Map<String, String> map, final List<String> list, final String str2, final Boolean bool, final com.bytedance.sdk.openadsdk.ry.lt ltVar) {
        com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
        ycx(zbVarSya, "jsb_request", str2);
        zbVarSya.sya(str);
        if (map != null && !map.isEmpty()) {
            zbVarSya.dj(map);
        }
        if (com.bytedance.sdk.openadsdk.utils.zb.zb() && !list.isEmpty()) {
            zbVarSya.ycx(list);
            zbVarSya.ycx(60L, TimeUnit.SECONDS);
        }
        zbVarSya.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.4
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                dy.this.ycx(iOException.getMessage(), str2, ltVar);
                com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", str, iOException.hashCode(), iOException.getMessage(), str2, list);
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                dy.this.ycx(zbVar, str2, bool, ltVar);
            }
        });
    }

    private void ycx(String str, Map<String, String> map, List<String> list, Object obj, final Boolean bool, String str2, final com.bytedance.sdk.openadsdk.ry.lt ltVar) {
        final List<String> list2;
        final String str3;
        final String str4;
        Exception exc;
        JSONObject jSONObjectYcx;
        try {
            com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
            ycx(djVarZb, "jsb_request", str2);
            djVarZb.sya(str);
            if (map != null) {
                try {
                    if (!map.isEmpty()) {
                        djVarZb.dj(map);
                    }
                } catch (Exception e) {
                    exc = e;
                    list2 = list;
                    str3 = str2;
                    str4 = str;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(exc, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "XvYolhaobPePWcNviQC1LUj6", 424);
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", str4, 10001, do3.g(exc, new StringBuilder("executePostRequest error")), str3, list2);
                }
            }
            if (obj != null) {
                if (obj instanceof JSONObject) {
                    if (bool.booleanValue()) {
                        jSONObjectYcx = ycx((JSONObject) obj);
                    } else {
                        jSONObjectYcx = (JSONObject) obj;
                    }
                    djVarZb.ycx(jSONObjectYcx);
                } else {
                    djVarZb.ycx(new JSONObject(obj.toString()));
                }
            } else {
                djVarZb.ycx(new JSONObject());
            }
            if (com.bytedance.sdk.openadsdk.utils.zb.zb() && !list.isEmpty()) {
                djVarZb.ycx(list);
                djVarZb.ycx(60L, TimeUnit.SECONDS);
            }
            list2 = list;
            str3 = str2;
            str4 = str;
            try {
                djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.5
                    @Override // com.bytedance.sdk.component.ul.ycx.ycx
                    public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                        dy.this.ycx(iOException.getMessage(), str3, ltVar);
                        com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", str4, iOException.hashCode(), iOException.getMessage(), str3, list2);
                    }

                    @Override // com.bytedance.sdk.component.ul.ycx.ycx
                    public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                        dy.this.ycx(zbVar, str3, bool, ltVar);
                    }
                });
            } catch (Exception e2) {
                e = e2;
                exc = e;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(exc, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "XvYolhaobPePWcNviQC1LUj6", 424);
                com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", str4, 10001, do3.g(exc, new StringBuilder("executePostRequest error")), str3, list2);
            }
        } catch (Exception e3) {
            e = e3;
            list2 = list;
            str3 = str2;
            str4 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[Catch: Exception -> 0x00d3, TryCatch #3 {Exception -> 0x00d3, blocks: (B:53:0x00c4, B:55:0x00ca, B:59:0x00d7, B:60:0x00db), top: B:76:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7 A[Catch: Exception -> 0x00d3, TryCatch #3 {Exception -> 0x00d3, blocks: (B:53:0x00c4, B:55:0x00ca, B:59:0x00d7, B:60:0x00db), top: B:76:0x00c4 }] */
    public void ycx(com.bytedance.sdk.component.ul.zb zbVar, final String str, Boolean bool, com.bytedance.sdk.openadsdk.ry.lt ltVar) {
        com.bytedance.sdk.openadsdk.ry.lt ltVar2;
        Object obj;
        int i2 = 0;
        if (zbVar == null) {
            ltVar2 = ltVar;
            if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.7
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("jsb_request");
                        if (!TextUtils.isEmpty(str)) {
                            ycxVarB.ul(str);
                        }
                        return ycxVarB;
                    }
                });
            }
            ltVar2.ycx(1, zbVar != null ? zbVar.ycx() : 0, "HTTP error : response is empty");
            return;
        }
        try {
            if (zbVar.lt()) {
                int iYcx = zbVar.ycx();
                Map<String, String> mapSya = zbVar.sya();
                JSONObject jSONObject = new JSONObject();
                if (mapSya != null) {
                    for (Map.Entry<String, String> entry : mapSya.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (key != null && value != null) {
                            jSONObject.put(key, value);
                        }
                    }
                }
                String str2 = "";
                String strDj = zbVar.dj() != null ? zbVar.dj() : "";
                JSONObject jSONObject2 = null;
                new Pair(Boolean.FALSE, null);
                int i3 = -1;
                if (!TextUtils.isEmpty(strDj) && bool.booleanValue()) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(strDj);
                        try {
                            Pair<Boolean, JSONObject> pairZb = zb(jSONObject3);
                            if (!((Boolean) pairZb.first).booleanValue() || (obj = pairZb.second) == null) {
                                jSONObject2 = jSONObject3;
                            } else {
                                i3 = 4;
                                jSONObject2 = (JSONObject) obj;
                                i2 = 1;
                            }
                        } catch (JSONException e) {
                            e = e;
                            jSONObject2 = jSONObject3;
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "U+8jkQ+5W8KTWthTnxQ=", 468);
                            e.getMessage();
                            str2 = "body is not valid JSON";
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                }
                JSONObject jSONObject4 = jSONObject2;
                int i4 = i3;
                Object obj2 = (i2 == 0 || jSONObject4 == null) ? strDj : jSONObject4;
                if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                    com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.6
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("jsb_request");
                            if (!TextUtils.isEmpty(str)) {
                                ycxVarB.ul(str);
                            }
                            return ycxVarB;
                        }
                    });
                }
                try {
                    ltVar.ycx(1, iYcx, str2, jSONObject, obj2, i4);
                    return;
                } catch (Exception e3) {
                    e = e3;
                    ltVar2 = ltVar;
                }
            } else {
                ltVar2 = ltVar;
                try {
                    if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.7
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("jsb_request");
                                if (!TextUtils.isEmpty(str)) {
                                    ycxVarB.ul(str);
                                }
                                return ycxVarB;
                            }
                        });
                    }
                    ltVar2.ycx(1, zbVar != null ? zbVar.ycx() : 0, "HTTP error : response is empty");
                    return;
                } catch (Exception e4) {
                    e = e4;
                }
            }
        } catch (Exception e5) {
            e = e5;
            ltVar2 = ltVar;
        }
        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "U+8jkQ+5W8KTWthTnxQ=", 523);
        if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.8
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("jsb_request");
                    if (!TextUtils.isEmpty(str)) {
                        ycxVarB.ul(str);
                    }
                    return ycxVarB;
                }
            });
        }
        try {
            ltVar2.ycx(1, 10001, e.getMessage());
        } catch (JSONException e6) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e6, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "U+8jkQ+5W8KTWthTnxQ=", 539);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "JSONException: " + e6.getMessage(), null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str, final String str2, com.bytedance.sdk.openadsdk.ry.lt ltVar) {
        if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.9
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("jsb_request");
                    if (!TextUtils.isEmpty(str2)) {
                        ycxVarB.ul(str2);
                    }
                    return ycxVarB;
                }
            });
        }
        try {
            ltVar.ycx(1, 10001, str);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQUfJkwpRC2Fk=", "aes8gAavfeaEWfpYmBmvLA==", "U+8jkQ+5T8aJRsJPiQ==", 564);
            com.bytedance.sdk.openadsdk.dy.ycx.lud.zb("jsb_request", null, 10001, "JSONException: " + e.getMessage(), null, null);
        }
    }

    private void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, final String str, final String str2) {
        if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.10
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb(str);
                    if (!TextUtils.isEmpty(str2)) {
                        ycxVar.ul(str2);
                    }
                    return ycxVar;
                }
            });
        } else {
            syaVar.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.ok.ycx.dy.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb(str);
                    if (!TextUtils.isEmpty(str2)) {
                        ycxVar.ul(str2);
                    }
                    return ycxVar;
                }
            });
        }
    }
}
