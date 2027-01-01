package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import defpackage.g67;
import defpackage.oz;
import defpackage.pu7;
import defpackage.px8;
import defpackage.sf3;
import defpackage.zz0;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements pu7 {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ sf3 b;
    public final /* synthetic */ zz0 c;

    public g(int[] iArr, sf3 sf3Var, zz0 zz0Var) {
        this.a = iArr;
        this.b = sf3Var;
        this.c = zz0Var;
    }

    @Override // defpackage.pu7
    public final void i(int i2) {
        if (oz.t(this.a, i2)) {
            this.b.D(this);
            zz0 zz0Var = this.c;
            if (zz0Var.t() instanceof g67) {
                px8 px8Var = Result.Companion;
                zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
    }
}
