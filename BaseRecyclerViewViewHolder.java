package com.newleaf.app.android.victor.base.multitype;

import androidx.recyclerview.widget.c0;
import defpackage.w7b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewViewHolder;", "Lw7b;", "V", "Landroidx/recyclerview/widget/c0;", "dataBinding", "<init>", "(Lw7b;)V", "Lw7b;", "getDataBinding", "()Lw7b;", "setDataBinding", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseRecyclerViewViewHolder<V extends w7b> extends c0 {

    @NotNull
    private V dataBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecyclerViewViewHolder(@NotNull V v) {
        super(v.d);
        v.getClass();
        this.dataBinding = v;
    }

    @NotNull
    public final V getDataBinding() {
        return this.dataBinding;
    }

    public final void setDataBinding(@NotNull V v) {
        v.getClass();
        this.dataBinding = v;
    }
}
