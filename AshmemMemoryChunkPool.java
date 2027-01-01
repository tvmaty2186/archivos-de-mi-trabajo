package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;
import defpackage.dh6;
import defpackage.qx2;
import defpackage.rz;
import defpackage.vg6;
import defpackage.y28;
import defpackage.z28;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
@TargetApi(27)
public class AshmemMemoryChunkPool extends vg6 {
    @qx2
    public AshmemMemoryChunkPool(dh6 dh6Var, y28 y28Var, z28 z28Var) {
        super(dh6Var, y28Var, z28Var);
    }

    @Override // defpackage.cg0
    public final Object a(int i2) {
        return new rz(i2);
    }
}
