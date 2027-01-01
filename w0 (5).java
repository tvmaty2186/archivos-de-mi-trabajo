package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJStore;
import com.tapjoy.TJUser;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.internal.w0;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.do3;
import defpackage.k5c;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2492i;
    public final e2 j = new e2();

    public w0() {
        this.f2492i = null;
        TJUser tJUser = TJUser.INSTANCE;
        tJUser.checkIfMaxLevelRequired();
        this.f2492i = tJUser.getMaxLevelParam();
    }

    public static final void b(TJConnectListener tJConnectListener) {
        tJConnectListener.getClass();
        tJConnectListener.onConnectSuccess();
    }

    public static final void c(TJConnectListener tJConnectListener) {
        tJConnectListener.getClass();
        tJConnectListener.onConnectFailure(0, "Connect Failure");
    }

    public final void a(final TJConnectListener tJConnectListener) {
        String str;
        String strOptString;
        String strOptString2;
        Long lValueOf;
        String strOptString3;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        JSONArray jSONArrayOptJSONArray;
        tJConnectListener.getClass();
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.USER_ID);
        JSONObject jSONObject = null;
        if (connectFlagValue != null && connectFlagValue.length() != 0) {
            int length = connectFlagValue.length();
            m1 m1Var = this.g;
            if (length < 200) {
                m1Var.a = connectFlagValue;
            } else {
                m1Var.a = null;
            }
        }
        e2 e2Var = this.j;
        String strI = do3.i(this.f2487h, "api/connect/v4");
        HashMap mapM = k5c.m("accept", ApmOkHttpEventUploader.CONTENT_TYPE_JSON, "Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        String string = a().toString();
        e2Var.getClass();
        f2 f2VarA = e2.a(strI, mapM, string);
        if (f2VarA.a != 200 || (str = f2VarA.b) == null || str.length() == 0) {
            TapjoyConnectCore.getInstance().setConnected(false);
            final int i2 = 1;
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: g7c
                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    TJConnectListener tJConnectListener2 = tJConnectListener;
                    switch (i3) {
                        case 0:
                            w0.b(tJConnectListener2);
                            break;
                        default:
                            w0.c(tJConnectListener2);
                            break;
                    }
                }
            });
            p.b.notifyObservers(Boolean.FALSE);
            return;
        }
        String str2 = f2VarA.b;
        if (str2 == null) {
            str2 = JsonUtils.EMPTY_JSON;
        }
        JSONObject jSONObject2 = new JSONObject(str2);
        String strOptString4 = jSONObject2.optString("managed_device_id");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("group_id");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("currencies");
            int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(i3) : null;
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList.add(new o0(jSONObjectOptJSONObject2));
                }
            }
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(ServiceProvider.NAMED_SDK);
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject3 != null) {
            strOptString2 = jSONObjectOptJSONObject3.optString("store");
            lValueOf = Long.valueOf(jSONObjectOptJSONObject3.optLong("placement_request_content_retry_timeout"));
            strOptString3 = jSONObjectOptJSONObject3.optString("logging_level");
            jSONObjectOptJSONObject3.optBoolean("error_enabled");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("assets");
            int length3 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.length() : 0;
            int i4 = 0;
            while (i4 < length3) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.optJSONObject(i4) : jSONObject;
                if (jSONObjectOptJSONObject4 != null) {
                    arrayList2.add(new r0(jSONObjectOptJSONObject4));
                }
                i4++;
                jSONObject = null;
            }
        } else {
            strOptString2 = null;
            lValueOf = null;
            strOptString3 = null;
        }
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        tJAppInfo.setAppGroupId(strOptString);
        tJAppInfo.setManagedDeviceID(strOptString4);
        TJStore.INSTANCE.setStore(strOptString2);
        TapjoyAppSettings.INSTANCE.saveLoggingLevel(strOptString3);
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            r0 r0Var = (r0) obj;
            if (TapjoyCache.getInstance() != null) {
                TapjoyCache tapjoyCache = TapjoyCache.getInstance();
                String str3 = r0Var.a;
                Long l = r0Var.b;
                tapjoyCache.cacheAssetFromURL(str3, null, l != null ? l.longValue() : 0L);
            }
        }
        String string2 = null;
        if (lValueOf != null) {
            v1.c.a(Long.valueOf(lValueOf.longValue()));
        }
        o0 o0Var = (o0) CollectionsKt.R(0, arrayList);
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null && (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, kotlin.text.d.q(o0Var != null ? o0Var.a : null, TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, true));
            if (editorPutBoolean != null) {
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("currencies")) != null) {
                    string2 = jSONArrayOptJSONArray.toString();
                }
                SharedPreferences.Editor editorPutString = editorPutBoolean.putString(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS, string2);
                if (editorPutString != null) {
                    editorPutString.apply();
                }
            }
        }
        if (connectFlagValue == null || connectFlagValue.length() == 0) {
            final int i6 = 0;
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: g7c
                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = i6;
                    TJConnectListener tJConnectListener2 = tJConnectListener;
                    switch (i7) {
                        case 0:
                            w0.b(tJConnectListener2);
                            break;
                        default:
                            w0.c(tJConnectListener2);
                            break;
                    }
                }
            });
        } else {
            TJUser.INSTANCE.setUserIdRequest(connectFlagValue, new v0(tJConnectListener));
        }
        TapjoyConnectCore.getInstance().setConnected(true);
        p.a.notifyObservers();
        p.b.notifyObservers(Boolean.TRUE);
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() {
        JSONObject jSONObjectA = super.a();
        try {
            JSONObject jSONObject = jSONObjectA.getJSONObject("user");
            jSONObject.getClass();
            q.a(jSONObject, "max_level", this.f2492i);
            return jSONObjectA;
        } catch (JSONException unused) {
            TapjoyLog.d("Failed to load JSON object from connect request.");
            return jSONObjectA;
        }
    }
}
