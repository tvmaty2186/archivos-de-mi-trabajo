package com.mbridge.msdk.advanced.request;

import androidx.annotation.NonNull;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    private int a;
    private String b;
    private int c;
    private int d;
    private int e;

    public void a(String str) {
        this.b = str;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public String e() {
        return this.b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("NativeAdvancedV3ParamsEntity{reqType=");
        sb.append(this.a);
        sb.append(", session_id='");
        sb.append(this.b);
        sb.append("', offset=");
        sb.append(this.c);
        sb.append(", expectWidth=");
        sb.append(this.d);
        sb.append(", expectHeight=");
        return v10.g(sb, this.e, '}');
    }

    public int a() {
        return this.e;
    }

    public void b(int i2) {
        this.d = i2;
    }

    public void c(int i2) {
        this.c = i2;
    }

    public void d(int i2) {
        this.a = i2;
    }

    public void a(int i2) {
        this.e = i2;
    }
}
