package io.adjoe.core.net;

import android.content.Context;
import android.os.Build;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeExtensions;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z5 extends i1 {
    public boolean A = false;
    public boolean B = false;
    public PlaytimeExtensions C = null;
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3072i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public String s;
    public String t;
    public String u;
    public String v;
    public int w;
    public boolean x;
    public String y;
    public boolean z;

    public z5(Context context, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        Playtime playtime = Playtime.INSTANCE;
        this.b = 40502200;
        this.c = "4.5.2";
        this.d = context.getPackageName();
        this.e = Build.PRODUCT;
        this.f = Build.DEVICE;
        this.g = io.adjoe.sdk.internal.o.c();
        this.f3071h = System.getProperty("os.version");
        this.f3072i = Build.VERSION.SDK_INT;
        this.j = io.adjoe.sdk.internal.o.e(context);
        this.k = str2;
        String strL = io.adjoe.sdk.internal.o.l(context);
        this.l = "unknown".equals(strL) ? io.adjoe.sdk.internal.o.h(context) : strL;
        this.m = Locale.getDefault().toString();
        this.n = "android";
        this.o = str3;
        this.p = io.adjoe.sdk.internal.o.t(context);
        this.u = str4;
        this.q = Cif.a(str5) ? null : str5;
        this.r = z;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0098  */
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("SDKHash", this.a);
        jSONObject.put("SDKVersion", this.b);
        jSONObject.put("SDKVersionName", this.c);
        jSONObject.put("AppID", this.d);
        jSONObject.put("ProductName", this.e);
        jSONObject.put("DeviceName", this.f);
        jSONObject.put("IsRooted", this.g);
        jSONObject.put("OsVersion", this.f3071h);
        jSONObject.put("ApiLevel", this.f3072i);
        jSONObject.put("DeviceType", this.j);
        jSONObject.put("DisplayResolution", this.k);
        jSONObject.put("Country", this.l);
        jSONObject.put("LocaleCode", this.m);
        jSONObject.put("Platform", this.n);
        jSONObject.put("DeviceIDHash", this.o);
        jSONObject.put("UsageAllowed", this.p);
        jSONObject.put("DeviceID", this.u);
        jSONObject.put("ExternalUserID", this.q);
        jSONObject.put("Timezone", io.adjoe.sdk.internal.o.b());
        String language = Locale.getDefault().getLanguage();
        if (language != null) {
            switch (language) {
                case "de":
                case "en":
                case "es":
                case "fr":
                case "in":
                case "it":
                case "ja":
                case "ko":
                case "pl":
                case "pt":
                case "tr":
                    break;
                default:
                    language = "en";
                    break;
            }
        } else {
            language = "en";
        }
        jSONObject.put("Language", language);
        if (this.A) {
            jSONObject.put("ProvidedGender", this.s);
            jSONObject.put("ProvidedDayOfBirth", this.t);
        }
        if (this.B) {
            jSONObject.put("AcceptanceDate", this.v);
            jSONObject.put("AcceptanceVersion", this.w);
            jSONObject.put("Accepted", this.x);
            if (this.r && !Cif.a(this.y)) {
                jSONObject.put("Apps", this.y);
            }
            jSONObject.put("FullAppList", this.z);
        }
        PlaytimeExtensions playtimeExtensions = this.C;
        if (playtimeExtensions != null) {
            jSONObject.put("Extension", playtimeExtensions.toJson());
        }
        return jSONObject;
    }
}
