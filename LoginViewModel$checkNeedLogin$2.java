package com.newleaf.app.android.victor.login;

import com.google.android.gms.common.Scopes;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import java.util.HashMap;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.login.LoginViewModel$checkNeedLogin$2", f = "LoginViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE}, s = {}, v = 2)
final class LoginViewModel$checkNeedLogin$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap<String, String> $params;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$checkNeedLogin$2(HashMap<String, String> map, a aVar, Continuation<? super LoginViewModel$checkNeedLogin$2> continuation) {
        super(2, continuation);
        this.$params = map;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$checkNeedLogin$2(this.$params, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$checkNeedLogin$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            String str = this.$params.get("sid");
            int i3 = str != null ? Integer.parseInt(str) : 0;
            String str2 = this.$params.get(Scopes.OPEN_ID);
            if (str2 == null) {
                str2 = "";
            }
            this.label = 1;
            obj = gi1Var.I(i3, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        this.this$0.f2126h.postValue(UIStatus.STATE_HIDE_LOADING);
        if (baseResp.isResponceOk()) {
            if (((UpdateUidPopupInfo) baseResp.data).getShowPopup()) {
                UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) baseResp.data;
                updateUidPopupInfo.setLoginParam(this.$params);
                LiveEventBus.get(EventBusConfigKt.EVENT_LOGIN_NEED_SHOW_CHOOSE_DIALOG).post(updateUidPopupInfo);
            } else {
                this.this$0.q(this.$params);
            }
        }
        return Unit.a;
    }
}
