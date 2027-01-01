package com.newleaf.app.android.victor.base.multitype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004:\u0001#B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0010J\u001d\u0010\b\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J+\u0010\f\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J#\u0010\u0017\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018R\u0018\u0010\u0019\u001a\u00020\u001a*\u00020\u00038DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u00020\u001a*\u00020\u00038DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\u001f\u001a\u00020 *\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ViewDelegate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Landroid/view/View;", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "Lcom/newleaf/app/android/victor/base/multitype/ViewDelegate$Holder;", "<init>", "()V", "onCreateView", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/view/View;", "onBindView", "", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "item", "(Landroid/view/View;Ljava/lang/Object;)V", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "holder", "(Lcom/newleaf/app/android/victor/base/multitype/ViewDelegate$Holder;Landroid/view/View;Ljava/lang/Object;)V", "onCreateViewHolder", "onBindViewHolder", "(Lcom/newleaf/app/android/victor/base/multitype/ViewDelegate$Holder;Ljava/lang/Object;)V", "layoutPosition", "", "getLayoutPosition", "(Landroid/view/View;)I", "adapterPosition", "getAdapterPosition", "recyclerLayoutParams", "Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "getRecyclerLayoutParams", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$LayoutParams;", "Holder", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewDelegate<T, V extends View> extends ItemViewDelegate<T, Holder<V>> {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ViewDelegate$Holder;", "Landroid/view/View;", "V", "Landroidx/recyclerview/widget/c0;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Holder<V extends View> extends c0 {

        @NotNull
        private final V view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull V v) {
            super(v);
            v.getClass();
            this.view = v;
        }

        @NotNull
        public final V getView() {
            return this.view;
        }
    }

    private final RecyclerView.LayoutParams getRecyclerLayoutParams(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        return (RecyclerView.LayoutParams) layoutParams;
    }

    public final int getAdapterPosition(@NotNull View view) {
        view.getClass();
        return getRecyclerLayoutParams(view).getViewAdapterPosition();
    }

    public final int getLayoutPosition(@NotNull View view) {
        view.getClass();
        return getRecyclerLayoutParams(view).getViewLayoutPosition();
    }

    public abstract void onBindView(@NotNull V view, T item);

    public void onBindView(@NotNull Holder<V> holder, @NotNull V view, T item) {
        holder.getClass();
        view.getClass();
        onBindView(view, item);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(@NotNull Holder<V> holder, T item) {
        holder.getClass();
        onBindView(holder, holder.getView(), item);
    }

    @NotNull
    public abstract V onCreateView(@NotNull Context context);

    @NotNull
    public V onCreateView(@NotNull Context context, @NotNull ViewGroup parent) {
        context.getClass();
        parent.getClass();
        return (V) onCreateView(context);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    @NotNull
    public Holder<V> onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent) {
        context.getClass();
        parent.getClass();
        return new Holder<>(onCreateView(context, parent));
    }
}
