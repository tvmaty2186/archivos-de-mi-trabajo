package defpackage;

import com.google.common.reflect.a;
import com.google.common.reflect.c;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gma extends ve {
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ Type d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gma(HashMap map, Type type) {
        super(10);
        this.c = map;
        this.d = type;
    }

    @Override // defpackage.ve
    public final void A(Class cls) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        gha.n("No type mapping from ", cls, " to ", type);
    }

    @Override // defpackage.ve
    public final void B(GenericArrayType genericArrayType) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        Type typeC = c.c(type);
        xz8.k(typeC != null, "%s is not an array type.", type);
        a.a(this.c, genericArrayType.getGenericComponentType(), typeC);
    }

    @Override // defpackage.ve
    public final void C(ParameterizedType parameterizedType) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        try {
            ParameterizedType parameterizedType2 = (ParameterizedType) ParameterizedType.class.cast(type);
            Type ownerType = parameterizedType.getOwnerType();
            HashMap map = this.c;
            if (ownerType != null && parameterizedType2.getOwnerType() != null) {
                a.a(map, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            xz8.l(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            xz8.l(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                a.a(map, actualTypeArguments[i2], actualTypeArguments2[i2]);
            }
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(type + " is not a ParameterizedType");
        }
    }

    @Override // defpackage.ve
    public final void D(TypeVariable typeVariable) {
        this.c.put(new jma(typeVariable), this.d);
    }

    @Override // defpackage.ve
    public final void F(WildcardType wildcardType) {
        HashMap map;
        Type type = this.d;
        if (type instanceof WildcardType) {
            WildcardType wildcardType2 = (WildcardType) type;
            Type[] upperBounds = wildcardType.getUpperBounds();
            Type[] upperBounds2 = wildcardType2.getUpperBounds();
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] lowerBounds2 = wildcardType2.getLowerBounds();
            xz8.l(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
            int i2 = 0;
            while (true) {
                int length = upperBounds.length;
                map = this.c;
                if (i2 >= length) {
                    break;
                }
                a.a(map, upperBounds[i2], upperBounds2[i2]);
                i2++;
            }
            for (int i3 = 0; i3 < lowerBounds.length; i3++) {
                a.a(map, lowerBounds[i3], lowerBounds2[i3]);
            }
        }
    }
}
