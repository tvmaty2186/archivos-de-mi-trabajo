package com.newleaf.app.android.victor.webReward.fragment;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.ca;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.t3b;
import defpackage.v57;
import defpackage.w34;
import defpackage.ws1;
import defpackage.yk5;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.fragment.WebFragment2$observe$6$1$5", f = "WebFragment2.kt", i = {}, l = {882}, m = "invokeSuspend", n = {}, nl = {887}, s = {}, v = 2)
final class WebFragment2$observe$6$1$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<String> $activityId;
    final /* synthetic */ Ref$ObjectRef<String> $activityUrl;
    final /* synthetic */ Ref$ObjectRef<String> $activityVersion;
    final /* synthetic */ FragmentActivity $it;
    final /* synthetic */ yk5 $jumpPosData;
    final /* synthetic */ ds5 $owner;
    int label;
    final /* synthetic */ WebFragment2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFragment2$observe$6$1$5(Ref$ObjectRef<String> ref$ObjectRef, Ref$ObjectRef<String> ref$ObjectRef2, Ref$ObjectRef<String> ref$ObjectRef3, ds5 ds5Var, WebFragment2 webFragment2, FragmentActivity fragmentActivity, yk5 yk5Var, Continuation<? super WebFragment2$observe$6$1$5> continuation) {
        super(2, continuation);
        this.$activityId = ref$ObjectRef;
        this.$activityUrl = ref$ObjectRef2;
        this.$activityVersion = ref$ObjectRef3;
        this.$owner = ds5Var;
        this.this$0 = webFragment2;
        this.$it = fragmentActivity;
        this.$jumpPosData = yk5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebFragment2$observe$6$1$5(this.$activityId, this.$activityUrl, this.$activityVersion, this.$owner, this.this$0, this.$it, this.$jumpPosData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebFragment2$observe$6$1$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebFragment2$observe$6$1$5 webFragment2$observe$6$1$5;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            String str = this.$activityId.element;
            String str2 = str == null ? "" : str;
            String str3 = this.$activityUrl.element;
            String str4 = str3 == null ? "" : str3;
            String str5 = this.$activityVersion.element;
            String str6 = str5 == null ? "" : str5;
            this.label = 1;
            webFragment2$observe$6$1$5 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str2, str4, str6, "earnRewardBanner", webFragment2$observe$6$1$5, 16);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            webFragment2$observe$6$1$5 = this;
        }
        String str7 = (String) obj;
        if (webFragment2$observe$6$1$5.$owner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && str7.length() > 0) {
            ca caVar = webFragment2$observe$6$1$5.this$0.E;
            int i3 = RewardWebActivity.H;
            caVar.b(w34.H(webFragment2$observe$6$1$5.$it, new t3b(4, str7, webFragment2$observe$6$1$5.$jumpPosData)));
        }
        return Unit.a;
    }
}
