package defpackage;

import android.os.Build;
import com.facebook.internal.instrument.InstrumentData$Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rz4 {
    public String a;
    public InstrumentData$Type b;
    public JSONArray c;
    public String d;
    public String e;
    public String f;
    public Long g;

    public final boolean a() {
        String str = this.f;
        Long l = this.g;
        InstrumentData$Type instrumentData$Type = this.b;
        int i2 = instrumentData$Type == null ? -1 : qz4.$EnumSwitchMapping$0[instrumentData$Type.ordinal()];
        if (i2 == 1) {
            return (this.c == null || l == null) ? false : true;
        }
        if (i2 != 2) {
            return ((i2 != 3 && i2 != 4 && i2 != 5) || str == null || l == null) ? false : true;
        }
        return (str == null || this.e == null || l == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            d12.T(this.a, toString());
        }
    }

    public final String toString() {
        Long l = this.g;
        InstrumentData$Type instrumentData$Type = this.b;
        int i2 = instrumentData$Type == null ? -1 : qz4.$EnumSwitchMapping$0[instrumentData$Type.ordinal()];
        JSONObject jSONObject = null;
        try {
            if (i2 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l != null) {
                    jSONObject2.put("timestamp", l);
                }
                jSONObject = jSONObject2;
            } else if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l != null) {
                    jSONObject3.put("timestamp", l);
                }
                String str2 = this.e;
                if (str2 != null) {
                    jSONObject3.put("reason", str2);
                }
                String str3 = this.f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (instrumentData$Type != null) {
                    jSONObject3.put("type", instrumentData$Type);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String string = new JSONObject().toString();
            string.getClass();
            return string;
        }
        String string2 = jSONObject.toString();
        string2.getClass();
        return string2;
    }
}
