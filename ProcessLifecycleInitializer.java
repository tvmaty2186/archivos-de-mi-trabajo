package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import defpackage.j2b;
import defpackage.jw;
import defpackage.tr5;
import defpackage.ur5;
import defpackage.xx4;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lxx4;", "Lds5;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements xx4 {
    @Override // defpackage.xx4
    public final Object create(Context context) {
        context.getClass();
        jw jwVarK = jw.k(context);
        jwVarK.getClass();
        if (!((HashSet) jwVarK.c).contains(ProcessLifecycleInitializer.class)) {
            j2b.h("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!ur5.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new tr5());
        }
        ProcessLifecycleOwner.Companion.getClass();
        ProcessLifecycleOwner.newInstance.attach$lifecycle_process_release(context);
        return ProcessLifecycleOwner.newInstance;
    }

    @Override // defpackage.xx4
    public final List dependencies() {
        return EmptyList.INSTANCE;
    }
}
