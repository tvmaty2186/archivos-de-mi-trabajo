package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class e implements Serializable {
    private String a;
    private JSONObject d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f1541i;
    private int b = 0;
    private int c = 0;
    private long g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1540h = 604800000;
    private boolean j = false;
    private boolean k = false;
    private long f = System.currentTimeMillis();
    private String e = UUID.randomUUID().toString();

    public e(String str) {
        this.a = str;
    }

    public void a(int i2) {
        this.c = i2;
    }

    public void b(int i2) {
        this.b = i2;
    }

    public void c(long j) {
        this.f = j;
    }

    public long d() {
        return this.g;
    }

    public String g() {
        return this.a;
    }

    public int h() {
        return this.c;
    }

    public JSONObject i() {
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.d = jSONObject2;
        return jSONObject2;
    }

    public h j() {
        return this.f1541i;
    }

    public long k() {
        return this.f1540h;
    }

    public long l() {
        return this.f;
    }

    public int m() {
        return this.b;
    }

    public String n() {
        return this.e;
    }

    public boolean o() {
        return this.k;
    }

    public boolean p() {
        return this.j;
    }

    public void a(JSONObject jSONObject) {
        this.d = jSONObject;
    }

    public void b(long j) {
        this.f1540h = j;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(long j) {
        this.g = j;
    }

    public void a(h hVar) {
        this.f1541i = hVar;
    }

    public void a(boolean z) {
        this.k = z;
    }
}
