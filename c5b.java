package defpackage;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.VideoMListAdapter2$ForYouPreferenceHolder$2$1;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c5b extends c0 {
    public final z85 c;
    public final l7a d;
    public final ObservableListMultiTypeAdapter e;
    public List f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m01 f410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rz9 f411i;
    public final int j;
    public final int k;

    public c5b(z85 z85Var, l7a l7aVar) {
        super(z85Var.d);
        this.c = z85Var;
        this.d = l7aVar;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        int i2 = 16;
        observableListMultiTypeAdapter.register(r58.class, (ItemViewDelegate) new v48(null, new l7a(this, i2)));
        this.e = observableListMultiTypeAdapter;
        this.f = EmptyList.INSTANCE;
        this.g = -1;
        this.f410h = new m01(this, 9);
        this.f411i = new rz9(this, 17);
        RecyclerView recyclerView = z85Var.r;
        float f = recyclerView.getResources().getDisplayMetrics().density;
        int i3 = (int) ((8.0f * f) + 0.5f);
        this.j = i3;
        this.k = (int) ((48.0f * f) + 0.5f);
        d();
        z85Var.w.setBackground(new wx1(a.b(new ux1(cd1.i(new tx1(Color.parseColor("#8F0000"), 0.0f), new tx1(Color.parseColor("#3A0000"), 0.1f), new tx1(Color.parseColor("#000000"), 0.28f), new tx1(Color.parseColor("#000000"), 0.6f), new tx1(Color.parseColor("#1A0000"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.e(16.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_BOTTOM, null, 0.0f, 56));
        goa.n(new pr9(this, i2), z85Var.t);
        recyclerView.setLayoutManager(new VideoMListAdapter2$ForYouPreferenceHolder$2$1(recyclerView.getContext(), 2));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        lb0.Y(recyclerView, new d5b(i3, i3));
    }

    public final void a() {
        z85 z85Var = this.c;
        z85Var.d.removeOnLayoutChangeListener(this.f410h);
        z85Var.d.removeCallbacks(this.f411i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public final void b() {
        Integer numValueOf;
        View viewFindViewByPosition;
        View viewFindViewByPosition2;
        z85 z85Var = this.c;
        int height = z85Var.r.getHeight();
        RecyclerView recyclerView = z85Var.r;
        int paddingTop = (height - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
        int i2 = 0;
        if (paddingTop < 0) {
            paddingTop = 0;
        }
        v layoutManager = z85Var.r.getLayoutManager();
        Integer num = null;
        if (layoutManager == null || (viewFindViewByPosition2 = layoutManager.findViewByPosition(0)) == null) {
            numValueOf = null;
        } else {
            int decoratedMeasuredHeight = layoutManager.getDecoratedMeasuredHeight(viewFindViewByPosition2);
            numValueOf = Integer.valueOf(decoratedMeasuredHeight);
            if (decoratedMeasuredHeight <= 0) {
                numValueOf = null;
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : this.k;
        if (paddingTop >= iIntValue && iIntValue > 0) {
            v layoutManager2 = z85Var.r.getLayoutManager();
            i2 = 2;
            if (layoutManager2 != null && (viewFindViewByPosition = layoutManager2.findViewByPosition(2)) != null) {
                int decoratedMeasuredHeight2 = layoutManager2.getDecoratedMeasuredHeight(viewFindViewByPosition);
                Integer numValueOf2 = Integer.valueOf(decoratedMeasuredHeight2);
                if (decoratedMeasuredHeight2 > 0) {
                    num = numValueOf2;
                }
            }
            int iIntValue2 = num != null ? num.intValue() : this.j + iIntValue;
            if (iIntValue2 > 0) {
                i2 = 2 * (((paddingTop - iIntValue) / iIntValue2) + 1);
            }
        }
        int iMin = Math.min(i2, this.f.size());
        if (this.g == iMin) {
            return;
        }
        this.g = iMin;
        List<? extends Object> listL0 = CollectionsKt.l0(this.f, iMin);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.e;
        observableListMultiTypeAdapter.setItems(listL0);
        observableListMultiTypeAdapter.notifyDataSetChanged();
    }

    public final void c() {
        z85 z85Var = this.c;
        View view = z85Var.d;
        rz9 rz9Var = this.f411i;
        view.removeCallbacks(rz9Var);
        z85Var.d.postDelayed(rz9Var, 32L);
    }

    public final void d() {
        int i2 = z69.c ? (int) (z69.i() * 0.64f) : -1;
        z85 z85Var = this.c;
        ViewGroup.LayoutParams layoutParams = z85Var.q.getLayoutParams();
        if (layoutParams.width != i2) {
            layoutParams.width = i2;
            z85Var.q.setLayoutParams(layoutParams);
        }
    }
}
