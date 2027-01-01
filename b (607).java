package i;

import com.newleaf.app.android.victor.launch.StartupState;
import defpackage.cx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mc2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends ContinuationImpl {
    public cx a;
    public /* synthetic */ Object b;
    public final /* synthetic */ cx c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(cx cxVar, Continuation continuation) {
        super(continuation);
        this.c = cxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        cx cxVar = this.c;
        cxVar.getClass();
        int i2 = this.d;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.d = i2 - Integer.MIN_VALUE;
        } else {
            this = new b(cxVar, this);
        }
        Object obj2 = this.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.d;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj2);
                c cVar = new c(cxVar, null);
                this.a = cxVar;
                this.d = 1;
                if (kotlinx.coroutines.c.j(0L, cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cxVar = this.a;
                try {
                    kotlin.b.b(obj2);
                } catch (Throwable th) {
                    cxVar.d.clear();
                    throw th;
                }
            }
            cxVar.a.invoke(StartupState.COMPLETED);
            cxVar.d.clear();
            return Unit.a;
        } catch (CancellationException e) {
            List list = cxVar.d;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (((mc2) obj3).isActive()) {
                    arrayList.add(obj3);
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj4 = arrayList.get(i4);
                i4++;
                ((kotlinx.coroutines.d) ((mc2) obj4)).h(null);
            }
            throw e;
        } catch (Throwable th2) {
            cxVar.a.invoke(StartupState.ERROR);
            throw th2;
        }
    }
}
