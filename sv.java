package defpackage;

import android.content.SharedPreferences;
import com.facebook.FacebookRequestError;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.SettingsAPIFields;
import com.facebook.g;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.facebook.n0;
import com.facebook.t0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sv implements n0 {
    public final /* synthetic */ int a;

    public /* synthetic */ sv(int i2) {
        this.a = i2;
    }

    @Override // com.facebook.n0
    public final void a(t0 t0Var) {
        switch (this.a) {
            case 0:
                t0Var.getClass();
                boolean z = tv.a;
                FacebookRequestError facebookRequestError = t0Var.c;
                boolean zBooleanValue = false;
                Object obj = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                LinkedHashMap linkedHashMap = null;
                if (facebookRequestError != null) {
                    g gVar = com.facebook.internal.t0.d;
                    LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                    g.p(loggingBehavior, "tv", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", facebookRequestError.toString(), String.valueOf(facebookRequestError.getException()));
                    if (!st1.a.contains(tv.class)) {
                        try {
                            SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
                                String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), null);
                                SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
                                String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), null);
                                SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
                                String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), null);
                                if (string != null && !StringsKt.V(string) && string2 != null && !StringsKt.V(string2) && string3 != null && !StringsKt.V(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put(settingsAPIFields2.getRawValue(), string2);
                                    linkedHashMap2.put(settingsAPIFields.getRawValue(), string);
                                    linkedHashMap2.put(settingsAPIFields3.getRawValue(), string3);
                                    g.p(loggingBehavior, "tv".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    linkedHashMap = linkedHashMap2;
                                }
                            }
                        } catch (Throwable th) {
                            st1.a(tv.class, th);
                        }
                    }
                    if (linkedHashMap != null) {
                        URL url = new URL(String.valueOf(linkedHashMap.get(SettingsAPIFields.URL.getRawValue())));
                        bw.a(String.valueOf(linkedHashMap.get(SettingsAPIFields.DATASETID.getRawValue())), url.getProtocol() + "://" + url.getHost(), String.valueOf(linkedHashMap.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                        tv.a = true;
                    }
                } else {
                    g gVar2 = com.facebook.internal.t0.d;
                    LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                    g.p(loggingBehavior2, "tv", " \n\nGraph Response Received: \n================\n%s\n\n ", t0Var);
                    JSONObject jSONObject = t0Var.b;
                    if (jSONObject != null) {
                        try {
                            obj = jSONObject.get("data");
                        } catch (NullPointerException e) {
                            g gVar3 = com.facebook.internal.t0.d;
                            g.p(LoggingBehavior.APP_EVENTS, "tv", "CloudBridge Settings API response is not a valid json: \n%s ", nd3.b(e));
                            return;
                        } catch (JSONException e2) {
                            g gVar4 = com.facebook.internal.t0.d;
                            g.p(LoggingBehavior.APP_EVENTS, "tv", "CloudBridge Settings API response is not a valid json: \n%s ", nd3.b(e2));
                            return;
                        }
                    }
                    obj.getClass();
                    HashMap mapH = g1.h(new JSONObject((String) CollectionsKt.firstOrNull(g1.g((JSONArray) obj))));
                    String str = (String) mapH.get(SettingsAPIFields.URL.getRawValue());
                    String str2 = (String) mapH.get(SettingsAPIFields.DATASETID.getRawValue());
                    String str3 = (String) mapH.get(SettingsAPIFields.ACCESSKEY.getRawValue());
                    if (str == null || str2 == null || str3 == null) {
                        g.q(loggingBehavior2, "tv", "CloudBridge Settings API response doesn't have valid data");
                    } else {
                        try {
                            bw.a(str2, str, str3);
                            tv.e0(mapH);
                            SettingsAPIFields settingsAPIFields4 = SettingsAPIFields.ENABLED;
                            if (mapH.get(settingsAPIFields4.getRawValue()) != null) {
                                Object obj2 = mapH.get(settingsAPIFields4.getRawValue());
                                obj2.getClass();
                                zBooleanValue = ((Boolean) obj2).booleanValue();
                            }
                            tv.a = zBooleanValue;
                        } catch (MalformedURLException e3) {
                            g gVar5 = com.facebook.internal.t0.d;
                            g.p(LoggingBehavior.APP_EVENTS, "tv", "CloudBridge Settings API response doesn't have valid url\n %s ", nd3.b(e3));
                            return;
                        }
                    }
                }
                break;
            default:
                t0Var.getClass();
                g gVar6 = com.facebook.internal.t0.d;
                g.o(LoggingBehavior.APP_EVENTS, o9b.a(), "App index sent to FB!");
                break;
        }
    }
}
