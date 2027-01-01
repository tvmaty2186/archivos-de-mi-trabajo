package defpackage;

import android.app.Application;
import android.os.Looper;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e1c {

    @NotNull
    private final Lazy application$delegate;

    @NotNull
    private final Lazy cacheBaseDir$delegate;

    @NotNull
    private final Lazy executor$delegate;

    @NotNull
    private final AtomicReference<gzb> apm = new AtomicReference<>(null);

    @NotNull
    private final AtomicBoolean isRunning = new AtomicBoolean(false);

    @NotNull
    private final AtomicLong monitorIntervalInMillis = new AtomicLong(Long.MAX_VALUE);

    @NotNull
    private final LinkedBlockingQueue<a1c> monitorDataObservers = new LinkedBlockingQueue<>();

    public e1c() {
        final int i2 = 0;
        this.application$delegate = a.b(new Function0(this) { // from class: e0c
            public final /* synthetic */ e1c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                e1c e1cVar = this.b;
                switch (i3) {
                    case 0:
                        return e1c.a(e1cVar);
                    case 1:
                        e1c.c(e1cVar);
                        return null;
                    default:
                        return e1c.b(e1cVar);
                }
            }
        });
        final int i3 = 1;
        this.executor$delegate = a.b(new Function0(this) { // from class: e0c
            public final /* synthetic */ e1c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e1c e1cVar = this.b;
                switch (i4) {
                    case 0:
                        return e1c.a(e1cVar);
                    case 1:
                        e1c.c(e1cVar);
                        return null;
                    default:
                        return e1c.b(e1cVar);
                }
            }
        });
        final int i4 = 2;
        this.cacheBaseDir$delegate = a.b(new Function0(this) { // from class: e0c
            public final /* synthetic */ e1c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e1c e1cVar = this.b;
                switch (i5) {
                    case 0:
                        return e1c.a(e1cVar);
                    case 1:
                        e1c.c(e1cVar);
                        return null;
                    default:
                        return e1c.b(e1cVar);
                }
            }
        });
    }

    public static final Application a(e1c e1cVar) {
        e1cVar.getApm().get().getClass();
        throw new ClassCastException();
    }

    public static final File b(e1c e1cVar) {
        e1cVar.getApm().get().getClass();
        throw new ClassCastException();
    }

    public static final h1c c(e1c e1cVar) {
        e1cVar.getApm().get().getClass();
        throw new ClassCastException();
    }

    public void addMonitorObserver(@NotNull a1c a1cVar) {
        a1cVar.getClass();
        getMonitorDataObservers().add(a1cVar);
    }

    public void dispatchMonitorData(@NotNull Object obj, boolean z) {
        obj.getClass();
        if (z && Looper.getMainLooper() == Looper.myLooper()) {
            getExecutor();
            throw null;
        }
        Iterator<a1c> it = getMonitorDataObservers().iterator();
        it.getClass();
        if (it.hasNext()) {
            if (it.next() != null) {
                j2b.c();
            } else {
                getApm().get().getClass();
                j2b.c();
            }
        }
    }

    @NotNull
    public AtomicReference<gzb> getApm() {
        return this.apm;
    }

    @NotNull
    public Application getApplication() {
        return (Application) this.application$delegate.getValue();
    }

    @NotNull
    public File getCacheBaseDir() {
        return (File) this.cacheBaseDir$delegate.getValue();
    }

    @Nullable
    public final pyb getCpuStateSnapshotCapture() {
        if (getApm().get() == null) {
            return null;
        }
        j2b.c();
        return null;
    }

    @NotNull
    public h1c getExecutor() {
        if (this.executor$delegate.getValue() == null) {
            return null;
        }
        j2b.c();
        return null;
    }

    @NotNull
    public LinkedBlockingQueue<a1c> getMonitorDataObservers() {
        return this.monitorDataObservers;
    }

    @NotNull
    public AtomicLong getMonitorIntervalInMillis() {
        return this.monitorIntervalInMillis;
    }

    @Nullable
    public final p2c getPowerProfile() {
        if (getApm().get() == null) {
            return null;
        }
        j2b.c();
        return null;
    }

    public void init(@NotNull gzb gzbVar) {
        throw null;
    }

    @NotNull
    public AtomicBoolean isRunning() {
        return this.isRunning;
    }

    public abstract boolean isSupport();

    public void removeMonitorObserver(@NotNull a1c a1cVar) {
        a1cVar.getClass();
        getMonitorDataObservers().remove(a1cVar);
    }

    public void setMonitorInterval(long j) {
        if (j > 0) {
            getMonitorIntervalInMillis().set(j);
        }
    }

    public void start() {
        if (getApm().get() == null) {
            isSupport();
        } else {
            j2b.c();
        }
    }

    public void stop() {
        if (getApm().get() == null) {
            isSupport();
        } else {
            j2b.c();
        }
    }

    public void onAppBackground() {
    }

    public void onAppForeground() {
    }
}
