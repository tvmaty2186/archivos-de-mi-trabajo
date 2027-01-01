package com.newleaf.app.android.victor.base;

import android.content.Context;
import com.bumptech.glide.a;
import com.bumptech.glide.annotation.Excludes;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.DecodeFormat;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.ax0;
import defpackage.e61;
import defpackage.g36;
import defpackage.g94;
import defpackage.id7;
import defpackage.jd7;
import defpackage.jp;
import defpackage.kd7;
import defpackage.kr8;
import defpackage.opb;
import defpackage.pd7;
import defpackage.qs0;
import defpackage.r32;
import defpackage.rv8;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Excludes({kd7.class})
@GlideModule
public final class CustomGlideModule extends kd7 {
    public CustomGlideModule() {
        super(14);
    }

    @Override // defpackage.kd7
    public final void M(Context context, g94 g94Var) {
        long j;
        rv8 rv8Var = (rv8) new rv8().m(DecodeFormat.PREFER_RGB_565);
        if (r32.z().booleanValue()) {
            rv8Var = (rv8) rv8Var.g();
        }
        Runtime.getRuntime().maxMemory();
        long j2 = 134217728;
        if (r32.z().booleanValue()) {
            j = 134217728;
            j2 = 33554432;
        } else {
            j = 268435456;
        }
        g94Var.f = new g36(j2);
        g94Var.f2843i = new e61(context, "KissImages", j);
        g94Var.m = new opb(rv8Var, 27);
    }

    @Override // defpackage.c94
    public final void z(Context context, a aVar, kr8 kr8Var) {
        id7 id7Var = new id7();
        id7Var.f = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        id7Var.a(10L, timeUnit);
        id7Var.d(15L, timeUnit);
        id7Var.f(15L, timeUnit);
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (Intrinsics.b(str, victorApplication.getPackageName())) {
            id7Var.c.add(new ax0(3));
            id7Var.c.add(new ax0(2));
        }
        id7Var.c.add(qs0.b);
        id7Var.c(Proxy.NO_PROXY);
        kr8Var.j(new pd7(new jd7(id7Var)));
    }
}
