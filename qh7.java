package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.manager.ViewPagerLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qh7 extends ve {
    @Override // defpackage.ve
    public final int m(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return ((ViewPagerLayoutManager) this.b).getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // defpackage.ve
    public final int o(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return ((ViewPagerLayoutManager) this.b).getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // defpackage.ve
    public final int p() {
        return ((ViewPagerLayoutManager) this.b).getPaddingLeft();
    }

    @Override // defpackage.ve
    public final int s() {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.b;
        return (viewPagerLayoutManager.getWidth() - viewPagerLayoutManager.getPaddingLeft()) - viewPagerLayoutManager.getPaddingRight();
    }

    @Override // defpackage.ve
    public final int t() {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.b;
        return (viewPagerLayoutManager.getHeight() - viewPagerLayoutManager.getPaddingTop()) - viewPagerLayoutManager.getPaddingBottom();
    }
}
