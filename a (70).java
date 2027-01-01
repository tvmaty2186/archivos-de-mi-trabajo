package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import defpackage.dyb;
import defpackage.hya;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.p57;
import defpackage.ppb;
import defpackage.u1c;
import defpackage.uxb;
import defpackage.ws1;
import defpackage.x20;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final uxb a;
    public final ppb b;
    public final p57 c;
    public final CoroutineContext d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum b {
        Horizontal,
        Vertical
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class c {
        public static final c b;
        public static final c c;
        public static final c d;
        public static final c e;
        private static final /* synthetic */ c[] f;
        private final b a;

        static {
            b bVar = b.Horizontal;
            b = new c("Left", 0, bVar);
            b bVar2 = b.Vertical;
            c = new c("Top", 1, bVar2);
            d = new c("Right", 2, bVar);
            e = new c("Bottom", 3, bVar2);
            f = a();
        }

        private c(String str, int i2, b bVar) {
            super(str, i2);
            this.a = bVar;
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{b, c, d, e};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f.clone();
        }

        public final b b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends SuspendLambda implements Function2 {
        Object a;
        boolean b;
        int c;
        private /* synthetic */ Object d;
        final /* synthetic */ Bitmap f;
        final /* synthetic */ Rect g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0475a extends SuspendLambda implements Function2 {
            int a;
            final /* synthetic */ a b;
            final /* synthetic */ c c;
            final /* synthetic */ Rect d;
            final /* synthetic */ int[] e;
            final /* synthetic */ boolean f;
            final /* synthetic */ List g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0475a(a aVar, c cVar, Rect rect, int[] iArr, boolean z, List list, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = cVar;
                this.d = rect;
                this.e = iArr;
                this.f = z;
                this.g = list;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((C0475a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C0475a(this.b, this.c, this.d, this.e, this.f, this.g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return this.b.a(this.c, this.d, this.e, this.f, new IntRange(((Number) this.g.get(0)).intValue(), ((Number) this.g.get(1)).intValue(), 1));
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class b extends SuspendLambda implements Function2 {
            int a;
            final /* synthetic */ a b;
            final /* synthetic */ c c;
            final /* synthetic */ Rect d;
            final /* synthetic */ int[] e;
            final /* synthetic */ boolean f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar, c cVar, Rect rect, int[] iArr, boolean z, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = cVar;
                this.d = rect;
                this.e = iArr;
                this.f = z;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new b(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return this.b.a(this.c, this.d, this.e, this.f, null);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bitmap bitmap, Rect rect, Continuation continuation) {
            super(2, continuation);
            this.f = bitmap;
            this.g = rect;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            e eVar = a.this.new e(this.f, this.g, continuation);
            eVar.d = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00eb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ws1 ws1Var;
            Object objL;
            int[] iArr;
            boolean z;
            Object objL2;
            List list;
            ArrayList arrayListM;
            int iD;
            Rect rect;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z2 = this.b;
                    int[] iArr2 = (int[]) this.a;
                    ws1Var = (ws1) this.d;
                    kotlin.b.b(obj);
                    z = z2;
                    iArr = iArr2;
                    objL = obj;
                } else {
                    if (i2 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list = (List) this.d;
                    kotlin.b.b(obj);
                    objL2 = obj;
                }
                arrayListM = CollectionsKt.M((Iterable) objL2);
                if (arrayListM.size() == 2) {
                    uxb uxbVar = a.this.a;
                    Rect rect2 = this.g;
                    uxbVar.getClass();
                    rect2.getClass();
                    iD = uxbVar.a.d(rect2.width(), rect2.height(), 35);
                    rect = new Rect(((Number) arrayListM.get(0)).intValue(), ((Number) list.get(0)).intValue(), ((Number) arrayListM.get(1)).intValue() + 1, ((Number) list.get(1)).intValue() + 1);
                    if (rect.width() < iD && rect.height() >= iD) {
                        return rect;
                    }
                }
                return null;
            }
            kotlin.b.b(obj);
            ws1Var = (ws1) this.d;
            p57 p57Var = a.this.c;
            Bitmap bitmap = this.f;
            Rect rect3 = this.g;
            p57Var.getClass();
            int[] iArrE = p57.e(bitmap, rect3);
            boolean zHasAlpha = this.f.hasAlpha();
            c[] cVarArr = {c.c, c.e};
            a aVar = a.this;
            Rect rect4 = this.g;
            ArrayList arrayList = new ArrayList(2);
            for (int i3 = 0; i3 < 2; i3++) {
                arrayList.add(ki1.g(ws1Var, aVar.d, null, new b(aVar, cVarArr[i3], rect4, iArrE, zHasAlpha, null), 2));
            }
            this.d = ws1Var;
            this.a = iArrE;
            this.b = zHasAlpha;
            this.c = 1;
            objL = hya.l(arrayList, this);
            if (objL != coroutine_suspended) {
                iArr = iArrE;
                z = zHasAlpha;
            }
            return coroutine_suspended;
            ws1 ws1Var2 = ws1Var;
            ArrayList arrayListM2 = CollectionsKt.M((Iterable) objL);
            if (arrayListM2.size() == 2) {
                c[] cVarArr2 = {c.b, c.d};
                a aVar2 = a.this;
                Rect rect5 = this.g;
                ArrayList arrayList2 = new ArrayList(2);
                for (int i4 = 0; i4 < 2; i4++) {
                    arrayList2.add(ki1.g(ws1Var2, aVar2.d, null, new C0475a(aVar2, cVarArr2[i4], rect5, iArr, z, arrayListM2, null), 2));
                }
                this.d = arrayListM2;
                this.a = null;
                this.c = 2;
                objL2 = hya.l(arrayList2, this);
                if (objL2 != coroutine_suspended) {
                    list = arrayListM2;
                    arrayListM = CollectionsKt.M((Iterable) objL2);
                    if (arrayListM.size() == 2) {
                        uxb uxbVar2 = a.this.a;
                        Rect rect6 = this.g;
                        uxbVar2.getClass();
                        rect6.getClass();
                        iD = uxbVar2.a.d(rect6.width(), rect6.height(), 35);
                        rect = new Rect(((Number) arrayListM.get(0)).intValue(), ((Number) list.get(0)).intValue(), ((Number) arrayListM.get(1)).intValue() + 1, ((Number) list.get(1)).intValue() + 1);
                        if (rect.width() < iD) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            return null;
        }
    }

    public a(CoroutineContext coroutineContext, uxb uxbVar, ppb ppbVar, p57 p57Var) {
        coroutineContext.getClass();
        uxbVar.getClass();
        p57Var.getClass();
        this.a = uxbVar;
        this.b = ppbVar;
        this.c = p57Var;
        this.d = coroutineContext.plus(io.bidmachine.rendering.internal.d.f3246i.a());
    }

    public static Object b(a aVar, Bitmap bitmap, SuspendLambda suspendLambda) {
        return ki1.S(aVar.d, aVar.new e(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), null), suspendLambda);
    }

    public final Integer a(c cVar, Rect rect, int[] iArr, boolean z, IntRange intRange) {
        Pair pair;
        int i2 = dyb.a[cVar.ordinal()];
        if (i2 == 1) {
            pair = new Pair(jg8.j(rect.top, rect.bottom), jg8.j(rect.left, rect.right));
        } else if (i2 == 2) {
            pair = new Pair(jg8.h(rect.bottom - 1, rect.top), jg8.j(rect.left, rect.right));
        } else if (i2 == 3) {
            pair = new Pair(jg8.j(rect.left, rect.right), intRange == null ? jg8.j(rect.top, rect.bottom) : intRange);
        } else {
            if (i2 != 4) {
                l2c.g();
                return null;
            }
            pair = new Pair(jg8.h(rect.right - 1, rect.left), intRange == null ? jg8.j(rect.top, rect.bottom) : intRange);
        }
        kotlin.ranges.a aVar = (kotlin.ranges.a) pair.component1();
        kotlin.ranges.a aVar2 = (kotlin.ranges.a) pair.component2();
        int iWidth = rect.width();
        int i3 = aVar.a;
        int i4 = aVar.b;
        int i5 = aVar.c;
        if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
            while (true) {
                int i6 = aVar2.a;
                int i7 = aVar2.b;
                int i8 = aVar2.c;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        Pair pair2 = cVar.b() == b.Horizontal ? new Pair(Integer.valueOf(i3), Integer.valueOf(i6)) : new Pair(Integer.valueOf(i6), Integer.valueOf(i3));
                        int i9 = iArr[(((Number) pair2.component1()).intValue() - rect.left) + ((((Number) pair2.component2()).intValue() - rect.top) * iWidth)];
                        u1c u1cVar = (u1c) this.b.a;
                        int iIntValue = u1cVar.a.intValue();
                        float fH = x20.H(i9) - x20.H(iIntValue);
                        float fZ = x20.z(i9) - x20.z(iIntValue);
                        float fD = x20.d(i9) - x20.d(iIntValue);
                        if (((float) Math.sqrt((fD * fD) + (fZ * fZ) + (fH * fH))) <= u1cVar.c) {
                            if (i6 == i7) {
                                break;
                            }
                            i6 += i8;
                        } else {
                            return Integer.valueOf(i3);
                        }
                    }
                }
                if (i3 != i4) {
                    i3 += i5;
                }
            }
        }
        return null;
    }
}
