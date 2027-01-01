package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import defpackage.g67;
import defpackage.pu7;
import defpackage.px8;
import defpackage.sf3;
import defpackage.zz0;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements pu7 {
    public final /* synthetic */ sf3 a;
    public final /* synthetic */ zz0 b;

    public b(d dVar, sf3 sf3Var, zz0 zz0Var) {
        this.a = sf3Var;
        this.b = zz0Var;
    }

    @Override // defpackage.pu7
    public final void i(int i2) {
        sf3 sf3Var = this.a;
        if (d.d(sf3Var)) {
            sf3Var.D(this);
            zz0 zz0Var = this.b;
            if (zz0Var.t() instanceof g67) {
                px8 px8Var = Result.Companion;
                zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
    }
}
