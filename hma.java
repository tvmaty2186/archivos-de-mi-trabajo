package defpackage;

import com.google.common.collect.w0;
import com.google.common.reflect.TypeToken;
import com.google.common.reflect.c;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hma extends ve {
    public final /* synthetic */ int c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hma() {
        super(10);
        this.c = 0;
        this.d = new HashMap();
    }

    @Override // defpackage.ve
    public void A(Class cls) {
        switch (this.c) {
            case 0:
                z(cls.getGenericSuperclass());
                z(cls.getGenericInterfaces());
                break;
            case 2:
                ((w0) this.d).a(cls);
                break;
        }
    }

    @Override // defpackage.ve
    public void B(GenericArrayType genericArrayType) {
        switch (this.c) {
            case 1:
                z(genericArrayType.getGenericComponentType());
                break;
            case 2:
                w0 w0Var = (w0) this.d;
                Class<? super Object> rawType = TypeToken.of(genericArrayType.getGenericComponentType()).getRawType();
                ri5 ri5Var = c.a;
                w0Var.a(Array.newInstance(rawType, 0).getClass());
                break;
        }
    }

    @Override // defpackage.ve
    public final void C(ParameterizedType parameterizedType) {
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case 0:
                Class cls = (Class) parameterizedType.getRawType();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                xz8.t(typeParameters.length == actualTypeArguments.length);
                for (int i3 = 0; i3 < typeParameters.length; i3++) {
                    jma jmaVar = new jma(typeParameters[i3]);
                    Type type = actualTypeArguments[i3];
                    HashMap map = (HashMap) obj;
                    if (!map.containsKey(jmaVar)) {
                        Type type2 = type;
                        while (true) {
                            if (type2 == null) {
                                map.put(jmaVar, type);
                                break;
                            }
                            boolean z = type2 instanceof TypeVariable;
                            jma jmaVar2 = null;
                            if (z ? jmaVar.a((TypeVariable) type2) : false) {
                                while (type != null) {
                                    type = (Type) map.remove(type instanceof TypeVariable ? new jma((TypeVariable) type) : null);
                                }
                                break;
                            } else {
                                if (z) {
                                    jmaVar2 = new jma((TypeVariable) type2);
                                }
                                type2 = (Type) map.get(jmaVar2);
                            }
                        }
                    }
                }
                z(cls);
                z(parameterizedType.getOwnerType());
                break;
            case 1:
                z(parameterizedType.getActualTypeArguments());
                z(parameterizedType.getOwnerType());
                break;
            default:
                ((w0) obj).a((Class) parameterizedType.getRawType());
                break;
        }
    }

    @Override // defpackage.ve
    public final void D(TypeVariable typeVariable) {
        switch (this.c) {
            case 0:
                z(typeVariable.getBounds());
                return;
            case 1:
                throw new IllegalArgumentException(((TypeToken) this.d).runtimeType + "contains a type variable and is not safe for the operation");
            default:
                z(typeVariable.getBounds());
                return;
        }
    }

    @Override // defpackage.ve
    public final void F(WildcardType wildcardType) {
        switch (this.c) {
            case 0:
                z(wildcardType.getUpperBounds());
                break;
            case 1:
                z(wildcardType.getLowerBounds());
                z(wildcardType.getUpperBounds());
                break;
            default:
                z(wildcardType.getUpperBounds());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hma(Object obj, int i2) {
        super(10);
        this.c = i2;
        this.d = obj;
    }
}
