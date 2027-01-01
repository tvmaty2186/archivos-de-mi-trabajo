package com.newleaf.app.android.victor.player.dialog.beforeComplete;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.TagRecommendBean;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.h7a;
import defpackage.i7a;
import defpackage.j7a;
import defpackage.js1;
import defpackage.k7a;
import defpackage.o57;
import defpackage.qj1;
import defpackage.rl9;
import defpackage.v14;
import defpackage.wq8;
import defpackage.z69;
import defpackage.zab;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/beforeComplete/TagRecommendFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lv14;", "Lcom/newleaf/app/android/victor/player/dialog/beforeComplete/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TagRecommendFragment extends BaseVMFragment<v14, a> {
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zab f2204i;
    public final zab j;
    public String k;
    public final int l;
    public Pair m;

    public TagRecommendFragment() {
        super(true);
        this.g = kotlin.a.b(new i7a(0));
        this.f2203h = kotlin.a.b(new i7a(1));
        final h7a h7aVar = new h7a(this, 1);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) h7aVar.invoke();
            }
        });
        final Function0 function0 = null;
        this.f2204i = new zab(wq8.a(qj1.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.j = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment$special$$inlined$activityViewModels$default$2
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
        this.k = "";
        this.l = 30006;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_tag_recommend;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        RecommendData middleRecommend;
        List<RecommendBook> books;
        Object next;
        List<TagRecommendBean> tag_list;
        List<HallBookBean> books2;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("tagId")) == null) {
            string = "";
        }
        this.k = string;
        a aVar = (a) l();
        h hVar = (h) this.j.getValue();
        RecommendBook recommendBook = w().f3973i;
        Object obj = null;
        String book_id = recommendBook != null ? recommendBook.getBook_id() : null;
        String str = this.k;
        String strV = v();
        RecommendBean recommendBean = hVar.G0;
        if (recommendBean != null && (middleRecommend = recommendBean.getMiddleRecommend()) != null && (books = middleRecommend.getBooks()) != null) {
            Iterator<T> it = books.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(book_id, ((RecommendBook) next).getBook_id()));
            RecommendBook recommendBook2 = (RecommendBook) next;
            if (recommendBook2 != null && (tag_list = recommendBook2.getTag_list()) != null) {
                for (Object obj2 : tag_list) {
                    if (Intrinsics.b(((TagRecommendBean) obj2).getTagId(), str)) {
                        obj = obj2;
                        break;
                    }
                }
                TagRecommendBean tagRecommendBean = (TagRecommendBean) obj;
                if (tagRecommendBean != null && (books2 = tagRecommendBean.getBooks()) != null && !books2.isEmpty()) {
                    aVar.f2205h.setNewData(tagRecommendBean.getBooks());
                    return;
                }
            }
        }
        aVar.j(str, strV);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((v14) k()).q.setOnClickRefresh(new h7a(this, 0));
        ((v14) k()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((v14) k()).r.addItemDecoration(new rl9(0, ((Number) this.g.getValue()).intValue(), ((Number) this.f2203h.getValue()).intValue(), true));
        x();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        x();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return a.class;
    }

    public final String v() {
        EpisodeEntity episodeEntity = ((h) this.j.getValue()).F;
        String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
        RecommendBook recommendBook = w().f3973i;
        return js1.i(book_id, ",", recommendBook != null ? recommendBook.getBook_id() : null);
    }

    public final qj1 w() {
        return (qj1) this.f2204i.getValue();
    }

    public final void x() {
        int i2 = z69.c ? 4 : 3;
        int i3 = (z69.i() - ((z69.a(18.0f) * 2) + (((Number) this.g.getValue()).intValue() * (i2 - 1)))) / i2;
        int i4 = (i3 * 140) / 105;
        this.m = new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) l()).f2205h);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(getViewLifecycleOwner(), 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new k7a(i3, i4, this, getViewLifecycleOwner()));
        ((v14) k()).r.setAdapter(observableListMultiTypeAdapter);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((v14) k()).r;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), i2, 0);
        gridLayoutManager.g = new j7a(this, i2);
        recyclerViewAtViewPager2.setLayoutManager(gridLayoutManager);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}
