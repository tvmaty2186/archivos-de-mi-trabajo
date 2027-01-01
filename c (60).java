package androidx.room;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ String[] b;

    public c(ir3 ir3Var, String[] strArr) {
        this.a = ir3Var;
        this.b = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1;
        if (continuation instanceof MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1) {
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 = (MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1) continuation;
            int i2 = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 = new MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1 = new MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            Set set = (Set) obj;
            SetBuilder setBuilder = new SetBuilder();
            for (String str : this.b) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (kotlin.text.d.q(str, (String) it.next(), true)) {
                        setBuilder.add(str);
                    }
                }
            }
            Set setBuild = setBuilder.build();
            Set set2 = setBuild.isEmpty() ? null : setBuild;
            if (set2 != null) {
                multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.a.emit(set2, multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
