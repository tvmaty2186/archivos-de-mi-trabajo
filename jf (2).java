package io.adjoe.core.net;

import defpackage.e05;
import defpackage.jg8;
import io.adjoe.sdk.internal.TimedRewardMultiplierConfig;
import io.adjoe.sdk.internal.TimedRewardMultiplierEvent;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jf {
    /* JADX WARN: Code duplicated, block: B:21:0x0087 A[PHI: r8
      0x0087: PHI (r8v9 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status) = 
      (r8v3 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
      (r8v4 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
      (r8v5 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
     binds: [B:20:0x0085, B:23:0x0093, B:26:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    public static TimedRewardMultiplierConfig a(JSONObject jSONObject) throws JSONException {
        int i2;
        int iOptInt;
        String strOptString;
        TimedRewardMultiplierEvent.Status status;
        TimedRewardMultiplierEvent.Status status2;
        String strOptString2;
        Date dateG;
        String strOptString3;
        Date dateG2;
        if (jSONObject == null) {
            return null;
        }
        boolean zOptBoolean = jSONObject.optBoolean("IsPlaytimeWithMultiplier");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Events");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        e05 it = jg8.j(0, jSONArrayOptJSONArray.length()).iterator();
        while (it.c) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(it.nextInt());
            io.adjoe.sdk.internal.m mVar = TimedRewardMultiplierEvent.Companion;
            jSONObject2.getClass();
            mVar.getClass();
            String strOptString4 = jSONObject2.optString("EventName");
            if (jSONObject2.has("MultiplierFactorPercentage")) {
                iOptInt = jSONObject2.optInt("MultiplierFactorPercentage");
            } else {
                if (jSONObject2.has("Multiplier")) {
                    iOptInt = jSONObject2.optInt("Multiplier");
                } else {
                    i2 = 0;
                }
                int iOptInt2 = jSONObject2.optInt("MultiplierLevels");
                String strOptString5 = jSONObject2.optString("Description");
                strOptString = jSONObject2.optString("Status");
                io.adjoe.sdk.internal.n nVar = TimedRewardMultiplierEvent.Status.Companion;
                strOptString.getClass();
                nVar.getClass();
                status = TimedRewardMultiplierEvent.Status.PENDING;
                if (strOptString.equals(status.getValue())) {
                    status2 = status;
                } else {
                    status = TimedRewardMultiplierEvent.Status.ACTIVE;
                    if (strOptString.equals(status.getValue())) {
                        status2 = status;
                    } else {
                        status = TimedRewardMultiplierEvent.Status.FINISHED;
                        if (strOptString.equals(status.getValue())) {
                            status2 = status;
                        } else {
                            status2 = null;
                        }
                    }
                }
                strOptString2 = jSONObject2.optString("ActivatedAt");
                if (strOptString2 != null || strOptString2.length() == 0) {
                    dateG = null;
                } else {
                    dateG = io.adjoe.sdk.internal.o.g(strOptString2);
                }
                strOptString3 = jSONObject2.optString("LastUsedAt");
                if (strOptString3 != null || strOptString3.length() == 0) {
                    dateG2 = null;
                } else {
                    dateG2 = io.adjoe.sdk.internal.o.g(strOptString3);
                }
                int iOptInt3 = jSONObject2.optInt("UsedLevels");
                strOptString4.getClass();
                strOptString5.getClass();
                arrayList.add(new TimedRewardMultiplierEvent(strOptString4, i2, iOptInt2, strOptString5, status2, dateG, dateG2, iOptInt3));
            }
            i2 = iOptInt;
            int iOptInt4 = jSONObject2.optInt("MultiplierLevels");
            String strOptString6 = jSONObject2.optString("Description");
            strOptString = jSONObject2.optString("Status");
            io.adjoe.sdk.internal.n nVar2 = TimedRewardMultiplierEvent.Status.Companion;
            strOptString.getClass();
            nVar2.getClass();
            status = TimedRewardMultiplierEvent.Status.PENDING;
            if (strOptString.equals(status.getValue())) {
                status2 = status;
            } else {
                status = TimedRewardMultiplierEvent.Status.ACTIVE;
                if (strOptString.equals(status.getValue())) {
                    status2 = status;
                } else {
                    status = TimedRewardMultiplierEvent.Status.FINISHED;
                    if (strOptString.equals(status.getValue())) {
                        status2 = status;
                    } else {
                        status2 = null;
                    }
                }
            }
            strOptString2 = jSONObject2.optString("ActivatedAt");
            if (strOptString2 != null) {
                dateG = null;
            } else {
                dateG = null;
            }
            strOptString3 = jSONObject2.optString("LastUsedAt");
            if (strOptString3 != null) {
                dateG2 = null;
            } else {
                dateG2 = null;
            }
            int iOptInt5 = jSONObject2.optInt("UsedLevels");
            strOptString4.getClass();
            strOptString6.getClass();
            arrayList.add(new TimedRewardMultiplierEvent(strOptString4, i2, iOptInt4, strOptString6, status2, dateG, dateG2, iOptInt5));
        }
        return new TimedRewardMultiplierConfig(zOptBoolean, arrayList);
    }
}
