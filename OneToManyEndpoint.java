package com.newleaf.app.android.victor.base.multitype;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.nm4;
import defpackage.rv;
import defpackage.ya;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J;\u0010\t\u001a\u00020\b2*\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00060\u00050\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\r\u001a\u00020\b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\r\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH&¢\u0006\u0004\b\t\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0013\u001a\u00020\b2*\u0010\u0007\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00060\u00150\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\n¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/OneToManyEndpoint;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function2;", "", "Ljava/lang/Class;", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "classLinker", "", "withJavaClassLinker", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/newleaf/app/android/victor/base/multitype/Linker;", "linker", "withLinker", "(Lcom/newleaf/app/android/victor/base/multitype/Linker;)V", "Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;", "javaClassLinker", "(Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;)V", "Lcom/newleaf/app/android/victor/base/multitype/KotlinClassLinker;", "withKotlinClassLinker", "(Lcom/newleaf/app/android/victor/base/multitype/KotlinClassLinker;)V", "Lkotlin/reflect/KClass;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OneToManyEndpoint<T> {
    private default void withJavaClassLinker(final Function2<? super Integer, ? super T, ? extends Class<? extends ItemViewDelegate<T, ?>>> classLinker) {
        withJavaClassLinker(new JavaClassLinker<T>() { // from class: com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint.withJavaClassLinker.1
            @Override // com.newleaf.app.android.victor.base.multitype.JavaClassLinker
            public Class<? extends ItemViewDelegate<T, ?>> index(int position, T item) {
                return (Class) classLinker.invoke(Integer.valueOf(position), item);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Class withKotlinClassLinker$lambda$0(KotlinClassLinker kotlinClassLinker, int i2, Object obj) {
        return rv.H(kotlinClassLinker.index(i2, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Class withKotlinClassLinker$lambda$1(Function2 function2, int i2, Object obj) {
        return rv.H((KClass) function2.invoke(Integer.valueOf(i2), obj));
    }

    void withJavaClassLinker(@NotNull JavaClassLinker<T> javaClassLinker);

    default void withKotlinClassLinker(@NotNull KotlinClassLinker<T> classLinker) {
        classLinker.getClass();
        withJavaClassLinker(new ya(classLinker, 23));
    }

    void withLinker(@NotNull Linker<T> linker);

    default void withLinker(@NotNull final Function2<? super Integer, ? super T, Integer> linker) {
        linker.getClass();
        withLinker(new Linker<T>() { // from class: com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint.withLinker.1
            @Override // com.newleaf.app.android.victor.base.multitype.Linker
            public int index(int position, T item) {
                return ((Number) linker.invoke(Integer.valueOf(position), item)).intValue();
            }
        });
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T> void withKotlinClassLinker(@NotNull OneToManyEndpoint<T> oneToManyEndpoint, @NotNull KotlinClassLinker<T> kotlinClassLinker) {
            kotlinClassLinker.getClass();
            OneToManyEndpoint.super.withKotlinClassLinker(kotlinClassLinker);
        }

        @Deprecated
        public static <T> void withLinker(@NotNull OneToManyEndpoint<T> oneToManyEndpoint, @NotNull Function2<? super Integer, ? super T, Integer> function2) {
            function2.getClass();
            OneToManyEndpoint.super.withLinker(function2);
        }

        @Deprecated
        public static <T> void withKotlinClassLinker(@NotNull OneToManyEndpoint<T> oneToManyEndpoint, @NotNull Function2<? super Integer, ? super T, ? extends KClass<? extends ItemViewDelegate<T, ?>>> function2) {
            function2.getClass();
            OneToManyEndpoint.super.withKotlinClassLinker(function2);
        }
    }

    default void withKotlinClassLinker(@NotNull Function2<? super Integer, ? super T, ? extends KClass<? extends ItemViewDelegate<T, ?>>> classLinker) {
        classLinker.getClass();
        withJavaClassLinker(new nm4(classLinker, 1));
    }
}
