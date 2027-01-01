package io.adjoe.core.net;

import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.oy1;
import io.adjoe.logger.LogTag;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pe implements m6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3060i;
    public final int j;
    public final Boolean k;
    public final Boolean l;
    public final Boolean m;
    public final Long n;
    public final Long o;
    public final Long p;
    public final Long q;
    public final Long r;
    public final Long s;
    public final Long t;
    public final String u;
    public final String v;
    public final String w;
    public final Integer x;
    public final String y;

    public pe(le leVar) {
        leVar.getClass();
        me meVar = (me) leVar;
        String str = Build.MODEL;
        this.a = str;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        this.b = Build.BRAND;
        this.c = str;
        this.d = Build.ID;
        this.e = Build.CPU_ABI;
        this.f = Double.valueOf(meVar.b);
        this.g = Build.MANUFACTURER;
        StringBuilder sb = new StringBuilder();
        sb.append(meVar.c.x);
        sb.append('x');
        sb.append(meVar.c.y);
        this.f3059h = sb.toString();
        Point point = meVar.c;
        this.f3060i = point.y;
        this.j = point.x;
        this.k = Boolean.TRUE;
        this.l = Boolean.valueOf(meVar.d);
        String str2 = Build.FINGERPRINT;
        str2.getClass();
        this.m = Boolean.valueOf(StringsKt.M(str2, "generic", false));
        this.n = Long.valueOf(Runtime.getRuntime().totalMemory());
        this.o = Long.valueOf(Runtime.getRuntime().freeMemory());
        this.p = Long.valueOf(Runtime.getRuntime().maxMemory());
        this.q = ne.c();
        this.r = ne.d();
        this.s = ne.b();
        this.t = ne.a();
        this.u = io.adjoe.sdk.internal.o.a(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        this.v = TimeZone.getDefault().getID();
        String string = Locale.getDefault().toString();
        string.getClass();
        this.w = string;
        this.x = Integer.valueOf(Runtime.getRuntime().availableProcessors());
        this.y = meVar.e;
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", this.a);
        String str = this.b;
        if (str != null) {
            jSONObjectPut.put("family", str);
        }
        String str2 = this.c;
        if (str2 != null) {
            jSONObjectPut.put("model", str2);
        }
        String str3 = this.d;
        if (str3 != null) {
            jSONObjectPut.put("model_id", str3);
        }
        String str4 = this.e;
        if (str4 != null) {
            jSONObjectPut.put("arch", str4);
        }
        Double d = this.f;
        if (d != null) {
            jSONObjectPut.put("battery_level", d.doubleValue());
        }
        String str5 = this.g;
        if (str5 != null) {
            jSONObjectPut.put("manufacturer", str5);
        }
        String str6 = this.f3059h;
        if (str6 != null) {
            jSONObjectPut.put("screen_resolution", str6);
        }
        jSONObjectPut.put("screen_height_pixels", this.f3060i);
        jSONObjectPut.put("screen_width_pixels", this.j);
        Boolean bool = this.k;
        if (bool != null) {
            jSONObjectPut.put(oy1.ONLINE_EXTRAS_KEY, bool.booleanValue());
        }
        Boolean bool2 = this.l;
        if (bool2 != null) {
            jSONObjectPut.put("charging", bool2.booleanValue());
        }
        Boolean bool3 = this.m;
        if (bool3 != null) {
            jSONObjectPut.put("simulator", bool3.booleanValue());
        }
        Long l = this.n;
        if (l != null) {
            jSONObjectPut.put("memory_size", l.longValue());
        }
        Long l2 = this.o;
        if (l2 != null) {
            jSONObjectPut.put("free_memory", l2.longValue());
        }
        Long l3 = this.p;
        if (l3 != null) {
            jSONObjectPut.put("usable_memory", l3.longValue());
        }
        Long l4 = this.q;
        if (l4 != null) {
            jSONObjectPut.put("storage_size", l4.longValue());
        }
        Long l5 = this.r;
        if (l5 != null) {
            jSONObjectPut.put("free_storage", l5.longValue());
        }
        Long l6 = this.s;
        if (l6 != null) {
            jSONObjectPut.put("external_storage_size", l6.longValue());
        }
        Long l7 = this.t;
        if (l7 != null) {
            jSONObjectPut.put("external_free_storage", l7.longValue());
        }
        String str7 = this.u;
        if (str7 != null) {
            jSONObjectPut.put("boot_time", str7);
        }
        String str8 = this.v;
        if (str8 != null) {
            jSONObjectPut.put("timezone", str8);
        }
        String str9 = this.w;
        if (str9 != null) {
            jSONObjectPut.put(Keys.Auth.LANGUAGE, str9);
        }
        Integer num = this.x;
        if (num != null) {
            jSONObjectPut.put("processor_count", num.intValue());
        }
        String str10 = this.y;
        if (str10 != null) {
            jSONObjectPut.put("device_type", str10);
        }
        return jSONObjectPut;
    }
}
