package com.newleaf.app.android.victor.base.multitype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ds5;
import defpackage.z58;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolderNoBinding;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/multitype/SupperMultiViewBinder;", "Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewRootViewHolder;", "Lds5;", "mLifecycleOwner", "", "layoutId", "<init>", "(Lds5;I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewRootViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewRootViewHolder;Ljava/lang/Object;)V", "I", "getLayoutId", "()I", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class QuickMultiTypeViewHolderNoBinding<T> extends SupperMultiViewBinder<T, BaseRecyclerViewRootViewHolder> {
    private final int layoutId;

    public QuickMultiTypeViewHolderNoBinding(@Nullable ds5 ds5Var, int i2) {
        super(ds5Var);
        this.layoutId = i2;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    @NotNull
    public BaseRecyclerViewRootViewHolder onCreateViewHolder(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
        inflater.getClass();
        parent.getClass();
        ConcurrentHashMap concurrentHashMap = z58.a;
        View viewB = z58.b(this.layoutId, parent, inflater.getContext());
        if (viewB == null) {
            viewB = inflater.inflate(this.layoutId, parent, false);
        }
        viewB.getClass();
        return new BaseRecyclerViewRootViewHolder(viewB);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(@NotNull BaseRecyclerViewRootViewHolder holder, T item) {
        holder.getClass();
    }
}
