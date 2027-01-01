package com.newleaf.app.android.victor.ad.mapleAd;

import android.content.Context;
import defpackage.c76;
import defpackage.j2b;
import defpackage.kl3;
import defpackage.m55;
import defpackage.pz2;
import defpackage.tv;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downLoadAdVideoForEpisode$1$1$1", f = "MapleAdManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MapleAdManger$downLoadAdVideoForEpisode$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MapleAdInfo $item;
    final /* synthetic */ String $playUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapleAdManger$downLoadAdVideoForEpisode$1$1$1(Context context, MapleAdInfo mapleAdInfo, String str, Continuation<? super MapleAdManger$downLoadAdVideoForEpisode$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = mapleAdInfo;
        this.$playUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapleAdManger$downLoadAdVideoForEpisode$1$1$1(this.$context, this.$item, this.$playUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MapleAdManger$downLoadAdVideoForEpisode$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        a aVar = a.a;
        Context context = this.$context;
        MapleAdInfo mapleAdInfo = this.$item;
        String str = this.$playUrl;
        pz2 pz2Var = a.f;
        if (pz2Var != null) {
            a.h().getClass();
            kl3.a(pz2Var);
            a.f = null;
        }
        kl3 kl3VarH = a.h();
        String path = tv.z(context).getPath();
        path.getClass();
        pz2 pz2VarB = kl3.b(kl3VarH, str, path, tv.t(str));
        a.f = pz2VarB;
        if (pz2VarB != null) {
            kl3 kl3VarH2 = a.h();
            c76 c76Var = new c76(1, mapleAdInfo, str);
            kl3VarH2.getClass();
            pz2VarB.h(c76Var);
        }
        return Unit.a;
    }
}
