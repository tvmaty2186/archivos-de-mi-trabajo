package com.newleaf.app.android.victor.common;

import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.qd0;
import defpackage.qr5;
import defpackage.w7b;
import defpackage.xa;
import defpackage.yt9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/common/BookDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lw7b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookDetailActivity extends BaseActivity<w7b> {
    public static final /* synthetic */ int I = 0;
    public final com.newleaf.app.android.victor.base.mvvm.a E;
    public yt9 F;
    public String G;
    public int H;

    public BookDetailActivity() {
        super(false);
        this.E = new com.newleaf.app.android.victor.base.mvvm.a();
        this.G = "";
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_book_detail_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new xa(this, 4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.E.g("main_scene", "story_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BookDetailActivity bookDetailActivity;
        super.onResume();
        this.G = getIntent().getStringExtra("bookId");
        this.H = getIntent().getIntExtra("shelfId", 0);
        String str = this.G;
        if (str != null) {
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            qr5 lifecycle = getLifecycle();
            int i2 = this.H;
            bookDetailActivity = this;
            com.newleaf.app.android.victor.hall.discover.dialog.b.a(bookDetailActivity, supportFragmentManager, lifecycle, "discover", str, i2, ji1.j(1, i2, 1), null, null, new qd0(this, 6), 384);
        } else {
            bookDetailActivity = this;
        }
        com.newleaf.app.android.victor.base.mvvm.a.f(bookDetailActivity.E, "main_scene", "story_detail", bookDetailActivity.D, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        lt8.a.s1("story_detail");
        com.newleaf.app.android.victor.fcm.b.d = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
    }
}
