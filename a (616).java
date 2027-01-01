package com.mbridge.msdk.dycreator.error;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private int a;
    private String b;

    public a(b bVar) {
        if (bVar != null) {
            this.a = bVar.g();
            this.b = bVar.h();
        }
    }

    public String toString() {
        return v10.g(new StringBuilder("DyError{errorCode="), this.a, '}');
    }

    public a(int i2, String str) {
        this.a = i2;
        this.b = str;
    }
}
