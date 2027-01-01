package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.fi6;
import defpackage.gh6;
import defpackage.hh6;
import defpackage.jw;
import defpackage.qh6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExpandedMenuView extends ListView implements gh6, fi6, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public hh6 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        jw jwVarQ = jw.q(context, attributeSet, b, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(jwVarQ.h(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(jwVarQ.h(1));
        }
        jwVarQ.r();
    }

    @Override // defpackage.fi6
    public final void a(hh6 hh6Var) {
        this.a = hh6Var;
    }

    @Override // defpackage.gh6
    public final boolean b(qh6 qh6Var) {
        return this.a.r(qh6Var, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        b((qh6) getAdapter().getItem(i2));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
