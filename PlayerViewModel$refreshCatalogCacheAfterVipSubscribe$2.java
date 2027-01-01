package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.CatalogList;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2", f = "PlayerViewModel.kt", i = {}, l = {2026}, m = "invokeSuspend", n = {}, nl = {2027}, s = {}, v = 2)
final class PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2(h hVar, String str, Continuation<? super PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$refreshCatalogCacheAfterVipSubscribe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVarN = h.n(this.this$0);
            String str = this.$bookId;
            this.label = 1;
            obj = n3bVarN.K0(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp == null || baseResp.code != 0) {
            Integer numBoxInt = baseResp != null ? Boxing.boxInt(baseResp.code) : null;
            rv.C("PlayDate", "refreshCatalogCacheAfterVipSubscribe fail " + numBoxInt + "," + this.$bookId);
        } else {
            List<CatalogBean> chapter_lists = ((CatalogList) baseResp.data).getChapter_lists();
            h.p(this.this$0, chapter_lists);
            this.this$0.P0 = ((CatalogList) baseResp.data).getChapter_update_v2();
            h hVar = this.this$0;
            PlayletEntity playletEntity = hVar.E;
            if (playletEntity != null) {
                playletEntity.setLastCatalogUpdateTime(hVar.P0);
            }
            h hVar2 = this.this$0;
            CopyOnWriteArrayList copyOnWriteArrayList = hVar2.t;
            String str2 = this.$bookId;
            synchronized (copyOnWriteArrayList) {
                hVar2.t.clear();
                hVar2.t.addAll(chapter_lists);
                h.s(hVar2, str2, chapter_lists);
                Unit unit = Unit.a;
            }
            h.r(this.this$0, chapter_lists);
            h hVar3 = this.this$0;
            hVar3.O0 = hVar3.P0;
        }
        return Unit.a;
    }
}
