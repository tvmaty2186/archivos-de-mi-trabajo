package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ViewFlipper;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.vf8;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/view/RSViewFlipper;", "Landroid/widget/ViewFlipper;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "getNextView", "()Landroid/view/View;", "getPreviousView", "", "", "items", "", "setData", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "Lvf8;", "adapter", "Lvf8;", "getAdapter", "()Lvf8;", "setAdapter", "(Lvf8;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RSViewFlipper extends ViewFlipper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RSViewFlipper(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.items = EmptyList.INSTANCE;
    }

    private final View getNextView() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (Intrinsics.b(getCurrentView(), getChildAt(i2))) {
                int i3 = i2 + 1;
                return getChildAt(i3 < getChildCount() ? i3 : 0);
            }
        }
        return null;
    }

    private final View getPreviousView() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (Intrinsics.b(getCurrentView(), getChildAt(i2))) {
                int childCount2 = i2 - 1;
                if (childCount2 < 0) {
                    childCount2 = getChildCount() - 1;
                }
                return getChildAt(childCount2);
            }
        }
        return null;
    }

    @Nullable
    public final vf8 getAdapter() {
        return null;
    }

    @NotNull
    public final List<Object> getItems() {
        return this.items;
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException unused) {
            stopFlipping();
        }
    }

    public final void setData(@NotNull List<? extends Object> items) {
        items.getClass();
    }

    public final void setItems(@NotNull List<? extends Object> list) {
        list.getClass();
        this.items = list;
    }

    @Override // android.widget.ViewAnimator
    public final void showNext() {
    }

    @Override // android.widget.ViewAnimator
    public final void showPrevious() {
    }

    public final void setAdapter(@Nullable vf8 vf8Var) {
    }
}
