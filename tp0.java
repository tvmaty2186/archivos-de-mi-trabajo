package defpackage;

import android.graphics.Color;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tp0 extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tp0(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.rp8
    public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        int i3 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView = ((bv7) obj).A;
                    maxHeightRecyclerView.getClass();
                    ((BookRechargeDialog) obj2).L(maxHeightRecyclerView);
                }
                break;
            case 1:
                DiscoverCategoryBookListFragmentV2 discoverCategoryBookListFragmentV2 = (DiscoverCategoryBookListFragmentV2) obj2;
                if (Intrinsics.b(discoverCategoryBookListFragmentV2.v().r.getValue(), Boolean.TRUE) && !discoverCategoryBookListFragmentV2.v().I) {
                    int size = discoverCategoryBookListFragmentV2.v().f2035i.size() - ((GridLayoutManager) obj).findLastVisibleItemPosition();
                    discoverCategoryBookListFragmentV2.v().getClass();
                    if (size < 12) {
                        discoverCategoryBookListFragmentV2.v().E();
                    }
                    break;
                }
                break;
            case 2:
                if (i2 == 0) {
                    MaxHeightRecyclerView maxHeightRecyclerView2 = ((bv7) obj).A;
                    maxHeightRecyclerView2.getClass();
                    ((NewRechargeDialog) obj2).K(maxHeightRecyclerView2);
                }
                break;
        }
    }

    @Override // defpackage.rp8
    public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int iArgb;
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 1:
                fh4 parentFragment = ((DiscoverCategoryBookListFragmentV2) obj).getParentFragment();
                jo2 jo2Var = parentFragment instanceof jo2 ? (jo2) parentFragment : null;
                if (jo2Var != null) {
                    DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) jo2Var;
                    discoverCategoryFragmentV2.K();
                    if (discoverCategoryFragmentV2.r && i3 != 0) {
                        discoverCategoryFragmentV2.J();
                        break;
                    }
                }
                break;
            case 3:
                ww4 ww4Var = ((ta) this.c).y;
                float fComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                VipMainActivityV2 vipMainActivityV2 = (VipMainActivityV2) obj;
                float f = vipMainActivityV2.G;
                if (fComputeVerticalScrollOffset >= f) {
                    ww4Var.w.setAlpha(1.0f);
                    iArgb = Color.argb(255, 0, 0, 0);
                } else {
                    float f2 = fComputeVerticalScrollOffset / f;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    float f3 = f2 <= 1.0f ? f2 : 1.0f;
                    ww4Var.w.setAlpha(f3);
                    iArgb = Color.argb((int) (255.0f * f3), 0, 0, 0);
                }
                ((ta) vipMainActivityV2.C()).y.t.setBackgroundColor(iArgb);
                ImageView imageView = ((ta) vipMainActivityV2.C()).t;
                imageView.setTranslationY(imageView.getTranslationY() + (-i3));
                break;
        }
    }
}
