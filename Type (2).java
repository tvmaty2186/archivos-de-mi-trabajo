package com.newleaf.app.android.victor.base.multitype;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B7\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0003JE\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00042\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0019\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0005\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/Type;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "clazz", "Ljava/lang/Class;", "delegate", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "linker", "Lcom/newleaf/app/android/victor/base/multitype/Linker;", "<init>", "(Ljava/lang/Class;Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;Lcom/newleaf/app/android/victor/base/multitype/Linker;)V", "getClazz", "()Ljava/lang/Class;", "getDelegate", "()Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "getLinker", "()Lcom/newleaf/app/android/victor/base/multitype/Linker;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Type<T> {

    @NotNull
    private final Class<? extends T> clazz;

    @NotNull
    private final ItemViewDelegate<T, ?> delegate;

    @NotNull
    private final Linker<T> linker;

    public Type(@NotNull Class<? extends T> cls, @NotNull ItemViewDelegate<T, ?> itemViewDelegate, @NotNull Linker<T> linker) {
        cls.getClass();
        itemViewDelegate.getClass();
        linker.getClass();
        this.clazz = cls;
        this.delegate = itemViewDelegate;
        this.linker = linker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Type copy$default(Type type, Class cls, ItemViewDelegate itemViewDelegate, Linker linker, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cls = type.clazz;
        }
        if ((i2 & 2) != 0) {
            itemViewDelegate = type.delegate;
        }
        if ((i2 & 4) != 0) {
            linker = type.linker;
        }
        return type.copy(cls, itemViewDelegate, linker);
    }

    @NotNull
    public final Class<? extends T> component1() {
        return this.clazz;
    }

    @NotNull
    public final ItemViewDelegate<T, ?> component2() {
        return this.delegate;
    }

    @NotNull
    public final Linker<T> component3() {
        return this.linker;
    }

    @NotNull
    public final Type<T> copy(@NotNull Class<? extends T> clazz, @NotNull ItemViewDelegate<T, ?> delegate, @NotNull Linker<T> linker) {
        clazz.getClass();
        delegate.getClass();
        linker.getClass();
        return new Type<>(clazz, delegate, linker);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Type)) {
            return false;
        }
        Type type = (Type) other;
        return Intrinsics.b(this.clazz, type.clazz) && Intrinsics.b(this.delegate, type.delegate) && Intrinsics.b(this.linker, type.linker);
    }

    @NotNull
    public final Class<? extends T> getClazz() {
        return this.clazz;
    }

    @NotNull
    public final ItemViewDelegate<T, ?> getDelegate() {
        return this.delegate;
    }

    @NotNull
    public final Linker<T> getLinker() {
        return this.linker;
    }

    public int hashCode() {
        return this.linker.hashCode() + ((this.delegate.hashCode() + (this.clazz.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "Type(clazz=" + this.clazz + ", delegate=" + this.delegate + ", linker=" + this.linker + ")";
    }
}
