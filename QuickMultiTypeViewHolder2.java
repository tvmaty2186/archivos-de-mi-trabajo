package com.newleaf.app.android.victor.base.multitype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ds5;
import defpackage.w7b;
import defpackage.z02;
import defpackage.z58;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004:\u0001\u0019B#\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u00152\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder2;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/multitype/SupperMultiViewBinder;", "Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder2$Holder;", "Lds5;", "mLifecycleOwner", "", "variableId", "layoutId", "<init>", "(Lds5;II)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder2$Holder;", "holder", "item", "", "onBindViewHolder", "(Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder2$Holder;Ljava/lang/Object;)V", "I", "Holder", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class QuickMultiTypeViewHolder2<T, B extends w7b> extends SupperMultiViewBinder<T, Holder<B>> {
    private final int layoutId;
    private final int variableId;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder2$Holder;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewViewHolder;", "dataBinding", "<init>", "(Lw7b;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Holder<B extends w7b> extends BaseRecyclerViewViewHolder<B> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull B b) {
            super(b);
            b.getClass();
        }
    }

    public /* synthetic */ QuickMultiTypeViewHolder2(ds5 ds5Var, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : ds5Var, i2, i3);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(@NotNull Holder<B> holder, T item) {
        holder.getClass();
        if (this.variableId > 0) {
            holder.getDataBinding().u(this.variableId, item);
            holder.getDataBinding().h();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    @NotNull
    public Holder<B> onCreateViewHolder(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
        w7b w7bVarC;
        inflater.getClass();
        parent.getClass();
        ConcurrentHashMap concurrentHashMap = z58.a;
        View viewB = z58.b(this.layoutId, parent, inflater.getContext());
        if (viewB != null) {
            w7bVarC = z02.a(viewB);
            w7bVarC.getClass();
        } else {
            w7bVarC = z02.c(inflater, this.layoutId, parent, false);
            w7bVarC.getClass();
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner != null) {
            w7bVarC.s(mLifecycleOwner);
        }
        return new Holder<>(w7bVarC);
    }

    public QuickMultiTypeViewHolder2(@Nullable ds5 ds5Var, int i2, int i3) {
        super(ds5Var);
        this.variableId = i2;
        this.layoutId = i3;
    }
}
