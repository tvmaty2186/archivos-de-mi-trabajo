package com.google.android.play.core.integrity;

import android.content.Context;
import androidx.annotation.NonNull;
import defpackage.kzb;
import defpackage.l8c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class IntegrityManagerFactory {
    @NonNull
    public static IntegrityManager create(Context context) {
        kzb kzbVar;
        synchronized (l8c.class) {
            try {
                if (l8c.a == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    l8c.a = new kzb(context);
                }
                kzbVar = l8c.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (IntegrityManager) kzbVar.a.a();
    }
}
