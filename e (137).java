package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.b46;
import defpackage.ds2;
import defpackage.ji1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.sr2;
import defpackage.t38;
import defpackage.tr2;
import defpackage.u8b;
import defpackage.w34;
import defpackage.zr2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends PopupWindow {
    public static final /* synthetic */ int k = 0;
    public final List a;
    public final Lazy b;
    public final ObservableArrayList c;
    public zr2 d;
    public ds2 e;
    public ds2 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f1968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f1969i;
    public ValueAnimator j;

    public e(FragmentActivity fragmentActivity, ArrayList arrayList) {
        arrayList.getClass();
        int i2 = 1;
        this.b = kotlin.a.b(new sr2(i2, fragmentActivity, this));
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.c = observableArrayList;
        t38 t38VarB = b();
        t38VarB.d.setOnClickListener(new b(this, i2));
        observableArrayList.setNewData(arrayList);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(BookSortInfo.class, (ItemViewDelegate) new tr2(this));
        MaxHeightRecyclerView maxHeightRecyclerView = t38VarB.q;
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity));
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(false);
        setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
    }

    public static final void a(e eVar, TextView textView, boolean z) {
        textView.setTextColor(ji1.g(z ? R.color.color_ffffff_alpha_90 : R.color.color_ffffff_alpha_70));
        if (z) {
            w34.N(textView, null);
        } else {
            w34.P(textView, null);
        }
    }

    public final t38 b() {
        return (t38) this.b.getValue();
    }

    public final void c(int i2, View view) {
        view.getClass();
        this.g = false;
        View view2 = b().s;
        view2.getClass();
        u8b.a(view2, -1, Integer.valueOf(i2));
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        showAtLocation(view, 48, 0, view.getHeight() + iArr[1]);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        pa2 pa2Var = ow2.a;
        com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownSortPopup$showPopup$1(this, null), 5);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.g = true;
        ValueAnimator valueAnimator = this.f1968h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f1969i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.j;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }
}
