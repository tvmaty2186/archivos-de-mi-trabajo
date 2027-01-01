package io.adjoe.joshi.internal;

import defpackage.gx8;
import defpackage.l57;
import io.adjoe.joshi.Types;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0002\u0010\u000eJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0016"}, d2 = {"Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "Ljava/lang/reflect/ParameterizedType;", "ownerType", "Ljava/lang/reflect/Type;", "rawType", "typeArguments", "", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)V", "[Ljava/lang/reflect/Type;", "equals", "", "other", "", "getActualTypeArguments", "()[Ljava/lang/reflect/Type;", "getOwnerType", "getRawType", "hashCode", "", "toString", "", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ParameterizedTypeImpl implements ParameterizedType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private final Type ownerType;

    @NotNull
    private final Type rawType;

    @NotNull
    public final Type[] typeArguments;

    private ParameterizedTypeImpl(Type type, Type type2, Type[] typeArr) {
        this.ownerType = type;
        this.rawType = type2;
        this.typeArguments = typeArr;
    }

    @NotNull
    public static final ParameterizedTypeImpl create(@Nullable Type type, @NotNull Type type2, @NotNull Type... typeArr) {
        return INSTANCE.create(type, type2, typeArr);
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof ParameterizedType) && Types.equals(this, (ParameterizedType) other);
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    @Nullable
    public final Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public final Type getRawType() {
        return this.rawType;
    }

    public final int hashCode() {
        return Util.getHashCodeOrZero(this.ownerType) ^ (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder((this.typeArguments.length + 1) * 30);
        sb.append(Util.typeToString(this.rawType));
        if (this.typeArguments.length == 0) {
            return sb.toString();
        }
        sb.append("<");
        sb.append(Util.typeToString(this.typeArguments[0]));
        int length = this.typeArguments.length;
        for (int i2 = 1; i2 < length; i2++) {
            sb.append(", ");
            sb.append(Util.typeToString(this.typeArguments[i2]));
        }
        sb.append(">");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\t\"\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/internal/ParameterizedTypeImpl$Companion;", "", "()V", "invoke", "Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "ownerType", "Ljava/lang/reflect/Type;", "rawType", "typeArguments", "", "create", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Lio/adjoe/joshi/internal/ParameterizedTypeImpl;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ParameterizedTypeImpl create(@Nullable Type ownerType, @NotNull Type rawType, @NotNull Type... typeArguments) {
            rawType.getClass();
            typeArguments.getClass();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (rawType instanceof Class) {
                Class<?> enclosingClass = ((Class) rawType).getEnclosingClass();
                if (ownerType != null) {
                    if (enclosingClass == null || !Intrinsics.b(Types.getRawType(ownerType), enclosingClass)) {
                        l57.x("unexpected owner type for ", rawType, ": ", ownerType);
                        return null;
                    }
                } else if (enclosingClass != null) {
                    gx8.l("unexpected owner type for ", rawType, ": null");
                    return null;
                }
            }
            Type[] typeArr = (Type[]) typeArguments.clone();
            int length = typeArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Util.checkNotPrimitive(typeArr[i2]);
                typeArr[i2] = Util.canonicalize(typeArr[i2]);
            }
            return new ParameterizedTypeImpl(ownerType != null ? Util.canonicalize(ownerType) : null, Util.canonicalize(rawType), typeArr, defaultConstructorMarker);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ ParameterizedTypeImpl(Type type, Type type2, Type[] typeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, type2, typeArr);
    }
}
