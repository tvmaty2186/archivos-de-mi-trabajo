package com.vungle.ads.internal.ui;

import android.content.Intent;
import defpackage.px8;
import defpackage.y02;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements com.vungle.ads.internal.presenter.y {
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    public final Pair a(Intent intent) {
        Object objH;
        intent.getClass();
        l lVar = this.a;
        try {
            px8 px8Var = Result.Companion;
            lVar.g.set(true);
            lVar.startActivityForResult(intent, 10001);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        l lVar2 = this.a;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl == null) {
            return new Pair(Boolean.TRUE, null);
        }
        lVar2.g.set(false);
        return new Pair(Boolean.FALSE, thM809exceptionOrNullimpl.getLocalizedMessage());
    }
}
