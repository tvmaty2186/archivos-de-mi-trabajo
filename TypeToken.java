package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.m0;
import com.google.common.collect.w0;
import defpackage.cva;
import defpackage.ev4;
import defpackage.ft3;
import defpackage.gha;
import defpackage.hma;
import defpackage.jma;
import defpackage.jy3;
import defpackage.k48;
import defpackage.lma;
import defpackage.mma;
import defpackage.n82;
import defpackage.nma;
import defpackage.oma;
import defpackage.ph6;
import defpackage.qma;
import defpackage.r68;
import defpackage.ri5;
import defpackage.sma;
import defpackage.t55;
import defpackage.vg5;
import defpackage.wla;
import defpackage.xu4;
import defpackage.xz8;
import defpackage.yla;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TypeToken<T> extends wla implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    private transient a covariantTypeResolver;
    private transient a invariantTypeResolver;
    private final Type runtimeType;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum TypeFilter implements k48 {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.reflect.TypeToken.TypeFilter, defpackage.k48
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).runtimeType instanceof TypeVariable) || (((TypeToken) typeToken).runtimeType instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.reflect.TypeToken.TypeFilter, defpackage.k48
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        };

        TypeFilter(mma mmaVar) {
        }

        @Override // defpackage.k48
        public abstract /* synthetic */ boolean apply(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class TypeSet extends jy3 implements Serializable {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(null);
        }

        @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            ft3 ft3VarB = ft3.b(sma.a.b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) ft3VarB.a.or(ft3VarB);
            iterable.getClass();
            typeFilter.getClass();
            ft3 ft3VarB2 = ft3.b(new vg5(iterable, typeFilter, 0));
            ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) ft3VarB2.a.or(ft3VarB2));
            this.types = immutableSetCopyOf;
            return immutableSetCopyOf;
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) sma.b.b(TypeToken.this.getRawTypes()));
        }
    }

    public TypeToken(Class<?> cls) {
        boolean zA;
        Type typeCapture = capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
            return;
        }
        int i2 = 24;
        ph6 ph6Var = new ph6(24);
        cls.getClass();
        hma hmaVar = new hma();
        hmaVar.z(cls);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) hmaVar.d);
        m0 m0VarBuilder = ImmutableMap.builder();
        m0VarBuilder.h((ImmutableMap) ph6Var.b);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jma jmaVar = (jma) entry.getKey();
            Type type = (Type) entry.getValue();
            if (type instanceof TypeVariable) {
                zA = jmaVar.a((TypeVariable) type);
            } else {
                jmaVar.getClass();
                zA = false;
            }
            xz8.k(!zA, "Type variable %s bound to itself", jmaVar);
            m0VarBuilder.f(jmaVar, type);
        }
        this.runtimeType = new a(new ph6(m0VarBuilder.c(), i2)).b(typeCapture);
    }

    private static oma any(Type[] typeArr) {
        return new oma(typeArr, true);
    }

    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<? super T> typeToken = (TypeToken<? super T>) of(type);
        if (typeToken.getRawType().isInterface()) {
            return null;
        }
        return typeToken;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        xu4 xu4VarBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.getRawType().isInterface()) {
                xu4VarBuilder.d(typeTokenOf);
            }
        }
        return xu4VarBuilder.b();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).a(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new Types$WildcardTypeImpl(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            actualTypeArguments[i2] = canonicalizeTypeArg(typeParameters[i2], actualTypeArguments[i2]);
        }
        return c.f(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        if (type instanceof ParameterizedType) {
            return canonicalizeWildcardsInParameterizedType((ParameterizedType) type);
        }
        return type instanceof GenericArrayType ? c.d(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static oma every(Type[] typeArr) {
        return new oma(typeArr, false);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType == null) {
            gha.k(cls, " does not appear to be a subtype of ", this);
            return null;
        }
        TypeToken<?> componentType2 = getComponentType();
        Objects.requireNonNull(componentType2);
        return (TypeToken<? extends T>) of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        if (componentType == 0) {
            gha.k(cls, " isn't a super type of ", this);
            return null;
        }
        Class<?> componentType2 = cls.getComponentType();
        Objects.requireNonNull(componentType2);
        return (TypeToken<? super T>) of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a getCovariantTypeResolver() {
        boolean zA;
        a aVar = this.covariantTypeResolver;
        if (aVar != null) {
            return aVar;
        }
        Type type = this.runtimeType;
        int i2 = 24;
        ph6 ph6Var = new ph6(24);
        type.getClass();
        hma hmaVar = new hma();
        hmaVar.z(type);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) hmaVar.d);
        m0 m0VarBuilder = ImmutableMap.builder();
        m0VarBuilder.h((ImmutableMap) ph6Var.b);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jma jmaVar = (jma) entry.getKey();
            Type type2 = (Type) entry.getValue();
            if (type2 instanceof TypeVariable) {
                zA = jmaVar.a((TypeVariable) type2);
            } else {
                jmaVar.getClass();
                zA = false;
            }
            xz8.k(!zA, "Type variable %s bound to itself", jmaVar);
            m0VarBuilder.f(jmaVar, type2);
        }
        a aVar2 = new a(new ph6(m0VarBuilder.c(), i2));
        this.covariantTypeResolver = aVar2;
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a getInvariantTypeResolver() {
        boolean zA;
        a aVar = this.invariantTypeResolver;
        if (aVar != null) {
            return aVar;
        }
        Type typeA = lma.b.a(this.runtimeType);
        ImmutableMap immutableMapOf = ImmutableMap.of();
        typeA.getClass();
        hma hmaVar = new hma();
        hmaVar.z(typeA);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) hmaVar.d);
        m0 m0VarBuilder = ImmutableMap.builder();
        m0VarBuilder.h(immutableMapOf);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jma jmaVar = (jma) entry.getKey();
            Type type = (Type) entry.getValue();
            if (type instanceof TypeVariable) {
                zA = jmaVar.a((TypeVariable) type);
            } else {
                jmaVar.getClass();
                zA = false;
            }
            xz8.k(!zA, "Type variable %s bound to itself", jmaVar);
            m0VarBuilder.f(jmaVar, type);
        }
        a aVar2 = new a(new ph6(m0VarBuilder.c(), 24));
        this.invariantTypeResolver = aVar2;
        return aVar2;
    }

    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getRawTypes() {
        w0 w0VarBuilder = ImmutableSet.builder();
        new hma(w0VarBuilder, 2).z(this.runtimeType);
        return w0VarBuilder.b();
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (TypeToken<? extends T>) of(typeArr[0]).getSubtype(cls);
        }
        gha.k(cls, " isn't a subclass of ", this);
        return null;
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.isSubtypeOf(cls)) {
                return (TypeToken<? super T>) typeTokenOf.getSupertype(cls);
            }
        }
        gha.k(cls, " isn't a super type of ", this);
        return null;
    }

    private boolean is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        oma omaVarEvery = every(wildcardTypeCanonicalizeWildcardType.getUpperBounds());
        Type type2 = this.runtimeType;
        boolean z = omaVarEvery.b;
        TypeToken<?> typeTokenOf = of(type2);
        Type[] typeArr = omaVarEvery.a;
        int length = typeArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = !z;
                break;
            }
            if (typeTokenOf.isSubtypeOf(typeArr[i2]) == z) {
                break;
            }
            i2++;
        }
        return z && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).a(this.runtimeType);
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it = getTypes().iterator();
        while (it.hasNext()) {
            Type ownerTypeIfPresent = ((TypeToken) it.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return of((Class) cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<? super Object> rawType = of(parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i2 = 0; i2 < typeParameters.length; i2++) {
            if (!of(getCovariantTypeResolver().b(typeParameters[i2])).is(actualTypeArguments[i2], typeParameters[i2])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) || parameterizedType.getOwnerType() == null || isOwnedBySubtypeOf(parameterizedType.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        }
        return false;
    }

    private boolean isWrapper() {
        return r68.b.keySet().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return Types$JavaVersion.JAVA7.newArrayType(type);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> typeTokenOf = of(getCovariantTypeResolver().b(type));
        typeTokenOf.covariantTypeResolver = this.covariantTypeResolver;
        typeTokenOf.invariantTypeResolver = this.invariantTypeResolver;
        return typeTokenOf;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        boolean zA;
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        TypeToken genericType = toGenericType(cls);
        Type type = genericType.getSupertype(getRawType()).runtimeType;
        ImmutableMap immutableMapOf = ImmutableMap.of();
        Type type2 = this.runtimeType;
        HashMap map = new HashMap();
        type.getClass();
        type2.getClass();
        a.a(map, type, type2);
        m0 m0VarBuilder = ImmutableMap.builder();
        m0VarBuilder.h(immutableMapOf);
        for (Map.Entry entry : map.entrySet()) {
            jma jmaVar = (jma) entry.getKey();
            Type type3 = (Type) entry.getValue();
            if (type3 instanceof TypeVariable) {
                zA = jmaVar.a((TypeVariable) type3);
            } else {
                jmaVar.getClass();
                zA = false;
            }
            xz8.k(!zA, "Type variable %s bound to itself", jmaVar);
            m0VarBuilder.f(jmaVar, type3);
        }
        return new a(new ph6(m0VarBuilder.c(), 24)).b(genericType.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        cva it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return (TypeToken<? extends T>) of(c.d(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? (TypeToken<? extends T>) of(c.f(type, cls, typeParameters)) : of((Class) cls);
    }

    public final t55 constructor(Constructor<?> constructor) {
        xz8.l(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new nma(this, constructor);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken<?> getComponentType() {
        Type typeC = c.c(this.runtimeType);
        if (typeC == null) {
            return null;
        }
        return of(typeC);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            ev4VarBuilder.d(resolveSupertype(type2));
        }
        return ev4VarBuilder.b();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (TypeToken<? super T>) resolveSupertype(genericSuperclass);
    }

    public final Class<? super T> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        xz8.k(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        xz8.l(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        TypeToken<? extends T> typeToken = (TypeToken<? extends T>) of(resolveTypeArgsForSubclass(cls));
        xz8.l(typeToken.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", typeToken, this);
        return typeToken;
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        xz8.l(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds());
        }
        return cls.isArray() ? getArraySupertype(cls) : (TypeToken<? super T>) resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(Type type) {
        type.getClass();
        if (type instanceof WildcardType) {
            oma omaVarAny = any(((WildcardType) type).getLowerBounds());
            Type type2 = this.runtimeType;
            boolean z = omaVarAny.b;
            TypeToken<?> typeTokenOf = of(type2);
            for (Type type3 : omaVarAny.a) {
                if (typeTokenOf.isSubtypeOf(type3) == z) {
                    return z;
                }
            }
            return !z;
        }
        Type type4 = this.runtimeType;
        if (type4 instanceof WildcardType) {
            return any(((WildcardType) type4).getUpperBounds()).a(type);
        }
        if (!(type4 instanceof TypeVariable)) {
            if (type4 instanceof GenericArrayType) {
                return of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
            }
            if (type instanceof Class) {
                return someRawTypeIsSubclassOf((Class) type);
            }
            if (type instanceof ParameterizedType) {
                return isSubtypeOfParameterizedType((ParameterizedType) type);
            }
            if (type instanceof GenericArrayType) {
                return isSubtypeOfArrayType((GenericArrayType) type);
            }
        } else if (type4.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).a(type)) {
            return true;
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final t55 method(Method method) {
        xz8.l(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new mma(this, method);
    }

    public final TypeToken<T> rejectTypeVariables() {
        new hma(this, 1).z(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        type.getClass();
        return of(getInvariantTypeResolver().b(type));
    }

    public String toString() {
        Type type = this.runtimeType;
        ri5 ri5Var = c.a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final TypeToken<T> unwrap() {
        if (!isWrapper()) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        Map map = r68.a;
        cls.getClass();
        Class cls2 = (Class) r68.b.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public final <X> TypeToken<T> where(yla ylaVar, TypeToken<X> typeToken) {
        new ph6(24);
        throw null;
    }

    public final TypeToken<T> wrap() {
        if (!isPrimitive()) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        Map map = r68.a;
        cls.getClass();
        Class cls2 = (Class) r68.a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public Object writeReplace() {
        return of(new a().b(this.runtimeType));
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    public final <X> TypeToken<T> where(yla ylaVar, Class<X> cls) {
        return where(ylaVar, of((Class) cls));
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        public transient ImmutableSet a;

        public ClassSet(mma mmaVar) {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, defpackage.jy3, defpackage.tx3, defpackage.ey3
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet immutableSet = this.a;
            if (immutableSet != null) {
                return immutableSet;
            }
            ft3 ft3VarB = ft3.b(new qma(sma.a).b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) ft3VarB.a.or(ft3VarB);
            iterable.getClass();
            typeFilter.getClass();
            ft3 ft3VarB2 = ft3.b(new vg5(iterable, typeFilter, 0));
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Iterable) ft3VarB2.a.or(ft3VarB2));
            this.a = immutableSetCopyOf;
            return immutableSetCopyOf;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) new qma(sma.b).b(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        public final transient TypeSet a;
        public transient ImmutableSet b;

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.a = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, defpackage.jy3, defpackage.tx3, defpackage.ey3
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet immutableSet = this.b;
            if (immutableSet != null) {
                return immutableSet;
            }
            ft3 ft3VarB = ft3.b(this.a);
            TypeFilter typeFilter = TypeFilter.INTERFACE_ONLY;
            Iterable iterable = (Iterable) ft3VarB.a.or(ft3VarB);
            iterable.getClass();
            typeFilter.getClass();
            ft3 ft3VarB2 = ft3.b(new vg5(iterable, typeFilter, 0));
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Iterable) ft3VarB2.a.or(ft3VarB2));
            this.b = immutableSetCopyOf;
            return immutableSetCopyOf;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            ft3 ft3VarB = ft3.b(sma.b.b(TypeToken.this.getRawTypes()));
            n82 n82Var = new n82(4);
            Iterable iterable = (Iterable) ft3VarB.a.or(ft3VarB);
            iterable.getClass();
            ft3 ft3VarB2 = ft3.b(new vg5(iterable, n82Var, 0));
            return ImmutableSet.copyOf((Iterable) ft3VarB2.a.or(ft3VarB2));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        xz8.u(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    private TypeToken(Type type) {
        type.getClass();
        this.runtimeType = type;
    }

    public /* synthetic */ TypeToken(Type type, mma mmaVar) {
        this(type);
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }
}
