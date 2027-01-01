package defpackage;

import android.view.Choreographer;
import androidx.compose.runtime.g;
import androidx.compose.ui.platform.f;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lm implements Choreographer.FrameCallback {
    public final /* synthetic */ int a = 2;
    public Object b;
    public final /* synthetic */ Object c;

    public lm(zz0 zz0Var, f fVar, Function1 function1) {
        this.b = zz0Var;
        this.c = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object objH;
        Object objH2;
        vh5 vh5Var;
        switch (this.a) {
            case 0:
                zz0 zz0Var = (zz0) this.b;
                Function1 function1 = (Function1) this.c;
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(function1.invoke(Long.valueOf(j)));
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                zz0Var.resumeWith(objH);
                return;
            case 1:
                zz0 zz0Var2 = (zz0) this.b;
                g gVar = g.a;
                Function1 function2 = (Function1) this.c;
                try {
                    px8 px8Var3 = Result.Companion;
                    objH2 = Result.m806constructorimpl(function2.invoke(Long.valueOf(j)));
                    break;
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                zz0Var2.resumeWith(objH2);
                return;
            default:
                if (!((JavaTimerManager) this.c).f934h.get() || ((JavaTimerManager) this.c).f935i.get()) {
                    long j2 = j / 1000000;
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.c;
                    synchronized (javaTimerManager.e) {
                        while (!javaTimerManager.p.isEmpty()) {
                            try {
                                Object objPeek = javaTimerManager.p.peek();
                                objPeek.getClass();
                                if (((vh5) objPeek).b >= j2 || (vh5Var = (vh5) javaTimerManager.p.poll()) == null) {
                                    break;
                                    break;
                                }
                                if (((WritableArray) this.b) == null) {
                                    this.b = Arguments.createArray();
                                }
                                WritableArray writableArray = (WritableArray) this.b;
                                if (writableArray != null) {
                                    writableArray.pushInt(vh5Var.a);
                                }
                                if (vh5Var.d) {
                                    vh5Var.b = ((long) vh5Var.c) + j2;
                                    javaTimerManager.p.add(vh5Var);
                                } else {
                                    javaTimerManager.g.remove(vh5Var.a);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        Unit unit = Unit.a;
                    }
                    WritableArray writableArray2 = (WritableArray) this.b;
                    if (writableArray2 != null) {
                        ((JavaTimerManager) this.c).b.callTimers(writableArray2);
                        this.b = null;
                    }
                    ((JavaTimerManager) this.c).c.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, this);
                    return;
                }
                return;
        }
    }

    public lm(zz0 zz0Var, Function1 function1) {
        this.b = zz0Var;
        this.c = function1;
    }

    public lm(JavaTimerManager javaTimerManager) {
        this.c = javaTimerManager;
    }
}
