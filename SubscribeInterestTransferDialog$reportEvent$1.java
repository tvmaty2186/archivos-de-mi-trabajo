package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.content.Context;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.qc4;
import defpackage.u8b;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.SubscribeInterestTransferDialog$reportEvent$1", f = "SubscribeInterestTransferDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SubscribeInterestTransferDialog$reportEvent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeInterestTransferDialog$reportEvent$1(i iVar, String str, Continuation<? super SubscribeInterestTransferDialog$reportEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = iVar;
        this.$action = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribeInterestTransferDialog$reportEvent$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeInterestTransferDialog$reportEvent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Activity activityD;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Context context = this.this$0.d;
        if (context instanceof Activity) {
            context.getClass();
            activityD = (Activity) context;
        } else {
            activityD = os6.a.d();
        }
        OwnedUserInfo ownedUserInfo = this.this$0.j;
        String json = ownedUserInfo != null ? qc4.a.toJson(ownedUserInfo) : "info is empty";
        String str = this.$action;
        i iVar = this.this$0;
        String str2 = iVar.f1970h;
        String str3 = iVar.f1971i;
        int iE = activityD != null ? u8b.e(activityD) : 1;
        str.getClass();
        try {
            lt8.a.h0(iE, str, "vip_membership_exist_uid_matched", str2 == null ? "" : str2, str3 == null ? "" : str3, json);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
