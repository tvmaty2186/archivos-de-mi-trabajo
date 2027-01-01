package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.runtime.saveable.c;
import androidx.compose.ui.node.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h;
import androidx.compose.ui.unit.LayoutDirection;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bm6;
import defpackage.bra;
import defpackage.bx2;
import defpackage.c59;
import defpackage.ck6;
import defpackage.d94;
import defpackage.ds5;
import defpackage.fl1;
import defpackage.hl;
import defpackage.hya;
import defpackage.l2c;
import defpackage.q59;
import defpackage.rm;
import defpackage.sm;
import defpackage.to8;
import defpackage.tq8;
import defpackage.tv;
import defpackage.xe2;
import defpackage.yl1;
import defpackage.za9;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final Function1 a = new Function1<View, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((View) obj);
            return Unit.a;
        }

        public final void invoke(@NotNull View view) {
            view.getClass();
        }
    };

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:64:0x0190  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    public static final void a(final Function1 function1, bm6 bm6Var, Function1 function2, al1 al1Var, final int i2, final int i3) {
        Function1 function3;
        int i4;
        bm6 bm6Var2;
        int i5;
        Function1 function4;
        int i6;
        bm6 bm6Var3;
        final Function1 function5;
        Object objF;
        ck6 ck6Var;
        Object objF2;
        bm6 bm6VarB;
        xe2 xe2Var;
        LayoutDirection layoutDirection;
        final c59 c59Var;
        final String strValueOf;
        Object objF3;
        final tq8 tq8Var;
        ds5 ds5Var;
        q59 q59Var;
        final Function0<e> function0;
        bm6 bm6Var4;
        final bm6 bm6Var5;
        to8 to8VarR;
        function1.getClass();
        d dVar = (d) al1Var;
        dVar.P(-1783766393);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
            function3 = function1;
        } else if ((i2 & 14) == 0) {
            function3 = function1;
            i4 = (dVar.e(function3) ? 4 : 2) | i2;
        } else {
            function3 = function1;
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 112) == 0) {
                bm6Var2 = bm6Var;
                i4 |= dVar.e(bm6Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 896) == 0) {
                    function4 = function2;
                    if (dVar.e(function4)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i4 & 731) == 146 || !dVar.x()) {
                    if (i7 != 0) {
                        bm6Var3 = zl6.a;
                    } else {
                        bm6Var3 = bm6Var2;
                    }
                    if (i5 != 0) {
                        function5 = a;
                    } else {
                        function5 = function4;
                    }
                    final Context context = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
                    dVar.O(-492369756);
                    objF = dVar.F();
                    ck6Var = zk1.a;
                    if (objF == ck6Var) {
                        objF = new sm();
                        dVar.V(objF);
                    }
                    dVar.p(false);
                    sm smVar = (sm) objF;
                    dVar.O(-492369756);
                    objF2 = dVar.F();
                    if (objF2 == ck6Var) {
                        objF2 = new androidx.compose.ui.input.nestedscroll.a();
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    final androidx.compose.ui.input.nestedscroll.a aVar = (androidx.compose.ui.input.nestedscroll.a) objF2;
                    bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar, aVar)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((za9) obj);
                            return Unit.a;
                        }

                        public final void invoke(@NotNull za9 za9Var) {
                            za9Var.getClass();
                        }
                    }));
                    xe2Var = (xe2) dVar.j(h.e);
                    layoutDirection = (LayoutDirection) dVar.j(h.k);
                    final fl1 fl1VarX = tv.X(dVar);
                    c59Var = (c59) dVar.j(c.a);
                    strValueOf = String.valueOf(dVar.P);
                    dVar.O(-492369756);
                    objF3 = dVar.F();
                    if (objF3 == ck6Var) {
                        objF3 = new tq8();
                        dVar.V(objF3);
                    }
                    dVar.p(false);
                    tq8Var = (tq8) objF3;
                    ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                    q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
                    final Function1 function6 = function3;
                    bm6Var4 = bm6Var3;
                    function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final e invoke() {
                            View typedView$ui_release;
                            Context context2 = context;
                            yl1 yl1Var = fl1VarX;
                            androidx.compose.ui.input.nestedscroll.a aVar2 = aVar;
                            context2.getClass();
                            aVar2.getClass();
                            ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context2, yl1Var, aVar2);
                            viewFactoryHolder.updateBlock = b.a;
                            viewFactoryHolder.setFactory(function6);
                            c59 c59Var2 = c59Var;
                            Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                            SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                            if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                                typedView$ui_release.restoreHierarchyState(sparseArray);
                            }
                            tq8Var.a = viewFactoryHolder;
                            return viewFactoryHolder.getLayoutNode();
                        }
                    };
                    dVar.O(1886828752);
                    if (!(dVar.a instanceof bra)) {
                        tv.F();
                        throw null;
                    }
                    dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
                    dVar.q = true;
                    if (dVar.O) {
                        dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final e invoke() {
                                return function0.invoke();
                            }
                        });
                    } else {
                        dVar.Y();
                    }
                    d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                            eVar.getClass();
                            bm6Var6.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (bm6) obj2);
                            return Unit.a;
                        }
                    });
                    d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                            eVar.getClass();
                            xe2Var2.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (xe2) obj2);
                            return Unit.a;
                        }
                    });
                    d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                            eVar.getClass();
                            ds5Var2.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (ds5) obj2);
                            return Unit.a;
                        }
                    });
                    d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                            eVar.getClass();
                            q59Var2.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (q59) obj2);
                            return Unit.a;
                        }
                    });
                    d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function7) {
                            eVar.getClass();
                            function7.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ((ViewFactoryHolder) obj).setUpdateBlock(function7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (Function1<View, Unit>) obj2);
                            return Unit.a;
                        }
                    });
                    d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                        {
                            super(2);
                        }

                        public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                            eVar.getClass();
                            layoutDirection2.getClass();
                            Object obj = tq8Var.a;
                            obj.getClass();
                            ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                            int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                            int i9 = 1;
                            if (i8 == 1) {
                                i9 = 0;
                            } else if (i8 != 2) {
                                l2c.g();
                                return;
                            }
                            viewFactoryHolder.setLayoutDirection(i9);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((e) obj, (LayoutDirection) obj2);
                            return Unit.a;
                        }
                    });
                    dVar.p(true);
                    dVar.p(false);
                    if (c59Var != null) {
                        hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final ax2 invoke(@NotNull bx2 bx2Var) {
                                bx2Var.getClass();
                                final tq8 tq8Var2 = tq8Var;
                                return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    @NotNull
                                    public final SparseArray<Parcelable> invoke() {
                                        SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                        Object obj = tq8Var2.a;
                                        obj.getClass();
                                        View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                        if (typedView$ui_release != null) {
                                            typedView$ui_release.saveHierarchyState(sparseArray);
                                        }
                                        return sparseArray;
                                    }
                                }), 1);
                            }
                        }, dVar);
                    }
                    bm6Var5 = bm6Var4;
                } else {
                    dVar.J();
                    bm6Var5 = bm6Var2;
                    function5 = function4;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i8) {
                        b.a(function1, bm6Var5, function5, al1Var2, i2 | 1, i3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i4 |= 384;
            function4 = function2;
            if ((i4 & 731) == 146) {
                if (i7 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    function5 = a;
                } else {
                    function5 = function4;
                }
                final Context context2 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
                dVar.O(-492369756);
                objF = dVar.F();
                ck6Var = zk1.a;
                if (objF == ck6Var) {
                    objF = new sm();
                    dVar.V(objF);
                }
                dVar.p(false);
                sm smVar2 = (sm) objF;
                dVar.O(-492369756);
                objF2 = dVar.F();
                if (objF2 == ck6Var) {
                    objF2 = new androidx.compose.ui.input.nestedscroll.a();
                    dVar.V(objF2);
                }
                dVar.p(false);
                final androidx.compose.ui.input.nestedscroll.a aVar2 = (androidx.compose.ui.input.nestedscroll.a) objF2;
                bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar2, aVar2)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                    }
                }));
                xe2Var = (xe2) dVar.j(h.e);
                layoutDirection = (LayoutDirection) dVar.j(h.k);
                final yl1 fl1VarX2 = tv.X(dVar);
                c59Var = (c59) dVar.j(c.a);
                strValueOf = String.valueOf(dVar.P);
                dVar.O(-492369756);
                objF3 = dVar.F();
                if (objF3 == ck6Var) {
                    objF3 = new tq8();
                    dVar.V(objF3);
                }
                dVar.p(false);
                tq8Var = (tq8) objF3;
                ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
                final Function1<? super Context, View> function7 = function3;
                bm6Var4 = bm6Var3;
                function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        View typedView$ui_release;
                        Context context3 = context2;
                        yl1 yl1Var = fl1VarX2;
                        androidx.compose.ui.input.nestedscroll.a aVar3 = aVar2;
                        context3.getClass();
                        aVar3.getClass();
                        ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context3, yl1Var, aVar3);
                        viewFactoryHolder.updateBlock = b.a;
                        viewFactoryHolder.setFactory(function7);
                        c59 c59Var2 = c59Var;
                        Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                        SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                        if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                            typedView$ui_release.restoreHierarchyState(sparseArray);
                        }
                        tq8Var.a = viewFactoryHolder;
                        return viewFactoryHolder.getLayoutNode();
                    }
                };
                dVar.O(1886828752);
                if (!(dVar.a instanceof bra)) {
                    tv.F();
                    throw null;
                }
                dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
                dVar.q = true;
                if (dVar.O) {
                    dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final e invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    dVar.Y();
                }
                d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                        eVar.getClass();
                        bm6Var6.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (bm6) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                        eVar.getClass();
                        xe2Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (xe2) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                        eVar.getClass();
                        ds5Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (ds5) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                        eVar.getClass();
                        q59Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (q59) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function8) {
                        eVar.getClass();
                        function8.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setUpdateBlock(function8);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (Function1<View, Unit>) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                        eVar.getClass();
                        layoutDirection2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                        int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                        int i9 = 1;
                        if (i8 == 1) {
                            i9 = 0;
                        } else if (i8 != 2) {
                            l2c.g();
                            return;
                        }
                        viewFactoryHolder.setLayoutDirection(i9);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (LayoutDirection) obj2);
                        return Unit.a;
                    }
                });
                dVar.p(true);
                dVar.p(false);
                if (c59Var != null) {
                    hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final ax2 invoke(@NotNull bx2 bx2Var) {
                            bx2Var.getClass();
                            final tq8 tq8Var2 = tq8Var;
                            return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final SparseArray<Parcelable> invoke() {
                                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                    Object obj = tq8Var2.a;
                                    obj.getClass();
                                    View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                    if (typedView$ui_release != null) {
                                        typedView$ui_release.saveHierarchyState(sparseArray);
                                    }
                                    return sparseArray;
                                }
                            }), 1);
                        }
                    }, dVar);
                }
                bm6Var5 = bm6Var4;
            } else {
                if (i7 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    function5 = a;
                } else {
                    function5 = function4;
                }
                final Context context3 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
                dVar.O(-492369756);
                objF = dVar.F();
                ck6Var = zk1.a;
                if (objF == ck6Var) {
                    objF = new sm();
                    dVar.V(objF);
                }
                dVar.p(false);
                sm smVar3 = (sm) objF;
                dVar.O(-492369756);
                objF2 = dVar.F();
                if (objF2 == ck6Var) {
                    objF2 = new androidx.compose.ui.input.nestedscroll.a();
                    dVar.V(objF2);
                }
                dVar.p(false);
                final androidx.compose.ui.input.nestedscroll.a aVar3 = (androidx.compose.ui.input.nestedscroll.a) objF2;
                bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar3, aVar3)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                    }
                }));
                xe2Var = (xe2) dVar.j(h.e);
                layoutDirection = (LayoutDirection) dVar.j(h.k);
                final yl1 fl1VarX3 = tv.X(dVar);
                c59Var = (c59) dVar.j(c.a);
                strValueOf = String.valueOf(dVar.P);
                dVar.O(-492369756);
                objF3 = dVar.F();
                if (objF3 == ck6Var) {
                    objF3 = new tq8();
                    dVar.V(objF3);
                }
                dVar.p(false);
                tq8Var = (tq8) objF3;
                ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
                final Function1<? super Context, View> function8 = function3;
                bm6Var4 = bm6Var3;
                function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        View typedView$ui_release;
                        Context context4 = context3;
                        yl1 yl1Var = fl1VarX3;
                        androidx.compose.ui.input.nestedscroll.a aVar4 = aVar3;
                        context4.getClass();
                        aVar4.getClass();
                        ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context4, yl1Var, aVar4);
                        viewFactoryHolder.updateBlock = b.a;
                        viewFactoryHolder.setFactory(function8);
                        c59 c59Var2 = c59Var;
                        Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                        SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                        if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                            typedView$ui_release.restoreHierarchyState(sparseArray);
                        }
                        tq8Var.a = viewFactoryHolder;
                        return viewFactoryHolder.getLayoutNode();
                    }
                };
                dVar.O(1886828752);
                if (!(dVar.a instanceof bra)) {
                    tv.F();
                    throw null;
                }
                dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
                dVar.q = true;
                if (dVar.O) {
                    dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final e invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    dVar.Y();
                }
                d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                        eVar.getClass();
                        bm6Var6.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (bm6) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                        eVar.getClass();
                        xe2Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (xe2) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                        eVar.getClass();
                        ds5Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (ds5) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                        eVar.getClass();
                        q59Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (q59) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function9) {
                        eVar.getClass();
                        function9.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setUpdateBlock(function9);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (Function1<View, Unit>) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                        eVar.getClass();
                        layoutDirection2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                        int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                        int i9 = 1;
                        if (i8 == 1) {
                            i9 = 0;
                        } else if (i8 != 2) {
                            l2c.g();
                            return;
                        }
                        viewFactoryHolder.setLayoutDirection(i9);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (LayoutDirection) obj2);
                        return Unit.a;
                    }
                });
                dVar.p(true);
                dVar.p(false);
                if (c59Var != null) {
                    hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final ax2 invoke(@NotNull bx2 bx2Var) {
                            bx2Var.getClass();
                            final tq8 tq8Var2 = tq8Var;
                            return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final SparseArray<Parcelable> invoke() {
                                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                    Object obj = tq8Var2.a;
                                    obj.getClass();
                                    View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                    if (typedView$ui_release != null) {
                                        typedView$ui_release.saveHierarchyState(sparseArray);
                                    }
                                    return sparseArray;
                                }
                            }), 1);
                        }
                    }, dVar);
                }
                bm6Var5 = bm6Var4;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i8) {
                    b.a(function1, bm6Var5, function5, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 48;
        bm6Var2 = bm6Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 896) == 0) {
                function4 = function2;
                if (dVar.e(function4)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i4 & 731) == 146) {
                if (i7 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    function5 = a;
                } else {
                    function5 = function4;
                }
                final Context context4 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
                dVar.O(-492369756);
                objF = dVar.F();
                ck6Var = zk1.a;
                if (objF == ck6Var) {
                    objF = new sm();
                    dVar.V(objF);
                }
                dVar.p(false);
                sm smVar4 = (sm) objF;
                dVar.O(-492369756);
                objF2 = dVar.F();
                if (objF2 == ck6Var) {
                    objF2 = new androidx.compose.ui.input.nestedscroll.a();
                    dVar.V(objF2);
                }
                dVar.p(false);
                final androidx.compose.ui.input.nestedscroll.a aVar4 = (androidx.compose.ui.input.nestedscroll.a) objF2;
                bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar4, aVar4)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                    }
                }));
                xe2Var = (xe2) dVar.j(h.e);
                layoutDirection = (LayoutDirection) dVar.j(h.k);
                final yl1 fl1VarX4 = tv.X(dVar);
                c59Var = (c59) dVar.j(c.a);
                strValueOf = String.valueOf(dVar.P);
                dVar.O(-492369756);
                objF3 = dVar.F();
                if (objF3 == ck6Var) {
                    objF3 = new tq8();
                    dVar.V(objF3);
                }
                dVar.p(false);
                tq8Var = (tq8) objF3;
                ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
                final Function1<? super Context, View> function9 = function3;
                bm6Var4 = bm6Var3;
                function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        View typedView$ui_release;
                        Context context5 = context4;
                        yl1 yl1Var = fl1VarX4;
                        androidx.compose.ui.input.nestedscroll.a aVar5 = aVar4;
                        context5.getClass();
                        aVar5.getClass();
                        ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context5, yl1Var, aVar5);
                        viewFactoryHolder.updateBlock = b.a;
                        viewFactoryHolder.setFactory(function9);
                        c59 c59Var2 = c59Var;
                        Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                        SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                        if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                            typedView$ui_release.restoreHierarchyState(sparseArray);
                        }
                        tq8Var.a = viewFactoryHolder;
                        return viewFactoryHolder.getLayoutNode();
                    }
                };
                dVar.O(1886828752);
                if (!(dVar.a instanceof bra)) {
                    tv.F();
                    throw null;
                }
                dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
                dVar.q = true;
                if (dVar.O) {
                    dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final e invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    dVar.Y();
                }
                d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                        eVar.getClass();
                        bm6Var6.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (bm6) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                        eVar.getClass();
                        xe2Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (xe2) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                        eVar.getClass();
                        ds5Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (ds5) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                        eVar.getClass();
                        q59Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (q59) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function10) {
                        eVar.getClass();
                        function10.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setUpdateBlock(function10);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (Function1<View, Unit>) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                        eVar.getClass();
                        layoutDirection2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                        int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                        int i9 = 1;
                        if (i8 == 1) {
                            i9 = 0;
                        } else if (i8 != 2) {
                            l2c.g();
                            return;
                        }
                        viewFactoryHolder.setLayoutDirection(i9);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (LayoutDirection) obj2);
                        return Unit.a;
                    }
                });
                dVar.p(true);
                dVar.p(false);
                if (c59Var != null) {
                    hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final ax2 invoke(@NotNull bx2 bx2Var) {
                            bx2Var.getClass();
                            final tq8 tq8Var2 = tq8Var;
                            return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final SparseArray<Parcelable> invoke() {
                                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                    Object obj = tq8Var2.a;
                                    obj.getClass();
                                    View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                    if (typedView$ui_release != null) {
                                        typedView$ui_release.saveHierarchyState(sparseArray);
                                    }
                                    return sparseArray;
                                }
                            }), 1);
                        }
                    }, dVar);
                }
                bm6Var5 = bm6Var4;
            } else {
                if (i7 != 0) {
                    bm6Var3 = zl6.a;
                } else {
                    bm6Var3 = bm6Var2;
                }
                if (i5 != 0) {
                    function5 = a;
                } else {
                    function5 = function4;
                }
                final Context context5 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
                dVar.O(-492369756);
                objF = dVar.F();
                ck6Var = zk1.a;
                if (objF == ck6Var) {
                    objF = new sm();
                    dVar.V(objF);
                }
                dVar.p(false);
                sm smVar5 = (sm) objF;
                dVar.O(-492369756);
                objF2 = dVar.F();
                if (objF2 == ck6Var) {
                    objF2 = new androidx.compose.ui.input.nestedscroll.a();
                    dVar.V(objF2);
                }
                dVar.p(false);
                final androidx.compose.ui.input.nestedscroll.a aVar5 = (androidx.compose.ui.input.nestedscroll.a) objF2;
                bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar5, aVar5)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                    }
                }));
                xe2Var = (xe2) dVar.j(h.e);
                layoutDirection = (LayoutDirection) dVar.j(h.k);
                final yl1 fl1VarX5 = tv.X(dVar);
                c59Var = (c59) dVar.j(c.a);
                strValueOf = String.valueOf(dVar.P);
                dVar.O(-492369756);
                objF3 = dVar.F();
                if (objF3 == ck6Var) {
                    objF3 = new tq8();
                    dVar.V(objF3);
                }
                dVar.p(false);
                tq8Var = (tq8) objF3;
                ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
                final Function1<? super Context, View> function10 = function3;
                bm6Var4 = bm6Var3;
                function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        View typedView$ui_release;
                        Context context6 = context5;
                        yl1 yl1Var = fl1VarX5;
                        androidx.compose.ui.input.nestedscroll.a aVar6 = aVar5;
                        context6.getClass();
                        aVar6.getClass();
                        ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context6, yl1Var, aVar6);
                        viewFactoryHolder.updateBlock = b.a;
                        viewFactoryHolder.setFactory(function10);
                        c59 c59Var2 = c59Var;
                        Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                        SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                        if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                            typedView$ui_release.restoreHierarchyState(sparseArray);
                        }
                        tq8Var.a = viewFactoryHolder;
                        return viewFactoryHolder.getLayoutNode();
                    }
                };
                dVar.O(1886828752);
                if (!(dVar.a instanceof bra)) {
                    tv.F();
                    throw null;
                }
                dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
                dVar.q = true;
                if (dVar.O) {
                    dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final e invoke() {
                            return function0.invoke();
                        }
                    });
                } else {
                    dVar.Y();
                }
                d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                        eVar.getClass();
                        bm6Var6.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (bm6) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                        eVar.getClass();
                        xe2Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (xe2) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                        eVar.getClass();
                        ds5Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (ds5) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                        eVar.getClass();
                        q59Var2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (q59) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function11) {
                        eVar.getClass();
                        function11.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ((ViewFactoryHolder) obj).setUpdateBlock(function11);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (Function1<View, Unit>) obj2);
                        return Unit.a;
                    }
                });
                d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                        eVar.getClass();
                        layoutDirection2.getClass();
                        Object obj = tq8Var.a;
                        obj.getClass();
                        ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                        int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                        int i9 = 1;
                        if (i8 == 1) {
                            i9 = 0;
                        } else if (i8 != 2) {
                            l2c.g();
                            return;
                        }
                        viewFactoryHolder.setLayoutDirection(i9);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((e) obj, (LayoutDirection) obj2);
                        return Unit.a;
                    }
                });
                dVar.p(true);
                dVar.p(false);
                if (c59Var != null) {
                    hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final ax2 invoke(@NotNull bx2 bx2Var) {
                            bx2Var.getClass();
                            final tq8 tq8Var2 = tq8Var;
                            return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final SparseArray<Parcelable> invoke() {
                                    SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                    Object obj = tq8Var2.a;
                                    obj.getClass();
                                    View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                    if (typedView$ui_release != null) {
                                        typedView$ui_release.saveHierarchyState(sparseArray);
                                    }
                                    return sparseArray;
                                }
                            }), 1);
                        }
                    }, dVar);
                }
                bm6Var5 = bm6Var4;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i8) {
                    b.a(function1, bm6Var5, function5, al1Var2, i2 | 1, i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i4 |= 384;
        function4 = function2;
        if ((i4 & 731) == 146) {
            if (i7 != 0) {
                bm6Var3 = zl6.a;
            } else {
                bm6Var3 = bm6Var2;
            }
            if (i5 != 0) {
                function5 = a;
            } else {
                function5 = function4;
            }
            final Context context6 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
            dVar.O(-492369756);
            objF = dVar.F();
            ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = new sm();
                dVar.V(objF);
            }
            dVar.p(false);
            sm smVar6 = (sm) objF;
            dVar.O(-492369756);
            objF2 = dVar.F();
            if (objF2 == ck6Var) {
                objF2 = new androidx.compose.ui.input.nestedscroll.a();
                dVar.V(objF2);
            }
            dVar.p(false);
            final androidx.compose.ui.input.nestedscroll.a aVar6 = (androidx.compose.ui.input.nestedscroll.a) objF2;
            bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar6, aVar6)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((za9) obj);
                    return Unit.a;
                }

                public final void invoke(@NotNull za9 za9Var) {
                    za9Var.getClass();
                }
            }));
            xe2Var = (xe2) dVar.j(h.e);
            layoutDirection = (LayoutDirection) dVar.j(h.k);
            final yl1 fl1VarX6 = tv.X(dVar);
            c59Var = (c59) dVar.j(c.a);
            strValueOf = String.valueOf(dVar.P);
            dVar.O(-492369756);
            objF3 = dVar.F();
            if (objF3 == ck6Var) {
                objF3 = new tq8();
                dVar.V(objF3);
            }
            dVar.p(false);
            tq8Var = (tq8) objF3;
            ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
            final Function1<? super Context, View> function11 = function3;
            bm6Var4 = bm6Var3;
            function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final e invoke() {
                    View typedView$ui_release;
                    Context context7 = context6;
                    yl1 yl1Var = fl1VarX6;
                    androidx.compose.ui.input.nestedscroll.a aVar7 = aVar6;
                    context7.getClass();
                    aVar7.getClass();
                    ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context7, yl1Var, aVar7);
                    viewFactoryHolder.updateBlock = b.a;
                    viewFactoryHolder.setFactory(function11);
                    c59 c59Var2 = c59Var;
                    Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                    SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                    if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                        typedView$ui_release.restoreHierarchyState(sparseArray);
                    }
                    tq8Var.a = viewFactoryHolder;
                    return viewFactoryHolder.getLayoutNode();
                }
            };
            dVar.O(1886828752);
            if (!(dVar.a instanceof bra)) {
                tv.F();
                throw null;
            }
            dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
            dVar.q = true;
            if (dVar.O) {
                dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        return function0.invoke();
                    }
                });
            } else {
                dVar.Y();
            }
            d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                    eVar.getClass();
                    bm6Var6.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (bm6) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                    eVar.getClass();
                    xe2Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (xe2) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                    eVar.getClass();
                    ds5Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (ds5) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                    eVar.getClass();
                    q59Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (q59) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function12) {
                    eVar.getClass();
                    function12.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setUpdateBlock(function12);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (Function1<View, Unit>) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                    eVar.getClass();
                    layoutDirection2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                    int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                    int i9 = 1;
                    if (i8 == 1) {
                        i9 = 0;
                    } else if (i8 != 2) {
                        l2c.g();
                        return;
                    }
                    viewFactoryHolder.setLayoutDirection(i9);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (LayoutDirection) obj2);
                    return Unit.a;
                }
            });
            dVar.p(true);
            dVar.p(false);
            if (c59Var != null) {
                hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final ax2 invoke(@NotNull bx2 bx2Var) {
                        bx2Var.getClass();
                        final tq8 tq8Var2 = tq8Var;
                        return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final SparseArray<Parcelable> invoke() {
                                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                Object obj = tq8Var2.a;
                                obj.getClass();
                                View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                if (typedView$ui_release != null) {
                                    typedView$ui_release.saveHierarchyState(sparseArray);
                                }
                                return sparseArray;
                            }
                        }), 1);
                    }
                }, dVar);
            }
            bm6Var5 = bm6Var4;
        } else {
            if (i7 != 0) {
                bm6Var3 = zl6.a;
            } else {
                bm6Var3 = bm6Var2;
            }
            if (i5 != 0) {
                function5 = a;
            } else {
                function5 = function4;
            }
            final Context context7 = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
            dVar.O(-492369756);
            objF = dVar.F();
            ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = new sm();
                dVar.V(objF);
            }
            dVar.p(false);
            sm smVar7 = (sm) objF;
            dVar.O(-492369756);
            objF2 = dVar.F();
            if (objF2 == ck6Var) {
                objF2 = new androidx.compose.ui.input.nestedscroll.a();
                dVar.V(objF2);
            }
            dVar.p(false);
            final androidx.compose.ui.input.nestedscroll.a aVar7 = (androidx.compose.ui.input.nestedscroll.a) objF2;
            bm6VarB = androidx.compose.ui.b.b(dVar, androidx.compose.ui.semantics.b.b(bm6Var3.w(androidx.compose.ui.input.nestedscroll.b.a(smVar7, aVar7)), true, new Function1<za9, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$modifierWithSemantics$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((za9) obj);
                    return Unit.a;
                }

                public final void invoke(@NotNull za9 za9Var) {
                    za9Var.getClass();
                }
            }));
            xe2Var = (xe2) dVar.j(h.e);
            layoutDirection = (LayoutDirection) dVar.j(h.k);
            final yl1 fl1VarX7 = tv.X(dVar);
            c59Var = (c59) dVar.j(c.a);
            strValueOf = String.valueOf(dVar.P);
            dVar.O(-492369756);
            objF3 = dVar.F();
            if (objF3 == ck6Var) {
                objF3 = new tq8();
                dVar.V(objF3);
            }
            dVar.p(false);
            tq8Var = (tq8) objF3;
            ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            q59Var = (q59) dVar.j(AndroidCompositionLocals_androidKt.e);
            final Function1<? super Context, View> function12 = function3;
            bm6Var4 = bm6Var3;
            function0 = new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final e invoke() {
                    View typedView$ui_release;
                    Context context8 = context7;
                    yl1 yl1Var = fl1VarX7;
                    androidx.compose.ui.input.nestedscroll.a aVar8 = aVar7;
                    context8.getClass();
                    aVar8.getClass();
                    ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context8, yl1Var, aVar8);
                    viewFactoryHolder.updateBlock = b.a;
                    viewFactoryHolder.setFactory(function12);
                    c59 c59Var2 = c59Var;
                    Object objC = c59Var2 != null ? c59Var2.c(strValueOf) : null;
                    SparseArray<Parcelable> sparseArray = objC instanceof SparseArray ? (SparseArray) objC : null;
                    if (sparseArray != null && (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) != null) {
                        typedView$ui_release.restoreHierarchyState(sparseArray);
                    }
                    tq8Var.a = viewFactoryHolder;
                    return viewFactoryHolder.getLayoutNode();
                }
            };
            dVar.O(1886828752);
            if (!(dVar.a instanceof bra)) {
                tv.F();
                throw null;
            }
            dVar.K(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, null, 1, null);
            dVar.q = true;
            if (dVar.O) {
                dVar.k(new Function0<e>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.e, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final e invoke() {
                        return function0.invoke();
                    }
                });
            } else {
                dVar.Y();
            }
            d94.O(dVar, bm6VarB, new Function2<e, bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull bm6 bm6Var6) {
                    eVar.getClass();
                    bm6Var6.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setModifier(bm6Var6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (bm6) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, xe2Var, new Function2<e, xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull xe2 xe2Var2) {
                    eVar.getClass();
                    xe2Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setDensity(xe2Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (xe2) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, ds5Var, new Function2<e, ds5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull ds5 ds5Var2) {
                    eVar.getClass();
                    ds5Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setLifecycleOwner(ds5Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (ds5) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, q59Var, new Function2<e, q59, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$4
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull q59 q59Var2) {
                    eVar.getClass();
                    q59Var2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setSavedStateRegistryOwner(q59Var2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (q59) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, function5, new Function2<e, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$5
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull Function1<View, Unit> function13) {
                    eVar.getClass();
                    function13.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ((ViewFactoryHolder) obj).setUpdateBlock(function13);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (Function1<View, Unit>) obj2);
                    return Unit.a;
                }
            });
            d94.O(dVar, layoutDirection, new Function2<e, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$6
                {
                    super(2);
                }

                public final void invoke(@NotNull e eVar, @NotNull LayoutDirection layoutDirection2) {
                    eVar.getClass();
                    layoutDirection2.getClass();
                    Object obj = tq8Var.a;
                    obj.getClass();
                    ViewFactoryHolder viewFactoryHolder = (ViewFactoryHolder) obj;
                    int i8 = rm.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                    int i9 = 1;
                    if (i8 == 1) {
                        i9 = 0;
                    } else if (i8 != 2) {
                        l2c.g();
                        return;
                    }
                    viewFactoryHolder.setLayoutDirection(i9);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((e) obj, (LayoutDirection) obj2);
                    return Unit.a;
                }
            });
            dVar.p(true);
            dVar.p(false);
            if (c59Var != null) {
                hya.a(c59Var, strValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final ax2 invoke(@NotNull bx2 bx2Var) {
                        bx2Var.getClass();
                        final tq8 tq8Var2 = tq8Var;
                        return new hl(c59Var.a(strValueOf, new Function0<SparseArray<Parcelable>>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$valueProvider$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final SparseArray<Parcelable> invoke() {
                                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                                Object obj = tq8Var2.a;
                                obj.getClass();
                                View typedView$ui_release = ((ViewFactoryHolder) obj).getTypedView$ui_release();
                                if (typedView$ui_release != null) {
                                    typedView$ui_release.saveHierarchyState(sparseArray);
                                }
                                return sparseArray;
                            }
                        }), 1);
                    }
                }, dVar);
            }
            bm6Var5 = bm6Var4;
        }
        to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i8) {
                b.a(function1, bm6Var5, function5, al1Var2, i2 | 1, i3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }
}
