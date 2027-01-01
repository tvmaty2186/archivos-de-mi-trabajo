package io.bidmachine;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/bidmachine/BidMachineInitProvider;", "Lio/bidmachine/internal/d;", "<init>", "()V", "", "onCreate", "()Z", "Landroid/content/Context;", "context", "", "preInitialize", "(Landroid/content/Context;)V", "Lio/bidmachine/internal/a;", "startupWatcherThread", "Lio/bidmachine/internal/a;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BidMachineInitProvider extends io.bidmachine.internal.d {

    @NotNull
    private final io.bidmachine.internal.a startupWatcherThread;

    public BidMachineInitProvider() {
        io.bidmachine.internal.a aVar = new io.bidmachine.internal.a(System.currentTimeMillis());
        this.startupWatcherThread = aVar;
        aVar.start();
    }

    @Override // io.bidmachine.internal.d, android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            io.bidmachine.internal.a aVar = this.startupWatcherThread;
            aVar.getClass();
            aVar.g = new WeakReference(context.getApplicationContext());
        }
        this.startupWatcherThread.c(1);
        boolean zOnCreate = super.onCreate();
        this.startupWatcherThread.c(2);
        return zOnCreate;
    }

    @Override // io.bidmachine.internal.d
    public void preInitialize(@NotNull Context context) {
        context.getClass();
        t.h(context);
    }
}
