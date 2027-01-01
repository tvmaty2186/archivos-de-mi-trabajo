package com.newleaf.app.android.victor.launch;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import defpackage.dx;
import defpackage.py5;
import defpackage.r32;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/launch/InitializationProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "apm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() throws StartupExtensionException {
        Context context = getContext();
        if (context == null) {
            throw new StartupExtensionException("Context cannot be null");
        }
        py5 py5Var = dx.p;
        dx dxVarQ = r32.q(context);
        Context context2 = dxVarQ.l;
        try {
            try {
                Trace.beginSection("StartupExtension");
                ComponentName componentName = new ComponentName(context2, (Class<?>) InitializationProvider.class);
                Trace.beginSection("Startup::getProviderInfo");
                Unit unit = Unit.a;
                try {
                    ProviderInfo providerInfo = context2.getPackageManager().getProviderInfo(componentName, 128);
                    Trace.endSection();
                    providerInfo.getClass();
                    Bundle bundle = providerInfo.metaData;
                    bundle.getClass();
                    dxVarQ.e(bundle);
                    dxVarQ.c(bundle);
                    return true;
                } finally {
                    Trace.endSection();
                }
            } catch (PackageManager.NameNotFoundException e) {
                throw new StartupExtensionException(e);
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new IllegalStateException("Not allowed.");
    }
}
