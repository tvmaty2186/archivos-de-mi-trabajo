package com.newleaf.app.android.victor.hall;

import android.content.Intent;
import android.content.res.Configuration;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.hall.bean.DefaultBook;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import defpackage.e8;
import defpackage.goa;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.qn5;
import defpackage.rl9;
import defpackage.rn5;
import defpackage.sn5;
import defpackage.x57;
import defpackage.xxa;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/LandingPageActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Le8;", "Lx57;", "<init>", "()V", "lb0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LandingPageActivity extends BaseVMActivity<e8, x57> {
    public static final /* synthetic */ int N = 0;
    public ObservableListMultiTypeAdapter E;
    public LandingPageInfo F;
    public final ArrayList G;
    public final int H;
    public final float I;
    public final float J;
    public final float K;
    public boolean L;
    public final Lazy M;

    public LandingPageActivity() {
        super(0);
        this.G = new ArrayList();
        z69.a(46.0f);
        this.H = 4;
        this.I = 6.0f;
        this.J = 13.0f;
        this.K = 16.0f;
        this.L = true;
        this.M = kotlin.a.b(new qn5(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_landing_page_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        LandingPageInfo landingPageInfo;
        Intent intent = getIntent();
        this.F = (LandingPageInfo) (intent != null ? intent.getSerializableExtra("info") : null);
        if (Intrinsics.b(xxa.a.o(), "all") && (landingPageInfo = this.F) != null && landingPageInfo.isDefaultValid()) {
            this.L = false;
            LandingPageInfo landingPageInfo2 = this.F;
            landingPageInfo2.getClass();
            DefaultBook default_book = landingPageInfo2.getDefault_book();
            default_book.getClass();
            String book_id = default_book.getBook_id();
            LandingPageInfo landingPageInfo3 = this.F;
            landingPageInfo3.getClass();
            DefaultBook default_book2 = landingPageInfo3.getDefault_book();
            default_book2.getClass();
            int book_type = default_book2.getBook_type();
            LandingPageInfo landingPageInfo4 = this.F;
            landingPageInfo4.getClass();
            DefaultBook default_book3 = landingPageInfo4.getDefault_book();
            default_book3.getClass();
            String chapter_id = default_book3.getChapter_id();
            String strJ = ji1.j(-1, 10008, -1);
            LandingPageInfo landingPageInfo5 = this.F;
            landingPageInfo5.getClass();
            DefaultBook default_book4 = landingPageInfo5.getDefault_book();
            default_book4.getClass();
            com.newleaf.app.android.victor.common.a.f(this, book_id, book_type, chapter_id, null, "", false, 10008, strJ, default_book4.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536865112);
        }
        LandingPageInfo landingPageInfo6 = this.F;
        if (landingPageInfo6 == null || !landingPageInfo6.hasBookList()) {
            return;
        }
        LandingPageInfo landingPageInfo7 = this.F;
        landingPageInfo7.getClass();
        ArrayList<HallBookBean> list = landingPageInfo7.getList();
        list.getClass();
        this.G.addAll(list);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String title;
        String subtitle;
        goa.n(new qn5(this, 1), ((e8) C()).q);
        TextView textView = ((e8) C()).u;
        LandingPageInfo landingPageInfo = this.F;
        String str = "";
        if (landingPageInfo == null || (title = landingPageInfo.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = ((e8) C()).t;
        LandingPageInfo landingPageInfo2 = this.F;
        if (landingPageInfo2 != null && (subtitle = landingPageInfo2.getSubtitle()) != null) {
            str = subtitle;
        }
        textView2.setText(str);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.G);
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new rn5(this));
        this.E = observableListMultiTypeAdapter;
        K();
        RecyclerView recyclerView = ((e8) C()).r;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, this.H, 0);
        gridLayoutManager.g = (sn5) this.M.getValue();
        recyclerView.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView2 = ((e8) C()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.E;
        if (observableListMultiTypeAdapter2 == null) {
            Intrinsics.h("adapter");
            throw null;
        }
        recyclerView2.setAdapter(observableListMultiTypeAdapter2);
        goa.n(new qn5(this, 2), ((e8) C()).s);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    public final void K() {
        rl9 rl9Var;
        Object tag = ((e8) C()).r.getTag(R.id.key_tag_decoration);
        if (tag != null && (tag instanceof s)) {
            ((e8) C()).r.removeItemDecoration((s) tag);
        }
        boolean z = z69.c;
        float f = this.K;
        if (z) {
            int iA = z69.a(108.0f);
            float f2 = this.J;
            rl9Var = new rl9(iA, z69.a(f2) / 2, z69.a(f), z69.a(f2) / 2, 0);
        } else {
            int iA2 = z69.a(108.0f);
            float f3 = this.I;
            rl9Var = new rl9(iA2, z69.a(f3), z69.a(f), z69.a(f3), 0);
        }
        ((e8) C()).r.setTag(R.id.key_tag_decoration, rl9Var);
        ((e8) C()).r.addItemDecoration(rl9Var);
    }

    @Override // android.app.Activity
    public final void finish() {
        com.newleaf.app.android.victor.deeplink.b.I.t = null;
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.L = true;
        lt8.a.a0("main_scene", "landing_page", 0, "player", "", null, null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        K();
        RecyclerView recyclerView = ((e8) C()).r;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, this.H);
        gridLayoutManager.g = (sn5) this.M.getValue();
        recyclerView.setLayoutManager(gridLayoutManager);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.s1("landing_page");
        if (this.L) {
            cVar.a0("main_scene", "landing_page", 0, "", "", null, null);
            LandingPageInfo landingPageInfo = this.F;
            cVar.k0(landingPageInfo != null ? Integer.valueOf(landingPageInfo.getEpisode_source()) : null, "show", "");
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
