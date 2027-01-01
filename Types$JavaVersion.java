package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import defpackage.ev4;
import defpackage.ina;
import defpackage.kd4;
import defpackage.kna;
import defpackage.ri5;
import defpackage.zg0;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
enum Types$JavaVersion {
    JAVA6 { // from class: com.google.common.reflect.Types$JavaVersion.1
        @Override // com.google.common.reflect.Types$JavaVersion
        public GenericArrayType newArrayType(Type type) {
            return new Types$GenericArrayTypeImpl(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new Types$GenericArrayTypeImpl(cls.getComponentType()) : type;
        }
    },
    JAVA7 { // from class: com.google.common.reflect.Types$JavaVersion.2
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            if (!(type instanceof Class)) {
                return new Types$GenericArrayTypeImpl(type);
            }
            ri5 ri5Var = c.a;
            return Array.newInstance((Class<?>) type, 0).getClass();
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            return type;
        }
    },
    JAVA8 { // from class: com.google.common.reflect.Types$JavaVersion.3
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA7.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            try {
                return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
            } catch (IllegalAccessException e) {
                e = e;
                kd4.k(e);
                return null;
            } catch (NoSuchMethodException unused) {
                zg0.o("Type.getTypeName should be available in Java 8");
                return null;
            } catch (InvocationTargetException e2) {
                e = e2;
                kd4.k(e);
                return null;
            }
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA7.usedInGenericType(type);
        }
    },
    JAVA9 { // from class: com.google.common.reflect.Types$JavaVersion.4
        @Override // com.google.common.reflect.Types$JavaVersion
        public boolean jdkTypeDuplicatesOwnerName() {
            return false;
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA8.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            return Types$JavaVersion.JAVA8.typeName(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA8.usedInGenericType(type);
        }
    };

    static final Types$JavaVersion CURRENT;

    static {
        Types$JavaVersion types$JavaVersion = JAVA6;
        Types$JavaVersion types$JavaVersion2 = JAVA7;
        Types$JavaVersion types$JavaVersion3 = JAVA8;
        Types$JavaVersion types$JavaVersion4 = JAVA9;
        if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if (new kna().capture().toString().contains("java.util.Map.java.util.Map")) {
                CURRENT = types$JavaVersion3;
                return;
            } else {
                CURRENT = types$JavaVersion4;
                return;
            }
        }
        if (new kna().capture() instanceof Class) {
            CURRENT = types$JavaVersion2;
        } else {
            CURRENT = types$JavaVersion;
        }
    }

    Types$JavaVersion(ina inaVar) {
    }

    public boolean jdkTypeDuplicatesOwnerName() {
        return true;
    }

    public abstract Type newArrayType(Type type);

    public String typeName(Type type) {
        ri5 ri5Var = c.a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            ev4VarBuilder.d(usedInGenericType(type));
        }
        return ev4VarBuilder.b();
    }

    public abstract Type usedInGenericType(Type type);
}
