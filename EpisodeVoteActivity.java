package com.newleaf.app.android.victor.common.vote;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.bjb;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.r34;
import defpackage.x7;
import defpackage.xa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/EpisodeVoteActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lx7;", "Lbjb;", "<init>", "()V", "sa2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodeVoteActivity extends BaseVMActivity<x7, bjb> {
    public static final /* synthetic */ int E = 0;

    public EpisodeVoteActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_episode_vote_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Intent intent = getIntent();
        Arguments arguments = intent != null ? (Arguments) intent.getParcelableExtra("argument_extra") : null;
        Arguments arguments2 = arguments != null ? arguments : null;
        EpisodeVoteChannelFragment episodeVoteChannelFragment = new EpisodeVoteChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("argument_extra", arguments2);
        episodeVoteChannelFragment.setArguments(bundle);
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.d(R.id.fc_container, episodeVoteChannelFragment, "VoteFragment");
        aVar.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        r34.g(getOnBackPressedDispatcher(), this, new kp2(this, 15));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return bjb.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        LiveEventBus.get(EventBusConfigKt.EVENT_VOTE_SHOW_APP_RATE_DIALOG, String.class).observe(this, new xa(this, 16));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == 106) {
            setResult(106, intent);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((bjb) D()).g("main_scene", "ranking_vote_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a aVarD = D();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarD, "main_scene", "ranking_vote_page", cVar.a, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        com.newleaf.app.android.victor.fcm.b.d = null;
        cVar.s1("ranking_vote_page");
    }
}
