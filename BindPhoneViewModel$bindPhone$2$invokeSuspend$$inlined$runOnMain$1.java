package com.newleaf.app.android.victor.login.phone.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.phone.bean.BindPhoneResp;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.phone.viewmodel.BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1", f = "BindPhoneViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $phone$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, b bVar, BaseResp baseResp, String str) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$resp$inlined = baseResp;
        this.$phone$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1 bindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1 = new BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$phone$inlined);
        bindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return bindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindPhoneViewModel$bindPhone$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strO;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.l.setValue(UIStatus.STATE_HIDE_LOADING);
        BaseResp baseResp = this.$resp$inlined;
        if (baseResp == null || !baseResp.isSuccess()) {
            BaseResp baseResp2 = this.$resp$inlined;
            if (baseResp2 == null || baseResp2.code != 20011) {
                if (baseResp2 == null || (strO = baseResp2.msg) == null) {
                    strO = ji1.o(R.string.no_network_check_network);
                } else {
                    if (strO.length() <= 0) {
                        strO = null;
                    }
                    if (strO == null) {
                        strO = ji1.o(R.string.no_network_check_network);
                    }
                }
                rea.j(strO);
            } else {
                this.this$0.k.setValue(PhoneLoginState.CODE_ERROR);
            }
            b bVar = this.this$0;
            String str = bVar.n;
            String str2 = bVar.t == 2 ? "change_phone" : "binding";
            String str3 = this.$phone$inlined;
            BaseResp baseResp3 = this.$resp$inlined;
            String strValueOf = baseResp3 != null ? String.valueOf(baseResp3.code) : null;
            BaseResp baseResp4 = this.$resp$inlined;
            a.n("fail", str, str2, str3, strValueOf, baseResp4 != null ? baseResp4.msg : null);
        } else {
            BindPhoneResp bindPhoneResp = (BindPhoneResp) this.$resp$inlined.data;
            if ((bindPhoneResp != null ? bindPhoneResp.getUserInfo() : null) != null) {
                l lVar = xxa.a;
                BindPhoneResp bindPhoneResp2 = (BindPhoneResp) this.$resp$inlined.data;
                lVar.A0(bindPhoneResp2 != null ? bindPhoneResp2.getUserInfo() : null);
                LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).post(Boxing.boxBoolean(true));
            } else {
                LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).post(Boxing.boxBoolean(false));
            }
            mr6 mr6Var = this.this$0.s;
            BindPhoneResp bindPhoneResp3 = (BindPhoneResp) this.$resp$inlined.data;
            mr6Var.setValue(bindPhoneResp3 != null ? bindPhoneResp3.getVipActivated() : null);
            b bVar2 = this.this$0;
            a.o(bVar2, "success", bVar2.n, bVar2.t == 2 ? "change_phone" : "binding", this.$phone$inlined, 48);
        }
        return Unit.a;
    }
}
