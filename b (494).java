package com.mbridge.msdk.mbbanner.common.data;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    private String a;
    private String b;
    private String c = "";
    private int d;
    private int e;

    public b(String str, String str2, int i2, int i3) {
        this.a = str;
        this.b = str2;
        this.d = i2;
        this.e = i3;
    }

    public void a(int i2) {
        this.d = i2;
    }

    public void b(String str) {
        this.b = str;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public String a() {
        return this.c;
    }

    public int b() {
        return this.e;
    }

    public void a(String str) {
        this.c = str;
    }
}
