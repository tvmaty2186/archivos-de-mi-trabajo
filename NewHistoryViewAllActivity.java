package com.newleaf.app.android.victor.library.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.activity.NewHistoryViewAllActivity;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import defpackage.goa;
import defpackage.k17;
import defpackage.q8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/library/activity/NewHistoryViewAllActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lq8;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewHistoryViewAllActivity extends BaseActivity<q8> {
    public static final /* synthetic */ int F = 0;
    public NewHistoryViewAllFragment E;

    public NewHistoryViewAllActivity() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_new_history_view_all_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        Bundle bundle = new Bundle();
        bundle.putString("_pre_page_name", this.D);
        NewHistoryViewAllFragment newHistoryViewAllFragment = new NewHistoryViewAllFragment();
        newHistoryViewAllFragment.setArguments(bundle);
        this.E = newHistoryViewAllFragment;
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.d(R.id.fl_container, newHistoryViewAllFragment, null);
        aVar.g();
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: d27
            public final /* synthetic */ NewHistoryViewAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity activity;
                NewDeleteHistoryView newDeleteHistoryView;
                int i3 = i2;
                NewHistoryViewAllActivity newHistoryViewAllActivity = this.b;
                switch (i3) {
                    case 0:
                        NewHistoryViewAllFragment newHistoryViewAllFragment2 = newHistoryViewAllActivity.E;
                        if (newHistoryViewAllFragment2 != null && (activity = newHistoryViewAllFragment2.getActivity()) != null && newHistoryViewAllFragment2.isResumed() && !((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).g.isEmpty()) {
                            c.m0(28, lt8.a, null, "edit_click", "library_play_history", null, null);
                            if (newHistoryViewAllFragment2.g == null) {
                                int i4 = NewDeleteHistoryView.u;
                                try {
                                    newDeleteHistoryView = (NewDeleteHistoryView) activity.getWindow().findViewById(R.id.delete_history_view_id);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    newDeleteHistoryView = null;
                                }
                                if (newDeleteHistoryView == null) {
                                    newDeleteHistoryView = new NewDeleteHistoryView(activity, null);
                                    newDeleteHistoryView.setId(R.id.delete_history_view_id);
                                    activity.getWindow().addContentView(newDeleteHistoryView, new ViewGroup.LayoutParams(-1, -1));
                                }
                                newHistoryViewAllFragment2.g = newDeleteHistoryView;
                                newDeleteHistoryView.setOnDeleteListen(new iy4(newHistoryViewAllFragment2));
                            }
                            Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
                            Boolean bool = Boolean.TRUE;
                            observable.post(bool);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).o = false;
                            newHistoryViewAllFragment2.y();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment2.g;
                            newDeleteHistoryView2.getClass();
                            newDeleteHistoryView2.t();
                            View view = ((z04) newHistoryViewAllFragment2.k()).t;
                            view.getClass();
                            view.setVisibility(0);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).f2116h.setValue(bool);
                        }
                        break;
                    default:
                        int i5 = NewHistoryViewAllActivity.F;
                        newHistoryViewAllActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, ((q8) B()).r);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: d27
            public final /* synthetic */ NewHistoryViewAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity activity;
                NewDeleteHistoryView newDeleteHistoryView;
                int i4 = i3;
                NewHistoryViewAllActivity newHistoryViewAllActivity = this.b;
                switch (i4) {
                    case 0:
                        NewHistoryViewAllFragment newHistoryViewAllFragment2 = newHistoryViewAllActivity.E;
                        if (newHistoryViewAllFragment2 != null && (activity = newHistoryViewAllFragment2.getActivity()) != null && newHistoryViewAllFragment2.isResumed() && !((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).g.isEmpty()) {
                            c.m0(28, lt8.a, null, "edit_click", "library_play_history", null, null);
                            if (newHistoryViewAllFragment2.g == null) {
                                int i5 = NewDeleteHistoryView.u;
                                try {
                                    newDeleteHistoryView = (NewDeleteHistoryView) activity.getWindow().findViewById(R.id.delete_history_view_id);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    newDeleteHistoryView = null;
                                }
                                if (newDeleteHistoryView == null) {
                                    newDeleteHistoryView = new NewDeleteHistoryView(activity, null);
                                    newDeleteHistoryView.setId(R.id.delete_history_view_id);
                                    activity.getWindow().addContentView(newDeleteHistoryView, new ViewGroup.LayoutParams(-1, -1));
                                }
                                newHistoryViewAllFragment2.g = newDeleteHistoryView;
                                newDeleteHistoryView.setOnDeleteListen(new iy4(newHistoryViewAllFragment2));
                            }
                            Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
                            Boolean bool = Boolean.TRUE;
                            observable.post(bool);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).o = false;
                            newHistoryViewAllFragment2.y();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment2.g;
                            newDeleteHistoryView2.getClass();
                            newDeleteHistoryView2.t();
                            View view = ((z04) newHistoryViewAllFragment2.k()).t;
                            view.getClass();
                            view.setVisibility(0);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) newHistoryViewAllFragment2.l()).f2116h.setValue(bool);
                        }
                        break;
                    default:
                        int i6 = NewHistoryViewAllActivity.F;
                        newHistoryViewAllActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, ((q8) B()).q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT, Boolean.TYPE).observe(this, new k17(this, 1));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
