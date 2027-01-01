package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Recomposer$State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.al1;
import defpackage.an6;
import defpackage.ds5;
import defpackage.ds8;
import defpackage.fa4;
import defpackage.g7b;
import defpackage.h7b;
import defpackage.hn6;
import defpackage.i7b;
import defpackage.ib9;
import defpackage.j2b;
import defpackage.jg0;
import defpackage.jx6;
import defpackage.ki1;
import defpackage.l57;
import defpackage.mi7;
import defpackage.qh1;
import defpackage.qr5;
import defpackage.uq1;
import defpackage.xtb;
import defpackage.xz8;
import defpackage.yg4;
import defpackage.yl1;
import defpackage.yn5;
import defpackage.ytb;
import defpackage.zg4;
import defpackage.zk;
import defpackage.ztb;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u001d\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000eR$\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u0012\u0004\b!\u0010\"R0\u0010,\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020$8F@FX\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010\"\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010(R\u0011\u00100\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b/\u0010(¨\u00061"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lyl1;", "parent", "", "setParentCompositionContext", "(Lyl1;)V", "Li7b;", "strategy", "setViewCompositionStrategy", "(Li7b;)V", "Landroid/os/IBinder;", "value", "b", "Landroid/os/IBinder;", "setPreviousAttachedWindowToken", "(Landroid/os/IBinder;)V", "previousAttachedWindowToken", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lyl1;", "setParentContext", "parentContext", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getDisposeViewCompositionStrategy$annotations", "()V", "disposeViewCompositionStrategy", "", "f", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "getShowLayoutBounds$annotations", "showLayoutBounds", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "getHasComposition", "hasComposition", "ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbstractComposeView extends ViewGroup {
    public WeakReference a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public IBinder previousAttachedWindowToken;
    public o c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public yl1 parentContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function0 disposeViewCompositionStrategy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showLayoutBounds;
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractComposeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setClipChildren(false);
        setClipToPadding(false);
        g7b g7bVar = new g7b(this);
        addOnAttachStateChangeListener(g7bVar);
        h7b h7bVar = new h7b(this);
        jx6.q(this).a.add(h7bVar);
        this.disposeViewCompositionStrategy = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, g7bVar, h7bVar);
    }

    private final void setParentContext(yl1 yl1Var) {
        if (this.parentContext != yl1Var) {
            this.parentContext = yl1Var;
            if (yl1Var != null) {
                this.a = null;
            }
            o oVar = this.c;
            if (oVar != null) {
                oVar.dispose();
                this.c = null;
                if (isAttachedToWindow()) {
                    d();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.a = null;
        }
    }

    public abstract void a(al1 al1Var, int i2);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i2, layoutParams);
    }

    public final void b() {
        if (this.g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        o oVar = this.c;
        if (oVar != null) {
            oVar.dispose();
        }
        this.c = null;
        requestLayout();
    }

    public final void d() {
        if (this.c == null) {
            try {
                this.g = true;
                this.c = p.a(this, g(), new androidx.compose.runtime.internal.a(-656146368, true, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var, int i2) {
                        if ((i2 & 11) == 2) {
                            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                            if (dVar.x()) {
                                dVar.J();
                                return;
                            }
                        }
                        this.this$0.a(al1Var, 8);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                }));
            } finally {
                this.g = false;
            }
        }
    }

    public void e(int i2, int i3, int i4, int i5, boolean z) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i4 - i2) - getPaddingRight(), (i5 - i3) - getPaddingBottom());
        }
    }

    public void f(int i2, int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i2, i3);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i2)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i3)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r2v10, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, hn6] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    public final yl1 g() {
        androidx.compose.runtime.l lVar;
        CoroutineContext coroutineContext;
        CoroutineContext coroutineContextPlus;
        androidx.compose.runtime.j jVar;
        ?? hn6Var;
        yl1 yl1VarB = this.parentContext;
        if (yl1VarB == null) {
            yl1VarB = n.b(this);
            if (yl1VarB == null) {
                for (ViewParent parent = getParent(); yl1VarB == null && (parent instanceof View); parent = parent.getParent()) {
                    yl1VarB = n.b((View) parent);
                }
            }
            if (yl1VarB != null) {
                yl1 yl1Var = (!(yl1VarB instanceof androidx.compose.runtime.l) || ((Recomposer$State) ((androidx.compose.runtime.l) yl1VarB).q.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0) ? yl1VarB : null;
                if (yl1Var != null) {
                    this.a = new WeakReference(yl1Var);
                }
            } else {
                yl1VarB = null;
            }
            if (yl1VarB == null) {
                WeakReference weakReference = this.a;
                if (weakReference == null || (yl1VarB = (yl1) weakReference.get()) == null || ((yl1VarB instanceof androidx.compose.runtime.l) && ((Recomposer$State) ((androidx.compose.runtime.l) yl1VarB).q.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0)) {
                    yl1VarB = null;
                }
                if (yl1VarB == null) {
                    if (!isAttachedToWindow()) {
                        qh1.f("Cannot locate windowRecomposer; View ", this, " is not attached to a window");
                        return null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    yl1 yl1VarB2 = n.b(view);
                    if (yl1VarB2 == null) {
                        ((xtb) ((ytb) ztb.a.get())).getClass();
                        CoroutineContext coroutineContext2 = EmptyCoroutineContext.INSTANCE;
                        ds8 ds8Var = ds8.f;
                        coroutineContext2.getClass();
                        if (coroutineContext2.get(kotlin.coroutines.d.o9) == null || coroutineContext2.get(ds8Var) == null) {
                            Lazy lazy = e.l;
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                coroutineContext = (CoroutineContext) e.l.getValue();
                            } else {
                                coroutineContext = (CoroutineContext) e.m.get();
                                if (coroutineContext == null) {
                                    j2b.h("no AndroidUiDispatcher for this thread");
                                    return null;
                                }
                            }
                            coroutineContextPlus = coroutineContext.plus(coroutineContext2);
                        } else {
                            coroutineContextPlus = coroutineContext2;
                        }
                        an6 an6Var = (an6) coroutineContextPlus.get(ds8Var);
                        if (an6Var != null) {
                            jVar = new androidx.compose.runtime.j(an6Var);
                            yn5 yn5Var = jVar.b;
                            synchronized (yn5Var.a) {
                                yn5Var.d = false;
                                Unit unit = Unit.a;
                            }
                        } else {
                            jVar = null;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        hn6 hn6Var2 = (hn6) coroutineContextPlus.get(ib9.d);
                        ?? r2 = hn6Var2;
                        if (hn6Var2 == null) {
                            hn6Var = new hn6();
                            ref$ObjectRef.element = hn6Var;
                        }
                        if (jVar != null) {
                            r2 = hn6Var;
                            coroutineContext2 = jVar;
                        }
                        r2 = hn6Var;
                        CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(coroutineContext2).plus(r2);
                        lVar = new androidx.compose.runtime.l(coroutineContextPlus2);
                        uq1 uq1VarB = abc.b(coroutineContextPlus2);
                        ds5 ds5VarD = xz8.D(view);
                        qr5 lifecycle = ds5VarD != null ? ds5VarD.getLifecycle() : null;
                        if (lifecycle == null) {
                            l57.q(view, "ViewTreeLifecycleOwner not found from ");
                            return null;
                        }
                        view.addOnAttachStateChangeListener(new jg0(view, 4, lVar));
                        lifecycle.a(new m(uq1VarB, jVar, lVar, ref$ObjectRef, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, lVar);
                        fa4 fa4Var = fa4.a;
                        Handler handler = view.getHandler();
                        handler.getClass();
                        int i2 = zg4.a;
                        view.addOnAttachStateChangeListener(new zk(ki1.C(fa4Var, new yg4(handler, "windowRecomposer cleanup", false).e, null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(lVar, view, null), 2), 11));
                    } else {
                        if (!(yl1VarB2 instanceof androidx.compose.runtime.l)) {
                            j2b.h("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        lVar = (androidx.compose.runtime.l) yl1VarB2;
                    }
                    androidx.compose.runtime.l lVar2 = ((Recomposer$State) lVar.q.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 ? lVar : null;
                    if (lVar2 != null) {
                        this.a = new WeakReference(lVar2);
                    }
                    return lVar;
                }
            }
        }
        return yl1VarB;
    }

    public final boolean getHasComposition() {
        return this.c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        e(i2, i3, i4, i5, z);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        d();
        f(i2, i3);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i2);
    }

    public final void setParentCompositionContext(@Nullable yl1 parent) {
        setParentContext(parent);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((mi7) childAt).setShowLayoutBounds(z);
        }
    }

    public final void setViewCompositionStrategy(@NotNull i7b strategy) {
        strategy.getClass();
        Function0 function0 = this.disposeViewCompositionStrategy;
        if (function0 != null) {
            function0.invoke();
        }
        g7b g7bVar = new g7b(this);
        addOnAttachStateChangeListener(g7bVar);
        h7b h7bVar = new h7b(this);
        jx6.q(this).a.add(h7bVar);
        this.disposeViewCompositionStrategy = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, g7bVar, h7bVar);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        b();
        super.addView(view, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        b();
        return super.addViewInLayout(view, i2, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, int i3) {
        b();
        super.addView(view, i2, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i2, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractComposeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
