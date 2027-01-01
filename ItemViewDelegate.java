package com.newleaf.app.android.victor.base.multitype;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.o52;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\u001cR*\u0010#\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u0006\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b*\u0010&R0\u00101\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/recyclerview/widget/c0;", "VH", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/c0;", "holder", "item", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/c0;Ljava/lang/Object;)V", "", "payloads", "(Landroidx/recyclerview/widget/c0;Ljava/lang/Object;Ljava/util/List;)V", "", "getPosition", "(Landroidx/recyclerview/widget/c0;)I", "", "getItemId", "(Ljava/lang/Object;)J", "onViewRecycled", "(Landroidx/recyclerview/widget/c0;)V", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/c0;)Z", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "_adapter", "Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "get_adapter$common", "()Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "set_adapter$common", "(Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;)V", "get_adapter$common$annotations", "getAdapter", "adapter", "value", "getAdapterItems", "()Ljava/util/List;", "setAdapterItems", "(Ljava/util/List;)V", "adapterItems", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ItemViewDelegate<T, VH extends c0> {

    @Nullable
    private MultiTypeAdapter _adapter;

    @NotNull
    public final MultiTypeAdapter getAdapter() {
        MultiTypeAdapter multiTypeAdapter = this._adapter;
        if (multiTypeAdapter != null) {
            multiTypeAdapter.getClass();
            return multiTypeAdapter;
        }
        o52.k("This ", this, " has not been attached to MultiTypeAdapter yet. You should not call the method before registering the delegate.");
        return null;
    }

    @NotNull
    public final List<Object> getAdapterItems() {
        return getAdapter().getItems();
    }

    public long getItemId(T item) {
        return -1L;
    }

    public final int getPosition(@NotNull c0 holder) {
        holder.getClass();
        return holder.getAdapterPosition();
    }

    @Nullable
    /* JADX INFO: renamed from: get_adapter$common, reason: from getter */
    public final MultiTypeAdapter get_adapter() {
        return this._adapter;
    }

    public abstract void onBindViewHolder(@NotNull VH holder, T item);

    public void onBindViewHolder(@NotNull VH holder, T item, @NotNull List<? extends Object> payloads) {
        holder.getClass();
        payloads.getClass();
        onBindViewHolder(holder, item);
    }

    @NotNull
    public abstract VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent);

    public boolean onFailedToRecycleView(@NotNull VH holder) {
        holder.getClass();
        return false;
    }

    public void onViewAttachedToWindow(@NotNull VH holder) {
        holder.getClass();
    }

    public void onViewDetachedFromWindow(@NotNull VH holder) {
        holder.getClass();
    }

    public void onViewRecycled(@NotNull VH holder) {
        holder.getClass();
    }

    public final void setAdapterItems(@NotNull List<? extends Object> list) {
        list.getClass();
        getAdapter().setItems(list);
    }

    public final void set_adapter$common(@Nullable MultiTypeAdapter multiTypeAdapter) {
        this._adapter = multiTypeAdapter;
    }

    public static /* synthetic */ void get_adapter$common$annotations() {
    }
}
