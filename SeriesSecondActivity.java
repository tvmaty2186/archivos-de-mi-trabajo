package com.newleaf.app.android.victor.hall.series.second;

import android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity$observe$lambda$3$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity$observe$lambda$4$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.series.second.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.da8;
import defpackage.ed9;
import defpackage.goa;
import defpackage.hr7;
import defpackage.jc7;
import defpackage.ki1;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.ma;
import defpackage.o57;
import defpackage.ql4;
import defpackage.ql9;
import defpackage.qo8;
import defpackage.va3;
import defpackage.wd9;
import defpackage.yd9;
import defpackage.yt9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/series/second/SeriesSecondActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lma;", "Lcom/newleaf/app/android/victor/hall/series/second/c;", "<init>", "()V", "bs8", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesSecondActivity extends BaseVMActivity<ma, c> {
    public static final /* synthetic */ int G = 0;
    public LinearLayoutManager E;
    public yt9 F;

    public SeriesSecondActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_series_second;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        c cVar = (c) D();
        Intent intent = getIntent();
        if (intent != null) {
            cVar.j = intent.getIntExtra("hall_data_id", 0);
            cVar.k = intent.getIntExtra("shelf_id", 0);
            cVar.l = intent.getIntExtra("shelf_id_position", 0);
            cVar.m = intent.getIntExtra("channel_id", -1);
            cVar.r = intent.getIntExtra("batch_id", 0);
            String stringExtra = intent.getStringExtra("last_playlist_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            cVar.s = stringExtra;
            cVar.n = cVar.r;
            cVar.q = stringExtra;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        TextView textView = ((ma) C()).t.w;
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("tab_name") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        textView.setText(stringExtra);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: vd9
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                SeriesSecondActivity seriesSecondActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = SeriesSecondActivity.G;
                        seriesSecondActivity.finish();
                        break;
                    default:
                        int i5 = SeriesSecondActivity.G;
                        c.k((c) seriesSecondActivity.D(), 3);
                        break;
                }
                return Unit.a;
            }
        }, ((ma) C()).t.q);
        ImageView imageView = ((ma) C()).t.r;
        imageView.getClass();
        imageView.setVisibility(8);
        LoadFailView loadFailView = ((ma) C()).q;
        loadFailView.setEmptyErrorMsg(getString(R.string.common_no_data));
        final int i3 = 1;
        loadFailView.setOnClickRefresh(new Function0(this) { // from class: vd9
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                SeriesSecondActivity seriesSecondActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SeriesSecondActivity.G;
                        seriesSecondActivity.finish();
                        break;
                    default:
                        int i6 = SeriesSecondActivity.G;
                        c.k((c) seriesSecondActivity.D(), 3);
                        break;
                }
                return Unit.a;
            }
        });
        SmartRefreshLayout smartRefreshLayout = ((ma) C()).s;
        smartRefreshLayout.D(new RefreshFooterView(this, null));
        smartRefreshLayout.B = false;
        smartRefreshLayout.A(true);
        smartRefreshLayout.L = false;
        smartRefreshLayout.K = true;
        smartRefreshLayout.C(new da8(this, 19));
        this.E = new LinearLayoutManager(this, 1, false);
        RecyclerView recyclerView = ((ma) C()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(this.E);
        lb0.Y(recyclerView, new ql9(0, 0, 0, goa.e(12.0f), 0, 0, null, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((c) D()).g);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) ql4.L(this, 0, null, new wd9(this, 2), new wd9(this, i2), 206));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.addOnScrollListener(new qo8(this, 5));
        c.k((c) D(), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 1;
        ((c) D()).f2072h.observe(this, new va3(29, new wd9(this, i2)));
        ((c) D()).f2073i.observe(this, new va3(29, new Function1() { // from class: com.newleaf.app.android.victor.hall.series.second.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = SeriesSecondActivity.G;
                int i4 = uIStatus == null ? -1 : yd9.$EnumSwitchMapping$0[uIStatus.ordinal()];
                SeriesSecondActivity seriesSecondActivity = this.a;
                if (i4 == 6) {
                    ((ma) seriesSecondActivity.C()).s.A(true);
                } else if (i4 != 7) {
                    Unit unit = Unit.a;
                } else {
                    ((ma) seriesSecondActivity.C()).s.A(false);
                }
                yt9 yt9Var = seriesSecondActivity.F;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                seriesSecondActivity.F = ki1.C(androidx.lifecycle.b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$2$1(seriesSecondActivity, null), 3);
                return Unit.a;
            }
        }));
        final int i3 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC, ed9.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.series.second.b
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                SeriesSecondActivity seriesSecondActivity = this.b;
                switch (i4) {
                    case 0:
                        ed9 ed9Var = (ed9) obj;
                        int i5 = SeriesSecondActivity.G;
                        if (seriesSecondActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            c cVar = (c) seriesSecondActivity.D();
                            List list = ed9Var.b;
                            list.getClass();
                            if (!cVar.v) {
                                cVar.h(null, null, new SeriesSecondViewModel$notifyItemCollect$1(list, cVar, null));
                                break;
                            }
                        }
                        break;
                    default:
                        int i6 = SeriesSecondActivity.G;
                        ki1.C(androidx.lifecycle.b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$6$1(seriesSecondActivity, (String) obj, null), 3);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_DELETE, String.class).observe(this, new jc7(this) { // from class: xd9
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                SeriesSecondActivity seriesSecondActivity = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = SeriesSecondActivity.G;
                        if (((c) seriesSecondActivity.D()).j(str)) {
                            ki1.C(b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$lambda$3$$inlined$withOnResumed$1(seriesSecondActivity, null, seriesSecondActivity), 3);
                        }
                        break;
                    default:
                        int i6 = SeriesSecondActivity.G;
                        if (((c) seriesSecondActivity.D()).j(str)) {
                            ki1.C(b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$lambda$4$$inlined$withOnResumed$1(seriesSecondActivity, null, seriesSecondActivity), 3);
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new jc7(this) { // from class: xd9
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                SeriesSecondActivity seriesSecondActivity = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = SeriesSecondActivity.G;
                        if (((c) seriesSecondActivity.D()).j(str)) {
                            ki1.C(b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$lambda$3$$inlined$withOnResumed$1(seriesSecondActivity, null, seriesSecondActivity), 3);
                        }
                        break;
                    default:
                        int i6 = SeriesSecondActivity.G;
                        if (((c) seriesSecondActivity.D()).j(str)) {
                            ki1.C(b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$lambda$4$$inlined$withOnResumed$1(seriesSecondActivity, null, seriesSecondActivity), 3);
                        }
                        break;
                }
            }
        });
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.series.second.b
            public final /* synthetic */ SeriesSecondActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                SeriesSecondActivity seriesSecondActivity = this.b;
                switch (i4) {
                    case 0:
                        ed9 ed9Var = (ed9) obj;
                        int i5 = SeriesSecondActivity.G;
                        if (seriesSecondActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            c cVar = (c) seriesSecondActivity.D();
                            List list = ed9Var.b;
                            list.getClass();
                            if (!cVar.v) {
                                cVar.h(null, null, new SeriesSecondViewModel$notifyItemCollect$1(list, cVar, null));
                                break;
                            }
                        }
                        break;
                    default:
                        int i6 = SeriesSecondActivity.G;
                        ki1.C(androidx.lifecycle.b.a(seriesSecondActivity), null, null, new SeriesSecondActivity$observe$6$1(seriesSecondActivity, (String) obj, null), 3);
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((c) D()).g("main_scene", "watch_list");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "watch_list", this.D, Integer.valueOf(((c) D()).k), false, null, null, 112);
        lt8.a.s1("watch_list");
    }
}
