package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource;", "Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getValue", "", TJKeyValueStorageKt.KEY, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidUnityBootConfigDataSource implements UnityBootConfigDataSource {

    @NotNull
    private final Context context;

    public AndroidUnityBootConfigDataSource(@NotNull Context context) {
        context.getClass();
        this.context = context;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    private static final Unit getValue$lambda$2$lambda$1$lambda$0(String str, Ref$ObjectRef ref$ObjectRef, String str2) {
        str2.getClass();
        if (d.y(str2, str, false)) {
            ref$ObjectRef.element = str2.substring(str.length());
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource
    @Nullable
    public String getValue(@NotNull String key) {
        Object objH;
        key.getClass();
        try {
            px8 px8Var = Result.Companion;
            String strConcat = key.concat("=");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            InputStream inputStreamOpen = this.context.getAssets().open("bin/Data/boot.config");
            try {
                inputStreamOpen.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    Iterator it = ki1.D(bufferedReader).iterator();
                    while (it.hasNext()) {
                        getValue$lambda$2$lambda$1$lambda$0(strConcat, ref$ObjectRef, (String) it.next());
                    }
                    Unit unit = Unit.a;
                    bufferedReader.close();
                    Unit unit2 = Unit.a;
                    inputStreamOpen.close();
                    objH = Result.m806constructorimpl((String) ref$ObjectRef.element);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th5);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (String) objH;
    }
}
