package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import defpackage.hya;
import defpackage.q44;
import defpackage.ri5;
import defpackage.vg5;
import defpackage.xz8;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Types$ParameterizedTypeImpl implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> argumentsList;
    private final Type ownerType;
    private final Class<?> rawType;

    public Types$ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
        cls.getClass();
        xz8.i(typeArr.length == cls.getTypeParameters().length);
        c.b(typeArr, "type parameter");
        this.ownerType = type;
        this.rawType = cls;
        this.argumentsList = Types$JavaVersion.CURRENT.usedInGenericType(typeArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return getRawType().equals(parameterizedType.getRawType()) && hya.y(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        ImmutableList<Type> immutableList = this.argumentsList;
        ri5 ri5Var = c.a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        Type type = this.ownerType;
        return this.rawType.hashCode() ^ ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.ownerType != null) {
            Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
            if (types$JavaVersion.jdkTypeDuplicatesOwnerName()) {
                sb.append(types$JavaVersion.typeName(this.ownerType));
                sb.append('.');
            }
        }
        sb.append(this.rawType.getName());
        sb.append('<');
        ri5 ri5Var = c.a;
        ImmutableList<Type> immutableList = this.argumentsList;
        final Types$JavaVersion types$JavaVersion2 = Types$JavaVersion.CURRENT;
        Objects.requireNonNull(types$JavaVersion2);
        q44 q44Var = new q44() { // from class: com.google.common.reflect.b
            @Override // defpackage.q44
            public final Object apply(Object obj) {
                return types$JavaVersion2.typeName((Type) obj);
            }
        };
        immutableList.getClass();
        sb.append(ri5Var.g(new vg5(immutableList, q44Var, 1)));
        sb.append('>');
        return sb.toString();
    }
}
