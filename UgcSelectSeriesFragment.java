package com.newleaf.app.android.victor.profile.ugcPlayList.select;

import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import com.newleaf.app.android.victor.util.c;
import defpackage.bbb;
import defpackage.bj0;
import defpackage.cw1;
import defpackage.dd1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.ix3;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m24;
import defpackage.pq1;
import defpackage.r04;
import defpackage.sd0;
import defpackage.uqa;
import defpackage.wq8;
import defpackage.wqa;
import defpackage.x57;
import defpackage.zab;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/select/UgcSelectSeriesFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lm24;", "Lx57;", "<init>", "()V", "wqa", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcSelectSeriesFragment extends BaseVMFragment<m24, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public wqa f2304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2305i;
    public final bj0 j;

    public UgcSelectSeriesFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.newleaf.app.android.victor.profile.ugcPlayList.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.f2305i = "";
        this.j = new bj0(this, 5);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_ugc_select_series;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        this.f2305i = lt8.a.a;
        w().j();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: vqa
            public final /* synthetic */ UgcSelectSeriesFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                UgcSelectSeriesFragment ugcSelectSeriesFragment = this.b;
                switch (i3) {
                    case 0:
                        ugcSelectSeriesFragment.v();
                        break;
                    case 1:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 0) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(0, false);
                        }
                        break;
                    default:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 1) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(1, false);
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((m24) k()).q);
        androidx.activity.b onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        onBackPressedDispatcher.a(viewLifecycleOwner, new sd0(this, 12));
        this.f2304h = new wqa(this);
        ViewPager2 viewPager2 = ((m24) k()).w;
        viewPager2.setUserInputEnabled(false);
        final int i3 = 1;
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(this.f2304h);
        viewPager2.b(this.j);
        goa.n(new Function0(this) { // from class: vqa
            public final /* synthetic */ UgcSelectSeriesFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                UgcSelectSeriesFragment ugcSelectSeriesFragment = this.b;
                switch (i4) {
                    case 0:
                        ugcSelectSeriesFragment.v();
                        break;
                    case 1:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 0) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(0, false);
                        }
                        break;
                    default:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 1) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(1, false);
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((m24) k()).v);
        final int i4 = 2;
        goa.n(new Function0(this) { // from class: vqa
            public final /* synthetic */ UgcSelectSeriesFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                UgcSelectSeriesFragment ugcSelectSeriesFragment = this.b;
                switch (i5) {
                    case 0:
                        ugcSelectSeriesFragment.v();
                        break;
                    case 1:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 0) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(0, false);
                        }
                        break;
                    default:
                        if (((m24) ugcSelectSeriesFragment.k()).w.getCurrentItem() != 1) {
                            ((m24) ugcSelectSeriesFragment.k()).w.d(1, false);
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((m24) k()).u);
        x(((m24) k()).w.getCurrentItem());
        ((m24) k()).r.setOnRemoveClick(new uqa(this, i3));
        ((m24) k()).r.setOnAddClick(new Function0() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.select.a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                UgcSelectSeriesFragment ugcSelectSeriesFragment = this.a;
                if (!ugcSelectSeriesFragment.w().l.isEmpty()) {
                    FragmentActivity activity = ugcSelectSeriesFragment.getActivity();
                    UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
                    if (ugcPlaylistPublishActivity != null) {
                        ObservableArrayList observableArrayList = ugcSelectSeriesFragment.w().l;
                        ArrayList arrayList = new ArrayList(dd1.o(observableArrayList, 10));
                        int size = observableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            T t = observableArrayList.get(i5);
                            i5++;
                            arrayList.add(((UgcDraftBook) t).getBookId());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            if (!StringsKt.V((String) obj)) {
                                arrayList2.add(obj);
                            }
                        }
                        List listQ0 = CollectionsKt.q0(CollectionsKt.s0(arrayList2));
                        String str = ugcSelectSeriesFragment.w().f2294h;
                        List listQ1 = CollectionsKt.q0(listQ0);
                        Lazy lazy = c.a;
                        c.a(new UgcSelectSeriesFragment$reportPageClick$1("next_click", ugcSelectSeriesFragment, str, listQ1, null));
                        ugcSelectSeriesFragment.w().A = null;
                        w supportFragmentManager = ugcPlaylistPublishActivity.getSupportFragmentManager();
                        if (supportFragmentManager.d.size() + (supportFragmentManager.f238h != null ? 1 : 0) > 0) {
                            w supportFragmentManager2 = ugcPlaylistPublishActivity.getSupportFragmentManager();
                            supportFragmentManager2.getClass();
                            supportFragmentManager2.x(new r04(supportFragmentManager2, -1, 0), false);
                        } else {
                            UgcPlaylistEditFragment ugcPlaylistEditFragment = new UgcPlaylistEditFragment();
                            w supportFragmentManager3 = ugcPlaylistPublishActivity.getSupportFragmentManager();
                            supportFragmentManager3.getClass();
                            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager3);
                            aVar.d(R.id.fragment_container, ugcPlaylistEditFragment, null);
                            if (!aVar.f4534h) {
                                j2b.h("This FragmentTransaction is not allowed to be added to the back stack.");
                                return null;
                            }
                            aVar.g = true;
                            aVar.f4535i = null;
                            aVar.f(true);
                        }
                    }
                }
                return Unit.a;
            }
        });
        ((m24) k()).r.setOnPanelHeightChanged(new uqa(this, i4));
        ((m24) k()).r.t(w().l);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((m24) k()).w.f(this.j);
        ((m24) k()).w.setAdapter(null);
        ((m24) k()).r.setOnRemoveClick(null);
        ((m24) k()).r.setOnAddClick(null);
        ((m24) k()).r.setOnPanelHeightChanged(null);
        this.f2304h = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((x57) l()).g("main_scene", "wl_create_select");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "wl_create_select", this.f2305i, null, false, null, null, 120);
        lt8.a.s1("wl_create_select");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        w().o.observe(getViewLifecycleOwner(), new ix3(13, new uqa(this, 0)));
    }

    public final void v() {
        EmptyList emptyList = EmptyList.INSTANCE;
        String str = w().f2294h;
        List listQ0 = CollectionsKt.q0(emptyList);
        Lazy lazy = c.a;
        c.a(new UgcSelectSeriesFragment$reportPageClick$1("close", this, str, listQ0, null));
        com.newleaf.app.android.victor.profile.ugcPlayList.a aVarW = w();
        ArrayList arrayList = aVarW.A;
        if (arrayList != null) {
            aVarW.l.setNewData(new ArrayList(arrayList));
            aVarW.n();
        }
        aVarW.A = null;
        FragmentActivity activity = getActivity();
        UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
        if (ugcPlaylistPublishActivity != null) {
            ugcPlaylistPublishActivity.K();
        }
    }

    public final com.newleaf.app.android.victor.profile.ugcPlayList.a w() {
        return (com.newleaf.app.android.victor.profile.ugcPlayList.a) this.g.getValue();
    }

    public final void x(int i2) {
        Context context = getContext();
        if (context != null) {
            int color = pq1.getColor(context, R.color.rs_texticon_default_emphasis);
            int color2 = pq1.getColor(context, R.color.rs_texticon_default_quaternary);
            boolean z = i2 == 0;
            ((m24) k()).v.setTextColor(z ? color : color2);
            TextView textView = ((m24) k()).u;
            if (z) {
                color = color2;
            }
            textView.setTextColor(color);
        }
    }
}
