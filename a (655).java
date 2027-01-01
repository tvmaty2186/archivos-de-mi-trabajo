package com.mbridge.msdk.foundation.same.net.exception;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a extends Exception {
    public int a;
    public String b;
    public com.mbridge.msdk.foundation.same.net.toolbox.a c;

    public a(int i2, com.mbridge.msdk.foundation.same.net.toolbox.a aVar, String str) {
        this.a = i2;
        this.c = aVar;
        this.b = str;
    }

    public a(int i2, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        this.a = i2;
        this.c = aVar;
    }
}
