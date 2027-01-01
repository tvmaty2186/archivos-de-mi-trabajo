package com.facebook.react.modules.fresco;

import android.content.Context;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ck6;
import defpackage.gf8;
import defpackage.ht4;
import defpackage.it0;
import defpackage.it4;
import defpackage.iw6;
import defpackage.jt4;
import defpackage.kd4;
import defpackage.lt4;
import defpackage.nl4;
import defpackage.pj8;
import defpackage.r34;
import defpackage.sq7;
import defpackage.uv2;
import defpackage.v34;
import defpackage.w34;
import defpackage.wt9;
import defpackage.xi3;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001$B)\b\u0007\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/modules/fresco/FrescoModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "clearOnDestroy", "Ljt4;", "imagePipelineConfig", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;ZLjt4;)V", "Lht4;", "imagePipeline", "hasBeenInitializedExternally", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lht4;ZZ)V", "", "initialize", "()V", "", "getName", "()Ljava/lang/String;", "clearSensitiveData", "onHostResume", "onHostPause", "onHostDestroy", "invalidate", "Z", "config", "Ljt4;", "pipeline", "Lht4;", "getImagePipeline", "()Lht4;", "Companion", "v34", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = FrescoModule.NAME, needsEagerInit = true)
public class FrescoModule extends ReactContextBaseJavaModule implements LifecycleEventListener, TurboModule {

    @NotNull
    public static final v34 Companion = new v34();

    @NotNull
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;

    @Nullable
    private jt4 config;

    @Nullable
    private ht4 pipeline;

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext, @Nullable ht4 ht4Var, boolean z, boolean z2) {
        this(reactApplicationContext, z, null, 4, null);
        this.pipeline = ht4Var;
        if (z2) {
            hasBeenInitialized = true;
        }
    }

    @NotNull
    public static final it4 getDefaultConfigBuilder(@NotNull ReactContext reactContext) {
        Companion.getClass();
        return v34.a(reactContext);
    }

    private final ht4 getImagePipeline() {
        if (this.pipeline == null) {
            lt4 lt4Var = lt4.o;
            gf8.l(lt4Var, "ImagePipelineFactory was not initialized!");
            this.pipeline = lt4Var.e();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        Companion.getClass();
        return hasBeenInitialized;
    }

    public void clearSensitiveData() {
        ht4 imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            kd4 kd4Var = new kd4(12);
            imagePipeline.f.b(kd4Var);
            imagePipeline.g.b(kd4Var);
            Object obj = imagePipeline.c.get();
            obj.getClass();
            uv2 uv2Var = (uv2) obj;
            uv2Var.b().a();
            uv2Var.c().a();
            Iterator it = uv2Var.a().entrySet().iterator();
            while (it.hasNext()) {
                ((it0) ((Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        boolean z;
        boolean z2 = nl4.z(5);
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        reactApplicationContext.addLifecycleEventListener(this);
        Companion.getClass();
        boolean z3 = hasBeenInitialized;
        jt4 jt4Var = this.config;
        if (!z3) {
            if (jt4Var == null) {
                jt4Var = new jt4(v34.a(reactApplicationContext));
            }
            ck6 ck6Var = new ck6(9);
            Context applicationContext = reactApplicationContext.getApplicationContext();
            wt9 wt9Var = new wt9(ck6Var);
            w34.y();
            if (r34.b) {
                xi3.a.getClass();
                if (z2) {
                    nl4.C(5, r34.class.getSimpleName(), "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
                }
            } else {
                r34.b = true;
            }
            synchronized (iw6.class) {
                z = iw6.a != null;
            }
            if (!z) {
                w34.y();
                try {
                    try {
                        try {
                            try {
                                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, applicationContext);
                            } catch (Throwable th) {
                                w34.y();
                                throw th;
                            }
                        } catch (NoSuchMethodException unused) {
                            iw6.F(new ck6(17));
                        }
                    } catch (IllegalAccessException unused2) {
                        iw6.F(new ck6(17));
                    }
                } catch (ClassNotFoundException unused3) {
                    iw6.F(new ck6(17));
                } catch (InvocationTargetException unused4) {
                    iw6.F(new ck6(17));
                }
                w34.y();
            }
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (lt4.class) {
                try {
                    if (lt4.o != null) {
                        xi3.a.getClass();
                        if (z2) {
                            nl4.C(5, lt4.class.getSimpleName(), "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
                        }
                    }
                    lt4.o = new lt4(jt4Var);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            w34.y();
            sq7 sq7Var = new sq7(applicationContext2, wt9Var);
            r34.a = sq7Var;
            SimpleDraweeView.f897i = sq7Var;
            w34.y();
            w34.y();
            hasBeenInitialized = true;
        } else if (jt4Var != null) {
            xi3.o("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        ht4 imagePipeline;
        Companion.getClass();
        if (hasBeenInitialized && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            kd4 kd4Var = new kd4(12);
            imagePipeline.f.b(kd4Var);
            imagePipeline.g.b(kd4Var);
        }
    }

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext, @Nullable ht4 ht4Var) {
        this(reactApplicationContext, ht4Var, false, false, 12, null);
    }

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext, @Nullable ht4 ht4Var, boolean z) {
        this(reactApplicationContext, ht4Var, z, false, 8, null);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext, boolean z) {
        this(reactApplicationContext, z, null, 4, null);
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, jt4 jt4Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? null : jt4Var);
    }

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext, boolean z, @Nullable jt4 jt4Var) {
        super(reactApplicationContext);
        this.clearOnDestroy = z;
        this.config = jt4Var;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, ht4 ht4Var, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, ht4Var, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? false : z2);
    }

    public FrescoModule(@Nullable ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }
}
