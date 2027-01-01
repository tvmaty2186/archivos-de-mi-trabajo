package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static boolean a(Context context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.m mVar) {
        context.getClass();
        d dVar = d.f;
        if (d.a(dVar)) {
            return d.a(dVar, context, intent, intent2, mVar);
        }
        dVar.d = new c(new WeakReference(context), intent, intent2, mVar);
        return false;
    }

    public static void b(b bVar) {
        bVar.getClass();
        d.f.a(bVar);
    }

    public static void a(Context context) {
        context.getClass();
        d.a(d.f, context);
    }

    public static boolean a() {
        return d.a(d.f);
    }

    public static void a(b bVar) {
        bVar.getClass();
        d.a(d.f, bVar);
    }
}
