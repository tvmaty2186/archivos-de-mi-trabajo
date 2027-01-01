package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/player/bean/PlayRetainBean;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/base/BaseResp;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getExitRetainBean$2$recommendResp$1", f = "PlayerViewModel.kt", i = {}, l = {2836}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class PlayerViewModel$getExitRetainBean$2$recommendResp$1 extends SuspendLambda implements Function2<ws1, Continuation<? super BaseResp<PlayRetainBean>>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $exitRetain;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getExitRetainBean$2$recommendResp$1(String str, String str2, String str3, Continuation<? super PlayerViewModel$getExitRetainBean$2$recommendResp$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$chapterId = str2;
        this.$exitRetain = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getExitRetainBean$2$recommendResp$1(this.$bookId, this.$chapterId, this.$exitRetain, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super BaseResp<PlayRetainBean>> continuation) {
        return ((PlayerViewModel$getExitRetainBean$2$recommendResp$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        n3b n3bVar = (n3b) ji1.n(n3b.class);
        String str = this.$bookId;
        String str2 = this.$chapterId;
        String str3 = this.$exitRetain;
        this.label = 1;
        Object objZ = n3bVar.Z(str, str2, str3, this);
        return objZ == coroutine_suspended ? coroutine_suspended : objZ;
    }
}
