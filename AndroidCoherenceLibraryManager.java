package com.unity3d.ads.core.domain.coherence;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.coherence.c;
import com.unity3d.coherence.e;
import defpackage.a0b;
import defpackage.bn6;
import defpackage.lc1;
import defpackage.xca;
import defpackage.yca;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001c\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/unity3d/ads/core/domain/coherence/AndroidCoherenceLibraryManager;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Landroid/content/Context;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "", "initializeLibrary", "()V", "", "eventId", "", "getCommonAttributes", "(I)[B", "wasmModule", "initialize", "([B)V", "executeWasmData", "()[B", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "pipelineLock", "Ljava/lang/Object;", "Llc1;", "cachedPipeline", "Llc1;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidCoherenceLibraryManager implements CoherenceLibraryManager {

    @NotNull
    private static final Companion Companion = new Companion(null);
    private static final int PRODUCT_ID = 2;
    private final Context appContext;

    @Nullable
    private lc1 cachedPipeline;

    @NotNull
    private final AtomicBoolean initialized;

    @NotNull
    private final Logger logger;

    @NotNull
    private final Object pipelineLock;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidCoherenceLibraryManager(@NotNull Context context, @NotNull Logger logger, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        context.getClass();
        logger.getClass();
        sendDiagnosticEvent.getClass();
        this.logger = logger;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.appContext = context.getApplicationContext();
        this.initialized = new AtomicBoolean(false);
        this.pipelineLock = new Object();
    }

    private final void initializeLibrary() {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this) {
            if (this.initialized.get()) {
                return;
            }
            Context context = this.appContext;
            Objects.requireNonNull(context, "context must not be null");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            if (c.d == null) {
                synchronized (c.class) {
                    try {
                        if (c.d == null) {
                            c.d = new c(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.initialized.set(true);
            Unit unit = Unit.a;
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_init_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    @Nullable
    public byte[] executeWasmData() {
        lc1 lc1Var;
        synchronized (this.pipelineLock) {
            lc1Var = this.cachedPipeline;
        }
        if (lc1Var == null) {
            return new byte[0];
        }
        try {
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            byte[] bArrA = ((e) lc1Var).a(new byte[0]);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_execute_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrA;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM execution failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    @Nullable
    public byte[] getCommonAttributes(int eventId) {
        try {
            initializeLibrary();
            a0b a0bVar = new a0b(eventId, 1);
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            c cVar = c.d;
            if (cVar == null) {
                throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
            }
            byte[] bArrA = cVar.a.a(a0bVar);
            if (bArrA == null) {
                return bArrA;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_get_common_attributes_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrA;
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary fetching payload failed", th);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public void initialize(@NotNull byte[] wasmModule) {
        wasmModule.getClass();
        try {
            initializeLibrary();
            if (wasmModule.length == 0) {
                return;
            }
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            synchronized (this.pipelineLock) {
                lc1 lc1Var = this.cachedPipeline;
                if (lc1Var != null) {
                    ((e) lc1Var).b(wasmModule);
                } else {
                    byte[] bArr = (byte[]) wasmModule.clone();
                    c cVar = c.d;
                    if (cVar == null) {
                        throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
                    }
                    this.cachedPipeline = new e(((c) cVar.b.a).c, bArr);
                }
                Unit unit = Unit.a;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_warm_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        } catch (Throwable th) {
            this.logger.error("CoherenceLibrary WASM warm-up failed", th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/core/domain/coherence/AndroidCoherenceLibraryManager$Companion;", "", "<init>", "()V", "PRODUCT_ID", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
