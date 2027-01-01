package defpackage;

import com.newleaf.app.android.victor.launch.StartupState;
import h.j;
import i.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cx implements ws1 {
    public final j a;
    public final ns1 b;
    public final j2a c;
    public final List d;

    public cx(ns1 ns1Var, j jVar) {
        ns1Var.getClass();
        this.a = jVar;
        this.b = ns1Var;
        this.c = rv.b();
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.getClass();
        this.d = listSynchronizedList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        a aVar;
        if (continuationImpl instanceof a) {
            aVar = (a) continuationImpl;
            int i2 = aVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuationImpl);
            }
        } else {
            aVar = new a(this, continuationImpl);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.d;
        try {
            if (i3 == 0) {
                b.b(obj);
                List list = this.d;
                aVar.a = this;
                aVar.d = 1;
                if (hya.l(list, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = aVar.a;
                try {
                    b.b(obj);
                } catch (Throwable th) {
                    this.d.clear();
                    throw th;
                }
            }
            this.a.invoke(StartupState.COMPLETED);
            this.d.clear();
            return Unit.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th2) {
            this.a.invoke(StartupState.ERROR);
            throw th2;
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        j2a j2aVar = this.c;
        j2aVar.getClass();
        return f.plus(j2aVar, this.b);
    }
}
