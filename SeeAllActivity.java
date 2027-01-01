package com.newleaf.app.android.victor.hall.seeall;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.seeall.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.asa;
import defpackage.d99;
import defpackage.da8;
import defpackage.e99;
import defpackage.goa;
import defpackage.h99;
import defpackage.i99;
import defpackage.ix3;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ka;
import defpackage.lt8;
import defpackage.o57;
import defpackage.pq1;
import defpackage.pt2;
import defpackage.qo8;
import defpackage.rl9;
import defpackage.u8b;
import defpackage.vc8;
import defpackage.w69;
import defpackage.x11;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/seeall/SeeAllActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lka;", "Lcom/newleaf/app/android/victor/hall/seeall/a;", "<init>", "()V", "h36", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeeAllActivity extends BaseVMActivity<ka, a> {
    public static final /* synthetic */ int M = 0;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public int H;
    public int I;
    public int J;
    public GridLayoutManager K;
    public boolean L;

    public SeeAllActivity() {
        super(0);
        this.E = kotlin.a.b(new vc8(25));
        this.F = kotlin.a.b(new vc8(26));
        this.G = kotlin.a.b(new vc8(27));
        this.H = z69.c ? 4 : 3;
        this.L = true;
    }

    public static final void K(SeeAllActivity seeAllActivity, HallBookBean hallBookBean, int i2) {
        if (i2 == -1) {
            seeAllActivity.getClass();
            return;
        }
        String strL = ji1.l(String.valueOf(((a) seeAllActivity.D()).o), "-1", "-1", ((a) seeAllActivity.D()).l + 1, "-1", true, ((a) seeAllActivity.D()).k, i2 + 1);
        c cVar = lt8.a;
        String str = seeAllActivity.D;
        String book_id = hallBookBean.getBook_id();
        int i3 = ((a) seeAllActivity.D()).k;
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        c.j(cVar, "view_all", book_id, str, null, i3, 0, t_book_id, null, strL, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, 0, 0, null, 127112);
        com.newleaf.app.android.victor.common.a.f(seeAllActivity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "view_all", false, ((a) seeAllActivity.D()).k, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417368);
        hallBookBean.setNewBookMark(0);
        q adapter = ((ka) seeAllActivity.C()).r.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_see_all;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((ka) C()).s.post(new e99(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String stringExtra;
        s rl9Var;
        String stringExtra2;
        final int i2 = 1;
        new w69(this, new d99(this, i2));
        a aVar = (a) D();
        Intent intent = getIntent();
        final int i3 = 0;
        aVar.k = intent != null ? intent.getIntExtra("shelf_id", 0) : 0;
        a aVar2 = (a) D();
        Intent intent2 = getIntent();
        aVar2.l = intent2 != null ? intent2.getIntExtra("shelf_id_position", 0) : 0;
        a aVar3 = (a) D();
        Intent intent3 = getIntent();
        aVar3.m = intent3 != null ? intent3.getIntExtra("see_all_jump_mode", 0) : 0;
        a aVar4 = (a) D();
        Intent intent4 = getIntent();
        String str = "";
        if (intent4 == null || (stringExtra = intent4.getStringExtra("book_id")) == null) {
            stringExtra = "";
        }
        aVar4.n = stringExtra;
        a aVar5 = (a) D();
        Intent intent5 = getIntent();
        aVar5.o = intent5 != null ? intent5.getIntExtra("channel_id", -1) : -1;
        a aVar6 = (a) D();
        Intent intent6 = getIntent();
        aVar6.r = intent6 != null ? intent6.getIntExtra("batch_id", 0) : 0;
        Intent intent7 = getIntent();
        if (intent7 != null) {
            intent7.getBooleanExtra("is_new_hall", false);
        }
        Lazy lazy = this.E;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            ((ka) C()).d.setBackgroundColor(pq1.getColor(this, R.color.rs_fills_backgrounds_bg_1));
            View view = ((ka) C()).u;
            view.getClass();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = -1;
                view.setLayoutParams(layoutParams);
                ((ka) C()).u.setBackground(new asa(new float[]{0.0f, 0.5f, 1.0f}, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), Color.parseColor("#00000000")}));
            }
        }
        TextView textView = ((ka) C()).t.w;
        Intent intent8 = getIntent();
        if (intent8 != null && (stringExtra2 = intent8.getStringExtra("tab_name")) != null) {
            str = stringExtra2;
        }
        textView.setText(str);
        goa.n(new Function0(this) { // from class: f99
            public final /* synthetic */ SeeAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                SeeAllActivity seeAllActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SeeAllActivity.M;
                        seeAllActivity.finish();
                        break;
                    default:
                        int i6 = SeeAllActivity.M;
                        ((a) seeAllActivity.D()).j(true);
                        break;
                }
                return Unit.a;
            }
        }, ((ka) C()).t.q);
        ImageView imageView = ((ka) C()).t.r;
        imageView.getClass();
        imageView.setVisibility(8);
        ((ka) C()).q.setOnClickRefresh(new Function0(this) { // from class: f99
            public final /* synthetic */ SeeAllActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                SeeAllActivity seeAllActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SeeAllActivity.M;
                        seeAllActivity.finish();
                        break;
                    default:
                        int i6 = SeeAllActivity.M;
                        ((a) seeAllActivity.D()).j(true);
                        break;
                }
                return Unit.a;
            }
        });
        ((ka) C()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((ka) C()).s.D(new RefreshFooterView(this, null));
        ((ka) C()).s.B = false;
        ((ka) C()).s.A(true);
        ((ka) C()).s.L = false;
        ((ka) C()).s.K = true;
        ((ka) C()).s.C(new da8(this, 16));
        L();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).f2065i);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new pt2(this, new SeeAllActivity$initRecyclerView$adapter$1$1(this), new SeeAllActivity$initRecyclerView$adapter$1$2(this)));
        } else {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new h99(this));
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            RecyclerView recyclerView = ((ka) C()).r;
            recyclerView.getClass();
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            if (layoutParams2 == null) {
                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.topMargin = z69.a(12.0f);
            recyclerView.setLayoutParams(marginLayoutParams);
            ((ka) C()).r.setPadding(z69.a(8.0f), 0, z69.a(8.0f), 0);
            rl9Var = new i99(z69.a(4.0f), z69.a(4.0f));
        } else {
            boolean zX = ji1.x();
            Lazy lazy2 = this.F;
            rl9Var = new rl9(zX ? ((Number) lazy2.getValue()).intValue() : 0, ji1.x() ? 0 : ((Number) lazy2.getValue()).intValue(), ((Number) this.G.getValue()).intValue(), true);
        }
        ((ka) C()).r.addItemDecoration(rl9Var);
        ((ka) C()).r.setAdapter(observableListMultiTypeAdapter);
        RecyclerView recyclerView2 = ((ka) C()).r;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, this.H, 0);
        this.K = gridLayoutManager;
        int i4 = 2;
        gridLayoutManager.g = new x11(this, gridLayoutManager, i4);
        recyclerView2.setLayoutManager(gridLayoutManager);
        ((ka) C()).r.addOnScrollListener(new qo8(this, i4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((a) D()).f2064h.observe(this, new ix3(12, new d99(this, 0)));
    }

    public final void L() {
        int i2 = (z69.i() - ((z69.a(18.0f) * 2) + (((Number) this.F.getValue()).intValue() * (this.H - 1)))) / this.H;
        this.I = i2;
        this.J = (i2 * 140) / 105;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.H = (z69.c || u8b.n(this)) ? 4 : 3;
        L();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "view_all");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "view_all", this.D, Integer.valueOf(((a) D()).k), false, ((a) D()).m == 4 ? 1 : null, b.d, 16);
        b.d = null;
        lt8.a.s1("view_all");
    }
}
