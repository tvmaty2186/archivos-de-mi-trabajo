package com.newleaf.app.android.victor.hall.tag;

import android.content.Intent;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity$observe$lambda$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.tag.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.a8;
import defpackage.cd1;
import defpackage.f0;
import defpackage.goa;
import defpackage.in3;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.kp2;
import defpackage.l52;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.mn3;
import defpackage.nn3;
import defpackage.nt2;
import defpackage.o57;
import defpackage.ob;
import defpackage.od8;
import defpackage.rl9;
import defpackage.wb;
import defpackage.ya;
import defpackage.yt9;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/tag/FilterTagBookActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "La8;", "Lcom/newleaf/app/android/victor/hall/tag/a;", "<init>", "()V", "q57", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FilterTagBookActivity extends BaseVMActivity<a8, a> {
    public static final /* synthetic */ int H = 0;
    public final Lazy E;
    public LinearLayoutManager F;
    public yt9 G;

    public FilterTagBookActivity() {
        super(0);
        this.E = kotlin.a.b(new nt2(26));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_filter_tag_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((a8) C()).s.post(new in3(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String stringExtra;
        String stringExtra2;
        a aVar = (a) D();
        Intent intent = getIntent();
        aVar.k = intent != null ? intent.getIntExtra("shelf_id", 50002) : 50002;
        a aVar2 = (a) D();
        Intent intent2 = getIntent();
        aVar2.l = intent2 != null ? intent2.getIntExtra("shelf_id_position", -1) : -1;
        a aVar3 = (a) D();
        Intent intent3 = getIntent();
        final int i2 = 0;
        aVar3.m = intent3 != null ? intent3.getIntExtra("see_all_jump_mode", 0) : 0;
        a aVar4 = (a) D();
        Intent intent4 = getIntent();
        aVar4.o = intent4 != null ? intent4.getIntExtra("channel_id", -1) : -1;
        a aVar5 = (a) D();
        Intent intent5 = getIntent();
        String str = "";
        if (intent5 == null || (stringExtra = intent5.getStringExtra("tab_name")) == null) {
            stringExtra = "";
        }
        aVar5.n = stringExtra;
        a aVar6 = (a) D();
        Intent intent6 = getIntent();
        aVar6.p = intent6 != null ? intent6.getIntExtra("hall_data_id", -1) : -1;
        a aVar7 = (a) D();
        Intent intent7 = getIntent();
        if (intent7 != null && (stringExtra2 = intent7.getStringExtra("second_channel_id")) != null) {
            str = stringExtra2;
        }
        aVar7.q = str;
        a aVar8 = (a) D();
        Intent intent8 = getIntent();
        Integer numValueOf = intent8 != null ? Integer.valueOf(intent8.getIntExtra("book_type", -1)) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        aVar8.u = numValueOf;
        a aVar9 = (a) D();
        Intent intent9 = getIntent();
        aVar9.v = intent9 != null ? intent9.getStringExtra("genre_text") : null;
        ((a8) C()).t.w.setText(((a) D()).n);
        goa.n(new Function0(this) { // from class: jn3
            public final /* synthetic */ FilterTagBookActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                FilterTagBookActivity filterTagBookActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = FilterTagBookActivity.H;
                        filterTagBookActivity.finish();
                        break;
                    default:
                        int i5 = FilterTagBookActivity.H;
                        ((a) filterTagBookActivity.D()).j(true);
                        break;
                }
                return Unit.a;
            }
        }, ((a8) C()).t.q);
        ImageView imageView = ((a8) C()).t.r;
        imageView.getClass();
        imageView.setVisibility(8);
        final int i3 = 1;
        ((a8) C()).q.setOnClickRefresh(new Function0(this) { // from class: jn3
            public final /* synthetic */ FilterTagBookActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                FilterTagBookActivity filterTagBookActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = FilterTagBookActivity.H;
                        filterTagBookActivity.finish();
                        break;
                    default:
                        int i6 = FilterTagBookActivity.H;
                        ((a) filterTagBookActivity.D()).j(true);
                        break;
                }
                return Unit.a;
            }
        });
        ((a8) C()).q.setEmptyErrorMsg(getString(R.string.data_is_empty));
        ((a8) C()).s.D(new RefreshFooterView(this, null));
        ((a8) C()).s.B = false;
        ((a8) C()).s.A(true);
        ((a8) C()).s.L = false;
        ((a8) C()).s.K = true;
        ((a8) C()).s.C(new l52(this, 26));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).f2078i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        if (((Boolean) this.E.getValue()).booleanValue()) {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new nn3(this, new FilterTagBookActivity$initRecyclerView$adapter$1$1(this), new ya(this, 11), new FilterTagBookActivity$initRecyclerView$adapter$1$3(this)));
        } else {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new mn3(this));
        }
        ((a8) C()).r.addItemDecoration(new rl9(goa.e(16.0f), 0, goa.e(16.0f), goa.e(16.0f)));
        ((a8) C()).r.setAdapter(observableListMultiTypeAdapter);
        ((a8) C()).r.setItemAnimator(null);
        this.F = new LinearLayoutManager(this);
        RecyclerView recyclerView = ((a8) C()).r;
        LinearLayoutManager linearLayoutManager = this.F;
        if (linearLayoutManager == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        ((a8) C()).r.addOnScrollListener(new ob(this, 14));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: kn3
            public final /* synthetic */ FilterTagBookActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                FilterTagBookActivity filterTagBookActivity = this.b;
                String str = (String) obj;
                switch (i3) {
                    case 0:
                        int i4 = FilterTagBookActivity.H;
                        try {
                            yt9 yt9Var = filterTagBookActivity.G;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            filterTagBookActivity.G = ki1.C(b.a(filterTagBookActivity), null, null, new FilterTagBookActivity$observe$lambda$0$$inlined$withOnResumed$1(filterTagBookActivity, null, filterTagBookActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    case 1:
                        int i5 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, true);
                        }
                        break;
                    default:
                        int i6 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, false);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: kn3
            public final /* synthetic */ FilterTagBookActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                FilterTagBookActivity filterTagBookActivity = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        int i5 = FilterTagBookActivity.H;
                        try {
                            yt9 yt9Var = filterTagBookActivity.G;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            filterTagBookActivity.G = ki1.C(b.a(filterTagBookActivity), null, null, new FilterTagBookActivity$observe$lambda$0$$inlined$withOnResumed$1(filterTagBookActivity, null, filterTagBookActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    case 1:
                        int i6 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, true);
                        }
                        break;
                    default:
                        int i7 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, false);
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: kn3
            public final /* synthetic */ FilterTagBookActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                FilterTagBookActivity filterTagBookActivity = this.b;
                String str = (String) obj;
                switch (i5) {
                    case 0:
                        int i6 = FilterTagBookActivity.H;
                        try {
                            yt9 yt9Var = filterTagBookActivity.G;
                            if (yt9Var != null) {
                                yt9Var.h(null);
                            }
                            filterTagBookActivity.G = ki1.C(b.a(filterTagBookActivity), null, null, new FilterTagBookActivity$observe$lambda$0$$inlined$withOnResumed$1(filterTagBookActivity, null, filterTagBookActivity, str), 3);
                        } catch (Exception unused) {
                            return;
                        }
                        break;
                    case 1:
                        int i7 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, true);
                        }
                        break;
                    default:
                        int i8 = FilterTagBookActivity.H;
                        if (filterTagBookActivity.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            filterTagBookActivity.N(str, false);
                        }
                        break;
                }
            }
        });
        ((a) D()).f2077h.observe(this, new f0(28, new kp2(this, 24)));
    }

    public final void K(HallBookBean hallBookBean, int i2) {
        if (i2 == -1) {
            return;
        }
        String strL = ji1.l(String.valueOf(((a) D()).o), "-1", "-1", ((a) D()).l + 1, "-1", true, ((a) D()).k, i2 + 1);
        c cVar = lt8.a;
        String str = this.D;
        String book_id = hallBookBean.getBook_id();
        int i3 = ((a) D()).k;
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        c.j(cVar, "genre", book_id, str, null, i3, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, ((a) D()).p, ((a) D()).o, ((a) D()).q, 12424);
        com.newleaf.app.android.victor.common.a.f(this, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "genre", false, ((a) D()).k, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ((a) D()).p, ((a) D()).o, ((a) D()).q, null, null, null, null, false, false, 535017816);
    }

    public final void L(HallBookBean hallBookBean, int i2) {
        if (i2 == -1) {
            return;
        }
        int i3 = ((a) D()).k;
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Genre, 0, null, this, new wb(i2, hallBookBean, i3, this, 2), 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final void M(HallBookBean hallBookBean, ImageView imageView, boolean z) {
        ?? r6 = hallBookBean.getIs_collect() != 1 ? 1 : 0;
        imageView.setContentDescription(ji1.o(r6 != 0 ? R.string.description_un_collect : R.string.description_collect));
        hallBookBean.set_collect(r6);
        if (r6 != 0) {
            if (z) {
                lb0.q(imageView, R.drawable.ic_series_secondary_collect_v2);
            } else {
                lb0.p(imageView);
            }
        } else if (z) {
            lb0.s(imageView, R.drawable.ic_series_secondary_collect_empty_v2);
        } else {
            lb0.r(imageView);
        }
        net.a.b(hallBookBean.convertCollectDataBase(false), r6, "", 0, "main_scene", "genre", this, 0, 0, "genre", null, hallBookBean.getReport(), 2944);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(String str, boolean z) {
        if (isFinishing() || str == null || str.length() == 0 || getLifecycle().b() == Lifecycle$State.RESUMED) {
            return;
        }
        ObservableArrayList observableArrayList = ((a) D()).f2078i;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            HallBookBean hallBookBean = t instanceof HallBookBean ? (HallBookBean) t : null;
            if (hallBookBean != null && Intrinsics.b(hallBookBean.getBook_id(), str)) {
                hallBookBean.set_collect(z ? 1 : 0);
                q adapter = ((a8) C()).r.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(i2);
                    return;
                }
                return;
            }
            i2 = i4;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "genre");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "genre", this.D, Integer.valueOf(((a) D()).k), false, null, null, 112);
        lt8.a.s1("genre");
    }
}
