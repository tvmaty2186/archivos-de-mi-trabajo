package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import defpackage.kd1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class g1 {

    @NotNull
    public static final x.b Companion = new x.b();
    public final String a;
    public final Boolean b;
    public final String c;
    public final kd1 d;
    public final kd1 e;
    public final Integer f;
    public final Integer g;

    public /* synthetic */ g1(int i2, String str, Boolean bool, String str2, kd1 kd1Var, kd1 kd1Var2, Integer num, Integer num2) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = kd1Var;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = kd1Var2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
    }
}
