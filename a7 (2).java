package io.adjoe.core.net;

import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a7 {
    public static final LogTag a = f7.a;

    public static Set a(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("EngagementSuppressed");
            if (jSONArrayOptJSONArray != null) {
                HashSet hashSet = new HashSet();
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    hashSet.add(jSONArrayOptJSONArray.getString(i2));
                }
                return hashSet;
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception in parsing old Advance Rewarded Packages"), new LogTag[]{a}, e);
        }
        return Collections.EMPTY_SET;
    }
}
