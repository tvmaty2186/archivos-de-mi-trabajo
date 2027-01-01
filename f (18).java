package io.adjoe.protection;

import android.content.Context;
import com.facetec.sdk.FaceTecSessionResult;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {
    public static JSONObject a(s sVar, FaceTecSessionResult faceTecSessionResult) throws JSONException {
        if (faceTecSessionResult == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String faceScanBase64 = faceTecSessionResult.getFaceScanBase64();
        jSONObject.put("uuid", sVar.f());
        jSONObject.put("advertisingId", sVar.a());
        jSONObject.put("advertisingIdHashed", sVar.b());
        jSONObject.put("externalUserId", sVar.e());
        jSONObject.put("clientUserId", sVar.d());
        jSONObject.put("client", sVar.c());
        jSONObject.put("faceMap", faceScanBase64);
        jSONObject.put("sessionId", faceTecSessionResult.getSessionId());
        if (faceTecSessionResult.getAuditTrailCompressedBase64().length > 0) {
            jSONObject.put("auditTrailImage", faceTecSessionResult.getAuditTrailCompressedBase64()[0]);
        }
        if (faceTecSessionResult.getLowQualityAuditTrailCompressedBase64().length > 0) {
            jSONObject.put("lowQualityAuditTrailImage", faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0]);
        }
        return jSONObject;
    }

    public static JSONObject b(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z) throws JSONException {
        String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
        JSONObject jSONObjectA = a(context, str, str2, str3, pVar, str4, uVar, z);
        jSONObjectA.put("uuid", string);
        return jSONObjectA;
    }

    public static JSONObject a(s sVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uuid", sVar.f());
        jSONObject.put("advertisingId", sVar.a());
        jSONObject.put("advertisingIdHashed", sVar.b());
        jSONObject.put("externalUserId", sVar.e());
        jSONObject.put("clientUserId", sVar.d());
        jSONObject.put("client", sVar.c());
        return jSONObject;
    }

    public static JSONObject a(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObjectA = a(context, str, str2, str3, pVar, str4, uVar, z);
        jSONObjectA.put("preferExistingExternalUserId", z2);
        return jSONObjectA;
    }

    public static JSONObject a(Context context, String str, String str2, String str3, long j, String str4, long j2, boolean z) throws JSONException {
        JSONObject jSONObjectA = DeviceUtils.a(context, str, str2, str3, z);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uuid", context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"));
        jSONObject.put("deviceId", jSONObjectA);
        jSONObject.put("cloudProjectNumber", j);
        jSONObject.put("integrityToken", str4);
        jSONObject.put("timestamp", j2);
        return jSONObject;
    }

    private static JSONObject a(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("campaignType", str4);
        jSONObject.put("challenge", pVar.a);
        jSONObject.put(BidResponsed.KEY_TOKEN, pVar.b);
        if (context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false)) {
            jSONObject.put("token2", pVar.c);
        }
        jSONObject.put("udsNames", pVar.d);
        JSONObject jSONObjectA = DeviceUtils.a(context, str, str2, str3, z);
        JSONObject jSONObjectA2 = DeviceUtils.a(context, uVar);
        jSONObject.put("deviceId", jSONObjectA);
        jSONObject.put("deviceInfo", jSONObjectA2);
        JSONArray jSONArrayA = DeviceUtils.a(context);
        if (jSONArrayA != null && jSONArrayA.length() > 0) {
            jSONObject.put("vpnUsage", jSONArrayA);
        }
        jSONObject.toString();
        return jSONObject;
    }
}
