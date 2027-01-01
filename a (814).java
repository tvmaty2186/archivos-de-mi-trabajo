package com.mbridge.msdk.config.component.midi.model;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private String a;
    private String b;
    private int d;
    private int e;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1237h;
    private float j;
    private String c = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private int f = 3000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1238i = 1;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            try {
                Object obj = map.get(c.c("116"));
                if (obj != null) {
                    String strValueOf = String.valueOf(obj);
                    if (!TextUtils.isEmpty(strValueOf)) {
                        f(strValueOf);
                    }
                }
                Object obj2 = map.get(c.c(StatisticData.ERROR_CODE_NOT_FOUND));
                if (obj2 != null) {
                    String strValueOf2 = String.valueOf(obj2);
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        a(strValueOf2);
                    }
                }
                Object obj3 = map.get(c.c("122"));
                if (obj3 != null) {
                    String strValueOf3 = String.valueOf(obj3);
                    if (!TextUtils.isEmpty(strValueOf3)) {
                        c(strValueOf3);
                    }
                }
                Object obj4 = map.get(c.c("123"));
                if (obj4 != null) {
                    String strValueOf4 = String.valueOf(obj4);
                    if (!TextUtils.isEmpty(strValueOf4)) {
                        d(strValueOf4);
                    }
                }
                Object obj5 = map.get(c.c("124"));
                if (obj5 != null) {
                    b(String.valueOf(obj5));
                }
                Object obj6 = map.get(c.c("200"));
                if (obj6 != null) {
                    String strValueOf5 = String.valueOf(obj6);
                    if (!TextUtils.isEmpty(strValueOf5)) {
                        e(strValueOf5);
                    }
                }
                a(a(map.get(c.c("215"))));
            } catch (Exception e) {
                q0.b("PlayerModel", e.getMessage(), e);
            }
        }
    }

    public void b(Map<String, Object> map) {
        Map<String, Object> mapB;
        if (map != null) {
            try {
                if (map.containsKey(c.c("162"))) {
                    Object obj = map.get(c.c("162"));
                    if (obj instanceof Map) {
                        mapB = (Map) obj;
                    } else {
                        mapB = obj instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a ? ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) obj).b() : null;
                    }
                    if (mapB == null || mapB.isEmpty()) {
                        return;
                    }
                    Object obj2 = mapB.get("playTimeout");
                    if (obj2 instanceof String) {
                        try {
                            b(Integer.parseInt(obj2.toString()) * 1000);
                        } catch (Throwable th) {
                            q0.b("PlayerModel", th.getMessage());
                        }
                    } else if (obj2 instanceof Integer) {
                        b(((Integer) obj2).intValue() * 1000);
                    }
                    Object obj3 = mapB.get("bufferTimeout");
                    if (!(obj3 instanceof String)) {
                        if (obj3 instanceof Integer) {
                            a(((Integer) obj3).intValue() * 1000);
                        }
                    } else {
                        try {
                            a(Integer.parseInt(obj3.toString()) * 1000);
                        } catch (Throwable th2) {
                            q0.b("PlayerModel", th2.getMessage());
                        }
                    }
                }
            } catch (Exception e) {
                q0.b("PlayerModel", e.getMessage(), e);
            }
        }
    }

    public void c(String str) {
        this.c = str;
    }

    public void d(String str) {
        this.g = str;
    }

    public void e(String str) {
        try {
            this.f1238i = Integer.parseInt(str);
        } catch (Throwable th) {
            q0.b("PlayerModel", th.getMessage());
        }
    }

    public void f(String str) {
        this.a = str;
    }

    public String g() {
        return this.g;
    }

    public float h() {
        return this.j;
    }

    public int i() {
        return this.f1238i;
    }

    public String j() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.f1237h;
    }

    public int f() {
        return this.f;
    }

    public String e() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.f1237h = str;
    }

    public void b(int i2) {
        this.f = i2;
    }

    private float a(Object obj) {
        try {
            String strValueOf = String.valueOf(obj);
            if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equalsIgnoreCase("null")) {
                String[] strArrSplit = strValueOf.split("[xX]");
                if (strArrSplit.length == 2) {
                    float f = Float.parseFloat(strArrSplit[0].trim());
                    float f2 = Float.parseFloat(strArrSplit[1].trim());
                    if (f > 0.0f && f2 > 0.0f) {
                        return f / f2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            int i2 = v0.i(contextD);
            int iH = v0.h(contextD);
            if (i2 <= 0 || iH <= 0) {
                return 0.0f;
            }
            return i2 / iH;
        } catch (Throwable unused2) {
            return 0.0f;
        }
    }

    public void a(String str) {
        this.b = str;
    }

    public int a() {
        return this.e;
    }

    public void a(int i2) {
        this.e = i2;
    }

    public void a(float f) {
        this.j = f;
    }
}
