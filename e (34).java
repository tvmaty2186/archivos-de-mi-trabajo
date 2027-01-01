package io.bidmachine.analytics.internal.I;

import defpackage.aq3;
import defpackage.cja;
import defpackage.dd1;
import defpackage.it8;
import defpackage.jl5;
import defpackage.js1;
import defpackage.jx2;
import defpackage.oz;
import defpackage.px8;
import defpackage.qn3;
import defpackage.tb9;
import defpackage.v10;
import defpackage.y02;
import defpackage.zr5;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e {
    private final ConcurrentHashMap a = new ConcurrentHashMap();
    private final ConcurrentHashMap b = new ConcurrentHashMap();
    private final ConcurrentHashMap c = new ConcurrentHashMap();
    private final ConcurrentHashMap d = new ConcurrentHashMap();
    private final ConcurrentHashMap e = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        private final Class a;
        private final String b;
        private final boolean c;

        public a(Class cls, String str, boolean z) {
            this.a = cls;
            this.b = str;
            this.c = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.b(this.a, aVar.a) && Intrinsics.b(this.b, aVar.b) && this.c == aVar.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            int iD = y02.d(this.a.hashCode() * 31, 31, this.b);
            boolean z = this.c;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return iD + r3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FieldKey(owner=");
            sb.append(this.a);
            sb.append(", name=");
            sb.append(this.b);
            sb.append(", isStatic=");
            return v10.k(sb, this.c, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private final Class a;
        private final String b;
        private final List c;

        public b(Class cls, String str, List list) {
            this.a = cls;
            this.b = str;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.b(this.a, bVar.a) && Intrinsics.b(this.b, bVar.b) && Intrinsics.b(this.c, bVar.c);
        }

        public int hashCode() {
            return this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MethodKey(owner=");
            sb.append(this.a);
            sb.append(", name=");
            sb.append(this.b);
            sb.append(", parameterTypes=");
            return jl5.k(sb, this.c, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c {
        public static final c a = new c();

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function1 {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            Sequence sequenceR = oz.r(new Class[]{cls});
            Sequence sequenceA = e.this.a(cls);
            sequenceR.getClass();
            sequenceA.getClass();
            Sequence sequenceR2 = oz.r(new Sequence[]{sequenceR, sequenceA});
            sequenceR2.getClass();
            it8 it8Var = new it8(11);
            if (!(sequenceR2 instanceof cja)) {
                return new aq3(sequenceR2, new it8(12), it8Var);
            }
            cja cjaVar = (cja) sequenceR2;
            return new aq3(cjaVar.a, cjaVar.b, it8Var);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.I.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0422e extends Lambda implements Function1 {
        public static final C0422e a = new C0422e();

        public C0422e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke(Class cls) {
            return cls.getSuperclass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function1 {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class cls) {
            return Boolean.valueOf(!Intrinsics.b(cls, Object.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function1 {
        public static final g a = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            return oz.r(cls.getDeclaredFields());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends Lambda implements Function1 {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Field field) {
            return Boolean.valueOf(!Modifier.isStatic(field.getModifiers()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class i extends Lambda implements Function1 {
        public static final i a = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Field field) {
            return Boolean.valueOf((field.getType().isPrimitive() || field.getType().isEnum() || Intrinsics.b(field.getType(), String.class)) ? false : true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class j extends Lambda implements Function1 {
        public j() {
            super(1);
        }

        public final void a(Field field) {
            try {
                px8 px8Var = Result.Companion;
                field.setAccessible(true);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Field) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class k extends Lambda implements Function1 {
        public static final k a = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke(Class cls) {
            return cls.getSuperclass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class l extends Lambda implements Function1 {
        public static final l a = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class cls) {
            return Boolean.valueOf(!Intrinsics.b(cls, Object.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class m extends Lambda implements Function1 {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            return e.this.a(cls);
        }
    }

    public final Object a(Object obj, String str, List list) {
        Class cls = obj.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Class) ((Pair) it.next()).getFirst());
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Pair) it2.next()).getSecond());
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        Method methodB = b(cls, str, arrayList);
        if (methodB == null) {
            return null;
        }
        try {
            return methodB.invoke(obj, Arrays.copyOf(array, array.length));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Field[] b(Class cls) {
        Object objH;
        ConcurrentHashMap concurrentHashMap = this.c;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            try {
                px8 px8Var = Result.Companion;
                Sequence sequenceD = tb9.d(cls, C0422e.a);
                f fVar = f.a;
                sequenceD.getClass();
                fVar.getClass();
                aq3 aq3VarH = kotlin.sequences.a.h(new jx2(sequenceD, fVar), g.a);
                h hVar = h.a;
                hVar.getClass();
                qn3 qn3Var = new qn3(aq3VarH, true, hVar);
                i iVar = i.a;
                iVar.getClass();
                objH = Result.m806constructorimpl((Field[]) kotlin.sequences.a.n(kotlin.sequences.a.j(new qn3(qn3Var, true, iVar), new zr5(2, new j()))).toArray(new Field[0]));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Field[] fieldArr = new Field[0];
            if (Result.m812isFailureimpl(objH)) {
                objH = fieldArr;
            }
            obj = (Field[]) objH;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        return (Field[]) obj;
    }

    public final Set c(Class cls) {
        Object objH;
        ConcurrentHashMap concurrentHashMap = this.e;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            try {
                px8 px8Var = Result.Companion;
                Sequence sequenceD = tb9.d(cls, k.a);
                l lVar = l.a;
                sequenceD.getClass();
                lVar.getClass();
                objH = Result.m806constructorimpl(kotlin.sequences.a.o(kotlin.sequences.a.h(new jx2(sequenceD, lVar), new m())));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            EmptySet emptySet = EmptySet.INSTANCE;
            if (Result.m812isFailureimpl(objH)) {
                objH = emptySet;
            }
            obj = (Set) objH;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        return (Set) obj;
    }

    private final Method c(Class cls, String str, List list) {
        Method method;
        Method declaredMethod;
        Class[] clsArr = (Class[]) list.toArray(new Class[0]);
        try {
            method = cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (Throwable unused) {
            method = null;
        }
        if (method != null) {
            return method;
        }
        while (cls != null && !cls.equals(Object.class)) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (Throwable unused2) {
                declaredMethod = null;
            }
            if (declaredMethod != null) {
                try {
                    px8 px8Var = Result.Companion;
                    declaredMethod.setAccessible(true);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
                return declaredMethod;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static Object a(e eVar, Class cls, String str, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            list = EmptyList.INSTANCE;
        }
        return eVar.a(cls, str, list);
    }

    public static Object a(e eVar, Object obj, String str, List list, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            list = EmptyList.INSTANCE;
        }
        return eVar.a(obj, str, list);
    }

    public final Class a(String str) {
        ConcurrentHashMap concurrentHashMap = this.a;
        Object cls = concurrentHashMap.get(str);
        if (cls == null) {
            try {
                cls = Class.forName(str);
            } catch (Throwable unused) {
                cls = null;
            }
            if (cls == null) {
                cls = c.a;
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, cls);
            if (objPutIfAbsent != null) {
                cls = objPutIfAbsent;
            }
        }
        if (cls instanceof Class) {
            return (Class) cls;
        }
        return null;
    }

    public final Field a(Class cls, String str, boolean z) {
        a aVar = new a(cls, str, z);
        ConcurrentHashMap concurrentHashMap = this.d;
        Object obj = concurrentHashMap.get(aVar);
        if (obj == null) {
            Object objB = b(cls, str, z);
            if (objB == null) {
                objB = c.a;
            }
            obj = objB;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        if (obj instanceof Field) {
            return (Field) obj;
        }
        return null;
    }

    public final Object a(Class cls, Object obj, String str, boolean z) {
        Field fieldA;
        if ((!z && obj == null) || (fieldA = a(cls, str, z)) == null) {
            return null;
        }
        try {
            return z ? fieldA.get(null) : fieldA.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Sequence a(Class cls) {
        return kotlin.sequences.a.h(oz.r(cls.getInterfaces()), new d());
    }

    public final Object a(Class cls, String str, List list) {
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Class) ((Pair) it.next()).getFirst());
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Pair) it2.next()).getSecond());
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        Method methodB = b(cls, str, arrayList);
        if (methodB == null) {
            return null;
        }
        try {
            return methodB.invoke(null, Arrays.copyOf(array, array.length));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Method b(Class cls, String str, List list) {
        b bVar = new b(cls, str, list);
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(bVar);
        if (obj == null) {
            Object objC = c(cls, str, list);
            if (objC == null) {
                objC = c.a;
            }
            obj = objC;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVar, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        if (obj instanceof Method) {
            return (Method) obj;
        }
        return null;
    }

    private final Field b(Class cls, String str, boolean z) {
        while (true) {
            Field declaredField = null;
            if (cls == null || cls.equals(Object.class)) {
                break;
            }
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (Throwable unused) {
            }
            if (declaredField != null) {
                if (Modifier.isStatic(declaredField.getModifiers()) != z) {
                    cls = cls.getSuperclass();
                } else {
                    try {
                        px8 px8Var = Result.Companion;
                        declaredField.setAccessible(true);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    return declaredField;
                }
            } else {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }
}
