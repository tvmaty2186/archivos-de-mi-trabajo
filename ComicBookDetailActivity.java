package com.crazymaple.reelshort.comic.bookdetails;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailActivity;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailActivity$observe$lambda$1$$inlined$withOnResumed$1;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.h6;
import defpackage.jc7;
import defpackage.lt8;
import defpackage.x57;
import defpackage.yt9;
import defpackage.yz0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/reelshort/comic/bookdetails/ComicBookDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lh6;", "Lx57;", "<init>", "()V", "bxb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicBookDetailActivity extends BaseVMActivity<h6, x57> {
    public static final /* synthetic */ int H = 0;
    public yt9 E;
    public int F;
    public String G;

    public ComicBookDetailActivity() {
        super(0);
        this.G = "";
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
        try {
            Intent intent = getIntent();
            this.F = intent != null ? intent.getIntExtra("shelf_id", 0) : 0;
            K();
        } catch (Exception e) {
            yz0.n(e, "initData error=", "ComicBookDetailActivity");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: se1
            public final /* synthetic */ ComicBookDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                ComicBookDetailActivity comicBookDetailActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ComicBookDetailActivity.H;
                        comicBookDetailActivity.K();
                        break;
                    default:
                        String str = (String) obj;
                        int i5 = ComicBookDetailActivity.H;
                        try {
                            yt9 yt9Var = comicBookDetailActivity.E;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            comicBookDetailActivity.E = ki1.C(b.a(comicBookDetailActivity), null, null, new ComicBookDetailActivity$observe$lambda$1$$inlined$withOnResumed$1(comicBookDetailActivity, null, comicBookDetailActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: se1
            public final /* synthetic */ ComicBookDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                ComicBookDetailActivity comicBookDetailActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ComicBookDetailActivity.H;
                        comicBookDetailActivity.K();
                        break;
                    default:
                        String str = (String) obj;
                        int i6 = ComicBookDetailActivity.H;
                        try {
                            yt9 yt9Var = comicBookDetailActivity.E;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            comicBookDetailActivity.E = ki1.C(b.a(comicBookDetailActivity), null, null, new ComicBookDetailActivity$observe$lambda$1$$inlined$withOnResumed$1(comicBookDetailActivity, null, comicBookDetailActivity, str), 3);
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
            bundle.putString("book_id", getIntent().getStringExtra("book_id"));
            bundle.putInt("shelf_id", getIntent().getIntExtra("shelf_id", 0));
            bundle.putString("play_trace_id", getIntent().getStringExtra("play_trace_id"));
            bundle.putString("report_info", getIntent().getStringExtra("report_info"));
            bundle.putString(RequestParameters.POSITION, getIntent().getStringExtra(RequestParameters.POSITION));
            bundle.putInt("hall_data_id", getIntent().getIntExtra("hall_data_id", -1));
            bundle.putInt("first_channel_id", getIntent().getIntExtra("first_channel_id", -1));
            bundle.putString("second_channel_id", getIntent().getStringExtra("second_channel_id"));
            bundle.putBoolean("is_from_deeplink", getIntent().getBooleanExtra("is_from_deeplink", false));
            ComicBookDetailFragment comicBookDetailFragment = new ComicBookDetailFragment();
            comicBookDetailFragment.setArguments(bundle);
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.d(R.id.fl_container, comicBookDetailFragment, null);
            aVar.f(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((x57) D()).g("main_scene", "story_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "story_detail", this.D, Integer.valueOf(this.F), false, null, null, 112);
        c cVar = lt8.a;
        this.G = cVar.a;
        cVar.s1("story_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
    }
}
