package com.newleaf.app.android.victor.ad.mapleAd;

import android.content.Context;
import com.newleaf.app.android.victor.database.MapleAdRepository;
import defpackage.b46;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.tv;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$downLoadAdVideoForEpisode$1", f = "MapleAdManger.kt", i = {0, 0}, l = {159}, m = "invokeSuspend", n = {"playUrl", "$i$a$-let-MapleAdManger$downLoadAdVideoForEpisode$1$1"}, nl = {162}, s = {"L$0", "I$0"}, v = 2)
final class MapleAdManger$downLoadAdVideoForEpisode$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MapleAdInfo $item;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapleAdManger$downLoadAdVideoForEpisode$1(MapleAdInfo mapleAdInfo, Context context, Continuation<? super MapleAdManger$downLoadAdVideoForEpisode$1> continuation) {
        super(2, continuation);
        this.$item = mapleAdInfo;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapleAdManger$downLoadAdVideoForEpisode$1(this.$item, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MapleAdManger$downLoadAdVideoForEpisode$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            if (a.f != null) {
                rv.r("MapleAdManager", "episodeMapleAd downloading or saving...");
                return Unit.a;
            }
            a aVar = a.a;
            boolean zK = a.k(MapleAdRepository.INSTANCE.getInstance().getMapleAdByChapterId(this.$item.getChapter_id()));
            MapleAdInfo mapleAdInfo = this.$item;
            if (zK) {
                rv.r("MapleAdManager", "have cached episode mapleAd: " + mapleAdInfo.getChapter_id());
                return Unit.a;
            }
            rv.r("MapleAdManager", "download episodeMapleAd " + mapleAdInfo.getChapter_id());
            String play_url = this.$item.getPlay_url();
            if (play_url != null) {
                Context context = this.$context;
                MapleAdInfo mapleAdInfo2 = this.$item;
                a.e(2);
                ex0.a(tv.z(context).getPath());
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                MapleAdManger$downLoadAdVideoForEpisode$1$1$1 mapleAdManger$downLoadAdVideoForEpisode$1$1$1 = new MapleAdManger$downLoadAdVideoForEpisode$1$1$1(context, mapleAdInfo2, play_url, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(play_url);
                this.I$0 = 0;
                this.label = 1;
                if (ki1.S(yg4Var, mapleAdManger$downLoadAdVideoForEpisode$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                rv.r("MapleAdManager", "no episode maple ad info");
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
