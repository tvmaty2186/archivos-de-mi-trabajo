package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterViewV2;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wz3 extends w7b {
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public long G;
    public final FragmentContainerView q;
    public final FrameLayout r;
    public final DiscoverCategoryFilterStickyViewV2 s;
    public final DiscoverCategoryFilterViewV2 t;
    public final FrameLayout u;
    public final FrameLayout v;
    public final FrameLayout w;
    public final CustomNestedScrollView x;
    public final VictorRefreshLayoutV4 y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.v_top_bg, 2);
        sparseIntArray.put(R.id.category_content_container, 3);
        sparseIntArray.put(R.id.main_scroll_view, 4);
        sparseIntArray.put(R.id.filter_view_container, 5);
        sparseIntArray.put(R.id.category_filter_view_v2, 6);
        sparseIntArray.put(R.id.book_list_fragment, 7);
        sparseIntArray.put(R.id.category_filter_sticky_v2, 8);
        sparseIntArray.put(R.id.filter_bar_container, 9);
        sparseIntArray.put(R.id.view_space, 10);
        sparseIntArray.put(R.id.view_title_mask, 11);
        sparseIntArray.put(R.id.view_title_mask2, 12);
        sparseIntArray.put(R.id.fl_anim, 13);
        sparseIntArray.put(R.id.v_mask, 14);
        sparseIntArray.put(R.id.v_anim, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz3(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, H);
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[7];
        FrameLayout frameLayout = (FrameLayout) objArrM[3];
        DiscoverCategoryFilterStickyViewV2 discoverCategoryFilterStickyViewV2 = (DiscoverCategoryFilterStickyViewV2) objArrM[8];
        DiscoverCategoryFilterViewV2 discoverCategoryFilterViewV2 = (DiscoverCategoryFilterViewV2) objArrM[6];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[9];
        FrameLayout frameLayout3 = (FrameLayout) objArrM[5];
        FrameLayout frameLayout4 = (FrameLayout) objArrM[13];
        CustomNestedScrollView customNestedScrollView = (CustomNestedScrollView) objArrM[4];
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) objArrM[0];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[15];
        View view4 = (View) objArrM[14];
        View view5 = (View) objArrM[2];
        View view6 = (View) objArrM[10];
        View view7 = (View) objArrM[11];
        View view8 = (View) objArrM[12];
        this.q = fragmentContainerView;
        this.r = frameLayout;
        this.s = discoverCategoryFilterStickyViewV2;
        this.t = discoverCategoryFilterViewV2;
        this.u = frameLayout2;
        this.v = frameLayout3;
        this.w = frameLayout4;
        this.x = customNestedScrollView;
        this.y = victorRefreshLayoutV4;
        this.z = view2;
        this.A = view3;
        this.B = view4;
        this.C = view5;
        this.D = view6;
        this.E = view7;
        this.F = view8;
        this.G = -1L;
        victorRefreshLayoutV4.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.G;
            this.G = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.z, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
