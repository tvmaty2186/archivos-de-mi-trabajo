package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jl implements ComponentCallbacks2 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ mu4 b;

    public jl(Ref$ObjectRef ref$ObjectRef, mu4 mu4Var) {
        this.a = ref$ObjectRef;
        this.b = mu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        Ref$ObjectRef ref$ObjectRef = this.a;
        Configuration configuration2 = (Configuration) ref$ObjectRef.element;
        int iUpdateFrom = configuration2 != null ? configuration2.updateFrom(configuration) : -1;
        Iterator it = this.b.a.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ku4 ku4Var = (ku4) ((WeakReference) ((Map.Entry) next).getValue()).get();
            if (ku4Var == null || Configuration.needNewResources(iUpdateFrom, ku4Var.b)) {
                it.remove();
            }
        }
        ref$ObjectRef.element = configuration;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.b.a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        this.b.a.clear();
    }
}
