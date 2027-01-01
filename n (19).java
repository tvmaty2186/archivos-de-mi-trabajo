package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import defpackage.sh7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends sh7 {
    @Override // defpackage.sh7
    public final int b(View view) {
        return this.a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // defpackage.sh7
    public final int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // defpackage.sh7
    public final int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // defpackage.sh7
    public final int e(View view) {
        return this.a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // defpackage.sh7
    public final int f() {
        return this.a.getHeight();
    }

    @Override // defpackage.sh7
    public final int g() {
        v vVar = this.a;
        return vVar.getHeight() - vVar.getPaddingBottom();
    }

    @Override // defpackage.sh7
    public final int h() {
        return this.a.getPaddingBottom();
    }

    @Override // defpackage.sh7
    public final int i() {
        return this.a.getHeightMode();
    }

    @Override // defpackage.sh7
    public final int j() {
        return this.a.getWidthMode();
    }

    @Override // defpackage.sh7
    public final int k() {
        return this.a.getPaddingTop();
    }

    @Override // defpackage.sh7
    public final int l() {
        v vVar = this.a;
        return (vVar.getHeight() - vVar.getPaddingTop()) - vVar.getPaddingBottom();
    }

    @Override // defpackage.sh7
    public final int n(View view) {
        v vVar = this.a;
        Rect rect = this.c;
        vVar.getTransformedBoundingBox(view, true, rect);
        return rect.bottom;
    }

    @Override // defpackage.sh7
    public final int o(View view) {
        v vVar = this.a;
        Rect rect = this.c;
        vVar.getTransformedBoundingBox(view, true, rect);
        return rect.top;
    }

    @Override // defpackage.sh7
    public final void p(int i2) {
        this.a.offsetChildrenVertical(i2);
    }
}
