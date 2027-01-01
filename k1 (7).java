package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class k1 {

    @NotNull
    public static final z.b Companion = new z.b();
    public final Boolean a;
    public final c1 b;

    public /* synthetic */ k1(int i2, Boolean bool, c1 c1Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = c1Var;
        }
    }
}
