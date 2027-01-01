package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.deeplink.b;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kz0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdvertisingIdClient.Info f3539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f3540i;
    public String j;
    public final int m;
    public final /* synthetic */ lz0 q;
    public double k = 0.0d;
    public boolean l = false;
    public final int[] n = {1, 3, 10, 20, 60, 120, 300};
    public int o = 0;
    public int p = 0;

    public kz0(lz0 lz0Var, String str, String str2, int i2, Application application) {
        AdvertisingIdClient.Info advertisingIdInfo;
        this.q = lz0Var;
        this.a = str;
        this.b = str2;
        this.f3540i = application;
        this.m = i2;
        try {
            this.e = application.getPackageManager().getPackageInfo(application.getPackageName(), 128).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            this.e = "4.3.20";
            a(e);
        }
        this.g = this.e;
        this.f = String.valueOf(Build.VERSION.RELEASE);
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(application.getApplicationContext());
        } catch (GooglePlayServicesNotAvailableException e2) {
            a(e2);
            advertisingIdInfo = null;
        } catch (GooglePlayServicesRepairableException e3) {
            a(e3);
            advertisingIdInfo = null;
        } catch (IOException e4) {
            a(e4);
            advertisingIdInfo = null;
        } catch (Exception | NoClassDefFoundError | Error unused) {
            advertisingIdInfo = null;
        }
        this.f3539h = advertisingIdInfo;
        if (advertisingIdInfo != null) {
            this.c = advertisingIdInfo.getId();
            this.d = this.f3539h.isLimitAdTrackingEnabled() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
    }

    public static void a(Exception exc) {
        try {
            lt8.a.n("error", "gp", "", "", "", "google ddl parseFail " + exc.toString(), 0, -1L, -1, b.I.z);
        } catch (Exception unused) {
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            this.l = jSONObject.getBoolean("attributed");
            JSONArray jSONArray = jSONObject.getJSONArray("ad_events");
            if (!this.l) {
                lt8.a.n("gp_end", "gp", "normal", "", "", "attributed = false", 0, -1L, -1, b.I.z);
                return;
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                double d = jSONObject2.getDouble("timestamp");
                jSONObject2.getString("campaign_type");
                if (d > this.k) {
                    this.k = d;
                    jSONObject2.getString("campaign_id");
                    jSONObject2.getString("campaign_name");
                    this.j = jSONObject2.getString("ad_group_id");
                    jSONObject2.getString("ad_group_name");
                }
            }
            this.q.f3609i = jSONObject.toString();
        } catch (JSONException e) {
            a(e);
        }
    }
}
