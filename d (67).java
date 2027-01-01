package androidx.compose.ui.text;

import defpackage.aaa;
import defpackage.cba;
import defpackage.cd1;
import defpackage.dba;
import defpackage.ee6;
import defpackage.i9a;
import defpackage.j1b;
import defpackage.jpa;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.l2c;
import defpackage.lu0;
import defpackage.m9a;
import defpackage.mv3;
import defpackage.ov3;
import defpackage.ox5;
import defpackage.pv3;
import defpackage.qx5;
import defpackage.ro;
import defpackage.saa;
import defpackage.sk7;
import defpackage.so;
import defpackage.t59;
import defpackage.u59;
import defpackage.ug9;
import defpackage.vc7;
import defpackage.vh0;
import defpackage.wq9;
import defpackage.z8a;
import defpackage.z9a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final ee6 a;
    public static final ee6 b;
    public static final ee6 c;
    public static final ee6 d;
    public static final ee6 e;
    public static final ee6 f;
    public static final ee6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ee6 f167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ee6 f168i;
    public static final ee6 j;
    public static final ee6 k;
    public static final ee6 l;
    public static final ee6 m;
    public static final ee6 n;
    public static final ee6 o;
    public static final ee6 p;
    public static final ee6 q;
    public static final ee6 r;

    static {
        SaversKt$AnnotatedStringSaver$1 saversKt$AnnotatedStringSaver$1 = new Function2<u59, so, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull so soVar) {
                u59Var.getClass();
                soVar.getClass();
                String str = soVar.a;
                ee6 ee6Var = d.a;
                List list = soVar.b;
                ee6 ee6Var2 = d.b;
                return cd1.e(str, d.a(list, ee6Var2, u59Var), d.a(soVar.c, ee6Var2, u59Var), d.a(soVar.d, ee6Var2, u59Var));
            }
        };
        SaversKt$AnnotatedStringSaver$2 saversKt$AnnotatedStringSaver$2 = new Function1<Object, so>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final so invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                List list2 = null;
                String str = obj2 != null ? (String) obj2 : null;
                str.getClass();
                Object obj3 = list.get(1);
                ee6 ee6Var = d.b;
                Boolean bool = Boolean.FALSE;
                List list3 = (Intrinsics.b(obj3, bool) || obj3 == null) ? null : (List) ((Function1) ee6Var.c).invoke(obj3);
                list3.getClass();
                Object obj4 = list.get(2);
                List list4 = (Intrinsics.b(obj4, bool) || obj4 == null) ? null : (List) ((Function1) ee6Var.c).invoke(obj4);
                list4.getClass();
                Object obj5 = list.get(3);
                if (!Intrinsics.b(obj5, bool) && obj5 != null) {
                    list2 = (List) ((Function1) ee6Var.c).invoke(obj5);
                }
                list2.getClass();
                return new so(str, list3, list4, list2);
            }
        };
        ee6 ee6Var = androidx.compose.runtime.saveable.d.a;
        a = new ee6(18, saversKt$AnnotatedStringSaver$1, saversKt$AnnotatedStringSaver$2);
        b = new ee6(18, new Function2<u59, List<? extends ro>, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull List<? extends ro> list) {
                u59Var.getClass();
                list.getClass();
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(d.a(list.get(i2), d.c, u59Var));
                }
                return arrayList;
            }
        }, new Function1<Object, List<? extends ro>>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<ro> invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj2 = list.get(i2);
                    ee6 ee6Var2 = d.c;
                    ro roVar = null;
                    if (!Intrinsics.b(obj2, Boolean.FALSE) && obj2 != null) {
                        roVar = (ro) ((Function1) ee6Var2.c).invoke(obj2);
                    }
                    roVar.getClass();
                    arrayList.add(roVar);
                }
                return arrayList;
            }
        });
        c = new ee6(18, new Function2<u59, ro, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull ro roVar) {
                AnnotationType annotationType;
                u59Var.getClass();
                roVar.getClass();
                Object objA = roVar.a;
                if (objA instanceof sk7) {
                    annotationType = AnnotationType.Paragraph;
                } else if (objA instanceof wq9) {
                    annotationType = AnnotationType.Span;
                } else {
                    annotationType = objA instanceof j1b ? AnnotationType.VerbatimTts : AnnotationType.String;
                }
                int i2 = b.$EnumSwitchMapping$0[annotationType.ordinal()];
                if (i2 == 1) {
                    objA = d.a((sk7) objA, d.e, u59Var);
                } else if (i2 == 2) {
                    objA = d.a((wq9) objA, d.f, u59Var);
                } else if (i2 == 3) {
                    objA = d.a((j1b) objA, d.d, u59Var);
                } else {
                    if (i2 != 4) {
                        l2c.g();
                        return null;
                    }
                    ee6 ee6Var2 = d.a;
                }
                return cd1.e(annotationType, objA, Integer.valueOf(roVar.b), Integer.valueOf(roVar.c), roVar.d);
            }
        }, new Function1<Object, ro>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final ro invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = null;
                AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
                annotationType.getClass();
                Object obj4 = list.get(2);
                Integer num = obj4 != null ? (Integer) obj4 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj5 = list.get(3);
                Integer num2 = obj5 != null ? (Integer) obj5 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj6 = list.get(4);
                String str = obj6 != null ? (String) obj6 : null;
                str.getClass();
                int i2 = c.$EnumSwitchMapping$0[annotationType.ordinal()];
                if (i2 == 1) {
                    Object obj7 = list.get(1);
                    ee6 ee6Var2 = d.e;
                    if (!Intrinsics.b(obj7, Boolean.FALSE) && obj7 != null) {
                        obj3 = (sk7) ((Function1) ee6Var2.c).invoke(obj7);
                    }
                    obj3.getClass();
                    return new ro(str, iIntValue, iIntValue2, obj3);
                }
                if (i2 == 2) {
                    Object obj8 = list.get(1);
                    ee6 ee6Var3 = d.f;
                    if (!Intrinsics.b(obj8, Boolean.FALSE) && obj8 != null) {
                        obj3 = (wq9) ((Function1) ee6Var3.c).invoke(obj8);
                    }
                    obj3.getClass();
                    return new ro(str, iIntValue, iIntValue2, obj3);
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        l2c.g();
                        return null;
                    }
                    Object obj9 = list.get(1);
                    obj3 = obj9 != null ? (String) obj9 : null;
                    obj3.getClass();
                    return new ro(str, iIntValue, iIntValue2, obj3);
                }
                Object obj10 = list.get(1);
                ee6 ee6Var4 = d.d;
                if (!Intrinsics.b(obj10, Boolean.FALSE) && obj10 != null) {
                    obj3 = (j1b) ((Function1) ee6Var4.c).invoke(obj10);
                }
                obj3.getClass();
                return new ro(str, iIntValue, iIntValue2, obj3);
            }
        });
        d = new ee6(18, new Function2<u59, j1b, Object>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull j1b j1bVar) {
                u59Var.getClass();
                j1bVar.getClass();
                String str = j1bVar.a;
                ee6 ee6Var2 = d.a;
                return str;
            }
        }, new Function1<Object, j1b>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final j1b invoke(@NotNull Object obj) {
                obj.getClass();
                return new j1b((String) obj);
            }
        });
        e = new ee6(18, new Function2<u59, sk7, Object>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull sk7 sk7Var) {
                u59Var.getClass();
                sk7Var.getClass();
                z8a z8aVar = sk7Var.a;
                ee6 ee6Var2 = d.a;
                m9a m9aVar = sk7Var.b;
                Object objA = d.a(new cba(sk7Var.c), d.o, u59Var);
                aaa aaaVar = sk7Var.d;
                aaa aaaVar2 = aaa.c;
                return cd1.e(z8aVar, m9aVar, objA, d.a(aaaVar, d.f168i, u59Var));
            }
        }, new Function1<Object, sk7>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final sk7 invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                aaa aaaVar = null;
                z8a z8aVar = obj2 != null ? (z8a) obj2 : null;
                Object obj3 = list.get(1);
                m9a m9aVar = obj3 != null ? (m9a) obj3 : null;
                Object obj4 = list.get(2);
                dba[] dbaVarArr = cba.b;
                ee6 ee6Var2 = d.o;
                Boolean bool = Boolean.FALSE;
                cba cbaVar = (Intrinsics.b(obj4, bool) || obj4 == null) ? null : (cba) ((Function1) ee6Var2.c).invoke(obj4);
                cbaVar.getClass();
                long j2 = cbaVar.a;
                Object obj5 = list.get(3);
                aaa aaaVar2 = aaa.c;
                ee6 ee6Var3 = d.f168i;
                if (!Intrinsics.b(obj5, bool) && obj5 != null) {
                    aaaVar = (aaa) ((Function1) ee6Var3.c).invoke(obj5);
                }
                return new sk7(z8aVar, m9aVar, j2, aaaVar, null);
            }
        });
        f = new ee6(18, new Function2<u59, wq9, Object>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull wq9 wq9Var) {
                u59Var.getClass();
                wq9Var.getClass();
                kd1 kd1Var = new kd1(wq9Var.a.a());
                ee6 ee6Var2 = d.n;
                Object objA = d.a(kd1Var, ee6Var2, u59Var);
                cba cbaVar = new cba(wq9Var.b);
                ee6 ee6Var3 = d.o;
                Object objA2 = d.a(cbaVar, ee6Var3, u59Var);
                pv3 pv3Var = wq9Var.c;
                pv3 pv3Var2 = pv3.b;
                Object objA3 = d.a(pv3Var, d.j, u59Var);
                mv3 mv3Var = wq9Var.d;
                ov3 ov3Var = wq9Var.e;
                String str = wq9Var.g;
                Object objA4 = d.a(new cba(wq9Var.f4514h), ee6Var3, u59Var);
                Object objA5 = d.a(wq9Var.f4515i, d.k, u59Var);
                Object objA6 = d.a(wq9Var.j, d.f167h, u59Var);
                Object objA7 = d.a(wq9Var.k, d.q, u59Var);
                Object objA8 = d.a(new kd1(wq9Var.l), ee6Var2, u59Var);
                Object objA9 = d.a(wq9Var.m, d.g, u59Var);
                ug9 ug9Var = wq9Var.n;
                ug9 ug9Var2 = ug9.d;
                return cd1.e(objA, objA2, objA3, mv3Var, ov3Var, -1, str, objA4, objA5, objA6, objA7, objA8, objA9, d.a(ug9Var, d.m, u59Var));
            }
        }, new Function1<Object, wq9>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final wq9 invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i2 = kd1.j;
                ee6 ee6Var2 = d.n;
                Boolean bool = Boolean.FALSE;
                kd1 kd1Var = (Intrinsics.b(obj2, bool) || obj2 == null) ? null : (kd1) ((Function1) ee6Var2.c).invoke(obj2);
                kd1Var.getClass();
                long j2 = kd1Var.a;
                Object obj3 = list.get(1);
                dba[] dbaVarArr = cba.b;
                ee6 ee6Var3 = d.o;
                cba cbaVar = (Intrinsics.b(obj3, bool) || obj3 == null) ? null : (cba) ((Function1) ee6Var3.c).invoke(obj3);
                cbaVar.getClass();
                long j3 = cbaVar.a;
                Object obj4 = list.get(2);
                pv3 pv3Var = pv3.b;
                pv3 pv3Var2 = (Intrinsics.b(obj4, bool) || obj4 == null) ? null : (pv3) ((Function1) d.j.c).invoke(obj4);
                Object obj5 = list.get(3);
                mv3 mv3Var = obj5 != null ? (mv3) obj5 : null;
                Object obj6 = list.get(4);
                ov3 ov3Var = obj6 != null ? (ov3) obj6 : null;
                Object obj7 = list.get(6);
                String str = obj7 != null ? (String) obj7 : null;
                Object obj8 = list.get(7);
                cba cbaVar2 = (Intrinsics.b(obj8, bool) || obj8 == null) ? null : (cba) ((Function1) ee6Var3.c).invoke(obj8);
                cbaVar2.getClass();
                long j4 = cbaVar2.a;
                Object obj9 = list.get(8);
                vh0 vh0Var = (Intrinsics.b(obj9, bool) || obj9 == null) ? null : (vh0) ((Function1) d.k.c).invoke(obj9);
                Object obj10 = list.get(9);
                z9a z9aVar = (Intrinsics.b(obj10, bool) || obj10 == null) ? null : (z9a) ((Function1) d.f167h.c).invoke(obj10);
                Object obj11 = list.get(10);
                z9a z9aVar2 = z9aVar;
                qx5 qx5Var = (Intrinsics.b(obj11, bool) || obj11 == null) ? null : (qx5) ((Function1) d.q.c).invoke(obj11);
                Object obj12 = list.get(11);
                kd1 kd1Var2 = (Intrinsics.b(obj12, bool) || obj12 == null) ? null : (kd1) ((Function1) ee6Var2.c).invoke(obj12);
                kd1Var2.getClass();
                qx5 qx5Var2 = qx5Var;
                pv3 pv3Var3 = pv3Var2;
                long j5 = kd1Var2.a;
                Object obj13 = list.get(12);
                i9a i9aVar = (Intrinsics.b(obj13, bool) || obj13 == null) ? null : (i9a) ((Function1) d.g.c).invoke(obj13);
                Object obj14 = list.get(13);
                ug9 ug9Var = ug9.d;
                return new wq9(j2, j3, pv3Var3, mv3Var, ov3Var, null, str, j4, vh0Var, z9aVar2, qx5Var2, j5, i9aVar, (Intrinsics.b(obj14, bool) || obj14 == null) ? null : (ug9) ((Function1) d.m.c).invoke(obj14), 32);
            }
        });
        g = new ee6(18, new Function2<u59, i9a, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull i9a i9aVar) {
                u59Var.getClass();
                i9aVar.getClass();
                return Integer.valueOf(i9aVar.a);
            }
        }, new Function1<Object, i9a>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final i9a invoke(@NotNull Object obj) {
                obj.getClass();
                return new i9a(((Integer) obj).intValue());
            }
        });
        f167h = new ee6(18, new Function2<u59, z9a, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull z9a z9aVar) {
                u59Var.getClass();
                z9aVar.getClass();
                return cd1.e(Float.valueOf(z9aVar.a), Float.valueOf(z9aVar.b));
            }
        }, new Function1<Object, z9a>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final z9a invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                return new z9a(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
            }
        });
        f168i = new ee6(18, new Function2<u59, aaa, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull aaa aaaVar) {
                u59Var.getClass();
                aaaVar.getClass();
                cba cbaVar = new cba(aaaVar.a);
                ee6 ee6Var2 = d.o;
                return cd1.e(d.a(cbaVar, ee6Var2, u59Var), d.a(new cba(aaaVar.b), ee6Var2, u59Var));
            }
        }, new Function1<Object, aaa>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final aaa invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                dba[] dbaVarArr = cba.b;
                ee6 ee6Var2 = d.o;
                Boolean bool = Boolean.FALSE;
                cba cbaVar = null;
                cba cbaVar2 = (Intrinsics.b(obj2, bool) || obj2 == null) ? null : (cba) ((Function1) ee6Var2.c).invoke(obj2);
                cbaVar2.getClass();
                long j2 = cbaVar2.a;
                Object obj3 = list.get(1);
                if (!Intrinsics.b(obj3, bool) && obj3 != null) {
                    cbaVar = (cba) ((Function1) ee6Var2.c).invoke(obj3);
                }
                cbaVar.getClass();
                return new aaa(j2, cbaVar.a);
            }
        });
        j = new ee6(18, new Function2<u59, pv3, Object>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull pv3 pv3Var) {
                u59Var.getClass();
                pv3Var.getClass();
                return Integer.valueOf(pv3Var.a);
            }
        }, new Function1<Object, pv3>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final pv3 invoke(@NotNull Object obj) {
                obj.getClass();
                return new pv3(((Integer) obj).intValue());
            }
        });
        k = new ee6(18, new Function2<u59, vh0, Object>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m101invoke8a2Sb4w((u59) obj, ((vh0) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-8a2Sb4w, reason: not valid java name */
            public final Object m101invoke8a2Sb4w(@NotNull u59 u59Var, float f2) {
                u59Var.getClass();
                return Float.valueOf(f2);
            }
        }, new Function1<Object, vh0>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: invoke-jTk7eUs, reason: not valid java name and merged with bridge method [inline-methods] */
            public final vh0 invoke(@NotNull Object obj) {
                obj.getClass();
                return new vh0(((Float) obj).floatValue());
            }
        });
        l = new ee6(18, new Function2<u59, saa, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m107invokeFDrldGo((u59) obj, ((saa) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-FDrldGo, reason: not valid java name */
            public final Object m107invokeFDrldGo(@NotNull u59 u59Var, long j2) {
                u59Var.getClass();
                int i2 = saa.c;
                Integer numValueOf = Integer.valueOf((int) (j2 >> 32));
                ee6 ee6Var2 = d.a;
                return cd1.e(numValueOf, Integer.valueOf((int) (j2 & 4294967295L)));
            }
        }, new Function1<Object, saa>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: invoke-VqIyPBM, reason: not valid java name and merged with bridge method [inline-methods] */
            public final saa invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Integer num = obj2 != null ? (Integer) obj2 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj3 = list.get(1);
                Integer num2 = obj3 != null ? (Integer) obj3 : null;
                num2.getClass();
                return new saa(lu0.d(iIntValue, num2.intValue()));
            }
        });
        m = new ee6(18, new Function2<u59, ug9, Object>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull ug9 ug9Var) {
                u59Var.getClass();
                ug9Var.getClass();
                return cd1.e(d.a(new kd1(ug9Var.a), d.n, u59Var), d.a(new vc7(ug9Var.b), d.p, u59Var), Float.valueOf(ug9Var.c));
            }
        }, new Function1<Object, ug9>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final ug9 invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i2 = kd1.j;
                ee6 ee6Var2 = d.n;
                Boolean bool = Boolean.FALSE;
                kd1 kd1Var = (Intrinsics.b(obj2, bool) || obj2 == null) ? null : (kd1) ((Function1) ee6Var2.c).invoke(obj2);
                kd1Var.getClass();
                long j2 = kd1Var.a;
                Object obj3 = list.get(1);
                int i3 = vc7.e;
                vc7 vc7Var = (Intrinsics.b(obj3, bool) || obj3 == null) ? null : (vc7) ((Function1) d.p.c).invoke(obj3);
                vc7Var.getClass();
                long j3 = vc7Var.a;
                Object obj4 = list.get(2);
                Float f2 = obj4 != null ? (Float) obj4 : null;
                f2.getClass();
                return new ug9(j2, j3, f2.floatValue());
            }
        });
        n = new ee6(18, new Function2<u59, kd1, Object>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m103invoke4WTKRHQ((u59) obj, ((kd1) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-4WTKRHQ, reason: not valid java name */
            public final Object m103invoke4WTKRHQ(@NotNull u59 u59Var, long j2) {
                u59Var.getClass();
                return new jpa(j2);
            }
        }, new Function1<Object, kd1>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: invoke-ijrfgN4, reason: not valid java name and merged with bridge method [inline-methods] */
            public final kd1 invoke(@NotNull Object obj) {
                obj.getClass();
                return new kd1(((jpa) obj).a);
            }
        });
        o = new ee6(18, new Function2<u59, cba, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m109invokempE4wyQ((u59) obj, ((cba) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-mpE4wyQ, reason: not valid java name */
            public final Object m109invokempE4wyQ(@NotNull u59 u59Var, long j2) {
                u59Var.getClass();
                Float fValueOf = Float.valueOf(cba.c(j2));
                ee6 ee6Var2 = d.a;
                return cd1.e(fValueOf, new dba(cba.b(j2)));
            }
        }, new Function1<Object, cba>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: invoke-XNhUCwk, reason: not valid java name and merged with bridge method [inline-methods] */
            public final cba invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f2 = obj2 != null ? (Float) obj2 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj3 = list.get(1);
                dba dbaVar = obj3 != null ? (dba) obj3 : null;
                dbaVar.getClass();
                return new cba(ju1.I(dbaVar.a, fFloatValue));
            }
        });
        p = new ee6(18, new Function2<u59, vc7, Object>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m105invokeUv8p0NA((u59) obj, ((vc7) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final Object m105invokeUv8p0NA(@NotNull u59 u59Var, long j2) {
                u59Var.getClass();
                int i2 = vc7.e;
                if (vc7.a(j2, vc7.d)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(vc7.b(j2));
                ee6 ee6Var2 = d.a;
                return cd1.e(fValueOf, Float.valueOf(vc7.c(j2)));
            }
        }, new Function1<Object, vc7>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: invoke-x-9fifI, reason: not valid java name and merged with bridge method [inline-methods] */
            public final vc7 invoke(@NotNull Object obj) {
                obj.getClass();
                if (Intrinsics.b(obj, Boolean.FALSE)) {
                    int i2 = vc7.e;
                    return new vc7(vc7.d);
                }
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f2 = obj2 != null ? (Float) obj2 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj3 = list.get(1);
                Float f3 = obj3 != null ? (Float) obj3 : null;
                f3.getClass();
                return new vc7(lu0.c(fFloatValue, f3.floatValue()));
            }
        });
        q = new ee6(18, new Function2<u59, qx5, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull qx5 qx5Var) {
                u59Var.getClass();
                qx5Var.getClass();
                ArrayList arrayList = qx5Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList2.add(d.a((ox5) arrayList.get(i2), d.r, u59Var));
                }
                return arrayList2;
            }
        }, new Function1<Object, qx5>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final qx5 invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj2 = list.get(i2);
                    ee6 ee6Var2 = d.r;
                    ox5 ox5Var = null;
                    if (!Intrinsics.b(obj2, Boolean.FALSE) && obj2 != null) {
                        ox5Var = (ox5) ((Function1) ee6Var2.c).invoke(obj2);
                    }
                    ox5Var.getClass();
                    arrayList.add(ox5Var);
                }
                return new qx5(arrayList);
            }
        });
        r = new ee6(18, new Function2<u59, ox5, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull ox5 ox5Var) {
                u59Var.getClass();
                ox5Var.getClass();
                return ox5Var.a();
            }
        }, new Function1<Object, ox5>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final ox5 invoke(@NotNull Object obj) {
                obj.getClass();
                return new ox5((String) obj);
            }
        });
    }

    public static final Object a(Object obj, t59 t59Var, u59 u59Var) {
        Object objInvoke;
        t59Var.getClass();
        u59Var.getClass();
        return (obj == null || (objInvoke = ((Function2) ((ee6) t59Var).b).invoke(u59Var, obj)) == null) ? Boolean.FALSE : objInvoke;
    }
}
