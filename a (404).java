package com.newleaf.app.android.victor.skin;

import com.opensource.svgaplayer.d;
import defpackage.g46;
import defpackage.rv;
import defpackage.w29;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements w29 {
    public final /* synthetic */ FestivalSkinBean.Resources a;
    public final /* synthetic */ b b;
    public final /* synthetic */ FestivalSkinBean c;

    public a(FestivalSkinBean.Resources resources, b bVar, FestivalSkinBean festivalSkinBean) {
        this.a = resources;
        this.b = bVar;
        this.c = festivalSkinBean;
    }

    @Override // defpackage.w29
    public final void onError() {
        rv.B("getSkinConfigData(), parser svga error");
        if (this.b.a != null) {
            rv.B("skin update error: ".concat("parser svga error"));
        }
    }

    @Override // defpackage.w29
    public final void s(d dVar) {
        dVar.getClass();
        this.a.setSvgaVideoEntity(dVar);
        g46 g46Var = this.b.a;
        if (g46Var != null) {
            g46Var.a(this.c);
        }
    }
}
