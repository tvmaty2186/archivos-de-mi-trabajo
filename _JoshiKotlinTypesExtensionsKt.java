package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.rv;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0005\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0007\u0018\u0001H\u0087\b\u001a\u0011\u0010\b\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0007\u0018\u0001H\u0087\b\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0002\u001a\u000e\u0010\t\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\u000b\u001a\f\u0010\t\u001a\u00020\n*\u00020\fH\u0007\"\u0019\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\r"}, d2 = {"rawType", "Ljava/lang/Class;", "Ljava/lang/reflect/Type;", "getRawType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "subtypeOf", "Ljava/lang/reflect/WildcardType;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "supertypeOf", "asArrayType", "Ljava/lang/reflect/GenericArrayType;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KType;", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _JoshiKotlinTypesExtensionsKt {
    @NotNull
    public static final GenericArrayType asArrayType(@NotNull KType kType) {
        kType.getClass();
        return asArrayType(TypesJVMKt.getJavaType(kType));
    }

    @NotNull
    public static final Class<?> getRawType(@NotNull Type type) {
        type.getClass();
        return Types.getRawType(type);
    }

    public static final <T> WildcardType subtypeOf() {
        Intrinsics.g();
        throw null;
    }

    public static final <T> WildcardType supertypeOf() {
        Intrinsics.g();
        throw null;
    }

    @NotNull
    public static final GenericArrayType asArrayType(@NotNull KClass<?> kClass) {
        kClass.getClass();
        return Types.arrayOf(rv.H(kClass));
    }

    @NotNull
    public static final GenericArrayType asArrayType(@NotNull Type type) {
        type.getClass();
        return Types.arrayOf(type);
    }
}
