package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.node.f;
import defpackage.c28;
import defpackage.g28;
import defpackage.hm9;
import defpackage.j28;
import defpackage.j2b;
import defpackage.l55;
import defpackage.no5;
import defpackage.te6;
import defpackage.v18;
import defpackage.vc7;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends g28 {
    public PointerInteropFilter$DispatchToViewState c = PointerInteropFilter$DispatchToViewState.Unknown;
    public final /* synthetic */ j28 d;

    public a(j28 j28Var) {
        this.d = j28Var;
    }

    @Override // defpackage.g28
    public final void H() {
        if (this.c == PointerInteropFilter$DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final j28 j28Var = this.d;
            Function1<MotionEvent, Unit> function1 = new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                public final void invoke(@NotNull MotionEvent motionEvent) {
                    motionEvent.getClass();
                    Function1 function2 = j28Var.a;
                    if (function2 != null) {
                        function2.invoke(motionEvent);
                    } else {
                        Intrinsics.h("onTouchEvent");
                        throw null;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((MotionEvent) obj);
                    return Unit.a;
                }
            };
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            function1.invoke(motionEventObtain);
            motionEventObtain.recycle();
            this.c = PointerInteropFilter$DispatchToViewState.Unknown;
            j28Var.c = false;
        }
    }

    @Override // defpackage.g28
    public final void I(v18 v18Var, PointerEventPass pointerEventPass, long j) {
        boolean z;
        v18Var.getClass();
        pointerEventPass.getClass();
        List list = v18Var.a;
        j28 j28Var = this.d;
        if (j28Var.c) {
            z = true;
            break;
        }
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            c28 c28Var = (c28) list.get(i2);
            if (l55.s(c28Var) || l55.u(c28Var)) {
                z = true;
                break;
            }
            i2++;
        }
        if (this.c != PointerInteropFilter$DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z) {
                J(v18Var);
            }
            if (pointerEventPass == PointerEventPass.Final && !z) {
                J(v18Var);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (!l55.u((c28) list.get(i3))) {
                    return;
                }
            }
            this.c = PointerInteropFilter$DispatchToViewState.Unknown;
            j28Var.c = false;
        }
    }

    public final void J(v18 v18Var) {
        List list = v18Var.a;
        int size = list.size();
        int i2 = 0;
        while (true) {
            final j28 j28Var = this.d;
            if (i2 >= size) {
                no5 no5Var = this.a;
                if (no5Var == null) {
                    j2b.h("layoutCoordinates not set");
                    return;
                }
                te6.H0(v18Var, ((f) no5Var).d0(vc7.b), new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull MotionEvent motionEvent) {
                        motionEvent.getClass();
                        if (motionEvent.getActionMasked() != 0) {
                            Function1 function1 = j28Var.a;
                            if (function1 != null) {
                                function1.invoke(motionEvent);
                                return;
                            } else {
                                Intrinsics.h("onTouchEvent");
                                throw null;
                            }
                        }
                        a aVar = this.this$0;
                        Function1 function2 = j28Var.a;
                        if (function2 != null) {
                            aVar.c = ((Boolean) function2.invoke(motionEvent)).booleanValue() ? PointerInteropFilter$DispatchToViewState.Dispatching : PointerInteropFilter$DispatchToViewState.NotDispatching;
                        } else {
                            Intrinsics.h("onTouchEvent");
                            throw null;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((MotionEvent) obj);
                        return Unit.a;
                    }
                }, false);
                if (this.c == PointerInteropFilter$DispatchToViewState.Dispatching) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((c28) list.get(i3)).a();
                    }
                    hm9 hm9Var = v18Var.b;
                    if (hm9Var == null) {
                        return;
                    }
                    hm9Var.b = !j28Var.c;
                    return;
                }
                return;
            }
            if (((c28) list.get(i2)).b()) {
                if (this.c == PointerInteropFilter$DispatchToViewState.Dispatching) {
                    no5 no5Var2 = this.a;
                    if (no5Var2 == null) {
                        j2b.h("layoutCoordinates not set");
                        return;
                    }
                    te6.H0(v18Var, ((f) no5Var2).d0(vc7.b), new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
                        {
                            super(1);
                        }

                        public final void invoke(@NotNull MotionEvent motionEvent) {
                            motionEvent.getClass();
                            Function1 function1 = j28Var.a;
                            if (function1 != null) {
                                function1.invoke(motionEvent);
                            } else {
                                Intrinsics.h("onTouchEvent");
                                throw null;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((MotionEvent) obj);
                            return Unit.a;
                        }
                    }, true);
                }
                this.c = PointerInteropFilter$DispatchToViewState.NotDispatching;
                return;
            }
            i2++;
        }
    }
}
