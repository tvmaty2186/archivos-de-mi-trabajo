package com.moloco.sdk.internal.ortb.model;

import defpackage.d94;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class z {

    @NotNull
    public static final e.b Companion = new e.b();
    public final String a;
    public final float b;
    public final String c;
    public final b0 d;
    public final String e;
    public final String f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f1645h;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return j1.a;
        }
    }

    public z(int i2, String str, float f, String str2, b0 b0Var, String str3, String str4, Integer num, Integer num2) {
        if (11 != (i2 & 11)) {
            d94.R(i2, 11, y.b);
            throw null;
        }
        this.a = str;
        this.b = f;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = b0Var;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i2 & 128) == 0) {
            this.f1645h = null;
        } else {
            this.f1645h = num2;
        }
    }

    public z(String str, float f, String str2, b0 b0Var, String str3, String str4, Integer num, Integer num2) {
        str.getClass();
        b0Var.getClass();
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = b0Var;
        this.e = str3;
        this.f = str4;
        this.g = num;
        this.f1645h = num2;
    }
}
