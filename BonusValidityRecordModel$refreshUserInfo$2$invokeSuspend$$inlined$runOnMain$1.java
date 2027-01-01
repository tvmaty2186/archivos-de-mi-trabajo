package com.newleaf.app.android.victor.profile.wallet;

import android.app.Activity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.RewardCoinsEntity;
import defpackage.c94;
import defpackage.ed8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.os6;
import defpackage.vo0;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1", f = "BonusValidityRecordModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ vo0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, vo0 vo0Var) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = vo0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1 bonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1 = new BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0);
        bonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return bonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BonusValidityRecordModel$refreshUserInfo$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Account.WillExpireBonusInfo> lists;
        List lists2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        RewardCoinsEntity rewardCoinsEntity = (RewardCoinsEntity) this.$resp$inlined.data;
        ed8 ed8Var = ed8.a;
        if (rewardCoinsEntity == null || (lists = rewardCoinsEntity.getLists()) == null || !(!lists.isEmpty())) {
            this.this$0.b.setValue(Boxing.boxInt(4));
            ArrayList arrayList = new ArrayList();
            Activity activityD = os6.a.d();
            activityD.getClass();
            if (!c94.b(activityD)) {
                arrayList.add(ed8Var);
            }
            this.this$0.g.setNewData(arrayList);
        } else {
            this.this$0.b.setValue(Boxing.boxInt(-1));
            ArrayList arrayList2 = new ArrayList();
            Activity activityD2 = os6.a.d();
            activityD2.getClass();
            if (!c94.b(activityD2)) {
                arrayList2.add(ed8Var);
            }
            RewardCoinsEntity rewardCoinsEntity2 = (RewardCoinsEntity) this.$resp$inlined.data;
            arrayList2.addAll((rewardCoinsEntity2 == null || (lists2 = rewardCoinsEntity2.getLists()) == null) ? EmptyList.INSTANCE : lists2);
            this.this$0.g.setNewData(arrayList2);
            Boxing.boxBoolean(this.this$0.g.add(new o57(null, 3)));
        }
        return Unit.a;
    }
}
