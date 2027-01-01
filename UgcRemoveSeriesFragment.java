package com.newleaf.app.android.victor.profile.ugcPlayList.remove;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.NewEditBottomActionView;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.goa;
import defpackage.hr1;
import defpackage.l24;
import defpackage.lt8;
import defpackage.oqa;
import defpackage.pr9;
import defpackage.ql9;
import defpackage.rea;
import defpackage.wq8;
import defpackage.x57;
import defpackage.zab;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/remove/UgcRemoveSeriesFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ll24;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcRemoveSeriesFragment extends BaseVMFragment<l24, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f2301i;
    public ObservableListMultiTypeAdapter j;

    public UgcRemoveSeriesFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.newleaf.app.android.victor.profile.ugcPlayList.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment$special$$inlined$activityViewModels$default$2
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
        this.f2300h = new ObservableArrayList();
        this.f2301i = new LinkedHashSet();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_ugc_remove_series;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        this.f2300h.setNewData(new ArrayList(((com.newleaf.app.android.victor.profile.ugcPlayList.a) this.g.getValue()).l));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        goa.n(new pr9(this, 7), ((l24) k()).r);
        ((l24) k()).q.setOnActionListener(new b(this));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2300h);
        observableListMultiTypeAdapter.register(UgcDraftBook.class, (ItemViewDelegate) new oqa(this, getViewLifecycleOwner()));
        this.j = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((l24) k()).s;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setItemAnimator(null);
        recyclerView.addItemDecoration(new ql9(0, 0, 0, 0, goa.e(10.0f), 0, null, 111));
        recyclerView.setAdapter(this.j);
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i2, boolean z, int i3) {
        Context context;
        if (i3 == 0 || (context = getContext()) == null) {
            return super.onCreateAnimation(i2, z, i3);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i3);
        animationLoadAnimation.setAnimationListener(new hr1(this, 4));
        return animationLoadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        View view = getView();
        if (view != null) {
            view.setLayerType(0, null);
        }
        ((x57) l()).g("main_scene", "wl_delete");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.profile.ugcPlayList.a aVar = (com.newleaf.app.android.victor.profile.ugcPlayList.a) this.g.getValue();
        if (aVar.g != 1 || aVar.f2295i != 1) {
            c cVar = lt8.a;
            com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "wl_delete", cVar.a, null, false, null, null, 120);
            cVar.s1("wl_delete");
            return;
        }
        rea.l(R.string.ugc_under_review_cannot_edit);
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            UgcPlaylistPublishActivity ugcPlaylistPublishActivity = activity instanceof UgcPlaylistPublishActivity ? (UgcPlaylistPublishActivity) activity : null;
            if (ugcPlaylistPublishActivity != null) {
                ugcPlaylistPublishActivity.K();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    public final void v() {
        NewEditBottomActionView newEditBottomActionView = ((l24) k()).q;
        LinkedHashSet linkedHashSet = this.f2301i;
        int size = linkedHashSet.size();
        ObservableArrayList observableArrayList = this.f2300h;
        newEditBottomActionView.c(size, !observableArrayList.isEmpty() && linkedHashSet.size() == observableArrayList.size());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}
