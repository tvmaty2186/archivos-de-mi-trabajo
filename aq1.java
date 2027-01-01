package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class aq1 {
    public static final bq1 a;

    static {
        bq1 vbaVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            vbaVar = (bq1) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(bq1.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            vbaVar = new vba();
        } catch (Exception e2) {
            x7c.o("Storage override failed to initialize", e2);
            return;
        }
        a = vbaVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            cq1.c.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
