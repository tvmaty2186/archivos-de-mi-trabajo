package com.bumptech.glide;

import android.content.Context;
import com.newleaf.app.android.victor.base.CustomGlideModule;
import defpackage.g94;
import defpackage.kd7;
import defpackage.kr8;
import defpackage.mk3;
import defpackage.ov8;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final CustomGlideModule r = new CustomGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
    }

    @Override // defpackage.kd7
    public final void M(Context context, g94 g94Var) {
        this.r.M(context, g94Var);
    }

    @Override // defpackage.kd7
    public final boolean N() {
        this.r.getClass();
        return false;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final HashSet O() {
        HashSet hashSet = new HashSet();
        hashSet.add(kd7.class);
        return hashSet;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final ov8 P() {
        return new mk3(11);
    }

    @Override // defpackage.c94
    public final void z(Context context, a aVar, kr8 kr8Var) {
        this.r.z(context, aVar, kr8Var);
    }
}
