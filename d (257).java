package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private String f;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1457h;
    private int a = 1;
    private int b = 1;
    private int c = 0;
    private int d = 30;
    private int e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1458i = 0;

    public static d a(String str) {
        Exception e;
        d dVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.b(jSONObject.optString("h_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f));
                dVar.c(jSONObject.optString("t_d", com.mbridge.msdk.foundation.same.net.utils.d.h().k));
                dVar.c(jSONObject.optInt("t_p", com.mbridge.msdk.foundation.same.net.utils.d.h().o));
                dVar.d(jSONObject.optInt("type", 1));
                dVar.b(jSONObject.optInt("d_t", 30));
                dVar.a(jSONObject.optInt("d_a", 0));
                return dVar;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return dVar;
            }
        } catch (Exception e3) {
            e = e3;
            dVar = null;
        }
    }

    public int b() {
        return this.d;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.g;
    }

    public int e() {
        return this.f1457h;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(int i2) {
        this.f1458i = i2;
    }

    public void b(String str) {
        this.f = str;
    }

    public void c(int i2) {
        this.f1457h = i2;
    }

    public int a() {
        return this.c;
    }

    public void a(int i2) {
        this.c = i2;
    }
}
