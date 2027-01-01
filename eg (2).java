package io.adjoe.core.net;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eg extends i1 {
    public final ArrayList a;

    public eg(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        int i2 = 0;
        jSONObject.put("PartnerAppsOnly", false);
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dg dgVar = (dg) obj;
            dgVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("AppID", dgVar.a);
            jSONObject2.put("InstalledAt", dgVar.b);
            jSONObject2.put("InstalledAtInUnixTime", dgVar.c);
            jSONObject2.put("DeviceTimeZoneID", dgVar.d);
            if (!Cif.a(dgVar.e) || !Cif.a(dgVar.f)) {
                JSONObject jSONObject3 = new JSONObject();
                if (!Cif.a(dgVar.e)) {
                    jSONObject3.put("ClickUUID", dgVar.e);
                }
                if (!Cif.a(dgVar.f)) {
                    jSONObject3.put("ViewUUID", dgVar.f);
                }
                jSONObject3.put("AdFormat", dgVar.g);
                jSONObject2.put("InstallSource", jSONObject3);
            }
            jSONObject2.put("Installer", dgVar.f3047h);
            if (dgVar.f3048i) {
                jSONObject2.put("HasLaunchIntent", true);
            }
            if (dgVar.j) {
                jSONObject2.put("HasSystemFlag", true);
            }
            jSONObject2.put("Signatures", dgVar.k);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("UserApps", jSONArray);
        return jSONObject;
    }
}
