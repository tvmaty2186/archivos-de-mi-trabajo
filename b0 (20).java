package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class b0 {

    @NotNull
    public static final f.b Companion = new f.b();
    public final d a;
    public final String b;
    public final k1 c;
    public final i d;
    public final i1 e;

    public /* synthetic */ b0(int i2, d dVar, String str, k1 k1Var, i iVar, i1 i1Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = dVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = k1Var;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = iVar;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = i1Var;
        }
    }
}
