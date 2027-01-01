package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.PersistedEvents;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final Object a;

    public h(int i2) {
        switch (i2) {
            case 1:
                SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                sharedPreferences.getClass();
                this.a = sharedPreferences;
                break;
            case 2:
                this.a = new HashMap();
                break;
            default:
                SharedPreferences sharedPreferences2 = j0.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                sharedPreferences2.getClass();
                this.a = sharedPreferences2;
                break;
        }
    }

    public synchronized void a(PersistedEvents persistedEvents) {
        for (Map.Entry<AccessTokenAppIdPair, List<AppEvent>> entry : persistedEvents.entrySet()) {
            com.facebook.appevents.s sVarB = b(entry.getKey());
            if (sVarB != null) {
                Iterator<AppEvent> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    sVarB.a(it.next());
                }
            }
        }
    }

    public synchronized com.facebook.appevents.s b(AccessTokenAppIdPair accessTokenAppIdPair) {
        Context contextA;
        com.facebook.internal.d dVarE;
        com.facebook.appevents.s sVar = (com.facebook.appevents.s) ((HashMap) this.a).get(accessTokenAppIdPair);
        if (sVar == null && (dVarE = com.facebook.appevents.g.e((contextA = j0.a()))) != null) {
            sVar = new com.facebook.appevents.s(dVarE, com.facebook.appevents.g.d(contextA));
        }
        if (sVar == null) {
            return null;
        }
        ((HashMap) this.a).put(accessTokenAppIdPair, sVar);
        return sVar;
    }

    public synchronized Set c() {
        Set setKeySet;
        setKeySet = ((HashMap) this.a).keySet();
        setKeySet.getClass();
        return setKeySet;
    }
}
