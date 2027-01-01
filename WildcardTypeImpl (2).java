package io.adjoe.joshi.internal;

import defpackage.zg0;
import io.adjoe.joshi.Types;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/adjoe/joshi/internal/WildcardTypeImpl;", "Ljava/lang/reflect/WildcardType;", "upperBound", "Ljava/lang/reflect/Type;", "lowerBound", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)V", "equals", "", "other", "", "getLowerBounds", "", "()[Ljava/lang/reflect/Type;", "getUpperBounds", "hashCode", "", "toString", "", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WildcardTypeImpl implements WildcardType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private final Type lowerBound;

    @NotNull
    private final Type upperBound;

    private WildcardTypeImpl(Type type, Type type2) {
        this.upperBound = type;
        this.lowerBound = type2;
    }

    @NotNull
    public static final WildcardTypeImpl create(@NotNull Type[] typeArr, @NotNull Type[] typeArr2) {
        return INSTANCE.create(typeArr, typeArr2);
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof WildcardType) && Types.equals(this, (WildcardType) other);
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public final Type[] getLowerBounds() {
        Type type = this.lowerBound;
        return type != null ? new Type[]{type} : Util.EMPTY_TYPE_ARRAY;
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public final Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    public final int hashCode() {
        Type type = this.lowerBound;
        return (this.upperBound.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    @NotNull
    public final String toString() {
        if (this.lowerBound != null) {
            return "? super " + Util.typeToString(this.lowerBound);
        }
        if (this.upperBound == Object.class) {
            return "?";
        }
        return "? extends " + Util.typeToString(this.upperBound);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/adjoe/joshi/internal/WildcardTypeImpl$Companion;", "", "()V", "invoke", "Lio/adjoe/joshi/internal/WildcardTypeImpl;", "upperBounds", "", "Ljava/lang/reflect/Type;", "lowerBounds", "create", "([Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Lio/adjoe/joshi/internal/WildcardTypeImpl;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final WildcardTypeImpl create(@NotNull Type[] upperBounds, @NotNull Type[] lowerBounds) {
            upperBounds.getClass();
            lowerBounds.getClass();
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (lowerBounds.length > 1) {
                zg0.p("Failed requirement.");
                return null;
            }
            if (upperBounds.length != 1) {
                zg0.p("Failed requirement.");
                return null;
            }
            if (lowerBounds.length != 1) {
                Util.checkNotPrimitive(upperBounds[0]);
                return new WildcardTypeImpl(Util.canonicalize(upperBounds[0]), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
            Util.checkNotPrimitive(lowerBounds[0]);
            Type type = upperBounds[0];
            Class<Object> cls = Object.class;
            if (type == Object.class) {
                return new WildcardTypeImpl(cls, Util.canonicalize(lowerBounds[0]), defaultConstructorMarker);
            }
            zg0.p("Failed requirement.");
            return null;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ WildcardTypeImpl(Type type, Type type2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, type2);
    }
}
