package com.newleaf.app.android.victor.base.multitype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ds5;
import defpackage.ff2;
import defpackage.u44;
import defpackage.w7b;
import defpackage.z02;
import defpackage.z58;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002:\u00011B!\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR@\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u001d8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010&\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R@\u0010'\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u001d8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b'\u0010 \u0012\u0004\b*\u0010&\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R@\u0010+\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u001d8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b+\u0010 \u0012\u0004\b.\u0010&\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/multitype/SupperMultiViewBinder;", "Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder$Holder;", "Lds5;", "mLifecycleOwner", "", "variableId", "layoutId", "<init>", "(Lds5;II)V", "", "clickViewIds", "(Lds5;IILjava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder$Holder;", "holder", "item", "", "onBindViewHolder", "(Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder$Holder;Ljava/lang/Object;)V", "I", "getVariableId", "()I", "getLayoutId", "Lkotlin/Function3;", "Landroid/view/View;", "itemClickListener", "Lu44;", "getItemClickListener", "()Lu44;", "setItemClickListener", "(Lu44;)V", "getItemClickListener$annotations", "()V", "itemChildClickListener", "getItemChildClickListener", "setItemChildClickListener", "getItemChildClickListener$annotations", "itemCallback", "getItemCallback", "setItemCallback", "getItemCallback$annotations", "mClickViews", "Ljava/util/List;", "Holder", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class QuickMultiTypeViewHolder<T> extends SupperMultiViewBinder<T, Holder> {
    public u44 itemCallback;
    public u44 itemChildClickListener;
    public u44 itemClickListener;
    private final int layoutId;

    @NotNull
    private final List<Integer> mClickViews;
    private final int variableId;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/QuickMultiTypeViewHolder$Holder;", "Lcom/newleaf/app/android/victor/base/multitype/BaseRecyclerViewViewHolder;", "Lw7b;", "dataBinding", "<init>", "(Lw7b;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Holder extends BaseRecyclerViewViewHolder<w7b> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(@NotNull w7b w7bVar) {
            super(w7bVar);
            w7bVar.getClass();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickMultiTypeViewHolder(@NotNull ds5 ds5Var, int i2, int i3, @Nullable List<Integer> list) {
        this(ds5Var, i2, i3);
        ds5Var.getClass();
        this.mClickViews.clear();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.mClickViews.add(Integer.valueOf(((Number) it.next()).intValue()));
            }
        }
    }

    @NotNull
    public final u44 getItemCallback() {
        u44 u44Var = this.itemCallback;
        if (u44Var != null) {
            return u44Var;
        }
        Intrinsics.h("itemCallback");
        throw null;
    }

    @NotNull
    public final u44 getItemChildClickListener() {
        u44 u44Var = this.itemChildClickListener;
        if (u44Var != null) {
            return u44Var;
        }
        Intrinsics.h("itemChildClickListener");
        throw null;
    }

    @NotNull
    public final u44 getItemClickListener() {
        u44 u44Var = this.itemClickListener;
        if (u44Var != null) {
            return u44Var;
        }
        Intrinsics.h("itemClickListener");
        throw null;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final int getVariableId() {
        return this.variableId;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(@NotNull Holder holder, T item) {
        holder.getClass();
        holder.getDataBinding().u(this.variableId, item);
        holder.getDataBinding().h();
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    @NotNull
    public Holder onCreateViewHolder(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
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
        w7bVarC.s(getMLifecycleOwner());
        return new Holder(w7bVarC);
    }

    public final void setItemCallback(@NotNull u44 u44Var) {
        u44Var.getClass();
        this.itemCallback = u44Var;
    }

    public final void setItemChildClickListener(@NotNull u44 u44Var) {
        u44Var.getClass();
        this.itemChildClickListener = u44Var;
    }

    public final void setItemClickListener(@NotNull u44 u44Var) {
        u44Var.getClass();
        this.itemClickListener = u44Var;
    }

    @ff2
    public static /* synthetic */ void getItemCallback$annotations() {
    }

    @ff2
    public static /* synthetic */ void getItemChildClickListener$annotations() {
    }

    @ff2
    public static /* synthetic */ void getItemClickListener$annotations() {
    }

    public QuickMultiTypeViewHolder(@Nullable ds5 ds5Var, int i2, int i3) {
        super(ds5Var);
        this.variableId = i2;
        this.layoutId = i3;
        this.mClickViews = new ArrayList();
    }
}
