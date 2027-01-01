package io.bidmachine.analytics.internal.I;

import defpackage.iy;
import defpackage.nz;
import defpackage.oz;
import defpackage.pn3;
import defpackage.px8;
import defpackage.y02;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final a e = new a(null);
    private final e a;
    private final int b;
    private final int c;
    private final int d;

    public /* synthetic */ c(e eVar, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? new e() : eVar, (i5 & 2) != 0 ? 10 : i2, (i5 & 4) != 0 ? 1000 : i3, (i5 & 8) != 0 ? 32 : i4);
    }

    public final List a(Object obj, String str, Function1 function1) {
        Object objH;
        Object obj2;
        String string;
        if (obj == null) {
            return EmptyList.INSTANCE;
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList arrayList = new ArrayList();
        iy iyVar = new iy();
        int i2 = 0;
        iyVar.addLast(new Triple(obj, 0, ""));
        identityHashMap.put(obj, Boolean.TRUE);
        while (!iyVar.isEmpty() && arrayList.size() < this.c) {
            try {
                px8 px8Var = Result.Companion;
                Triple triple = (Triple) iyVar.removeFirst();
                Object objComponent1 = triple.component1();
                int iIntValue = ((Number) triple.component2()).intValue();
                String str2 = (String) triple.component3();
                try {
                    if (((Boolean) function1.invoke(objComponent1)).booleanValue()) {
                        arrayList.add(new Pair(objComponent1, str2));
                    }
                    if (iIntValue < this.b) {
                        String str3 = null;
                        if (objComponent1 instanceof Map) {
                            for (Object obj3 : kotlin.sequences.a.n(kotlin.sequences.a.f(kotlin.sequences.a.m(CollectionsKt.F(((Map) objComponent1).values()), this.d)))) {
                                if (!a(obj3) && identityHashMap.put(obj3, Boolean.TRUE) == null) {
                                    iyVar.addLast(new Triple(obj3, Integer.valueOf(iIntValue + 1), null));
                                }
                            }
                        } else if (objComponent1 instanceof Iterable) {
                            for (Object obj4 : kotlin.sequences.a.n(kotlin.sequences.a.f(kotlin.sequences.a.m(new nz((Iterable) objComponent1, 1), this.d)))) {
                                if (!a(obj4) && identityHashMap.put(obj4, Boolean.TRUE) == null) {
                                    iyVar.addLast(new Triple(obj4, Integer.valueOf(iIntValue + 1), null));
                                }
                            }
                        } else if (objComponent1 instanceof Object[]) {
                            pn3 pn3Var = new pn3(kotlin.sequences.a.f(kotlin.sequences.a.m(oz.r((Object[]) objComponent1), this.d)));
                            while (pn3Var.hasNext()) {
                                Object next = pn3Var.next();
                                if (!a(next) && identityHashMap.put(next, Boolean.TRUE) == null) {
                                    iyVar.addLast(new Triple(next, Integer.valueOf(iIntValue + 1), null));
                                }
                            }
                        } else {
                            Field[] fieldArrB = this.a.b(objComponent1.getClass());
                            int length = fieldArrB.length;
                            int i3 = i2;
                            while (i3 < length) {
                                Field field = fieldArrB[i3];
                                try {
                                    obj2 = field.get(objComponent1);
                                } catch (Throwable unused) {
                                    obj2 = str3;
                                }
                                if (obj2 != null && !a(obj2) && identityHashMap.put(obj2, Boolean.TRUE) == null) {
                                    if (str2 == null) {
                                        string = str3;
                                    } else {
                                        if (str2.equals("")) {
                                            string = field.getName();
                                        } else {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str2);
                                            sb.append(str);
                                            sb.append(field.getName());
                                            string = sb.toString();
                                        }
                                        iyVar.addLast(new Triple(obj2, Integer.valueOf(iIntValue + 1), string));
                                    }
                                    iyVar.addLast(new Triple(obj2, Integer.valueOf(iIntValue + 1), string));
                                }
                                i3++;
                                str2 = str2;
                                str3 = null;
                            }
                        }
                    }
                    try {
                        objH = Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        th = th;
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            Result.m809exceptionOrNullimpl(objH);
            i2 = 0;
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(e eVar, int i2, int i3, int i4) {
        this.a = eVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Object obj) {
        String name = obj.getClass().getName();
        return kotlin.text.d.y(name, "java.lang.", false) || kotlin.text.d.y(name, "kotlin.", false);
    }
}
