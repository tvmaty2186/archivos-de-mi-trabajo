package com.mbridge.msdk.foundation.entity;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class i implements Serializable {
    private int a;
    private String b;
    private String c;

    public i(String str, String str2, int i2) {
        this.b = str;
        this.c = str2;
        this.a = i2;
    }

    public String d() {
        return this.b;
    }

    public String g() {
        return this.c;
    }
}
