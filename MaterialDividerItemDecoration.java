package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.R;
import defpackage.f94;
import defpackage.ij6;
import defpackage.jna;
import defpackage.jr0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.wp8;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialDividerItemDecoration extends s {
    public final ShapeDrawable a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f1033h = new Rect();

    public MaterialDividerItemDecoration(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        TypedArray typedArrayL = jna.L(context, attributeSet, pe8.F, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.c = jr0.n(context, typedArrayL, 0).getDefaultColor();
        this.b = typedArrayL.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.e = typedArrayL.getDimensionPixelOffset(2, 0);
        this.f = typedArrayL.getDimensionPixelOffset(1, 0);
        this.g = typedArrayL.getBoolean(4, true);
        typedArrayL.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        int i3 = this.c;
        this.c = i3;
        this.a = shapeDrawable;
        n03.g(shapeDrawable, i3);
        if (i2 == 0 || i2 == 1) {
            this.d = i2;
        } else {
            zg0.p(ij6.k(i2, "Invalid orientation: ", ". It should be either HORIZONTAL or VERTICAL"));
            throw null;
        }
    }

    public final boolean f(RecyclerView recyclerView, View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        q adapter = recyclerView.getAdapter();
        return childAdapterPosition != -1 && (!(adapter != null && childAdapterPosition == adapter.getItemCount() - 1) || this.g);
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.set(0, 0, 0, 0);
        if (f(recyclerView, view)) {
            int i2 = this.d;
            int i3 = this.b;
            if (i2 == 1) {
                rect.bottom = i3;
            } else if (f94.y(recyclerView)) {
                rect.left = i3;
            } else {
                rect.right = i3;
            }
        }
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        int height;
        int paddingTop;
        int i2;
        int i3;
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int i4 = this.d;
        ShapeDrawable shapeDrawable = this.a;
        int i5 = this.b;
        int i6 = 0;
        int i7 = this.f;
        int i8 = this.e;
        Rect rect = this.f1033h;
        if (i4 == 1) {
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                paddingLeft = recyclerView.getPaddingLeft();
                width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                width = recyclerView.getWidth();
                paddingLeft = 0;
            }
            boolean zY = f94.y(recyclerView);
            int i9 = paddingLeft + (zY ? i7 : i8);
            if (zY) {
                i7 = i8;
            }
            int i10 = width - i7;
            int childCount = recyclerView.getChildCount();
            while (i6 < childCount) {
                View childAt = recyclerView.getChildAt(i6);
                if (f(recyclerView, childAt)) {
                    recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, rect);
                    int iRound = Math.round(childAt.getTranslationY()) + rect.bottom;
                    shapeDrawable.setBounds(i9, iRound - i5, i10, iRound);
                    shapeDrawable.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                    shapeDrawable.draw(canvas);
                }
                i6++;
            }
            canvas.restore();
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i11 = paddingTop + i8;
        int i12 = height - i7;
        boolean zY2 = f94.y(recyclerView);
        int childCount2 = recyclerView.getChildCount();
        while (i6 < childCount2) {
            View childAt2 = recyclerView.getChildAt(i6);
            if (f(recyclerView, childAt2)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt2, rect);
                int iRound2 = Math.round(childAt2.getTranslationX());
                if (zY2) {
                    i3 = rect.left + iRound2;
                    i2 = i3 + i5;
                } else {
                    i2 = iRound2 + rect.right;
                    i3 = i2 - i5;
                }
                shapeDrawable.setBounds(i3, i11, i2, i12);
                shapeDrawable.setAlpha(Math.round(childAt2.getAlpha() * 255.0f));
                shapeDrawable.draw(canvas);
            }
            i6++;
        }
        canvas.restore();
    }
}
