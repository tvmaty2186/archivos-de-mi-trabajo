package com.newleaf.app.android.victor.actor;

import com.newleaf.app.android.victor.actor.bean.ActorDetailEntity;
import defpackage.hb;
import defpackage.mr6;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.newleaf.app.android.victor.base.mvvm.a {
    public boolean g;
    public String l;
    public ActorDetailEntity m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f1902h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f1903i = new mr6();
    public final mr6 j = new mr6();
    public String k = "";
    public final HashMap n = new HashMap();

    public final void j(String str) {
        str.getClass();
        if (this.g) {
            return;
        }
        this.g = true;
        mr6 mr6Var = this.m == null ? this.b : this.j;
        mr6Var.postValue(1);
        h("/api/ms/hall/actor/qry", new hb(0, this, mr6Var), new ActorDetailViewModel$getActorDetail$2(this, str, mr6Var, null));
    }
}
