package com.alibaba.netspeed.network;

import com.tapjoy.TJAdUnitConstants;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k28;
import defpackage.l28;
import defpackage.yk7;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final boolean a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();

    /* JADX WARN: Code duplicated, block: B:43:0x00df A[PHI: r1
      0x00df: PHI (r1v9 int) = (r1v8 int), (r1v8 int), (r1v15 int) binds: [B:31:0x00b1, B:33:0x00b9, B:38:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4 A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1 A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010d A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0126 A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0135 A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0142 A[Catch: JSONException -> 0x0156, TryCatch #0 {JSONException -> 0x0156, blocks: (B:6:0x0049, B:9:0x0054, B:12:0x0060, B:14:0x0066, B:17:0x0071, B:19:0x007a, B:22:0x0084, B:24:0x008a, B:27:0x0096, B:30:0x009e, B:32:0x00b3, B:34:0x00bb, B:37:0x00d2, B:41:0x00d9, B:42:0x00de, B:46:0x00e4, B:48:0x00f1, B:50:0x010d, B:51:0x011e, B:53:0x0126, B:54:0x0135, B:56:0x0142, B:59:0x0149), top: B:65:0x0049, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0151 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x010d, please report this as an issue */
    public a(JSONObject jSONObject) {
        boolean z;
        k28 k28Var;
        ArrayList arrayList;
        String str;
        l28 l28Var;
        boolean zEqualsIgnoreCase = jSONObject.optString("switcher", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON).equalsIgnoreCase(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
        this.a = zEqualsIgnoreCase;
        jSONObject.optBoolean("periodicity", false);
        boolean zOptBoolean = jSONObject.optBoolean("backgroundDisabled", false);
        this.b = jSONObject.optInt("version", 0);
        if (zEqualsIgnoreCase) {
            Diagnosis.policyBackgroundDetectionDisabled = zOptBoolean;
            this.c = jSONObject.optString("traceId", null);
            try {
                String strU = yk7.u();
                int iHashCode = strU.hashCode();
                int i2 = (iHashCode < 0 ? -iHashCode : iHashCode) % 1000;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("whitelist");
                if (jSONArrayOptJSONArray != null) {
                    z = false;
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        String string = jSONArrayOptJSONArray.getString(i3);
                        if (string.equals(strU)) {
                            z = true;
                        }
                        this.d.add(string);
                    }
                } else {
                    z = false;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("destination");
                if (jSONArrayOptJSONArray2 == null) {
                    return;
                }
                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i4);
                    if (c(jSONObject2) && b(jSONObject2)) {
                        int iOptInt = jSONObject2.optInt("ratio", 10);
                        jSONObject2.optString("ipaAid");
                        String strOptString = jSONObject2.optString("reportType");
                        if (strOptString != null && strOptString.equalsIgnoreCase("system")) {
                            try {
                                int iHashCode2 = MessageDigest.getInstance("SHA-256").digest(strU.getBytes(StandardCharsets.UTF_8)).hashCode();
                                i2 = (iHashCode2 < 0 ? -iHashCode2 : iHashCode2) % 1000;
                                if (i2 <= iOptInt) {
                                    if (z) {
                                        k28Var = new k28(jSONObject2);
                                        arrayList = k28Var.k;
                                        if (arrayList.size() > 0) {
                                            this.e.add(k28Var);
                                            str = "" + k28Var.a;
                                            str = k28Var.b ? str + "_persistent" : str;
                                            if (this.f.containsKey(str)) {
                                                l28Var = (l28) this.f.get(str);
                                                l28Var.getClass();
                                                if (arrayList == null) {
                                                    l28Var.f.addAll(arrayList);
                                                    l28Var.a();
                                                }
                                            } else {
                                                l28 l28Var2 = new l28(k28Var);
                                                l28Var2.e = this.c;
                                                this.f.put(str, l28Var2);
                                            }
                                        }
                                    } else {
                                        k28Var = new k28(jSONObject2);
                                        arrayList = k28Var.k;
                                        if (arrayList.size() > 0) {
                                            this.e.add(k28Var);
                                            str = "" + k28Var.a;
                                            if (k28Var.b) {
                                            }
                                            if (this.f.containsKey(str)) {
                                                l28 l28Var3 = new l28(k28Var);
                                                l28Var3.e = this.c;
                                                this.f.put(str, l28Var3);
                                            } else {
                                                l28Var = (l28) this.f.get(str);
                                                l28Var.getClass();
                                                if (arrayList == null) {
                                                    l28Var.f.addAll(arrayList);
                                                    l28Var.a();
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (NoSuchAlgorithmException e) {
                                throw new RuntimeException(e);
                            }
                        } else if (z || i2 <= iOptInt) {
                            k28Var = new k28(jSONObject2);
                            arrayList = k28Var.k;
                            if (arrayList.size() > 0) {
                                this.e.add(k28Var);
                                str = "" + k28Var.a;
                                if (k28Var.b) {
                                }
                                if (this.f.containsKey(str)) {
                                    l28 l28Var4 = new l28(k28Var);
                                    l28Var4.e = this.c;
                                    this.f.put(str, l28Var4);
                                } else {
                                    l28Var = (l28) this.f.get(str);
                                    l28Var.getClass();
                                    if (arrayList == null && arrayList.size() != 0) {
                                        l28Var.f.addAll(arrayList);
                                        l28Var.a();
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean a(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return true;
        }
        if (str != null && !str.equalsIgnoreCase("")) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strOptString = jSONArray.optString(i2, "");
                Log.c("ns-policy", jl5.i("compare policy: ", strOptString, ", user: ", str, ""));
                if (strOptString.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("siteId", "public");
        String str = yk7.o;
        if (!strOptString.equalsIgnoreCase("public")) {
            if (str == null || str.equalsIgnoreCase("")) {
                if (!strOptString.equalsIgnoreCase(yk7.m)) {
                    StringBuilder sbO = js1.o("policyFilter siteId: ", strOptString, ", countryId: ");
                    sbO.append(yk7.m);
                    Log.c("ns-policy", sbO.toString());
                    return false;
                }
            } else if (!str.equalsIgnoreCase(strOptString)) {
                Log.c("ns-policy", "policyFilter siteId: " + strOptString + ", userSiteId: " + str);
                return false;
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("provinceList");
        JSONObject jSONObject2 = yk7.n;
        String strOptString2 = jSONObject2 != null ? jSONObject2.optString("ip_region_en", null) : null;
        if (!a(jSONArrayOptJSONArray, strOptString2)) {
            Log.c("ns-policy", "policyFilter province userProvince: " + strOptString2);
            return false;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("cityList");
        JSONObject jSONObject3 = yk7.n;
        String strOptString3 = jSONObject3 != null ? jSONObject3.optString("ip_city_en", null) : null;
        if (!a(jSONArrayOptJSONArray2, strOptString3)) {
            Log.c("ns-policy", "policyFilter city userCity: " + strOptString3);
            return false;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ispList");
        JSONObject jSONObject4 = yk7.n;
        String strOptString4 = jSONObject4 != null ? jSONObject4.optString("ip_isp_en", null) : null;
        if (!a(jSONArrayOptJSONArray3, strOptString4)) {
            Log.c("ns-policy", "policyFilter isp userIsp: " + strOptString4);
            return false;
        }
        String strOptString5 = jSONObject.optString("osType", null);
        if (strOptString5 == null || strOptString5.equalsIgnoreCase("") || "Android".equalsIgnoreCase(strOptString5)) {
            return true;
        }
        Log.c("ns-policy", "policyFilter osType policyOsType vs userOsType: " + strOptString5 + " vs Android");
        return false;
    }

    public static boolean c(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tags");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            String[] strArr = Policy.a;
            if (strArr == null || strArr.length == 0) {
                Log.c("ns-policy", "tagFilter: user has none tags");
                return false;
            }
            boolean z = false;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                for (String str : Policy.a) {
                    if (strOptString.equalsIgnoreCase(str)) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    break;
                }
            }
            if (!z) {
                String[] strArr2 = Policy.a;
                StringBuilder sb = new StringBuilder();
                if (strArr2.length > 0) {
                    sb.append((CharSequence) strArr2[0]);
                    for (int i3 = 1; i3 < strArr2.length; i3++) {
                        sb.append((CharSequence) ",");
                        sb.append((CharSequence) strArr2[i3]);
                    }
                }
                Log.c("ns-policy", "tagFilter: user tags " + sb.toString() + " not match policy tags");
                return false;
            }
        }
        return true;
    }
}
