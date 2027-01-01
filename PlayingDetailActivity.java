package com.newleaf.app.android.victor.hall;

import android.os.Bundle;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity$observe$lambda$1$$inlined$withOnResumed$1;
import defpackage.h6;
import defpackage.jc7;
import defpackage.lt8;
import defpackage.qc9;
import defpackage.x57;
import defpackage.yt9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/PlayingDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lh6;", "Lx57;", "<init>", "()V", "u57", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayingDetailActivity extends BaseVMActivity<h6, x57> {
    public static final /* synthetic */ int G = 0;
    public PlayingDetailFragment E;
    public yt9 F;

    public PlayingDetailActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_playing_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        K();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: oz7
            public final /* synthetic */ PlayingDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                PlayingDetailActivity playingDetailActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = PlayingDetailActivity.G;
                        playingDetailActivity.K();
                        break;
                    default:
                        String str = (String) obj;
                        int i5 = PlayingDetailActivity.G;
                        try {
                            yt9 yt9Var = playingDetailActivity.F;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            playingDetailActivity.F = ki1.C(b.a(playingDetailActivity), null, null, new PlayingDetailActivity$observe$lambda$1$$inlined$withOnResumed$1(playingDetailActivity, null, playingDetailActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: oz7
            public final /* synthetic */ PlayingDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                PlayingDetailActivity playingDetailActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = PlayingDetailActivity.G;
                        playingDetailActivity.K();
                        break;
                    default:
                        String str = (String) obj;
                        int i6 = PlayingDetailActivity.G;
                        try {
                            yt9 yt9Var = playingDetailActivity.F;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            playingDetailActivity.F = ki1.C(b.a(playingDetailActivity), null, null, new PlayingDetailActivity$observe$lambda$1$$inlined$withOnResumed$1(playingDetailActivity, null, playingDetailActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                }
            }
        });
    }

    public final void K() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_pre_page_name", this.D);
            bundle.putString(RequestParameters.POSITION, getIntent().getStringExtra(RequestParameters.POSITION));
            bundle.putSerializable("playletEntity", getIntent().getSerializableExtra("playletEntity"));
            bundle.putString("report_info", getIntent().getStringExtra("report_info"));
            bundle.putString("forURecommendReason", getIntent().getStringExtra("forURecommendReason"));
            PlayingDetailFragment playingDetailFragment = new PlayingDetailFragment();
            playingDetailFragment.setArguments(bundle);
            this.E = playingDetailFragment;
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            PlayingDetailFragment playingDetailFragment2 = this.E;
            playingDetailFragment2.getClass();
            aVar.d(R.id.fl_container, playingDetailFragment2, null);
            aVar.f(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        qc9 qc9Var = qc9.a;
        qc9.c();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        super.onPause();
        x57 x57Var = (x57) D();
        String str2 = this.D;
        if (Intrinsics.b(str2, "for_you")) {
            str = "main_play_scene";
        } else {
            Intrinsics.b(str2, "player");
            str = "chap_play_scene";
        }
        x57Var.g(str, "story_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a aVarD = D();
        String str2 = this.D;
        if (Intrinsics.b(str2, "for_you")) {
            str = "main_play_scene";
        } else {
            Intrinsics.b(str2, "player");
            str = "chap_play_scene";
        }
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarD, str, "story_detail", this.D, null, false, null, null, 120);
        lt8.a.s1("story_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
    }
}
