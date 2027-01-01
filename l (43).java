package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import defpackage.ki1;
import defpackage.uq1;
import defpackage.yt9;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l {
    public final uq1 a;
    public final com.moloco.sdk.internal.services.g b;
    public final String c;
    public yt9 d;
    public final SimpleDateFormat e;

    public l(uq1 uq1Var, com.moloco.sdk.internal.services.g gVar, String str) {
        gVar.getClass();
        this.a = uq1Var;
        this.b = gVar;
        this.c = str;
        TimeZone timeZone = TimeZone.getDefault();
        timeZone.getClass();
        this.e = d0.b("HH:mm:ss", timeZone);
    }

    public final synchronized void a(long j, Function1 function1) {
        Throwable th;
        try {
            try {
                yt9 yt9Var = this.d;
                if (yt9Var != null) {
                    try {
                        if (yt9Var.isActive()) {
                            yt9Var.h(null);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", "Task " + this.c + " cancelled", null, false, 12, null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.d = ki1.C(this.a, null, null, new d.b(this, j, function1, null), 3);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }
}
