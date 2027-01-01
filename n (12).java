package io.adjoe.protection;

import android.content.Context;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n {
    public static m a(Context context, s sVar, io.adjoe.protection.core.u uVar) {
        boolean z = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        m mVar = new m();
        mVar.a("user_uuid", sVar.f());
        mVar.a("advertising_id_hashed", sVar.b());
        mVar.a("external_user_id", sVar.e());
        mVar.a("client_user_id", sVar.d());
        if (uVar != null) {
            mVar.a("library_version", "0.1.20");
            mVar.a("external_version", uVar.b());
            mVar.a("client_app_version", uVar.a());
        }
        if (z) {
            mVar.a("advertising_id", sVar.a());
        }
        return mVar;
    }

    private static JSONObject b(String str, HashMap<String, Object> map, Throwable th) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : map.keySet()) {
            jSONObject2.put(str2, map.get(str2));
        }
        if (th != null) {
            jSONObject2.put("exception_message", th.getMessage());
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            try {
                th.printStackTrace(printWriter);
                printWriter.flush();
                string = stringWriter.toString();
            } catch (Exception unused) {
                string = "stacktrace error";
            } catch (Throwable th2) {
                printWriter.close();
                throw th2;
            }
            printWriter.close();
            jSONObject.put("stacktrace", string);
        }
        jSONObject.put("fields", jSONObject2);
        return jSONObject;
    }

    public static JSONObject a(String str, HashMap<String, Object> map, Throwable th) throws JSONException {
        return b(str, map, th);
    }

    public static JSONObject a(String str, HashMap<String, Object> map) throws JSONException {
        return b(str, map, null);
    }

    public static JSONObject b(String str, HashMap<String, Object> map) throws JSONException {
        return b(str, map, null);
    }
}
