package com.newleaf.app.android.victor.profile.message.common;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.bj6;
import defpackage.df0;
import defpackage.fb;
import defpackage.gf0;
import defpackage.hf0;
import defpackage.if0;
import defpackage.kj6;
import defpackage.lb0;
import defpackage.lj6;
import defpackage.mj6;
import defpackage.o57;
import defpackage.tq4;
import defpackage.u04;
import defpackage.yi6;
import defpackage.yz0;
import defpackage.zc;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/message/common/BaseMessageFragment;", "Lcom/newleaf/app/android/victor/profile/message/common/a;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lu04;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseMessageFragment<VM extends a> extends BaseVMFragment<u04, VM> {
    public final Lazy g;

    public BaseMessageFragment() {
        super(true);
        this.g = kotlin.a.b(new df0(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_message_list_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((a) l()).m(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public void o() {
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2X;
        SmartRefreshLayout smartRefreshLayoutY;
        LoadFailView loadFailViewW = w();
        int i2 = 1;
        if (loadFailViewW != null) {
            loadFailViewW.setOnClickRefresh(new df0(this, i2));
            loadFailViewW.setEmptyErrorMsg(getString(R.string.data_is_empty));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (smartRefreshLayoutY = y()) != null) {
            smartRefreshLayoutY.B = false;
            smartRefreshLayoutY.A(true);
            smartRefreshLayoutY.K = false;
            smartRefreshLayoutY.D(new RefreshFooterView(activity, null));
            smartRefreshLayoutY.C(new zc(this, 15));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (recyclerViewAtViewPager2X = x()) == null) {
            return;
        }
        lb0.Y(recyclerViewAtViewPager2X, new tq4(i2));
        recyclerViewAtViewPager2X.setLayoutManager(new LinearLayoutManager(activity2));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) l()).f2263h);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.g.getValue());
        observableListMultiTypeAdapter.register(mj6.class, (ItemViewDelegate) new lj6(getViewLifecycleOwner(), 0, R.layout.item_message_title_date_layout));
        observableListMultiTypeAdapter.register(bj6.class, (ItemViewDelegate) new gf0(this, getViewLifecycleOwner()));
        observableListMultiTypeAdapter.register(yi6.class, (ItemViewDelegate) new hf0(this, getViewLifecycleOwner()));
        observableListMultiTypeAdapter.register(kj6.class, (ItemViewDelegate) new if0(this, getViewLifecycleOwner()));
        recyclerViewAtViewPager2X.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        a aVar = (a) l();
        LinkedHashSet linkedHashSet = aVar.m;
        try {
            if (linkedHashSet.isEmpty()) {
                return;
            }
            List listQ0 = CollectionsKt.q0(linkedHashSet);
            a.n(aVar, "message_show", null, listQ0, 2);
            aVar.l.addAll(listQ0);
            linkedHashSet.clear();
        } catch (Exception e) {
            yz0.n(e, "reportMessageDisplay error:", aVar.g);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        a.n((a) l(), "show", null, null, 6);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public void u() {
        final int i2 = 0;
        ((a) l()).f2264i.observe(getViewLifecycleOwner(), new fb(4, new Function1(this) { // from class: ef0
            public final /* synthetic */ BaseMessageFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                BaseMessageFragment baseMessageFragment = this.b;
                UIStatus uIStatus = (UIStatus) obj;
                switch (i3) {
                    case 0:
                        switch (uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1) {
                            case 1:
                                LoadFailView loadFailViewW = baseMessageFragment.w();
                                if (loadFailViewW != null) {
                                    loadFailViewW.k();
                                }
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                LoadFailView loadFailViewW2 = baseMessageFragment.w();
                                if (loadFailViewW2 != null) {
                                    loadFailViewW2.f();
                                }
                                break;
                            case 6:
                                LoadFailView loadFailViewW3 = baseMessageFragment.w();
                                if (loadFailViewW3 != null) {
                                    loadFailViewW3.h();
                                }
                                break;
                            case 7:
                            case 8:
                                LoadFailView loadFailViewW4 = baseMessageFragment.w();
                                if (loadFailViewW4 != null) {
                                    loadFailViewW4.i();
                                }
                                break;
                            default:
                                LoadFailView loadFailViewW5 = baseMessageFragment.w();
                                if (loadFailViewW5 != null) {
                                    loadFailViewW5.i();
                                }
                                break;
                        }
                        break;
                    case 1:
                        SmartRefreshLayout smartRefreshLayoutY = baseMessageFragment.y();
                        if (smartRefreshLayoutY != null) {
                            smartRefreshLayoutY.r(true);
                        }
                        break;
                    default:
                        int i4 = uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i4 == 9) {
                            SmartRefreshLayout smartRefreshLayoutY2 = baseMessageFragment.y();
                            if (smartRefreshLayoutY2 != null) {
                                smartRefreshLayoutY2.A(true);
                            }
                        } else if (i4 != 10) {
                            SmartRefreshLayout smartRefreshLayoutY3 = baseMessageFragment.y();
                            if (smartRefreshLayoutY3 != null) {
                                smartRefreshLayoutY3.A(false);
                            }
                        } else {
                            SmartRefreshLayout smartRefreshLayoutY4 = baseMessageFragment.y();
                            if (smartRefreshLayoutY4 != null) {
                                smartRefreshLayoutY4.A(false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((a) l()).j.observe(getViewLifecycleOwner(), new fb(4, new Function1(this) { // from class: ef0
            public final /* synthetic */ BaseMessageFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                BaseMessageFragment baseMessageFragment = this.b;
                UIStatus uIStatus = (UIStatus) obj;
                switch (i4) {
                    case 0:
                        switch (uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1) {
                            case 1:
                                LoadFailView loadFailViewW = baseMessageFragment.w();
                                if (loadFailViewW != null) {
                                    loadFailViewW.k();
                                }
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                LoadFailView loadFailViewW2 = baseMessageFragment.w();
                                if (loadFailViewW2 != null) {
                                    loadFailViewW2.f();
                                }
                                break;
                            case 6:
                                LoadFailView loadFailViewW3 = baseMessageFragment.w();
                                if (loadFailViewW3 != null) {
                                    loadFailViewW3.h();
                                }
                                break;
                            case 7:
                            case 8:
                                LoadFailView loadFailViewW4 = baseMessageFragment.w();
                                if (loadFailViewW4 != null) {
                                    loadFailViewW4.i();
                                }
                                break;
                            default:
                                LoadFailView loadFailViewW5 = baseMessageFragment.w();
                                if (loadFailViewW5 != null) {
                                    loadFailViewW5.i();
                                }
                                break;
                        }
                        break;
                    case 1:
                        SmartRefreshLayout smartRefreshLayoutY = baseMessageFragment.y();
                        if (smartRefreshLayoutY != null) {
                            smartRefreshLayoutY.r(true);
                        }
                        break;
                    default:
                        int i5 = uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i5 == 9) {
                            SmartRefreshLayout smartRefreshLayoutY2 = baseMessageFragment.y();
                            if (smartRefreshLayoutY2 != null) {
                                smartRefreshLayoutY2.A(true);
                            }
                        } else if (i5 != 10) {
                            SmartRefreshLayout smartRefreshLayoutY3 = baseMessageFragment.y();
                            if (smartRefreshLayoutY3 != null) {
                                smartRefreshLayoutY3.A(false);
                            }
                        } else {
                            SmartRefreshLayout smartRefreshLayoutY4 = baseMessageFragment.y();
                            if (smartRefreshLayoutY4 != null) {
                                smartRefreshLayoutY4.A(false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        ((a) l()).k.observe(getViewLifecycleOwner(), new fb(4, new Function1(this) { // from class: ef0
            public final /* synthetic */ BaseMessageFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                BaseMessageFragment baseMessageFragment = this.b;
                UIStatus uIStatus = (UIStatus) obj;
                switch (i5) {
                    case 0:
                        switch (uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1) {
                            case 1:
                                LoadFailView loadFailViewW = baseMessageFragment.w();
                                if (loadFailViewW != null) {
                                    loadFailViewW.k();
                                }
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                LoadFailView loadFailViewW2 = baseMessageFragment.w();
                                if (loadFailViewW2 != null) {
                                    loadFailViewW2.f();
                                }
                                break;
                            case 6:
                                LoadFailView loadFailViewW3 = baseMessageFragment.w();
                                if (loadFailViewW3 != null) {
                                    loadFailViewW3.h();
                                }
                                break;
                            case 7:
                            case 8:
                                LoadFailView loadFailViewW4 = baseMessageFragment.w();
                                if (loadFailViewW4 != null) {
                                    loadFailViewW4.i();
                                }
                                break;
                            default:
                                LoadFailView loadFailViewW5 = baseMessageFragment.w();
                                if (loadFailViewW5 != null) {
                                    loadFailViewW5.i();
                                }
                                break;
                        }
                        break;
                    case 1:
                        SmartRefreshLayout smartRefreshLayoutY = baseMessageFragment.y();
                        if (smartRefreshLayoutY != null) {
                            smartRefreshLayoutY.r(true);
                        }
                        break;
                    default:
                        int i6 = uIStatus != null ? ff0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i6 == 9) {
                            SmartRefreshLayout smartRefreshLayoutY2 = baseMessageFragment.y();
                            if (smartRefreshLayoutY2 != null) {
                                smartRefreshLayoutY2.A(true);
                            }
                        } else if (i6 != 10) {
                            SmartRefreshLayout smartRefreshLayoutY3 = baseMessageFragment.y();
                            if (smartRefreshLayoutY3 != null) {
                                smartRefreshLayoutY3.A(false);
                            }
                        } else {
                            SmartRefreshLayout smartRefreshLayoutY4 = baseMessageFragment.y();
                            if (smartRefreshLayoutY4 != null) {
                                smartRefreshLayoutY4.A(false);
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }

    public final void v(View view, MessageInfo messageInfo) {
        view.getClass();
        messageInfo.getClass();
        view.setVisibility(8);
        int i2 = ((a) l()).p;
        BannerJumpParam jumpParam = messageInfo.getJumpParam();
        i.a(messageInfo, i2, null, null, 0, 0, 0, jumpParam != null ? jumpParam.getStart_play() : null, null, null, null, 0, 0, null, null, null, 130812);
        a.n((a) l(), "message_click", messageInfo.getRemindId(), null, 4);
    }

    public abstract LoadFailView w();

    public abstract RecyclerViewAtViewPager2 x();

    public abstract SmartRefreshLayout y();
}
