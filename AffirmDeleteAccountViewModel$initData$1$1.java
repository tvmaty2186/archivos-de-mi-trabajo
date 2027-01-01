package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import android.content.Intent;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.c5;
import defpackage.d5;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mh;
import defpackage.mq5;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.yg4;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.AffirmDeleteAccountViewModel$initData$1$1", f = "AffirmDeleteAccountViewModel.kt", i = {0, 0, 0, 0, 0}, l = {72}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "list", "$completion$iv", "$i$a$-run-AffirmDeleteAccountViewModel$initData$1$1$1", "$i$f$runOnMain"}, nl = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
final class AffirmDeleteAccountViewModel$initData$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Intent $inte;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ mh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AffirmDeleteAccountViewModel$initData$1$1(mh mhVar, Intent intent, Continuation<? super AffirmDeleteAccountViewModel$initData$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mhVar;
        this.$inte = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AffirmDeleteAccountViewModel$initData$1$1(this.this$0, this.$inte, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AffirmDeleteAccountViewModel$initData$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            mh mhVar = this.this$0;
            Serializable serializableExtra = this.$inte.getSerializableExtra("extra_account_info");
            mhVar.m = serializableExtra instanceof DeleteAccountInfo ? (DeleteAccountInfo) serializableExtra : null;
            mh mhVar2 = this.this$0;
            DeleteAccountInfo deleteAccountInfo = mhVar2.m;
            if (deleteAccountInfo != null) {
                mhVar2.n = qc4.a.toJson(deleteAccountInfo);
                ArrayList arrayList = new ArrayList();
                if (deleteAccountInfo.getVip_expire() > 0) {
                    String strH0 = mq5.h0((long) (((double) deleteAccountInfo.getVip_expire()) * 1000.0d));
                    String vipTitle = deleteAccountInfo.getVipTitle();
                    if (vipTitle == null) {
                        vipTitle = "";
                    }
                    strH0.getClass();
                    arrayList.add(new d5(vipTitle, strH0));
                }
                if (deleteAccountInfo.getCoins() > 0 || deleteAccountInfo.getBonus() > 0) {
                    int coins = deleteAccountInfo.getCoins();
                    int bonus = deleteAccountInfo.getBonus();
                    c5 c5Var = new c5();
                    c5Var.a = coins;
                    c5Var.b = bonus;
                    arrayList.add(c5Var);
                }
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                AffirmDeleteAccountViewModel$initData$1$1$invokeSuspend$lambda$0$$inlined$runOnMain$1 affirmDeleteAccountViewModel$initData$1$1$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new AffirmDeleteAccountViewModel$initData$1$1$invokeSuspend$lambda$0$$inlined$runOnMain$1(null, mhVar2, arrayList);
                this.L$0 = SpillingKt.nullOutSpilledVariable(deleteAccountInfo);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = SpillingKt.nullOutSpilledVariable(this);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (ki1.S(yg4Var, affirmDeleteAccountViewModel$initData$1$1$invokeSuspend$lambda$0$$inlined$runOnMain$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        b.k("show", "delete_double_check", this.this$0.n);
        return Unit.a;
    }
}
