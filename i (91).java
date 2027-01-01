package com.facebook;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.internal.g1;
import com.tapjoy.TJAdUnitConstants;
import defpackage.oz8;
import defpackage.st1;
import defpackage.yz0;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements n0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i(Serializable serializable, Object obj, Object obj2, Object obj3, int i2) {
        this.a = i2;
        this.b = serializable;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // com.facebook.n0
    public final void a(t0 t0Var) {
        JSONArray jSONArrayOptJSONArray;
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) serializable;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                HashSet hashSet3 = (HashSet) obj;
                t0Var.getClass();
                JSONObject jSONObject = t0Var.d;
                if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
                    atomicBoolean.set(true);
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(TJAdUnitConstants.String.PERMISSION);
                            String strOptString2 = jSONObjectOptJSONObject.optString(NotificationCompat.CATEGORY_STATUS);
                            if (!g1.y(strOptString) && !g1.y(strOptString2)) {
                                strOptString2.getClass();
                                Locale locale = Locale.US;
                                String strJ = yz0.j(locale, strOptString2, locale);
                                int iHashCode = strJ.hashCode();
                                if (iHashCode != -1309235419) {
                                    if (iHashCode != 280295099) {
                                        if (iHashCode == 568196142 && strJ.equals("declined")) {
                                            hashSet2.add(strOptString);
                                        }
                                    } else if (strJ.equals("granted")) {
                                        hashSet.add(strOptString);
                                    }
                                } else if (strJ.equals("expired")) {
                                    hashSet3.add(strOptString);
                                }
                            }
                        }
                    }
                }
                break;
            default:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) serializable;
                q0 q0Var = (q0) obj3;
                com.facebook.appevents.s sVar = (com.facebook.appevents.s) obj2;
                oz8 oz8Var = (oz8) obj;
                if (!st1.a.contains(com.facebook.appevents.h.class)) {
                    try {
                        t0Var.getClass();
                        com.facebook.appevents.h.e(accessTokenAppIdPair, q0Var, t0Var, sVar, oz8Var);
                    } catch (Throwable th) {
                        st1.a(com.facebook.appevents.h.class, th);
                    }
                    break;
                }
                break;
        }
    }
}
