package com.newleaf.app.android.victor.profile.myprops.interactivelist;

import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity$observe$lambda$1$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.d8;
import defpackage.g35;
import defpackage.goa;
import defpackage.jc7;
import defpackage.kw3;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.m35;
import defpackage.o57;
import defpackage.ql9;
import defpackage.uw4;
import defpackage.yt9;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/interactivelist/InteractiveListActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ld8;", "Lcom/newleaf/app/android/victor/profile/myprops/interactivelist/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractiveListActivity extends BaseVMActivity<d8, a> {
    public static final /* synthetic */ int G = 0;
    public yt9 E;
    public final Lazy F;

    public InteractiveListActivity() {
        super(0);
        this.F = kotlin.a.b(new g35(this, 2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_interactive_list_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((a) D()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        d8 d8Var = (d8) C();
        uw4 uw4Var = d8Var.t;
        uw4Var.r.setVisibility(4);
        uw4Var.v.setText(getString(R.string.interactive_drama));
        goa.n(new g35(this, 0), uw4Var.q);
        LoadFailView loadFailView = d8Var.q;
        loadFailView.setEmptyErrorMsg(getString(R.string.data_is_empty));
        loadFailView.setOnClickRefresh(new g35(this, 1));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).g);
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new m35(this, (a) D(), this.D));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.F.getValue());
        ((d8) C()).s.setAdapter(observableListMultiTypeAdapter);
        ((d8) C()).s.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = ((d8) C()).s;
        recyclerView.getClass();
        lb0.Y(recyclerView, new ql9(0, 0, 0, z69.a(16.0f), z69.a(12.0f), 0, null, 103));
        ((d8) C()).r.B = false;
        ((d8) C()).r.A(true);
        ((d8) C()).r.D(new RefreshFooterView(this, null));
        ((d8) C()).r.C(new kw3(this, 7));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new jc7(this) { // from class: h35
            public final /* synthetic */ InteractiveListActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                InteractiveListActivity interactiveListActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = InteractiveListActivity.G;
                        if (!(obj instanceof Pair)) {
                            return;
                        }
                        Pair pair = (Pair) obj;
                        if (!(pair.getFirst() instanceof Boolean) || !(pair.getSecond() instanceof String)) {
                            return;
                        }
                        Object first = pair.getFirst();
                        first.getClass();
                        boolean zBooleanValue = ((Boolean) first).booleanValue();
                        Object second = pair.getSecond();
                        second.getClass();
                        String str = (String) second;
                        ObservableArrayList observableArrayList = ((a) interactiveListActivity.D()).g;
                        int size = observableArrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                return;
                            }
                            T t = observableArrayList.get(i6);
                            i6++;
                            int i7 = i5 + 1;
                            if (i5 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if (t instanceof HallBookBean) {
                                HallBookBean hallBookBean = (HallBookBean) t;
                                if (Intrinsics.b(hallBookBean.getBook_id(), str)) {
                                    hallBookBean.setCollect(zBooleanValue);
                                    observableArrayList.notifyChanged(i5);
                                }
                            }
                            i5 = i7;
                        }
                        break;
                    default:
                        String str2 = (String) obj;
                        int i8 = InteractiveListActivity.G;
                        try {
                            yt9 yt9Var = interactiveListActivity.E;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            interactiveListActivity.E = ki1.C(b.a(interactiveListActivity), null, null, new InteractiveListActivity$observe$lambda$1$$inlined$withOnResumed$1(interactiveListActivity, null, interactiveListActivity, str2), 3);
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: h35
            public final /* synthetic */ InteractiveListActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                InteractiveListActivity interactiveListActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = InteractiveListActivity.G;
                        if (!(obj instanceof Pair)) {
                            return;
                        }
                        Pair pair = (Pair) obj;
                        if (!(pair.getFirst() instanceof Boolean) || !(pair.getSecond() instanceof String)) {
                            return;
                        }
                        Object first = pair.getFirst();
                        first.getClass();
                        boolean zBooleanValue = ((Boolean) first).booleanValue();
                        Object second = pair.getSecond();
                        second.getClass();
                        String str = (String) second;
                        ObservableArrayList observableArrayList = ((a) interactiveListActivity.D()).g;
                        int size = observableArrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size) {
                                return;
                            }
                            T t = observableArrayList.get(i7);
                            i7++;
                            int i8 = i6 + 1;
                            if (i6 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if (t instanceof HallBookBean) {
                                HallBookBean hallBookBean = (HallBookBean) t;
                                if (Intrinsics.b(hallBookBean.getBook_id(), str)) {
                                    hallBookBean.setCollect(zBooleanValue);
                                    observableArrayList.notifyChanged(i6);
                                }
                            }
                            i6 = i8;
                        }
                        break;
                    default:
                        String str2 = (String) obj;
                        int i9 = InteractiveListActivity.G;
                        try {
                            yt9 yt9Var = interactiveListActivity.E;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            interactiveListActivity.E = ki1.C(b.a(interactiveListActivity), null, null, new InteractiveListActivity$observe$lambda$1$$inlined$withOnResumed$1(interactiveListActivity, null, interactiveListActivity, str2), 3);
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "props_interactive_list");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "props_interactive_list", this.D, null, false, null, null, 120);
        lt8.a.s1("props_interactive_list");
    }
}
