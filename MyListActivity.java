package com.newleaf.app.android.victor.profile.mylist;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import defpackage.h6;
import defpackage.xa;
import defpackage.xxa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/mylist/MyListActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lh6;", "<init>", "()V", "w34", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyListActivity extends BaseActivity<h6> {
    public static final /* synthetic */ int E = 0;

    public MyListActivity() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_mylist_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        H();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_VERSION_CHANGED).observe(this, new xa(this, 27));
    }

    public final void H() {
        try {
            boolean zA0 = xxa.a.a0();
            Fragment fragmentC = getSupportFragmentManager().C(R.id.fl_container);
            if ((fragmentC instanceof NewMyListFragment) && zA0) {
                return;
            }
            if (!(fragmentC instanceof MyListFragment) || zA0) {
                Fragment newMyListFragment = zA0 ? new NewMyListFragment() : new MyListFragment();
                w supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                a aVar = new a(supportFragmentManager);
                aVar.d(R.id.fl_container, newMyListFragment, null);
                aVar.f(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
