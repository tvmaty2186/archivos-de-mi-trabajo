package com.newleaf.app.android.victor.common.vote;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.v57;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.CurVoteCountView$1$1$1", f = "CurVoteCountView.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, nl = {69}, s = {}, v = 2)
public final class CurVoteCountView$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityInfo $it;
    final /* synthetic */ ds5 $owner;
    int label;
    final /* synthetic */ CurVoteCountView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurVoteCountView$1$1$1(ActivityInfo activityInfo, ds5 ds5Var, CurVoteCountView curVoteCountView, Continuation<? super CurVoteCountView$1$1$1> continuation) {
        super(2, continuation);
        this.$it = activityInfo;
        this.$owner = ds5Var;
        this.this$0 = curVoteCountView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CurVoteCountView$1$1$1(this.$it, this.$owner, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CurVoteCountView$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CurVoteCountView$1$1$1 curVoteCountView$1$1$1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            String activityId = this.$it.getActivityId();
            String str = activityId == null ? "" : activityId;
            String activityUrl = this.$it.getActivityUrl();
            String str2 = activityUrl == null ? "" : activityUrl;
            String version = this.$it.getVersion();
            String str3 = version == null ? "" : version;
            this.label = 1;
            curVoteCountView$1$1$1 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str, str2, str3, "voteTask", curVoteCountView$1$1$1, 16);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            curVoteCountView$1$1$1 = this;
        }
        String str4 = (String) obj;
        if (curVoteCountView$1$1$1.$owner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && curVoteCountView$1$1$1.this$0.isAttachedToWindow() && !StringsKt.V(str4)) {
            VoteRewardWebDialog voteRewardWebDialog = new VoteRewardWebDialog();
            Bundle bundle = new Bundle();
            bundle.putString("webUrl", str4);
            voteRewardWebDialog.setArguments(bundle);
            Activity activityD = os6.a.d();
            activityD.getClass();
            w supportFragmentManager = ((FragmentActivity) activityD).getSupportFragmentManager();
            supportFragmentManager.getClass();
            voteRewardWebDialog.D(supportFragmentManager);
        }
        return Unit.a;
    }
}
