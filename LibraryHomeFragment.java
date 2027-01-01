package com.newleaf.app.android.victor.library.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.LibraryHomeFragment;
import defpackage.jc7;
import defpackage.k7;
import defpackage.x57;
import defpackage.xxa;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/LibraryHomeFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lk7;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LibraryHomeFragment extends BaseVMFragment<k7, x57> {
    public LibraryHomeFragment() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_library_home_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: lr5
            public final /* synthetic */ LibraryHomeFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                LibraryHomeFragment libraryHomeFragment = this.b;
                switch (i3) {
                    case 0:
                        libraryHomeFragment.v();
                        break;
                    case 1:
                        libraryHomeFragment.v();
                        break;
                    default:
                        libraryHomeFragment.v();
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new jc7(this) { // from class: lr5
            public final /* synthetic */ LibraryHomeFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                LibraryHomeFragment libraryHomeFragment = this.b;
                switch (i4) {
                    case 0:
                        libraryHomeFragment.v();
                        break;
                    case 1:
                        libraryHomeFragment.v();
                        break;
                    default:
                        libraryHomeFragment.v();
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_VERSION_CHANGED).observe(this, new jc7(this) { // from class: lr5
            public final /* synthetic */ LibraryHomeFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                LibraryHomeFragment libraryHomeFragment = this.b;
                switch (i5) {
                    case 0:
                        libraryHomeFragment.v();
                        break;
                    case 1:
                        libraryHomeFragment.v();
                        break;
                    default:
                        libraryHomeFragment.v();
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    public final void v() {
        Object next;
        Fragment fragment;
        try {
            List listF = getChildFragmentManager().c.f();
            listF.getClass();
            Iterator it = listF.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                fragment = (Fragment) next;
                if (fragment instanceof MyListFragment) {
                    break;
                }
            } while (!(fragment instanceof NewMyListFragment));
            Fragment fragment2 = (Fragment) next;
            boolean zA0 = xxa.a.a0();
            if ((fragment2 instanceof NewMyListFragment) && zA0) {
                return;
            }
            if (!(fragment2 instanceof MyListFragment) || zA0) {
                Fragment newMyListFragment = zA0 ? new NewMyListFragment() : new MyListFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean("show_back_btn", false);
                newMyListFragment.setArguments(bundle);
                w childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
                aVar.d(R.id.fl_container, newMyListFragment, null);
                aVar.f(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}
