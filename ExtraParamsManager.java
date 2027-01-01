package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;
import defpackage.gf8;
import defpackage.lb0;
import defpackage.lz9;
import io.bidmachine.protobuf.Extras;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class ExtraParamsManager {

    @NonNull
    static final String KEY_MRAID_JS = "mraid_js";

    @Nullable
    private static volatile ExtraParamsManager instance;

    @Nullable
    private Struct privateExtras;

    @NonNull
    private final AtomicBoolean isExtrasPrepared = new AtomicBoolean(false);

    @NonNull
    private final AtomicBoolean needLoadFromStore = new AtomicBoolean(true);

    @NonNull
    private final Object loadFromStoreLock = new Object();

    @NonNull
    private final Object updateExtrasLock = new Object();

    @NonNull
    private final lz9 publicDataRetriever = new lz9(8, false);

    @NonNull
    private final lz9 internalDataRetriever = new lz9(8, false);

    private ExtraParamsManager() {
    }

    private void checkAndPrepareExtras(@NonNull Context context, @Nullable Extras extras) {
        synchronized (this.updateExtrasLock) {
            try {
                if (isExtrasPrepared()) {
                    return;
                }
                setExtras(context, extras);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static ExtraParamsManager get() {
        ExtraParamsManager extraParamsManager;
        ExtraParamsManager extraParamsManager2 = instance;
        if (extraParamsManager2 != null) {
            return extraParamsManager2;
        }
        synchronized (ExtraParamsManager.class) {
            try {
                extraParamsManager = instance;
                if (extraParamsManager == null) {
                    extraParamsManager = new ExtraParamsManager();
                    instance = extraParamsManager;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return extraParamsManager;
    }

    @NonNull
    public lz9 getInternalDataRetriever(@NonNull Context context) {
        loadFromStore(context);
        return this.internalDataRetriever;
    }

    @Nullable
    public Struct getPrivateStruct(@NonNull Context context) {
        loadFromStore(context);
        return this.privateExtras;
    }

    @Nullable
    public Object getPublic(@NonNull Context context, @NonNull String str) {
        loadFromStore(context);
        lz9 lz9Var = this.publicDataRetriever;
        lz9Var.getClass();
        return lz9Var.k(str, null);
    }

    public boolean isExtrasPrepared() {
        return this.isExtrasPrepared.get();
    }

    public void loadFromStore(@NonNull Context context) {
        Extras from;
        if (isExtrasPrepared()) {
            return;
        }
        synchronized (this.loadFromStoreLock) {
            try {
                if (this.needLoadFromStore.compareAndSet(true, false)) {
                    SharedPreferences sharedPreferencesA = gf8.a(context);
                    try {
                        from = Extras.parseFrom(Base64.decode(gf8.H(sharedPreferencesA, "init_extras"), 0));
                    } catch (Exception unused) {
                        gf8.O(sharedPreferencesA, "init_extras");
                        from = null;
                    }
                    checkAndPrepareExtras(context, from);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setExtras(@NonNull Context context, @Nullable Extras extras) {
        this.isExtrasPrepared.set(true);
        this.needLoadFromStore.set(false);
        synchronized (this.updateExtrasLock) {
            lz9 lz9Var = this.publicDataRetriever;
            try {
                if (extras == null) {
                    ((ConcurrentHashMap) lz9Var.a).clear();
                    ((ConcurrentHashMap) this.internalDataRetriever.a).clear();
                    this.privateExtras = null;
                    gf8.O(gf8.a(context), "init_extras");
                    return;
                }
                Struct struct = extras.getPublic();
                lz9Var.getClass();
                HashMap mapE0 = lb0.e0(struct);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lz9Var.a;
                concurrentHashMap.clear();
                if (mapE0 != null) {
                    concurrentHashMap.putAll(mapE0);
                }
                lz9 lz9Var2 = this.internalDataRetriever;
                Struct internal = extras.getInternal();
                lz9Var2.getClass();
                HashMap mapE1 = lb0.e0(internal);
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) lz9Var2.a;
                concurrentHashMap2.clear();
                if (mapE1 != null) {
                    concurrentHashMap2.putAll(mapE1);
                }
                this.privateExtras = extras.getPrivate();
                try {
                    gf8.L(gf8.a(context), "init_extras", Base64.encodeToString(extras.toByteArray(), 0));
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
