package com.appsflyer.internal;

import defpackage.px8;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFh1cSDK {

    @Nullable
    public AFi1xSDK getMediationNetwork;

    @Nullable
    public final AFh1dSDK getMonetizationNetwork;

    @Nullable
    public final AFh1bSDK getRevenue;

    public AFh1cSDK(@NotNull JSONObject jSONObject) {
        jSONObject.getClass();
        this.getMediationNetwork = getMonetizationNetwork(jSONObject);
        this.getMonetizationNetwork = getRevenue(jSONObject);
        this.getRevenue = getCurrencyIso4217Code(jSONObject);
    }

    private static AFh1bSDK getCurrencyIso4217Code(JSONObject jSONObject) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            JSONObject monetizationNetwork = getMonetizationNetwork(jSONObject, "meta_data");
            objH = Result.m806constructorimpl(monetizationNetwork != null ? new AFh1bSDK(monetizationNetwork.optDouble("send_rate", 1.0d)) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (AFh1bSDK) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    private static AFi1xSDK getMonetizationNetwork(JSONObject jSONObject) {
        Object objH;
        AFi1xSDK aFi1xSDK;
        List arrayList;
        try {
            px8 px8Var = Result.Companion;
            JSONObject monetizationNetwork = getMonetizationNetwork(jSONObject, "r_debugger");
            if (monetizationNetwork != null) {
                long j = monetizationNetwork.getLong("ttl");
                int i2 = monetizationNetwork.getInt("counter");
                String strOptString = monetizationNetwork.optString("app_ver", "");
                String strOptString2 = monetizationNetwork.optString("sdk_ver", "");
                float fOptDouble = (float) monetizationNetwork.optDouble("ratio", 1.0d);
                JSONArray jSONArrayOptJSONArray = monetizationNetwork.optJSONArray("tags");
                if (jSONArrayOptJSONArray != null) {
                    arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        String string = jSONArrayOptJSONArray.getString(i3);
                        string.getClass();
                        arrayList.add(string);
                    }
                } else {
                    arrayList = EmptyList.INSTANCE;
                }
                List list = arrayList;
                strOptString.getClass();
                strOptString2.getClass();
                aFi1xSDK = new AFi1xSDK(j, fOptDouble, list, i2, strOptString, strOptString2);
            } else {
                aFi1xSDK = null;
            }
            objH = Result.m806constructorimpl(aFi1xSDK);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (AFi1xSDK) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    private static AFh1dSDK getRevenue(JSONObject jSONObject) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            JSONObject monetizationNetwork = getMonetizationNetwork(jSONObject, "exc_mngr");
            objH = Result.m806constructorimpl(monetizationNetwork != null ? new AFh1dSDK(monetizationNetwork.getString("sdk_ver"), monetizationNetwork.optInt("min", -1), monetizationNetwork.optInt("expire", -1), monetizationNetwork.optLong("ttl", -1L)) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (AFh1dSDK) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AFh1cSDK.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AFh1cSDK aFh1cSDK = (AFh1cSDK) obj;
        return Intrinsics.b(this.getMonetizationNetwork, aFh1cSDK.getMonetizationNetwork) && Intrinsics.b(this.getRevenue, aFh1cSDK.getRevenue) && Intrinsics.b(this.getMediationNetwork, aFh1cSDK.getMediationNetwork);
    }

    public final int hashCode() {
        AFh1dSDK aFh1dSDK = this.getMonetizationNetwork;
        int iHashCode = (aFh1dSDK != null ? aFh1dSDK.hashCode() : 0) * 31;
        AFh1bSDK aFh1bSDK = this.getRevenue;
        int iHashCode2 = (iHashCode + (aFh1bSDK != null ? aFh1bSDK.hashCode() : 0)) * 31;
        AFi1xSDK aFi1xSDK = this.getMediationNetwork;
        return iHashCode2 + (aFi1xSDK != null ? aFi1xSDK.hashCode() : 0);
    }

    private static JSONObject getMonetizationNetwork(JSONObject jSONObject, String str) throws JSONException, NullPointerException {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("v1");
    }
}
