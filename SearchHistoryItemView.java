package com.newleaf.app.android.victor.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.j2b;
import defpackage.qhc;
import defpackage.xd5;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/search/view/SearchHistoryItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isMangerMode", "", "setMangerModel", "(Z)V", "", "name", "setName", "(Ljava/lang/String;)V", "a", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "setAttrs", "(Landroid/util/AttributeSet;)V", "b", "I", "getStyle", "()I", "setStyle", "(I)V", "Lxd5;", "c", "Lxd5;", "getMBinding", "()Lxd5;", "setMBinding", "(Lxd5;)V", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchHistoryItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AttributeSet attrs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int style;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public xd5 mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHistoryItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.attrs = attributeSet;
        this.style = i2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_search_history_tag, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = R.id.delete_btn;
        ImageView imageView = (ImageView) qhc.z(R.id.delete_btn, viewInflate);
        if (imageView != null) {
            i3 = R.id.tv_tag;
            TextView textView = (TextView) qhc.z(R.id.tv_tag, viewInflate);
            if (textView != null) {
                this.mBinding = new xd5((ConstraintLayout) viewInflate, imageView, textView);
                return;
            }
        }
        j2b.o("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        throw null;
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final xd5 getMBinding() {
        return this.mBinding;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void setAttrs(@Nullable AttributeSet attributeSet) {
        this.attrs = attributeSet;
    }

    public final void setMBinding(@NotNull xd5 xd5Var) {
        xd5Var.getClass();
        this.mBinding = xd5Var;
    }

    public final void setMangerModel(boolean isMangerMode) {
        this.mBinding.a.setVisibility(isMangerMode ? 0 : 8);
    }

    public final void setName(@Nullable String name) {
        this.mBinding.b.setText(name);
        this.mBinding.b.setTag(name);
        this.mBinding.a.setContentDescription(getContext().getString(R.string.description_delete) + name);
        setTag(name);
    }

    public final void setStyle(int i2) {
        this.style = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchHistoryItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ SearchHistoryItemView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
