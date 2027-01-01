package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.view.TextureView;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import defpackage.ej;
import defpackage.hya;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.t4b;
import defpackage.zy5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements t4b {
    public final /* synthetic */ d a;

    public b(d dVar) {
        this.a = dVar;
    }

    @Override // defpackage.t4b
    public final void e(TextureView textureView, int i2) {
        zy5 zy5Var = zy5.a;
        d dVar = this.a;
        zy5Var.f("ForYouNewBookFragment", "onStartPlay listened=su position-->" + i2 + ", renderView-->" + textureView + ",sid=" + dVar.t);
        dVar.v = i2;
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$startPlay$1(dVar, i2, textureView, null), 3);
    }

    @Override // defpackage.t4b
    public final void f() {
        zy5 zy5Var = zy5.a;
        d dVar = this.a;
        zy5Var.f("ForYouNewBookFragment", "videoStartRendering=su,sid=" + dVar.t);
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$videoStartRendering$1(dVar, null), 3);
    }

    @Override // defpackage.t4b
    public final void g(InfoBean infoBean) {
        if (infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            d dVar = this.a;
            dVar.u = extraValue;
            ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onProgress$1(dVar, infoBean.getExtraValue(), null), 3);
        }
    }

    @Override // defpackage.t4b
    public final void j(int i2) {
        zy5.a.f("ForYouNewBookFragment", "onPlayStateChange, state-->" + i2);
        d dVar = this.a;
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onPlayStateChange$1(dVar, i2, null), 3);
    }

    @Override // defpackage.t4b
    public final void onClick() {
        d dVar = this.a;
        ej ejVar = dVar.q;
        if (ejVar == null || !ejVar.v) {
            dVar.r = true;
            dVar.l(false);
        } else {
            dVar.r = false;
            dVar.p(true);
        }
    }

    @Override // defpackage.t4b
    public final void onCompletion() {
        zy5 zy5Var = zy5.a;
        d dVar = this.a;
        zy5Var.f("ForYouNewBookFragment", "onCompletion,sid=" + dVar.t);
        dVar.s = true;
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onCompletion$1(dVar, null), 3);
    }

    @Override // defpackage.t4b
    public final void onError(int i2, String str) {
        str.getClass();
        zy5.a.e("ForYouNewBookFragment", jl5.f(i2, "onError, errorCode-->", ", errorMsg-->", str));
        d dVar = this.a;
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onError$1(dVar, i2, str, null), 3);
    }

    @Override // defpackage.t4b
    public final void onLoadingBegin() {
        zy5.a.f("ForYouNewBookFragment", "onLoadingBegin");
        d dVar = this.a;
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onLoadingBegin$1(dVar, true, null), 3);
    }

    @Override // defpackage.t4b
    public final void onLoadingEnd() {
        zy5.a.f("ForYouNewBookFragment", "onLoadingEnd, bufferTime-->");
        d dVar = this.a;
        dVar.w.c();
        d.j(dVar, "loading_end");
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onLoadingEnd$1(dVar, null), 3);
    }

    @Override // defpackage.t4b
    public final void onPrepared() {
        zy5 zy5Var = zy5.a;
        d dVar = this.a;
        zy5Var.f("ForYouNewBookFragment", "onPrepared,sid=" + dVar.t);
        ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$mVideoListener$1$onPrepared$1(dVar, null), 3);
    }
}
