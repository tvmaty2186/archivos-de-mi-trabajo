package com.newleaf.app.android.victor.common;

import android.app.Activity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.ds5;
import defpackage.ep4;
import defpackage.g3b;
import defpackage.j2b;
import defpackage.m55;
import defpackage.v57;
import defpackage.w34;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.ViewDealUtils$noticeJumpDeal$18", f = "ViewDealUtils.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, nl = {368}, s = {}, v = 2)
final class ViewDealUtils$noticeJumpDeal$18 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appEntry;
    final /* synthetic */ ep4 $data;
    final /* synthetic */ String $from;
    final /* synthetic */ Activity $host;
    final /* synthetic */ ds5 $owner;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewDealUtils$noticeJumpDeal$18(ep4 ep4Var, String str, ds5 ds5Var, Activity activity, String str2, Continuation<? super ViewDealUtils$noticeJumpDeal$18> continuation) {
        super(2, continuation);
        this.$data = ep4Var;
        this.$appEntry = str;
        this.$owner = ds5Var;
        this.$host = activity;
        this.$from = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewDealUtils$noticeJumpDeal$18(this.$data, this.$appEntry, this.$owner, this.$host, this.$from, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ViewDealUtils$noticeJumpDeal$18) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ViewDealUtils$noticeJumpDeal$18 viewDealUtils$noticeJumpDeal$18;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            String strActivityId = this.$data.activityId();
            String str = strActivityId == null ? "" : strActivityId;
            String strActivityUrl = this.$data.activityUrl();
            String str2 = strActivityUrl == null ? "" : strActivityUrl;
            String strActivityVersion = this.$data.activityVersion();
            String str3 = strActivityVersion == null ? "" : strActivityVersion;
            String str4 = this.$appEntry;
            this.label = 1;
            viewDealUtils$noticeJumpDeal$18 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str, str2, str3, str4, viewDealUtils$noticeJumpDeal$18, 16);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            viewDealUtils$noticeJumpDeal$18 = this;
        }
        String str5 = (String) obj;
        if (viewDealUtils$noticeJumpDeal$18.$owner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && str5.length() > 0) {
            int i3 = RewardWebActivity.H;
            w34.A(viewDealUtils$noticeJumpDeal$18.$host, new g3b(str5, viewDealUtils$noticeJumpDeal$18.$from, viewDealUtils$noticeJumpDeal$18.$appEntry, 2));
        }
        return Unit.a;
    }
}
