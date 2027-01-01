package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class uk1 implements tb8 {
    public final /* synthetic */ int a;

    public /* synthetic */ uk1(int i2) {
        this.a = i2;
    }

    @Override // defpackage.tb8
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                pp5 pp5Var = ExecutorsRegistrar.a;
                return new ed2(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new gz1("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                pp5 pp5Var2 = ExecutorsRegistrar.a;
                return new ed2(Executors.newCachedThreadPool(new gz1("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                pp5 pp5Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new gz1("Firebase Scheduler", 0, null));
            default:
                return null;
        }
    }
}
