package io.ktor.client.engine;

import defpackage.mj1;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.android.AndroidClientEngine;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.util.CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/HttpClientEngine;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HttpClientEngineBase implements HttpClientEngine {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(HttpClientEngineBase.class, "closed");
    public final Lazy a;
    public final Lazy b;

    @NotNull
    private volatile /* synthetic */ int closed = 0;

    public HttpClientEngineBase() {
        final int i2 = 0;
        this.a = a.b(new Function0(this) { // from class: tl4
            public final /* synthetic */ HttpClientEngineBase b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                HttpClientEngineBase httpClientEngineBase = this.b;
                switch (i3) {
                    case 0:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClientEngineBase.c;
                        ((AndroidClientEngine) httpClientEngineBase).d.getClass();
                        pa2 pa2Var = ow2.a;
                        return u82.b;
                    default:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = HttpClientEngineBase.c;
                        return f.plus(new j2a(null), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(os1.a)).plus((ns1) httpClientEngineBase.a.getValue()).plus(new ss1("ktor-android-context"));
                }
            }
        });
        final int i3 = 1;
        this.b = a.b(new Function0(this) { // from class: tl4
            public final /* synthetic */ HttpClientEngineBase b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                HttpClientEngineBase httpClientEngineBase = this.b;
                switch (i4) {
                    case 0:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClientEngineBase.c;
                        ((AndroidClientEngine) httpClientEngineBase).d.getClass();
                        pa2 pa2Var = ow2.a;
                        return u82.b;
                    default:
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = HttpClientEngineBase.c;
                        return f.plus(new j2a(null), new CoroutinesUtilsKt$SilentSupervisor$$inlined$CoroutineExceptionHandler$1(os1.a)).plus((ns1) httpClientEngineBase.a.getValue()).plus(new ss1("ktor-android-context"));
                }
            }
        });
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    /* JADX INFO: renamed from: F */
    public Set getE() {
        return EmptySet.INSTANCE;
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public final void M(HttpClient httpClient) {
        HttpSendPipeline httpSendPipeline = httpClient.g;
        HttpSendPipeline.g.getClass();
        httpSendPipeline.g(HttpSendPipeline.k, new HttpClientEngine$install$1(httpClient, this, null));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (c.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element element = getB().get(xj6.f4567h);
            mj1 mj1Var = element instanceof mj1 ? (mj1) element : null;
            if (mj1Var == null) {
                return;
            }
            ((yh5) mj1Var).x0();
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return (CoroutineContext) this.b.getValue();
    }
}
