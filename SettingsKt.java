package com.cms.ad.sdk.store;

import android.content.Context;
import androidx.datastore.preferences.a;
import defpackage.h22;
import defpackage.km8;
import defpackage.wq8;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroid/content/Context;", "Lh22;", "La58;", "dataStore$delegate", "Lkm8;", "getDataStore", "(Landroid/content/Context;)Lh22;", "dataStore", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SettingsKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

    @NotNull
    private static final km8 dataStore$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SettingsKt.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        wq8.a.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        dataStore$delegate = a.a("settings", null, 14);
    }

    @NotNull
    public static final h22 getDataStore(@NotNull Context context) {
        context.getClass();
        return (h22) dataStore$delegate.h(context, $$delegatedProperties[0]);
    }
}
