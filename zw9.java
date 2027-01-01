package defpackage;

import android.text.TextUtils;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zw9 {
    public final String a;
    public final String b;
    public final long c;

    public zw9(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public static zw9 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new zw9(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new zw9(jSONObject.getString(BidResponsed.KEY_TOKEN), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
        } catch (JSONException e) {
            e.toString();
            return null;
        }
    }
}
