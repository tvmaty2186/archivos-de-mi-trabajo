package com.google.common.reflect;

import com.google.common.base.Optional;
import com.google.common.base.e;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.a1;
import defpackage.cva;
import defpackage.k48;
import defpackage.ri5;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Types$WildcardTypeImpl implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> lowerBounds;
    private final ImmutableList<Type> upperBounds;

    public Types$WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
        c.b(typeArr, "lower bound for wildcard");
        c.b(typeArr2, "upper bound for wildcard");
        Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
        this.lowerBounds = types$JavaVersion.usedInGenericType(typeArr);
        this.upperBounds = types$JavaVersion.usedInGenericType(typeArr2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        ImmutableList<Type> immutableList = this.lowerBounds;
        ri5 ri5Var = c.a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        ImmutableList<Type> immutableList = this.upperBounds;
        ri5 ri5Var = c.a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    public int hashCode() {
        return this.upperBounds.hashCode() ^ this.lowerBounds.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("?");
        cva it = this.lowerBounds.iterator();
        while (it.hasNext()) {
            Type type = (Type) it.next();
            sb.append(" super ");
            sb.append(Types$JavaVersion.CURRENT.typeName(type));
        }
        ImmutableList<Type> immutableList = this.upperBounds;
        ri5 ri5Var = c.a;
        k48 k48VarG = e.g(e.d(Object.class));
        immutableList.getClass();
        Optional.absent();
        Iterator<Type> it2 = immutableList.iterator();
        it2.getClass();
        a1 a1Var = new a1(it2, k48VarG);
        while (a1Var.hasNext()) {
            Type type2 = (Type) a1Var.next();
            sb.append(" extends ");
            sb.append(Types$JavaVersion.CURRENT.typeName(type2));
        }
        return sb.toString();
    }
}
