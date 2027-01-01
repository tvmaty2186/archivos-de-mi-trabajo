package com.newleaf.app.android.victor.base.multitype;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.CheckResult;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.rv;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0016\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001QB-\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0012\u001a\u00020\u0011\"\n\b\u0000\u0010\f\u0018\u0001*\u00020\u00042\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000fH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0014J7\u0010\u0012\u001a\u00020\u0011\"\b\b\u0000\u0010\f*\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\u0012\u0010\u0016J3\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0010\u0010\u0018\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0017¢\u0006\u0004\b\u0012\u0010\u0019J.\u0010\u0012\u001a\u00020\u0011\"\n\b\u0000\u0010\f\u0018\u0001*\u00020\u00042\u0010\u0010\u0018\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0017H\u0086\b¢\u0006\u0004\b\u0012\u0010\u001aJ7\u0010\u0012\u001a\u00020\u0011\"\b\b\u0000\u0010\f*\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0010\u0010\u0018\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0017¢\u0006\u0004\b\u0012\u0010\u001bJ#\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000 \"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0007¢\u0006\u0004\b\u0012\u0010!J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000 \"\b\b\u0000\u0010\f*\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0007¢\u0006\u0004\b\u0012\u0010\"J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010/J-\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00062\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b.\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b<\u00108J\u0017\u0010=\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b=\u00108J\u001f\u0010A\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0004H\u0000¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010-\u001a\u00020\u0002H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010D\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\bD\u0010ER(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bL\u00103R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010$¨\u0006R"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "Landroidx/recyclerview/widget/q;", "Landroidx/recyclerview/widget/c0;", "", "", "items", "", "initialCapacity", "Lcom/newleaf/app/android/victor/base/multitype/Types;", "types", "<init>", "(Ljava/util/List;ILcom/newleaf/app/android/victor/base/multitype/Types;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "clazz", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "delegate", "", "register", "(Ljava/lang/Class;Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)V", "(Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)V", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)V", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;", "binder", "(Ljava/lang/Class;Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;)V", "(Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;)V", "(Lkotlin/reflect/KClass;Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;)V", "Lcom/newleaf/app/android/victor/base/multitype/Type;", "type", "register$common", "(Lcom/newleaf/app/android/victor/base/multitype/Type;)V", "Lcom/newleaf/app/android/victor/base/multitype/OneToManyFlow;", "(Ljava/lang/Class;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyFlow;", "(Lkotlin/reflect/KClass;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyFlow;", "registerAll", "(Lcom/newleaf/app/android/victor/base/multitype/Types;)V", RequestParameters.POSITION, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "indexViewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/c0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/c0;I)V", "payloads", "(Landroidx/recyclerview/widget/c0;ILjava/util/List;)V", "getItemCount", "()I", "", "getItemId", "(I)J", "onViewRecycled", "(Landroidx/recyclerview/widget/c0;)V", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/c0;)Z", "onViewAttachedToWindow", "onViewDetachedFromWindow", "item", "indexInTypesOf$common", "(ILjava/lang/Object;)I", "indexInTypesOf", "getOutDelegateByViewHolder", "(Landroidx/recyclerview/widget/c0;)Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "unregisterAllTypesIfNeeded", "(Ljava/lang/Class;)V", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "I", "getInitialCapacity", "Lcom/newleaf/app/android/victor/base/multitype/Types;", "getTypes", "()Lcom/newleaf/app/android/victor/base/multitype/Types;", "setTypes", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MultiTypeAdapter extends q {

    @NotNull
    private static final String TAG = "MultiTypeAdapter";
    private final int initialCapacity;

    @NotNull
    private List<? extends Object> items;

    @NotNull
    private Types types;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiTypeAdapter(List list, int i2, Types types, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i3 & 1) != 0 ? EmptyList.INSTANCE : list;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        this(list, i2, (i3 & 4) != 0 ? new MutableTypes(i2, null, 2, 0 == true ? 1 : 0) : types);
    }

    private final ItemViewDelegate<Object, c0> getOutDelegateByViewHolder(c0 holder) {
        ItemViewDelegate<Object, c0> delegate = getTypes().getType(holder.getItemViewType()).getDelegate();
        delegate.getClass();
        return delegate;
    }

    private final void unregisterAllTypesIfNeeded(Class<?> clazz) {
        if (getTypes().unregister(clazz)) {
            rv.C(TAG, "The type " + clazz.getSimpleName() + " you originally registered is now overwritten.");
        }
    }

    public int getInitialCapacity() {
        return this.initialCapacity;
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemCount() {
        return getItems().size();
    }

    @Override // androidx.recyclerview.widget.q
    public long getItemId(int position) {
        return getTypes().getType(getItemViewType(position)).getDelegate().getItemId(getItems().get(position));
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemViewType(int position) {
        return indexInTypesOf$common(position, getItems().get(position));
    }

    @NotNull
    public List<Object> getItems() {
        return this.items;
    }

    @NotNull
    public Types getTypes() {
        return this.types;
    }

    public final int indexInTypesOf$common(int position, @NotNull Object item) throws DelegateNotFoundException {
        item.getClass();
        int iFirstIndexOf = getTypes().firstIndexOf(item.getClass());
        if (iFirstIndexOf != -1) {
            return getTypes().getType(iFirstIndexOf).getLinker().index(position, item) + iFirstIndexOf;
        }
        throw new DelegateNotFoundException(item.getClass());
    }

    @Override // androidx.recyclerview.widget.q
    public void onBindViewHolder(@NotNull c0 holder, int position, @NotNull List<? extends Object> payloads) {
        holder.getClass();
        payloads.getClass();
        getOutDelegateByViewHolder(holder).onBindViewHolder(holder, getItems().get(position), payloads);
    }

    @Override // androidx.recyclerview.widget.q
    @NotNull
    public c0 onCreateViewHolder(@NotNull ViewGroup parent, int indexViewType) {
        parent.getClass();
        ItemViewDelegate delegate = getTypes().getType(indexViewType).getDelegate();
        Context context = parent.getContext();
        context.getClass();
        return delegate.onCreateViewHolder(context, parent);
    }

    @Override // androidx.recyclerview.widget.q
    public boolean onFailedToRecycleView(@NotNull c0 holder) {
        holder.getClass();
        return getOutDelegateByViewHolder(holder).onFailedToRecycleView(holder);
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewAttachedToWindow(@NotNull c0 holder) {
        holder.getClass();
        getOutDelegateByViewHolder(holder).onViewAttachedToWindow(holder);
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewDetachedFromWindow(@NotNull c0 holder) {
        holder.getClass();
        getOutDelegateByViewHolder(holder).onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.q
    public void onViewRecycled(@NotNull c0 holder) {
        holder.getClass();
        getOutDelegateByViewHolder(holder).onViewRecycled(holder);
    }

    public final <T> void register(@NotNull Class<T> clazz, @NotNull ItemViewDelegate<T, ?> delegate) {
        clazz.getClass();
        delegate.getClass();
        unregisterAllTypesIfNeeded(clazz);
        register$common(new Type<>(clazz, delegate, new DefaultLinker()));
    }

    public final <T> void register$common(@NotNull Type<T> type) {
        type.getClass();
        getTypes().register(type);
        type.getDelegate().set_adapter$common(this);
    }

    public final void registerAll(@NotNull Types types) {
        types.getClass();
        int size = types.getSize();
        for (int i2 = 0; i2 < size; i2++) {
            Type type = types.getType(i2);
            unregisterAllTypesIfNeeded(type.getClazz());
            register$common(type);
        }
    }

    public void setItems(@NotNull List<? extends Object> list) {
        list.getClass();
        this.items = list;
    }

    public void setTypes(@NotNull Types types) {
        types.getClass();
        this.types = types;
    }

    @Override // androidx.recyclerview.widget.q
    public void onBindViewHolder(@NotNull c0 holder, int position) {
        holder.getClass();
        onBindViewHolder(holder, position, EmptyList.INSTANCE);
    }

    public final <T> void register(@NotNull KClass<T> clazz, @NotNull ItemViewDelegate<T, ?> delegate) {
        clazz.getClass();
        delegate.getClass();
        register(rv.H(clazz), delegate);
    }

    public final <T> void register(@NotNull Class<T> clazz, @NotNull ItemViewBinder<T, ?> binder) {
        clazz.getClass();
        binder.getClass();
        register((Class) clazz, (ItemViewDelegate) binder);
    }

    public final <T> void register(@NotNull KClass<T> clazz, @NotNull ItemViewBinder<T, ?> binder) {
        clazz.getClass();
        binder.getClass();
        register((KClass) clazz, (ItemViewDelegate) binder);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTypeAdapter(@NotNull List<? extends Object> list) {
        this(list, 0, null, 6, null);
        list.getClass();
    }

    @CheckResult
    @NotNull
    public final <T> OneToManyFlow<T> register(@NotNull Class<T> clazz) {
        clazz.getClass();
        unregisterAllTypesIfNeeded(clazz);
        return new OneToManyBuilder(this, clazz);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTypeAdapter(@NotNull List<? extends Object> list, int i2) {
        this(list, i2, null, 4, null);
        list.getClass();
    }

    public MultiTypeAdapter(@NotNull List<? extends Object> list, int i2, @NotNull Types types) {
        list.getClass();
        types.getClass();
        this.items = list;
        this.initialCapacity = i2;
        this.types = types;
    }

    @CheckResult
    @NotNull
    public final <T> OneToManyFlow<T> register(@NotNull KClass<T> clazz) {
        clazz.getClass();
        return register(rv.H(clazz));
    }

    public final <T> void register(ItemViewBinder<T, ?> binder) {
        binder.getClass();
        Intrinsics.g();
        throw null;
    }

    public final <T> void register(ItemViewDelegate<T, ?> delegate) {
        delegate.getClass();
        Intrinsics.g();
        throw null;
    }

    public MultiTypeAdapter() {
        this(null, 0, null, 7, null);
    }
}
