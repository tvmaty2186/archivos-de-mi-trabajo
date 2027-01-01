package com.newleaf.app.android.victor.webReward.fragment;

import android.content.Context;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.t3b;
import defpackage.v57;
import defpackage.w34;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.fragment.WebFragment2$processWebMessage$3$22$2", f = "WebFragment2.kt", i = {}, l = {1581}, m = "invokeSuspend", n = {}, nl = {1589}, s = {}, v = 2)
final class WebFragment2$processWebMessage$3$22$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBannerInfo $bannerData;
    final /* synthetic */ ds5 $owner;
    int label;
    final /* synthetic */ WebFragment2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFragment2$processWebMessage$3$22$2(HallBannerInfo hallBannerInfo, ds5 ds5Var, WebFragment2 webFragment2, Continuation<? super WebFragment2$processWebMessage$3$22$2> continuation) {
        super(2, continuation);
        this.$bannerData = hallBannerInfo;
        this.$owner = ds5Var;
        this.this$0 = webFragment2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebFragment2$processWebMessage$3$22$2(this.$bannerData, this.$owner, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebFragment2$processWebMessage$3$22$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebFragment2$processWebMessage$3$22$2 webFragment2$processWebMessage$3$22$2;
        BannerJumpParam jump_param;
        String version;
        BannerJumpParam jump_param2;
        String activity_url;
        BannerJumpParam jump_param3;
        String activity_id;
        Context context;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            HallBannerInfo hallBannerInfo = this.$bannerData;
            String str = (hallBannerInfo == null || (jump_param3 = hallBannerInfo.getJump_param()) == null || (activity_id = jump_param3.getActivity_id()) == null) ? "" : activity_id;
            HallBannerInfo hallBannerInfo2 = this.$bannerData;
            String str2 = (hallBannerInfo2 == null || (jump_param2 = hallBannerInfo2.getJump_param()) == null || (activity_url = jump_param2.getActivity_url()) == null) ? "" : activity_url;
            HallBannerInfo hallBannerInfo3 = this.$bannerData;
            String str3 = (hallBannerInfo3 == null || (jump_param = hallBannerInfo3.getJump_param()) == null || (version = jump_param.getVersion()) == null) ? "" : version;
            String str4 = Intrinsics.b(lt8.a.a, "earn_rewards") ? "earnRewardBanner" : "h5Banner";
            this.label = 1;
            webFragment2$processWebMessage$3$22$2 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str, str2, str3, str4, webFragment2$processWebMessage$3$22$2, 16);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            webFragment2$processWebMessage$3$22$2 = this;
        }
        String str5 = (String) obj;
        if (webFragment2$processWebMessage$3$22$2.$owner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && str5.length() > 0 && (context = webFragment2$processWebMessage$3$22$2.this$0.getContext()) != null) {
            HallBannerInfo hallBannerInfo4 = webFragment2$processWebMessage$3$22$2.$bannerData;
            int i3 = RewardWebActivity.H;
            w34.A(context, new t3b(5, str5, hallBannerInfo4));
        }
        return Unit.a;
    }
}
