package defpackage;

import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yv1 extends qv1 {
    public final String d;

    public yv1(String str) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("user");
            String string = jSONObject.getString("name");
            String string2 = jSONObject.isNull("displayName") ? null : jSONObject.getString("displayName");
            string.getClass();
            string.getClass();
            j8c j8cVar = new j8c();
            j8cVar.a = string;
            j8cVar.b = string2;
            if (string.length() <= 0) {
                zg0.p("userId should not be empty");
                throw null;
            }
            Bundle bundleC = yz0.c("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST", "androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
            bundleC.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
            bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
            bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
            super(bundleC, bundle, j8cVar);
            this.d = str;
            if (str.length() != 0) {
                try {
                    new JSONObject(str);
                    return;
                } catch (Exception unused) {
                }
            }
            zg0.p("requestJson must not be empty, and must be a valid JSON");
            throw null;
        } catch (Exception unused2) {
            zg0.p("user.name must be defined in requestJson");
            throw null;
        }
    }
}
