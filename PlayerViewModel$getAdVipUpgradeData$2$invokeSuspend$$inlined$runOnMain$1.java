package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mq5;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $errorAction$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function0 $successAction$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, h hVar, BaseResp baseResp, Function0 function0, Function1 function1) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$resp$inlined = baseResp;
        this.$successAction$inlined = function0;
        this.$errorAction$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1 playerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1 = new PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$successAction$inlined, this.$errorAction$inlined);
        playerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return playerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<VipSkuDetail> upgradeVipList;
        List<VipSkuDetail> upgradeVipList2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.o1 = false;
        if (this.$resp$inlined.isResponceOk()) {
            UpgradeVipBean upgradeVipBean = (UpgradeVipBean) this.$resp$inlined.data;
            com.newleaf.app.android.victor.marketing.a.a.d(upgradeVipBean != null ? upgradeVipBean.getPopupBundleSwitch() : null, "vip_upgrade");
        }
        if (!this.$resp$inlined.isResponceOk() || ((UpgradeVipBean) this.$resp$inlined.data).getCurrentVip() == null || (upgradeVipList = ((UpgradeVipBean) this.$resp$inlined.data).getUpgradeVipList()) == null || !(!upgradeVipList.isEmpty())) {
            Function1 function1 = this.$errorAction$inlined;
            if (function1 != null) {
                function1.invoke(null);
            }
        } else {
            h hVar = this.this$0;
            UpgradeVipBean upgradeVipBean2 = (UpgradeVipBean) this.$resp$inlined.data;
            hVar.m1 = upgradeVipBean2;
            if (upgradeVipBean2 != null && (upgradeVipList2 = upgradeVipBean2.getUpgradeVipList()) != null) {
                mq5.j(upgradeVipList2, null);
            }
            Function0 function0 = this.$successAction$inlined;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.a;
    }
}
