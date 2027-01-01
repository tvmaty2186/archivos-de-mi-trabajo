package com.newleaf.app.android.victor.common.vote.v2;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.os6;
import defpackage.px8;
import defpackage.v57;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteFragmentV2$openVoteTaskPanel$1", f = "EpisodeVoteFragmentV2.kt", i = {0}, l = {170}, m = "invokeSuspend", n = {"$this$launch"}, nl = {174}, s = {"L$0"}, v = 2)
final class EpisodeVoteFragmentV2$openVoteTaskPanel$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityInfo $activityInfo;
    final /* synthetic */ ds5 $owner;
    final /* synthetic */ String $sourceUrl;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EpisodeVoteFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteFragmentV2$openVoteTaskPanel$1(ActivityInfo activityInfo, String str, ds5 ds5Var, EpisodeVoteFragmentV2 episodeVoteFragmentV2, Continuation<? super EpisodeVoteFragmentV2$openVoteTaskPanel$1> continuation) {
        super(2, continuation);
        this.$activityInfo = activityInfo;
        this.$sourceUrl = str;
        this.$owner = ds5Var;
        this.this$0 = episodeVoteFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EpisodeVoteFragmentV2$openVoteTaskPanel$1 episodeVoteFragmentV2$openVoteTaskPanel$1 = new EpisodeVoteFragmentV2$openVoteTaskPanel$1(this.$activityInfo, this.$sourceUrl, this.$owner, this.this$0, continuation);
        episodeVoteFragmentV2$openVoteTaskPanel$1.L$0 = obj;
        return episodeVoteFragmentV2$openVoteTaskPanel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteFragmentV2$openVoteTaskPanel$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EpisodeVoteFragmentV2$openVoteTaskPanel$1 episodeVoteFragmentV2$openVoteTaskPanel$1;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
            com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
            String activityId = this.$activityInfo.getActivityId();
            String str = activityId == null ? "" : activityId;
            String str2 = this.$sourceUrl;
            String version = this.$activityInfo.getVersion();
            String str3 = version == null ? "" : version;
            this.L$0 = ws1Var;
            this.label = 1;
            episodeVoteFragmentV2$openVoteTaskPanel$1 = this;
            obj = com.newleaf.app.android.victor.webReward.b.o(bVarP, str, str2, str3, "voteTask", episodeVoteFragmentV2$openVoteTaskPanel$1, 16);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            episodeVoteFragmentV2$openVoteTaskPanel$1 = this;
        }
        String str4 = (String) obj;
        if (episodeVoteFragmentV2$openVoteTaskPanel$1.$owner.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && !StringsKt.V(str4)) {
            EpisodeVoteFragmentV2 episodeVoteFragmentV2 = episodeVoteFragmentV2$openVoteTaskPanel$1.this$0;
            try {
                px8 px8Var = Result.Companion;
                VoteRewardWebDialog voteRewardWebDialog = new VoteRewardWebDialog();
                Bundle bundle = new Bundle();
                bundle.putString("webUrl", str4);
                voteRewardWebDialog.setArguments(bundle);
                Activity activityD = os6.a.d();
                activityD.getClass();
                w supportFragmentManager = ((FragmentActivity) activityD).getSupportFragmentManager();
                supportFragmentManager.getClass();
                voteRewardWebDialog.D(supportFragmentManager);
                if (voteRewardWebDialog.c) {
                    episodeVoteFragmentV2.f1937i = voteRewardWebDialog;
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        return Unit.a;
    }
}
