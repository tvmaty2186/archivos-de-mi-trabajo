package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import defpackage.sh7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends sh7 {
    @Override // defpackage.sh7
    public final int b(View view) {
        return this.a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // defpackage.sh7
    public final int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // defpackage.sh7
    public final int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // defpackage.sh7
    public final int e(View view) {
        return this.a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.sh7
    public final int f() {
        return this.a.getWidth();
    }

    @Override // defpackage.sh7
    public final int g() {
        v vVar = this.a;
        return vVar.getWidth() - vVar.getPaddingRight();
    }

    @Override // defpackage.sh7
    public final int h() {
        return this.a.getPaddingRight();
    }

    @Override // defpackage.sh7
    public final int i() {
        return this.a.getWidthMode();
    }

    @Override // defpackage.sh7
    public final int j() {
        return this.a.getHeightMode();
    }

    @Override // defpackage.sh7
    public final int k() {
        return this.a.getPaddingLeft();
    }

    @Override // defpackage.sh7
    public final int l() {
        v vVar = this.a;
        return (vVar.getWidth() - vVar.getPaddingLeft()) - vVar.getPaddingRight();
    }

    @Override // defpackage.sh7
    public final int n(View view) {
        v vVar = this.a;
        Rect rect = this.c;
        vVar.getTransformedBoundingBox(view, true, rect);
        return rect.right;
    }

    @Override // defpackage.sh7
    public final int o(View view) {
        v vVar = this.a;
        Rect rect = this.c;
        vVar.getTransformedBoundingBox(view, true, rect);
        return rect.left;
    }

    @Override // defpackage.sh7
    public final void p(int i2) {
        this.a.offsetChildrenHorizontal(i2);
    }
}
