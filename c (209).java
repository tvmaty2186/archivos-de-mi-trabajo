package com.newleaf.app.android.victor.dialog;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.b46;
import defpackage.b52;
import defpackage.ds2;
import defpackage.goa;
import defpackage.gr1;
import defpackage.lb0;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pr2;
import defpackage.ql9;
import defpackage.s38;
import defpackage.sr2;
import defpackage.u8b;
import defpackage.zr2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends PopupWindow {
    public static final /* synthetic */ int n = 0;
    public final Context a;
    public final List b;
    public final Lazy c;
    public final Lazy d;
    public final ObservableArrayList e;
    public zr2 f;
    public ds2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b52 f1966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1967i;
    public ValueAnimator j;
    public ValueAnimator k;
    public ValueAnimator l;
    public boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, List list) {
        FilterTagInfo filterTagInfo;
        FilterTagInfo filterTagInfo2;
        this.a = context;
        this.b = list;
        int i2 = 0;
        this.c = kotlin.a.b(new sr2(i2, context, this));
        Lazy lazyB = kotlin.a.b(new b52(21));
        this.d = lazyB;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.e = observableArrayList;
        this.f1967i = false;
        s38 s38VarA = a();
        s38VarA.d.setOnClickListener(new b(this, i2));
        goa.n(new gr1(8, s38VarA, this), s38VarA.u);
        goa.n(new a(this, 1), s38VarA.t);
        observableArrayList.setNewData(list);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(DiscoverCategoryInfo.class, (ItemViewDelegate) new pr2(null, 0, R.layout.item_discover_filter_layout));
        MaxHeightRecyclerView maxHeightRecyclerView = s38VarA.s;
        maxHeightRecyclerView.getClass();
        lb0.Y(maxHeightRecyclerView, (ql9) lazyB.getValue());
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
        ArrayList arrayList = new ArrayList();
        int size = observableArrayList.size();
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            ArrayList<FilterTagInfo> list2 = ((DiscoverCategoryInfo) t).getList();
            if (list2 != null) {
                int size2 = list2.size();
                int i4 = 0;
                do {
                    if (i4 >= size2) {
                        filterTagInfo2 = null;
                        break;
                    } else {
                        filterTagInfo2 = list2.get(i4);
                        i4++;
                    }
                } while (!filterTagInfo2.isSelect());
                filterTagInfo = filterTagInfo2;
            } else {
                filterTagInfo = null;
            }
            if (filterTagInfo != null) {
                arrayList.add(t);
            }
        }
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(false);
        setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
    }

    public final s38 a() {
        return (s38) this.c.getValue();
    }

    public final void b(int i2, View view) {
        view.getClass();
        this.m = false;
        View view2 = a().w;
        view2.getClass();
        u8b.a(view2, -1, Integer.valueOf(i2));
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        showAtLocation(view, 48, 0, view.getHeight() + iArr[1]);
        a().s.e(goa.e(100.0f) + i2);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        pa2 pa2Var = ow2.a;
        com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownFilterPopup$showPopup$1(this, null), 5);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        zr2 zr2Var;
        super.dismiss();
        this.m = true;
        if (this.f1967i && (zr2Var = this.f) != null) {
            zr2Var.invoke(this.e);
        }
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.k;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }
}
