package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.aw9;
import defpackage.ax2;
import defpackage.bx2;
import defpackage.c59;
import defpackage.ck6;
import defpackage.d59;
import defpackage.ds5;
import defpackage.ex2;
import defpackage.fx2;
import defpackage.hl;
import defpackage.hw6;
import defpackage.hya;
import defpackage.il;
import defpackage.j2b;
import defpackage.jl;
import defpackage.jna;
import defpackage.l43;
import defpackage.mm;
import defpackage.mu4;
import defpackage.n59;
import defpackage.p59;
import defpackage.pb8;
import defpackage.q59;
import defpackage.rb8;
import defpackage.s62;
import defpackage.to8;
import defpackage.xk;
import defpackage.zk1;
import defpackage.zr6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lpb8;", "Lds5;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lpb8;", "getLocalLifecycleOwner", "()Lpb8;", "LocalLifecycleOwner", "ui_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {
    public static final l43 a = new l43(s62.c, new Function0<Configuration>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.b("LocalConfiguration");
            throw null;
        }
    });
    public static final aw9 b = new aw9(new Function0<Context>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.b("LocalContext");
            throw null;
        }
    });
    public static final aw9 c = new aw9(new Function0<mu4>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final mu4 invoke() {
            AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
            throw null;
        }
    });
    public static final aw9 d = new aw9(new Function0<ds5>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalLifecycleOwner$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ds5 invoke() {
            AndroidCompositionLocals_androidKt.b("LocalLifecycleOwner");
            throw null;
        }
    });
    public static final aw9 e = new aw9(new Function0<q59>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final q59 invoke() {
            AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
            throw null;
        }
    });
    public static final aw9 f = new aw9(new Function0<View>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            AndroidCompositionLocals_androidKt.b("LocalView");
            throw null;
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final AndroidComposeView androidComposeView, final Function2 function2, al1 al1Var, final int i2) {
        boolean z;
        T t;
        final boolean z2;
        androidComposeView.getClass();
        function2.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1396852028);
        final Context context = androidComposeView.getContext();
        dVar.O(-492369756);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (objF == ck6Var) {
            objF = androidx.compose.runtime.e.f(context.getResources().getConfiguration(), s62.c);
            dVar.V(objF);
        }
        dVar.p(false);
        final zr6 zr6Var = (zr6) objF;
        dVar.O(1157296644);
        boolean zE = dVar.e(zr6Var);
        Object objF2 = dVar.F();
        if (zE || objF2 == ck6Var) {
            objF2 = new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
                {
                    super(1);
                }

                public final void invoke(@NotNull Configuration configuration) {
                    configuration.getClass();
                    zr6 zr6Var2 = zr6Var;
                    l43 l43Var = AndroidCompositionLocals_androidKt.a;
                    zr6Var2.setValue(configuration);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Configuration) obj);
                    return Unit.a;
                }
            };
            dVar.V(objF2);
        }
        dVar.p(false);
        androidComposeView.setConfigurationChangeObserver((Function1) objF2);
        dVar.O(-492369756);
        Object objF3 = dVar.F();
        if (objF3 == ck6Var) {
            context.getClass();
            objF3 = new mm(context);
            dVar.V(objF3);
        }
        dVar.p(false);
        final mm mmVar = (mm) objF3;
        xk viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners == null) {
            j2b.h("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            return;
        }
        q59 q59Var = viewTreeOwners.b;
        dVar.O(-492369756);
        Object objF4 = dVar.F();
        if (objF4 == ck6Var) {
            Object parent = androidComposeView.getParent();
            if (parent == null) {
                j2b.o("null cannot be cast to non-null type android.view.View");
                return;
            }
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            LinkedHashMap linkedHashMap = null;
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            strValueOf.getClass();
            final String str = c59.class.getSimpleName() + ':' + strValueOf;
            final n59 savedStateRegistry = q59Var.getSavedStateRegistry();
            Bundle bundleA = savedStateRegistry.a(str);
            if (bundleA != null) {
                linkedHashMap = new LinkedHashMap();
                Set<String> setKeySet = bundleA.keySet();
                setKeySet.getClass();
                for (String str2 : setKeySet) {
                    ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                    if (parcelableArrayList == null) {
                        j2b.o("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        return;
                    } else {
                        str2.getClass();
                        linkedHashMap.put(str2, parcelableArrayList);
                    }
                }
            }
            DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 = new Function1<Object, Boolean>() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull Object obj) {
                    obj.getClass();
                    return Boolean.valueOf(jna.b(obj));
                }
            };
            aw9 aw9Var = androidx.compose.runtime.saveable.c.a;
            d59 d59Var = new d59(linkedHashMap, disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1);
            try {
                savedStateRegistry.c(str, new fx2(d59Var));
                z2 = true;
            } catch (IllegalArgumentException unused) {
                z2 = false;
            }
            ex2 ex2Var = new ex2(d59Var, new Function0<Unit>() { // from class: androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m97invoke() {
                    if (z2) {
                        n59 n59Var = savedStateRegistry;
                        String str3 = str;
                        n59Var.getClass();
                        str3.getClass();
                        p59 p59Var = n59Var.a;
                        synchronized (p59Var.c) {
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m97invoke();
                    return Unit.a;
                }
            });
            dVar.V(ex2Var);
            objF4 = ex2Var;
            z = false;
        } else {
            z = false;
        }
        dVar.p(z);
        final ex2 ex2Var2 = (ex2) objF4;
        hya.b(Unit.a, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new hl(ex2Var2, 0);
            }
        }, dVar);
        context.getClass();
        Configuration configuration = (Configuration) zr6Var.getValue();
        dVar.O(-485908294);
        dVar.O(-492369756);
        Object objF5 = dVar.F();
        if (objF5 == ck6Var) {
            objF5 = new mu4();
            dVar.V(objF5);
        }
        dVar.p(false);
        mu4 mu4Var = (mu4) objF5;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        dVar.O(-492369756);
        Object objF6 = dVar.F();
        if (objF6 == ck6Var) {
            dVar.V(configuration);
            t = configuration;
        } else {
            t = objF6;
        }
        dVar.p(false);
        ref$ObjectRef.element = t;
        dVar.O(-492369756);
        Object objF7 = dVar.F();
        if (objF7 == ck6Var) {
            objF7 = new jl(ref$ObjectRef, mu4Var);
            dVar.V(objF7);
        }
        dVar.p(false);
        final jl jlVar = (jl) objF7;
        hya.b(mu4Var, new Function1<bx2, ax2>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                context.getApplicationContext().registerComponentCallbacks(jlVar);
                return new il(0, context, jlVar);
            }
        }, dVar);
        dVar.p(false);
        Configuration configuration2 = (Configuration) zr6Var.getValue();
        configuration2.getClass();
        androidx.compose.runtime.e.a(new rb8[]{a.a(configuration2), b.a(context), d.a(viewTreeOwners.a), e.a(q59Var), androidx.compose.runtime.saveable.c.a.a(ex2Var2), f.a(androidComposeView.getView()), c.a(mu4Var)}, hw6.S(dVar, 1471621628, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i3) {
                if ((i3 & 11) == 2) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar2.x()) {
                        dVar2.J();
                        return;
                    }
                }
                h.a(androidComposeView, mmVar, function2, al1Var2, ((i2 << 3) & 896) | 72);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }), dVar, 56);
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i3) {
                AndroidCompositionLocals_androidKt.a(androidComposeView, function2, al1Var2, i2 | 1);
            }
        };
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    @NotNull
    public static final pb8 getLocalLifecycleOwner() {
        return d;
    }
}
