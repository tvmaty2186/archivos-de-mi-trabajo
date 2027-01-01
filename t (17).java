package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import defpackage.g6b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements g6b {
    public final /* synthetic */ v a;

    public t(v vVar) {
        this.a = vVar;
    }

    @Override // defpackage.g6b
    public final int a() {
        return this.a.getPaddingLeft();
    }

    @Override // defpackage.g6b
    public final int b() {
        v vVar = this.a;
        return vVar.getWidth() - vVar.getPaddingRight();
    }

    @Override // defpackage.g6b
    public final View c(int i2) {
        return this.a.getChildAt(i2);
    }

    @Override // defpackage.g6b
    public final int d(View view) {
        return this.a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.g6b
    public final int e(View view) {
        return this.a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }
}
