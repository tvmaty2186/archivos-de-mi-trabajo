package androidx.compose.runtime;

import defpackage.an6;
import defpackage.js0;
import defpackage.m55;
import defpackage.px8;
import defpackage.zz0;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements an6 {
    public final Function0 a;
    public Throwable c;
    public final Object b = new Object();
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final AtomicInt f = new AtomicInt(0);

    public b(Function0 function0) {
        this.a = function0;
    }

    public final void a(long j) {
        Object objM806constructorimpl;
        synchronized (this.b) {
            try {
                ArrayList arrayList = this.d;
                this.d = this.e;
                this.e = arrayList;
                this.f.set(0);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    js0 js0Var = (js0) arrayList.get(i2);
                    zz0 zz0Var = js0Var.b;
                    try {
                        px8 px8Var = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(js0Var.a.invoke(Long.valueOf(j)));
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                    }
                    zz0Var.resumeWith(objM806constructorimpl);
                }
                arrayList.clear();
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return kotlin.coroutines.f.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.g gVar) {
        return kotlin.coroutines.f.get(this, gVar);
    }

    @Override // defpackage.an6
    public final Object i(Function1 function1, ContinuationImpl continuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        final js0 js0Var = new js0(zz0Var, function1);
        synchronized (this.b) {
            Throwable th = this.c;
            if (th != null) {
                px8 px8Var = Result.Companion;
                zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(th)));
            } else {
                boolean zIsEmpty = this.d.isEmpty();
                this.d.add(js0Var);
                if (zIsEmpty) {
                    this.f.set(1);
                }
                zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@Nullable Throwable th2) {
                        b bVar = this.this$0;
                        Object obj = bVar.b;
                        js0 js0Var2 = js0Var;
                        synchronized (obj) {
                            try {
                                bVar.d.remove(js0Var2);
                                if (bVar.d.isEmpty()) {
                                    bVar.f.set(0);
                                }
                                Unit unit = Unit.a;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return Unit.a;
                    }
                });
                if (zIsEmpty) {
                    try {
                        this.a.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.b) {
                            try {
                                if (this.c == null) {
                                    this.c = th2;
                                    ArrayList arrayList = this.d;
                                    int size = arrayList.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        zz0 zz0Var2 = ((js0) arrayList.get(i2)).b;
                                        px8 px8Var2 = Result.Companion;
                                        zz0Var2.resumeWith(Result.m806constructorimpl(new Result.Failure(th2)));
                                    }
                                    this.d.clear();
                                    this.f.set(0);
                                    Unit unit = Unit.a;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.g gVar) {
        return kotlin.coroutines.f.minusKey(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.f.plus(this, coroutineContext);
    }
}
