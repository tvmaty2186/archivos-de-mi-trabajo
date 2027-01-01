package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.b;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.aa4;
import defpackage.abc;
import defpackage.h22;
import defpackage.ns1;
import defpackage.pr9;
import defpackage.rv;
import defpackage.s8a;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\u0002¢\u0006\u0004\b\f\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;", "", "Landroid/content/Context;", "context", "Lns1;", "dispatcher", "<init>", "(Landroid/content/Context;Lns1;)V", "Lh22;", "Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;", "createDataStore", "()Lh22;", "invoke", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lns1;", "getDispatcher", "()Lns1;", "cachedDataStore", "Lh22;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UniversalRequestDataStoreProvider {

    @Nullable
    private h22 cachedDataStore;

    @NotNull
    private final Context context;

    @NotNull
    private final ns1 dispatcher;

    public UniversalRequestDataStoreProvider(@NotNull Context context, @NotNull ns1 ns1Var) {
        context.getClass();
        ns1Var.getClass();
        this.context = context;
        this.dispatcher = ns1Var;
    }

    private final h22 createDataStore() {
        return b.b(new UniversalRequestStoreSerializer(), new aa4(new s8a(24)), null, abc.b(this.dispatcher.plus(rv.b())), new pr9(this, 11), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestStoreOuterClass.UniversalRequestStore createDataStore$lambda$2(CorruptionException corruptionException) {
        corruptionException.getClass();
        return new UniversalRequestStoreSerializer().getDefaultValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createDataStore$lambda$3(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        return ContextExtensionsKt.unityAdsDataStoreFile(universalRequestDataStoreProvider.context, ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final ns1 getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final h22 invoke() {
        synchronized (this) {
            h22 h22Var = this.cachedDataStore;
            if (h22Var != null) {
                return h22Var;
            }
            h22 h22VarCreateDataStore = createDataStore();
            this.cachedDataStore = h22VarCreateDataStore;
            return h22VarCreateDataStore;
        }
    }
}
