package com.newleaf.app.android.victor.hall.series;

import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.bd9;
import defpackage.bh7;
import defpackage.bia;
import defpackage.cd1;
import defpackage.cd9;
import defpackage.cjb;
import defpackage.da8;
import defpackage.dd9;
import defpackage.fe5;
import defpackage.jc7;
import defpackage.jl5;
import defpackage.kt;
import defpackage.lt8;
import defpackage.m14;
import defpackage.o57;
import defpackage.ofa;
import defpackage.qc9;
import defpackage.qo8;
import defpackage.qy9;
import defpackage.rl9;
import defpackage.tc9;
import defpackage.te6;
import defpackage.u58;
import defpackage.v10;
import defpackage.va3;
import defpackage.w7b;
import defpackage.xu2;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/newleaf/app/android/victor/hall/series/SeriesBookFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lm14;", "Lcom/newleaf/app/android/victor/hall/series/c;", "<init>", "()V", "ck6", "yc9", "com/newleaf/app/android/victor/hall/series/SeriesBookDialog", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesBookFragment extends BaseVMFragment<m14, c> {
    public LinearLayoutManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2069i;
    public boolean j;
    public boolean k;
    public String l;
    public String m;
    public int n;
    public int o;
    public final kt p;
    public final xu2 q;

    public SeriesBookFragment() {
        super(true);
        this.f2068h = true;
        this.l = "";
        this.m = "";
        this.n = -1;
        this.p = new kt(this, 1);
        this.q = new xu2(this, 2);
    }

    public static final void v(SeriesBookFragment seriesBookFragment) {
        if (!seriesBookFragment.z() || seriesBookFragment.getView() == null) {
            return;
        }
        ((m14) seriesBookFragment.k()).r.post(new tc9(seriesBookFragment, 0));
    }

    public static final void w(SeriesBookFragment seriesBookFragment, String str, int i2) {
        seriesBookFragment.getClass();
        Lazy lazy = com.newleaf.app.android.victor.notice.a.d;
        NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(str);
        if (noticeSubscribeEntityC != null) {
            noticeSubscribeEntityC.setRemindStatus(i2);
        }
        c cVar = (c) seriesBookFragment.l();
        ArrayList arrayList = new ArrayList();
        cVar.l(i2, str, arrayList);
        if (seriesBookFragment.getView() == null) {
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int iIntValue = ((Number) obj).intValue();
            q adapter = ((m14) seriesBookFragment.k()).r.getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(iIntValue);
            }
        }
    }

    public final void A(String str, String str2) {
        if (y()) {
            if (str.equals("show")) {
                if (this.j) {
                    return;
                } else {
                    this.j = true;
                }
            }
            LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
            linkedHashMapN.put("_page_name", "player");
            linkedHashMapN.put("_story_id", ((c) l()).q);
            linkedHashMapN.put("_chap_id", this.m);
            linkedHashMapN.put("_chap_order_id", Integer.valueOf(this.n));
            linkedHashMapN.put(RequestParameters.POSITION, "player");
            if (str.equals("story_click")) {
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMapN.put("clicked_story_id", str2);
            }
            lt8.a.I("m_custom_event", "story_season_list_click", linkedHashMapN);
        }
    }

    public final void B(String str, String str2) {
        if (z()) {
            if (str.equals("show")) {
                if (this.k) {
                    return;
                } else {
                    this.k = true;
                }
            }
            LinkedHashMap linkedHashMapO = jl5.o("_action", str);
            linkedHashMapO.put("_scene_name", y() ? "chap_play_scene" : "main_scene");
            linkedHashMapO.put("_page_name", x());
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMapO.put("_story_id", str2);
            linkedHashMapO.put("shelf_id", Integer.valueOf(((c) l()).k));
            lt8.a.I("m_custom_event", "story_season_half_screen_click", linkedHashMapO);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public final void C(String str, boolean z) {
        ?? arrayList;
        c cVar = (c) l();
        if (str == null || str.length() == 0) {
            arrayList = EmptyList.INSTANCE;
        } else {
            int i2 = 0;
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
            arrayList = new ArrayList();
            ObservableArrayList observableArrayList = cVar.j;
            int size = observableArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = observableArrayList.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                if (obj instanceof BookDetailSeriesItem) {
                    List list = listSplit$default;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj;
                            if (Intrinsics.b((String) it.next(), te6.B0(bookDetailSeriesItem))) {
                                bookDetailSeriesItem.set_collect(z ? 1 : 0);
                                arrayList.add(Integer.valueOf(i2));
                                break;
                            }
                        }
                    }
                }
                i2 = i4;
            }
            if (cVar.t) {
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    qc9.a.g((String) it2.next(), z);
                }
            }
        }
        Iterator it3 = ((Iterable) arrayList).iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            q adapter = ((m14) k()).r.getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(iIntValue);
            }
        }
    }

    public final boolean D(int i2, int i3) {
        c0 c0VarFindViewHolderForAdapterPosition = ((m14) k()).r.findViewHolderForAdapterPosition(i2);
        BaseRecyclerViewViewHolder baseRecyclerViewViewHolder = c0VarFindViewHolderForAdapterPosition instanceof BaseRecyclerViewViewHolder ? (BaseRecyclerViewViewHolder) c0VarFindViewHolderForAdapterPosition : null;
        w7b dataBinding = baseRecyclerViewViewHolder != null ? baseRecyclerViewViewHolder.getDataBinding() : null;
        fe5 fe5Var = dataBinding instanceof fe5 ? (fe5) dataBinding : null;
        if (fe5Var == null) {
            return false;
        }
        fe5Var.q.q(i3);
        return true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_series_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        this.o = z69.a(16.0f);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((c) l()).k = arguments.getInt("shelf_id", 0);
            ((c) l()).l = arguments.getInt("shelf_id_position", 0);
            ((c) l()).m = arguments.getInt("channel_id", -1);
            c cVar = (c) l();
            String string = arguments.getString("second_channel_id");
            Lazy lazy = qy9.a;
            if (string == null) {
                string = "";
            }
            cVar.n = string;
            c cVar2 = (c) l();
            String string2 = arguments.getString("book_id");
            if (string2 == null) {
                string2 = "";
            }
            cVar2.q = string2;
            c cVar3 = (c) l();
            String str = ((c) l()).q;
            str.getClass();
            cVar3.o = str;
            c cVar4 = (c) l();
            String string3 = arguments.getString("series_id");
            if (string3 == null) {
                string3 = "";
            }
            cVar4.p = string3;
            String string4 = arguments.getString("_pre_page_name");
            if (string4 == null) {
                string4 = "";
            }
            this.l = string4;
            ((c) l()).s = arguments.getInt("series_book_scene", 1);
            String string5 = arguments.getString("series_book_current_chapter_id");
            this.m = string5 != null ? string5 : "";
            this.n = arguments.getInt("series_book_current_chapter_order_id", -1);
            ((c) l()).t = arguments.getBoolean("series_book_enable_cache", true);
            this.o = arguments.getInt("series_book_list_padding_top", this.o);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((m14) k()).q.setOnClickRefresh(new u58(this, 23));
        ((m14) k()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((m14) k()).s.D(new RefreshFooterView(requireContext(), null));
        ((m14) k()).s.B = false;
        ((m14) k()).s.A(true);
        ((m14) k()).s.L = false;
        ((m14) k()).s.K = true;
        ((m14) k()).s.C(new da8(this, 18));
        Pair pair = new Pair(Integer.valueOf(z69.a(72.0f)), Integer.valueOf(z69.a(96.0f)));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((c) l()).j);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new bd9(this, getActivity()));
        observableListMultiTypeAdapter.register(BookDetailSeriesItem.class, (ItemViewDelegate) new cd9(this, pair, getActivity()));
        observableListMultiTypeAdapter.register(VoteNextSeasonBean.class, (ItemViewDelegate) new dd9(this, getActivity()));
        ((m14) k()).r.setItemAnimator(null);
        RecyclerView recyclerView = ((m14) k()).r;
        int paddingLeft = ((m14) k()).r.getPaddingLeft();
        int i2 = this.o;
        if (i2 < 0) {
            i2 = 0;
        }
        recyclerView.setPadding(paddingLeft, i2, ((m14) k()).r.getPaddingRight(), ((m14) k()).r.getPaddingBottom());
        ((m14) k()).r.addItemDecoration(new rl9(0, 0, 0, z69.a(16.0f)));
        this.g = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView2 = ((m14) k()).r;
        LinearLayoutManager linearLayoutManager = this.g;
        if (linearLayoutManager == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        ((m14) k()).r.setAdapter(observableListMultiTypeAdapter);
        if (z()) {
            ((c) l()).j.addOnListChangedCallback(this.p);
        }
        ((m14) k()).r.addOnScrollListener(new qo8(this, 3));
        if (z()) {
            B("show", ((c) l()).q);
        }
        Lazy lazy = bia.b;
        bh7.u().a(this.q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((c) l()).j.removeOnListChangedCallback(this.p);
        Lazy lazy = bia.b;
        bh7.u().e(this.q);
        try {
            Fragment fragmentD = getChildFragmentManager().D("BookDetailDialog");
            BookDetailDialog bookDetailDialog = fragmentD instanceof BookDetailDialog ? (BookDetailDialog) fragmentD : null;
            if (bookDetailDialog != null) {
                bookDetailDialog.dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (((c) l()).s != 1 || this.e == null) {
            return;
        }
        ((c) l()).g("main_scene", "story_season");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (((c) l()).s == 1) {
            com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "story_season", this.l, Integer.valueOf(((c) l()).k), false, null, null, 112);
            lt8.a.s1("story_season");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((c) l()).f2071i.observe(this, new va3(28, new Function1(this) { // from class: wc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                SeriesBookFragment seriesBookFragment = this.b;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        if (str == null) {
                            str = "";
                        }
                        dq1 activity = seriesBookFragment.getActivity();
                        yc9 yc9Var = activity instanceof yc9 ? (yc9) activity : null;
                        if (yc9Var != null) {
                            yc9Var.g(str);
                        }
                        fh4 parentFragment = seriesBookFragment.getParentFragment();
                        yc9 yc9Var2 = parentFragment instanceof yc9 ? (yc9) parentFragment : null;
                        if (yc9Var2 != null) {
                            yc9Var2.g(str);
                        }
                        break;
                    default:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i4 = uIStatus == null ? -1 : zc9.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        int i5 = 1;
                        if (i4 == 1) {
                            seriesBookFragment.f2068h = true;
                            ((m14) seriesBookFragment.k()).s.A(true);
                        } else if (i4 != 2) {
                            Unit unit = Unit.a;
                        } else {
                            seriesBookFragment.f2068h = false;
                            ((m14) seriesBookFragment.k()).s.A(false);
                        }
                        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                        if (mainHandler != null) {
                            mainHandler.postDelayed(new tc9(seriesBookFragment, i5), 200L);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((c) l()).f2070h.observe(this, new va3(28, new Function1(this) { // from class: wc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                SeriesBookFragment seriesBookFragment = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        if (str == null) {
                            str = "";
                        }
                        dq1 activity = seriesBookFragment.getActivity();
                        yc9 yc9Var = activity instanceof yc9 ? (yc9) activity : null;
                        if (yc9Var != null) {
                            yc9Var.g(str);
                        }
                        fh4 parentFragment = seriesBookFragment.getParentFragment();
                        yc9 yc9Var2 = parentFragment instanceof yc9 ? (yc9) parentFragment : null;
                        if (yc9Var2 != null) {
                            yc9Var2.g(str);
                        }
                        break;
                    default:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i5 = uIStatus == null ? -1 : zc9.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        int i6 = 1;
                        if (i5 == 1) {
                            seriesBookFragment.f2068h = true;
                            ((m14) seriesBookFragment.k()).s.A(true);
                        } else if (i5 != 2) {
                            Unit unit = Unit.a;
                        } else {
                            seriesBookFragment.f2068h = false;
                            ((m14) seriesBookFragment.k()).s.A(false);
                        }
                        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                        if (mainHandler != null) {
                            mainHandler.postDelayed(new tc9(seriesBookFragment, i6), 200L);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        if (!this.f2069i) {
            this.f2069i = true;
            ((c) l()).k(true);
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: xc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v5 */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ?? arrayList;
                Iterable iterable;
                int vote;
                ?? arrayList2;
                int i4 = i2;
                final int i5 = 0;
                final int i6 = 1;
                final SeriesBookFragment seriesBookFragment = this.b;
                switch (i4) {
                    case 0:
                        seriesBookFragment.C((String) obj, true);
                        return;
                    case 1:
                        seriesBookFragment.C((String) obj, false);
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            int iIntValue = num.intValue();
                            c cVar = (c) seriesBookFragment.l();
                            if (iIntValue != 0) {
                                if (cVar.t) {
                                    synchronized (qc9.a) {
                                        arrayList = new ArrayList();
                                        Iterator it = CollectionsKt.q0(qc9.b.values()).iterator();
                                        while (it.hasNext()) {
                                            VoteNextSeasonBean voteNextSeasonBean = ((pc9) it.next()).g;
                                            if (voteNextSeasonBean != null) {
                                                int vote2 = voteNextSeasonBean.getVote() + iIntValue;
                                                if (vote2 < 0) {
                                                    vote2 = 0;
                                                }
                                                voteNextSeasonBean.setVote(vote2);
                                                arrayList.add(voteNextSeasonBean);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList = EmptyList.INSTANCE;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                ObservableArrayList observableArrayList = cVar.j;
                                int size = observableArrayList.size();
                                int i7 = 0;
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= size) {
                                        iterable = arrayList3;
                                        break;
                                    }
                                    Object obj2 = observableArrayList.get(i8);
                                    i8++;
                                    int i9 = i7 + 1;
                                    if (i7 < 0) {
                                        cd1.n();
                                        throw null;
                                    }
                                    if (obj2 instanceof VoteNextSeasonBean) {
                                        Iterable iterable2 = (Iterable) arrayList;
                                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                            VoteNextSeasonBean voteNextSeasonBean2 = (VoteNextSeasonBean) obj2;
                                            vote = voteNextSeasonBean2.getVote() + iIntValue;
                                            if (vote < 0) {
                                                vote = 0;
                                            }
                                            voteNextSeasonBean2.setVote(vote);
                                        } else {
                                            Iterator it2 = iterable2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    VoteNextSeasonBean voteNextSeasonBean3 = (VoteNextSeasonBean) obj2;
                                                    vote = voteNextSeasonBean3.getVote() + iIntValue;
                                                    if (vote < 0) {
                                                        vote = 0;
                                                    }
                                                    voteNextSeasonBean3.setVote(vote);
                                                } else if (((VoteNextSeasonBean) it2.next()) == obj2) {
                                                }
                                            }
                                        }
                                        arrayList3.add(Integer.valueOf(i7));
                                    }
                                    i7 = i9;
                                }
                            } else {
                                iterable = EmptyList.INSTANCE;
                            }
                            Iterator it3 = iterable.iterator();
                            while (it3.hasNext()) {
                                final int iIntValue2 = ((Number) it3.next()).intValue();
                                Object objR = CollectionsKt.R(iIntValue2, ((c) seriesBookFragment.l()).j);
                                final VoteNextSeasonBean voteNextSeasonBean4 = objR instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR : null;
                                if (voteNextSeasonBean4 != null && !seriesBookFragment.D(iIntValue2, voteNextSeasonBean4.getVote())) {
                                    ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i10 = i6;
                                            VoteNextSeasonBean voteNextSeasonBean5 = voteNextSeasonBean4;
                                            int i11 = iIntValue2;
                                            SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                            switch (i10) {
                                                case 0:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i11, voteNextSeasonBean5.getVote());
                                                    }
                                                    break;
                                                default:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i11, voteNextSeasonBean5.getVote());
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        cjb cjbVar = (cjb) obj;
                        cjbVar.getClass();
                        c cVar2 = (c) seriesBookFragment.l();
                        String str = cjbVar.a;
                        int i10 = cjbVar.b;
                        if (i10 < 0) {
                            i10 = 0;
                        }
                        if (cVar2.t) {
                            synchronized (qc9.a) {
                                try {
                                    arrayList2 = new ArrayList();
                                    Iterator it4 = CollectionsKt.q0(qc9.b.values()).iterator();
                                    while (it4.hasNext()) {
                                        VoteNextSeasonBean voteNextSeasonBean5 = ((pc9) it4.next()).g;
                                        if (voteNextSeasonBean5 != null && (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean5.getVote_id(), str))) {
                                            voteNextSeasonBean5.setVote(i10 < 0 ? 0 : i10);
                                            arrayList2.add(voteNextSeasonBean5);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            arrayList2 = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ObservableArrayList observableArrayList2 = cVar2.j;
                        int size2 = observableArrayList2.size();
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size2) {
                                int size3 = arrayList4.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj3 = arrayList4.get(i13);
                                    i13++;
                                    final int iIntValue3 = ((Number) obj3).intValue();
                                    Object objR2 = CollectionsKt.R(iIntValue3, ((c) seriesBookFragment.l()).j);
                                    final VoteNextSeasonBean voteNextSeasonBean6 = objR2 instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR2 : null;
                                    if (voteNextSeasonBean6 != null && !seriesBookFragment.D(iIntValue3, voteNextSeasonBean6.getVote())) {
                                        ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i14 = i5;
                                                VoteNextSeasonBean voteNextSeasonBean7 = voteNextSeasonBean6;
                                                int i15 = iIntValue3;
                                                SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                                switch (i14) {
                                                    case 0:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i15, voteNextSeasonBean7.getVote());
                                                        }
                                                        break;
                                                    default:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i15, voteNextSeasonBean7.getVote());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                return;
                            }
                            Object obj4 = observableArrayList2.get(i12);
                            i12++;
                            int i14 = i11 + 1;
                            if (i11 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if ((obj4 instanceof VoteNextSeasonBean) && (str == null || str.length() == 0 || Intrinsics.b(((VoteNextSeasonBean) obj4).getVote_id(), str))) {
                                Iterable iterable3 = (Iterable) arrayList2;
                                if ((iterable3 instanceof Collection) && ((Collection) iterable3).isEmpty()) {
                                    ((VoteNextSeasonBean) obj4).setVote(i10);
                                } else {
                                    Iterator it5 = iterable3.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            ((VoteNextSeasonBean) obj4).setVote(i10);
                                        }
                                    } while (((VoteNextSeasonBean) it5.next()) != obj4);
                                }
                                arrayList4.add(Integer.valueOf(i11));
                            }
                            i11 = i14;
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: xc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v5 */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ?? arrayList;
                Iterable iterable;
                int vote;
                ?? arrayList2;
                int i4 = i3;
                final int i5 = 0;
                final int i6 = 1;
                final SeriesBookFragment seriesBookFragment = this.b;
                switch (i4) {
                    case 0:
                        seriesBookFragment.C((String) obj, true);
                        return;
                    case 1:
                        seriesBookFragment.C((String) obj, false);
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            int iIntValue = num.intValue();
                            c cVar = (c) seriesBookFragment.l();
                            if (iIntValue != 0) {
                                if (cVar.t) {
                                    synchronized (qc9.a) {
                                        arrayList = new ArrayList();
                                        Iterator it = CollectionsKt.q0(qc9.b.values()).iterator();
                                        while (it.hasNext()) {
                                            VoteNextSeasonBean voteNextSeasonBean = ((pc9) it.next()).g;
                                            if (voteNextSeasonBean != null) {
                                                int vote2 = voteNextSeasonBean.getVote() + iIntValue;
                                                if (vote2 < 0) {
                                                    vote2 = 0;
                                                }
                                                voteNextSeasonBean.setVote(vote2);
                                                arrayList.add(voteNextSeasonBean);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList = EmptyList.INSTANCE;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                ObservableArrayList observableArrayList = cVar.j;
                                int size = observableArrayList.size();
                                int i7 = 0;
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= size) {
                                        iterable = arrayList3;
                                        break;
                                    }
                                    Object obj2 = observableArrayList.get(i8);
                                    i8++;
                                    int i9 = i7 + 1;
                                    if (i7 < 0) {
                                        cd1.n();
                                        throw null;
                                    }
                                    if (obj2 instanceof VoteNextSeasonBean) {
                                        Iterable iterable2 = (Iterable) arrayList;
                                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                            VoteNextSeasonBean voteNextSeasonBean3 = (VoteNextSeasonBean) obj2;
                                            vote = voteNextSeasonBean3.getVote() + iIntValue;
                                            if (vote < 0) {
                                                vote = 0;
                                            }
                                            voteNextSeasonBean3.setVote(vote);
                                        } else {
                                            Iterator it2 = iterable2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    VoteNextSeasonBean voteNextSeasonBean4 = (VoteNextSeasonBean) obj2;
                                                    vote = voteNextSeasonBean4.getVote() + iIntValue;
                                                    if (vote < 0) {
                                                        vote = 0;
                                                    }
                                                    voteNextSeasonBean4.setVote(vote);
                                                } else if (((VoteNextSeasonBean) it2.next()) == obj2) {
                                                }
                                            }
                                        }
                                        arrayList3.add(Integer.valueOf(i7));
                                    }
                                    i7 = i9;
                                }
                            } else {
                                iterable = EmptyList.INSTANCE;
                            }
                            Iterator it3 = iterable.iterator();
                            while (it3.hasNext()) {
                                final int iIntValue2 = ((Number) it3.next()).intValue();
                                Object objR = CollectionsKt.R(iIntValue2, ((c) seriesBookFragment.l()).j);
                                final VoteNextSeasonBean voteNextSeasonBean5 = objR instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR : null;
                                if (voteNextSeasonBean5 != null && !seriesBookFragment.D(iIntValue2, voteNextSeasonBean5.getVote())) {
                                    ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i14 = i6;
                                            VoteNextSeasonBean voteNextSeasonBean7 = voteNextSeasonBean5;
                                            int i15 = iIntValue2;
                                            SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                            switch (i14) {
                                                case 0:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i15, voteNextSeasonBean7.getVote());
                                                    }
                                                    break;
                                                default:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i15, voteNextSeasonBean7.getVote());
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        cjb cjbVar = (cjb) obj;
                        cjbVar.getClass();
                        c cVar2 = (c) seriesBookFragment.l();
                        String str = cjbVar.a;
                        int i10 = cjbVar.b;
                        if (i10 < 0) {
                            i10 = 0;
                        }
                        if (cVar2.t) {
                            synchronized (qc9.a) {
                                try {
                                    arrayList2 = new ArrayList();
                                    Iterator it4 = CollectionsKt.q0(qc9.b.values()).iterator();
                                    while (it4.hasNext()) {
                                        VoteNextSeasonBean voteNextSeasonBean6 = ((pc9) it4.next()).g;
                                        if (voteNextSeasonBean6 != null && (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean6.getVote_id(), str))) {
                                            voteNextSeasonBean6.setVote(i10 < 0 ? 0 : i10);
                                            arrayList2.add(voteNextSeasonBean6);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            arrayList2 = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ObservableArrayList observableArrayList2 = cVar2.j;
                        int size2 = observableArrayList2.size();
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size2) {
                                int size3 = arrayList4.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    Object obj3 = arrayList4.get(i13);
                                    i13++;
                                    final int iIntValue3 = ((Number) obj3).intValue();
                                    Object objR2 = CollectionsKt.R(iIntValue3, ((c) seriesBookFragment.l()).j);
                                    final VoteNextSeasonBean voteNextSeasonBean7 = objR2 instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR2 : null;
                                    if (voteNextSeasonBean7 != null && !seriesBookFragment.D(iIntValue3, voteNextSeasonBean7.getVote())) {
                                        ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i14 = i5;
                                                VoteNextSeasonBean voteNextSeasonBean8 = voteNextSeasonBean7;
                                                int i15 = iIntValue3;
                                                SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                                switch (i14) {
                                                    case 0:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i15, voteNextSeasonBean8.getVote());
                                                        }
                                                        break;
                                                    default:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i15, voteNextSeasonBean8.getVote());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                return;
                            }
                            Object obj4 = observableArrayList2.get(i12);
                            i12++;
                            int i14 = i11 + 1;
                            if (i11 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if ((obj4 instanceof VoteNextSeasonBean) && (str == null || str.length() == 0 || Intrinsics.b(((VoteNextSeasonBean) obj4).getVote_id(), str))) {
                                Iterable iterable3 = (Iterable) arrayList2;
                                if ((iterable3 instanceof Collection) && ((Collection) iterable3).isEmpty()) {
                                    ((VoteNextSeasonBean) obj4).setVote(i10);
                                } else {
                                    Iterator it5 = iterable3.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            ((VoteNextSeasonBean) obj4).setVote(i10);
                                        }
                                    } while (((VoteNextSeasonBean) it5.next()) != obj4);
                                }
                                arrayList4.add(Integer.valueOf(i11));
                            }
                            i11 = i14;
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_WEB_REWARD_VOTE, Integer.TYPE).observe(this, new jc7(this) { // from class: xc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v5 */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ?? arrayList;
                Iterable iterable;
                int vote;
                ?? arrayList2;
                int i5 = i4;
                final int i6 = 0;
                final int i7 = 1;
                final SeriesBookFragment seriesBookFragment = this.b;
                switch (i5) {
                    case 0:
                        seriesBookFragment.C((String) obj, true);
                        return;
                    case 1:
                        seriesBookFragment.C((String) obj, false);
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            int iIntValue = num.intValue();
                            c cVar = (c) seriesBookFragment.l();
                            if (iIntValue != 0) {
                                if (cVar.t) {
                                    synchronized (qc9.a) {
                                        arrayList = new ArrayList();
                                        Iterator it = CollectionsKt.q0(qc9.b.values()).iterator();
                                        while (it.hasNext()) {
                                            VoteNextSeasonBean voteNextSeasonBean = ((pc9) it.next()).g;
                                            if (voteNextSeasonBean != null) {
                                                int vote2 = voteNextSeasonBean.getVote() + iIntValue;
                                                if (vote2 < 0) {
                                                    vote2 = 0;
                                                }
                                                voteNextSeasonBean.setVote(vote2);
                                                arrayList.add(voteNextSeasonBean);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList = EmptyList.INSTANCE;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                ObservableArrayList observableArrayList = cVar.j;
                                int size = observableArrayList.size();
                                int i8 = 0;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size) {
                                        iterable = arrayList3;
                                        break;
                                    }
                                    Object obj2 = observableArrayList.get(i9);
                                    i9++;
                                    int i10 = i8 + 1;
                                    if (i8 < 0) {
                                        cd1.n();
                                        throw null;
                                    }
                                    if (obj2 instanceof VoteNextSeasonBean) {
                                        Iterable iterable2 = (Iterable) arrayList;
                                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                            VoteNextSeasonBean voteNextSeasonBean4 = (VoteNextSeasonBean) obj2;
                                            vote = voteNextSeasonBean4.getVote() + iIntValue;
                                            if (vote < 0) {
                                                vote = 0;
                                            }
                                            voteNextSeasonBean4.setVote(vote);
                                        } else {
                                            Iterator it2 = iterable2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    VoteNextSeasonBean voteNextSeasonBean5 = (VoteNextSeasonBean) obj2;
                                                    vote = voteNextSeasonBean5.getVote() + iIntValue;
                                                    if (vote < 0) {
                                                        vote = 0;
                                                    }
                                                    voteNextSeasonBean5.setVote(vote);
                                                } else if (((VoteNextSeasonBean) it2.next()) == obj2) {
                                                }
                                            }
                                        }
                                        arrayList3.add(Integer.valueOf(i8));
                                    }
                                    i8 = i10;
                                }
                            } else {
                                iterable = EmptyList.INSTANCE;
                            }
                            Iterator it3 = iterable.iterator();
                            while (it3.hasNext()) {
                                final int iIntValue2 = ((Number) it3.next()).intValue();
                                Object objR = CollectionsKt.R(iIntValue2, ((c) seriesBookFragment.l()).j);
                                final VoteNextSeasonBean voteNextSeasonBean6 = objR instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR : null;
                                if (voteNextSeasonBean6 != null && !seriesBookFragment.D(iIntValue2, voteNextSeasonBean6.getVote())) {
                                    ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i14 = i7;
                                            VoteNextSeasonBean voteNextSeasonBean8 = voteNextSeasonBean6;
                                            int i15 = iIntValue2;
                                            SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                            switch (i14) {
                                                case 0:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i15, voteNextSeasonBean8.getVote());
                                                    }
                                                    break;
                                                default:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i15, voteNextSeasonBean8.getVote());
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        cjb cjbVar = (cjb) obj;
                        cjbVar.getClass();
                        c cVar2 = (c) seriesBookFragment.l();
                        String str = cjbVar.a;
                        int i11 = cjbVar.b;
                        if (i11 < 0) {
                            i11 = 0;
                        }
                        if (cVar2.t) {
                            synchronized (qc9.a) {
                                try {
                                    arrayList2 = new ArrayList();
                                    Iterator it4 = CollectionsKt.q0(qc9.b.values()).iterator();
                                    while (it4.hasNext()) {
                                        VoteNextSeasonBean voteNextSeasonBean7 = ((pc9) it4.next()).g;
                                        if (voteNextSeasonBean7 != null && (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean7.getVote_id(), str))) {
                                            voteNextSeasonBean7.setVote(i11 < 0 ? 0 : i11);
                                            arrayList2.add(voteNextSeasonBean7);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            arrayList2 = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ObservableArrayList observableArrayList2 = cVar2.j;
                        int size2 = observableArrayList2.size();
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size2) {
                                int size3 = arrayList4.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    Object obj3 = arrayList4.get(i14);
                                    i14++;
                                    final int iIntValue3 = ((Number) obj3).intValue();
                                    Object objR2 = CollectionsKt.R(iIntValue3, ((c) seriesBookFragment.l()).j);
                                    final VoteNextSeasonBean voteNextSeasonBean8 = objR2 instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR2 : null;
                                    if (voteNextSeasonBean8 != null && !seriesBookFragment.D(iIntValue3, voteNextSeasonBean8.getVote())) {
                                        ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i15 = i6;
                                                VoteNextSeasonBean voteNextSeasonBean9 = voteNextSeasonBean8;
                                                int i16 = iIntValue3;
                                                SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                                switch (i15) {
                                                    case 0:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i16, voteNextSeasonBean9.getVote());
                                                        }
                                                        break;
                                                    default:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i16, voteNextSeasonBean9.getVote());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                return;
                            }
                            Object obj4 = observableArrayList2.get(i13);
                            i13++;
                            int i15 = i12 + 1;
                            if (i12 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if ((obj4 instanceof VoteNextSeasonBean) && (str == null || str.length() == 0 || Intrinsics.b(((VoteNextSeasonBean) obj4).getVote_id(), str))) {
                                Iterable iterable3 = (Iterable) arrayList2;
                                if ((iterable3 instanceof Collection) && ((Collection) iterable3).isEmpty()) {
                                    ((VoteNextSeasonBean) obj4).setVote(i11);
                                } else {
                                    Iterator it5 = iterable3.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            ((VoteNextSeasonBean) obj4).setVote(i11);
                                        }
                                    } while (((VoteNextSeasonBean) it5.next()) != obj4);
                                }
                                arrayList4.add(Integer.valueOf(i12));
                            }
                            i12 = i15;
                        }
                        break;
                }
            }
        });
        final int i5 = 3;
        LiveEventBus.get("event_vote_balance_update", cjb.class).observe(this, new jc7(this) { // from class: xc9
            public final /* synthetic */ SeriesBookFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1 */
            /* JADX WARN: Type inference failed for: r11v9 */
            /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
            /* JADX WARN: Type inference failed for: r5v5 */
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ?? arrayList;
                Iterable iterable;
                int vote;
                ?? arrayList2;
                int i6 = i5;
                final int i7 = 0;
                final int i8 = 1;
                final SeriesBookFragment seriesBookFragment = this.b;
                switch (i6) {
                    case 0:
                        seriesBookFragment.C((String) obj, true);
                        return;
                    case 1:
                        seriesBookFragment.C((String) obj, false);
                        return;
                    case 2:
                        Integer num = (Integer) obj;
                        if (num.intValue() > 0) {
                            int iIntValue = num.intValue();
                            c cVar = (c) seriesBookFragment.l();
                            if (iIntValue != 0) {
                                if (cVar.t) {
                                    synchronized (qc9.a) {
                                        arrayList = new ArrayList();
                                        Iterator it = CollectionsKt.q0(qc9.b.values()).iterator();
                                        while (it.hasNext()) {
                                            VoteNextSeasonBean voteNextSeasonBean = ((pc9) it.next()).g;
                                            if (voteNextSeasonBean != null) {
                                                int vote2 = voteNextSeasonBean.getVote() + iIntValue;
                                                if (vote2 < 0) {
                                                    vote2 = 0;
                                                }
                                                voteNextSeasonBean.setVote(vote2);
                                                arrayList.add(voteNextSeasonBean);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList = EmptyList.INSTANCE;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                ObservableArrayList observableArrayList = cVar.j;
                                int size = observableArrayList.size();
                                int i9 = 0;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size) {
                                        iterable = arrayList3;
                                        break;
                                    }
                                    Object obj2 = observableArrayList.get(i10);
                                    i10++;
                                    int i11 = i9 + 1;
                                    if (i9 < 0) {
                                        cd1.n();
                                        throw null;
                                    }
                                    if (obj2 instanceof VoteNextSeasonBean) {
                                        Iterable iterable2 = (Iterable) arrayList;
                                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                            VoteNextSeasonBean voteNextSeasonBean5 = (VoteNextSeasonBean) obj2;
                                            vote = voteNextSeasonBean5.getVote() + iIntValue;
                                            if (vote < 0) {
                                                vote = 0;
                                            }
                                            voteNextSeasonBean5.setVote(vote);
                                        } else {
                                            Iterator it2 = iterable2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    VoteNextSeasonBean voteNextSeasonBean6 = (VoteNextSeasonBean) obj2;
                                                    vote = voteNextSeasonBean6.getVote() + iIntValue;
                                                    if (vote < 0) {
                                                        vote = 0;
                                                    }
                                                    voteNextSeasonBean6.setVote(vote);
                                                } else if (((VoteNextSeasonBean) it2.next()) == obj2) {
                                                }
                                            }
                                        }
                                        arrayList3.add(Integer.valueOf(i9));
                                    }
                                    i9 = i11;
                                }
                            } else {
                                iterable = EmptyList.INSTANCE;
                            }
                            Iterator it3 = iterable.iterator();
                            while (it3.hasNext()) {
                                final int iIntValue2 = ((Number) it3.next()).intValue();
                                Object objR = CollectionsKt.R(iIntValue2, ((c) seriesBookFragment.l()).j);
                                final VoteNextSeasonBean voteNextSeasonBean7 = objR instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR : null;
                                if (voteNextSeasonBean7 != null && !seriesBookFragment.D(iIntValue2, voteNextSeasonBean7.getVote())) {
                                    ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i15 = i8;
                                            VoteNextSeasonBean voteNextSeasonBean9 = voteNextSeasonBean7;
                                            int i16 = iIntValue2;
                                            SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                            switch (i15) {
                                                case 0:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i16, voteNextSeasonBean9.getVote());
                                                    }
                                                    break;
                                                default:
                                                    if (seriesBookFragment2.getView() != null) {
                                                        seriesBookFragment2.D(i16, voteNextSeasonBean9.getVote());
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        cjb cjbVar = (cjb) obj;
                        cjbVar.getClass();
                        c cVar2 = (c) seriesBookFragment.l();
                        String str = cjbVar.a;
                        int i12 = cjbVar.b;
                        if (i12 < 0) {
                            i12 = 0;
                        }
                        if (cVar2.t) {
                            synchronized (qc9.a) {
                                try {
                                    arrayList2 = new ArrayList();
                                    Iterator it4 = CollectionsKt.q0(qc9.b.values()).iterator();
                                    while (it4.hasNext()) {
                                        VoteNextSeasonBean voteNextSeasonBean8 = ((pc9) it4.next()).g;
                                        if (voteNextSeasonBean8 != null && (str == null || str.length() == 0 || Intrinsics.b(voteNextSeasonBean8.getVote_id(), str))) {
                                            voteNextSeasonBean8.setVote(i12 < 0 ? 0 : i12);
                                            arrayList2.add(voteNextSeasonBean8);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else {
                            arrayList2 = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ObservableArrayList observableArrayList2 = cVar2.j;
                        int size2 = observableArrayList2.size();
                        int i13 = 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size2) {
                                int size3 = arrayList4.size();
                                int i15 = 0;
                                while (i15 < size3) {
                                    Object obj3 = arrayList4.get(i15);
                                    i15++;
                                    final int iIntValue3 = ((Number) obj3).intValue();
                                    Object objR2 = CollectionsKt.R(iIntValue3, ((c) seriesBookFragment.l()).j);
                                    final VoteNextSeasonBean voteNextSeasonBean9 = objR2 instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) objR2 : null;
                                    if (voteNextSeasonBean9 != null && !seriesBookFragment.D(iIntValue3, voteNextSeasonBean9.getVote())) {
                                        ((m14) seriesBookFragment.k()).r.post(new Runnable() { // from class: uc9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i16 = i7;
                                                VoteNextSeasonBean voteNextSeasonBean10 = voteNextSeasonBean9;
                                                int i17 = iIntValue3;
                                                SeriesBookFragment seriesBookFragment2 = seriesBookFragment;
                                                switch (i16) {
                                                    case 0:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i17, voteNextSeasonBean10.getVote());
                                                        }
                                                        break;
                                                    default:
                                                        if (seriesBookFragment2.getView() != null) {
                                                            seriesBookFragment2.D(i17, voteNextSeasonBean10.getVote());
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                return;
                            }
                            Object obj4 = observableArrayList2.get(i14);
                            i14++;
                            int i16 = i13 + 1;
                            if (i13 < 0) {
                                cd1.n();
                                throw null;
                            }
                            if ((obj4 instanceof VoteNextSeasonBean) && (str == null || str.length() == 0 || Intrinsics.b(((VoteNextSeasonBean) obj4).getVote_id(), str))) {
                                Iterable iterable3 = (Iterable) arrayList2;
                                if ((iterable3 instanceof Collection) && ((Collection) iterable3).isEmpty()) {
                                    ((VoteNextSeasonBean) obj4).setVote(i12);
                                } else {
                                    Iterator it5 = iterable3.iterator();
                                    do {
                                        if (!it5.hasNext()) {
                                            ((VoteNextSeasonBean) obj4).setVote(i12);
                                        }
                                    } while (((VoteNextSeasonBean) it5.next()) != obj4);
                                }
                                arrayList4.add(Integer.valueOf(i13));
                            }
                            i13 = i16;
                        }
                        break;
                }
            }
        });
    }

    public final String x() {
        if (y()) {
            return "player";
        }
        return z() ? "discover" : "story_season";
    }

    public final boolean y() {
        return ((c) l()).s == 2;
    }

    public final boolean z() {
        return ((c) l()).s == 3;
    }
}
