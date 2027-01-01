package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class c1 {

    @NotNull
    public static final u.b Companion = new u.b();
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Float d;
    public final Boolean e;

    public /* synthetic */ c1(int i2, Boolean bool, Boolean bool2, Boolean bool3, Float f, Boolean bool4) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = f;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool4;
        }
    }
}
