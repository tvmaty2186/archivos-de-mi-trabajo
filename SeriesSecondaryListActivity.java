package com.newleaf.app.android.victor.hall.serieslist;

import android.content.Intent;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.asa;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.eb;
import defpackage.goa;
import defpackage.ie9;
import defpackage.iy4;
import defpackage.lt8;
import defpackage.na;
import defpackage.pq1;
import defpackage.rz7;
import defpackage.s20;
import defpackage.u58;
import defpackage.vc8;
import defpackage.zd9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/serieslist/SeriesSecondaryListActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lna;", "Lzd9;", "<init>", "()V", "eb", "jx6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesSecondaryListActivity extends BaseVMActivity<na, zd9> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public SeriesSecondaryListActivity() {
        super(0);
        this.E = kotlin.a.b(new vc8(28));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_series_secondary_list;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        zd9 zd9Var = (zd9) D();
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("_pre_page_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
            zd9Var.g = stringExtra;
            String stringExtra2 = intent.getStringExtra("extra_title");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            zd9Var.f4722h = stringExtra2;
            zd9Var.f4723i = intent.getIntExtra("extra_sort_type", 1);
            String stringExtra3 = intent.getStringExtra("extra_conditions");
            zd9Var.j = stringExtra3 != null ? stringExtra3 : "";
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        if (((Boolean) this.E.getValue()).booleanValue()) {
            ((na) C()).d.setBackgroundColor(pq1.getColor(this, R.color.rs_fills_backgrounds_bg_1));
            ((na) C()).q.setTabPadding(16.0f);
            ViewGroup.LayoutParams layoutParams = ((na) C()).q.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = goa.e(8.0f);
                ((na) C()).q.setLayoutParams(marginLayoutParams);
            }
        }
        int i2 = 24;
        goa.n(new u58(this, i2), ((na) C()).r.q);
        ImageView imageView = ((na) C()).r.r;
        imageView.getClass();
        imageView.setVisibility(8);
        ((na) C()).r.w.setText(((zd9) D()).f4722h);
        ((na) C()).s.setBackground(new asa(new float[]{0.0f, 0.5f, 1.0f}, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), Color.parseColor("#00000000")}));
        ((na) C()).q.setSnapOnTabClick(true);
        ((na) C()).t.setSaveEnabled(false);
        String string = getString(R.string.sort_most_popular);
        string.getClass();
        ie9 ie9Var = new ie9(1, string);
        String string2 = getString(R.string.sort_latest);
        string2.getClass();
        int i3 = 2;
        List listI = cd1.i(ie9Var, new ie9(2, string2));
        Iterator it = listI.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            } else if (((ie9) it.next()).a == ((zd9) D()).f4723i) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            i4 = 0;
        }
        ((na) C()).t.setOffscreenPageLimit(1);
        XSlidingTabLayout2 xSlidingTabLayout2 = ((na) C()).q;
        ViewPager2 viewPager2 = ((na) C()).t;
        List list = listI;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ie9) it2.next()).b);
        }
        xSlidingTabLayout2.g(viewPager2, arrayList, new eb(this, listI, i3));
        ((na) C()).q.setOnPageSelectedAction(new rz7(this, i2));
        ((na) C()).q.setOnTabSelectListener(new iy4(this));
        XSlidingTabLayout2 xSlidingTabLayout3 = ((na) C()).q;
        xSlidingTabLayout3.e = i4;
        xSlidingTabLayout3.f = i4;
        ViewPager2 viewPager3 = xSlidingTabLayout3.b;
        if (viewPager3 != null) {
            viewPager3.d(i4, false);
        }
        ((na) C()).q.post(new s20(this, i4, 23));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return zd9.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((zd9) D()).g("main_scene", "genre");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "genre", ((zd9) D()).g, null, false, null, null, 120);
        lt8.a.s1("genre");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
