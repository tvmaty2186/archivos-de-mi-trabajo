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
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import defpackage.goa;
import defpackage.p8;
import defpackage.xa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/activity/HistoryViewAllActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lp8;", "<init>", "()V", "ju1", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HistoryViewAllActivity extends BaseActivity<p8> {
    public static final /* synthetic */ int F = 0;
    public HistoryNewFragment E;

    public HistoryViewAllActivity() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_mylist_view_all_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        Bundle bundle = new Bundle();
        bundle.putString("_pre_page_name", this.D);
        HistoryNewFragment historyNewFragment = new HistoryNewFragment();
        historyNewFragment.setArguments(bundle);
        this.E = historyNewFragment;
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.d(R.id.fl_container, historyNewFragment, null);
        aVar.g();
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: hj4
            public final /* synthetic */ HistoryViewAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity activity;
                DeleteHistoryView deleteHistoryView;
                int i3 = i2;
                HistoryViewAllActivity historyViewAllActivity = this.b;
                switch (i3) {
                    case 0:
                        HistoryNewFragment historyNewFragment2 = historyViewAllActivity.E;
                        if (historyNewFragment2 != null && (activity = historyNewFragment2.getActivity()) != null && historyNewFragment2.isResumed() && !((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment2.l()).g.isEmpty()) {
                            c.m0(28, lt8.a, null, "edit_click", "library_play_history", null, null);
                            if (historyNewFragment2.g == null) {
                                int i4 = DeleteHistoryView.v;
                                try {
                                    deleteHistoryView = (DeleteHistoryView) activity.getWindow().findViewById(R.id.delete_history_view_id);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    deleteHistoryView = null;
                                }
                                if (deleteHistoryView == null) {
                                    deleteHistoryView = new DeleteHistoryView(activity, null);
                                    deleteHistoryView.setId(R.id.delete_history_view_id);
                                    activity.getWindow().addContentView(deleteHistoryView, new ViewGroup.LayoutParams(-1, -1));
                                }
                                historyNewFragment2.g = deleteHistoryView;
                                deleteHistoryView.setOnDeleteListen(new ab6(historyNewFragment2, 28));
                            }
                            Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
                            Boolean bool = Boolean.TRUE;
                            observable.post(bool);
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment2.g;
                            deleteHistoryView2.getClass();
                            deleteHistoryView2.s();
                            View view = ((e04) historyNewFragment2.k()).t;
                            view.getClass();
                            view.setVisibility(0);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment2.l()).f2116h.setValue(bool);
                        }
                        break;
                    default:
                        int i5 = HistoryViewAllActivity.F;
                        historyViewAllActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, ((p8) B()).s);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: hj4
            public final /* synthetic */ HistoryViewAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity activity;
                DeleteHistoryView deleteHistoryView;
                int i4 = i3;
                HistoryViewAllActivity historyViewAllActivity = this.b;
                switch (i4) {
                    case 0:
                        HistoryNewFragment historyNewFragment2 = historyViewAllActivity.E;
                        if (historyNewFragment2 != null && (activity = historyNewFragment2.getActivity()) != null && historyNewFragment2.isResumed() && !((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment2.l()).g.isEmpty()) {
                            c.m0(28, lt8.a, null, "edit_click", "library_play_history", null, null);
                            if (historyNewFragment2.g == null) {
                                int i5 = DeleteHistoryView.v;
                                try {
                                    deleteHistoryView = (DeleteHistoryView) activity.getWindow().findViewById(R.id.delete_history_view_id);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    deleteHistoryView = null;
                                }
                                if (deleteHistoryView == null) {
                                    deleteHistoryView = new DeleteHistoryView(activity, null);
                                    deleteHistoryView.setId(R.id.delete_history_view_id);
                                    activity.getWindow().addContentView(deleteHistoryView, new ViewGroup.LayoutParams(-1, -1));
                                }
                                historyNewFragment2.g = deleteHistoryView;
                                deleteHistoryView.setOnDeleteListen(new ab6(historyNewFragment2, 28));
                            }
                            Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
                            Boolean bool = Boolean.TRUE;
                            observable.post(bool);
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment2.g;
                            deleteHistoryView2.getClass();
                            deleteHistoryView2.s();
                            View view = ((e04) historyNewFragment2.k()).t;
                            view.getClass();
                            view.setVisibility(0);
                            ((com.newleaf.app.android.victor.library.viewmodel.a) historyNewFragment2.l()).f2116h.setValue(bool);
                        }
                        break;
                    default:
                        int i6 = HistoryViewAllActivity.F;
                        historyViewAllActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, ((p8) B()).q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT, Boolean.TYPE).observe(this, new xa(this, 18));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
