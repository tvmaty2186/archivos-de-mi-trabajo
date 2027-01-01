package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.am1;
import defpackage.awb;
import defpackage.bra;
import defpackage.ga4;
import defpackage.ki1;
import defpackage.r32;
import defpackage.yl1;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    public static final o a(AbstractComposeView abstractComposeView, yl1 yl1Var, androidx.compose.runtime.internal.a aVar) {
        AndroidComposeView androidComposeView;
        am1 am1Var;
        o oVar;
        if (ga4.a.compareAndSet(false, true)) {
            final kotlinx.coroutines.channels.a aVarA = r32.a(-1, 6, null);
            ki1.C(abc.b((CoroutineContext) e.l.getValue()), null, null, new GlobalSnapshotManager$ensureStarted$1(aVarA, null), 3);
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m98invoke(@NotNull Object obj) {
                    obj.getClass();
                    aVarA.f(Unit.a);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m98invoke(obj);
                    return Unit.a;
                }
            };
            synchronized (androidx.compose.runtime.snapshots.c.c) {
                androidx.compose.runtime.snapshots.c.f123i = CollectionsKt.c0(androidx.compose.runtime.snapshots.c.f123i, function1);
                Unit unit = Unit.a;
            }
            androidx.compose.runtime.snapshots.c.a();
        }
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
            if (androidComposeView == null) {
                Context context = abstractComposeView.getContext();
                context.getClass();
                androidComposeView = new AndroidComposeView(context);
                abstractComposeView.addView(androidComposeView.getView(), a);
            }
            if (Build.VERSION.SDK_INT >= 29 && !awb.a.a(androidComposeView).isEmpty()) {
                androidComposeView.setTag(R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
                Function1 function2 = i.a;
                try {
                    Field declaredField = i.class.getDeclaredField("isDebugInspectorInfoEnabled");
                    declaredField.setAccessible(true);
                    declaredField.setBoolean(null, true);
                } catch (Exception unused) {
                }
            }
            androidx.compose.ui.node.e root = androidComposeView.getRoot();
            root.getClass();
            am1Var = new am1(yl1Var, new bra(root));
            Object tag = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
            oVar = tag instanceof o ? (o) tag : null;
            if (oVar == null) {
                oVar = new o(androidComposeView, am1Var);
                androidComposeView.getView().setTag(R.id.wrapped_composition_tag, oVar);
            }
            oVar.b(aVar);
            return oVar;
        }
        abstractComposeView.removeAllViews();
        androidComposeView = null;
        if (androidComposeView == null) {
            Context context2 = abstractComposeView.getContext();
            context2.getClass();
            androidComposeView = new AndroidComposeView(context2);
            abstractComposeView.addView(androidComposeView.getView(), a);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            androidComposeView.setTag(R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
            Function1 function3 = i.a;
            Field declaredField2 = i.class.getDeclaredField("isDebugInspectorInfoEnabled");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(null, true);
        }
        androidx.compose.ui.node.e root2 = androidComposeView.getRoot();
        root2.getClass();
        am1Var = new am1(yl1Var, new bra(root2));
        Object tag2 = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof o) {
        }
        if (oVar == null) {
            oVar = new o(androidComposeView, am1Var);
            androidComposeView.getView().setTag(R.id.wrapped_composition_tag, oVar);
        }
        oVar.b(aVar);
        return oVar;
    }
}
