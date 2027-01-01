package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.content.Context;
import android.content.Intent;
import com.moloco.sdk.acm.services.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final void b(b bVar) {
        bVar.getClass();
        f0 f0Var = StaticAdActivity.D;
        Boolean bool = Boolean.TRUE;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, a aVar, H$b.a aVar2, d dVar, k kVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, com.moloco.sdk.acm.recorder.b bVar2, com.moloco.sdk.acm.db.b bVar3, ContinuationImpl continuationImpl) {
        StaticAdActivity$a$a staticAdActivity$a$a;
        if (continuationImpl instanceof StaticAdActivity$a$a) {
            staticAdActivity$a$a = (StaticAdActivity$a$a) continuationImpl;
            int i2 = staticAdActivity$a$a.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                staticAdActivity$a$a.d = i2 - Integer.MIN_VALUE;
            } else {
                staticAdActivity$a$a = new StaticAdActivity$a$a(this, continuationImpl);
            }
        } else {
            staticAdActivity$a$a = new StaticAdActivity$a$a(this, continuationImpl);
        }
        Object objK = staticAdActivity$a$a.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = staticAdActivity$a$a.d;
        try {
            if (i3 == 0) {
                kotlin.b.b(objK);
                StaticAdActivity.E = bVar;
                StaticAdActivity.F = bVar2;
                StaticAdActivity.G = bVar3;
                StaticAdActivity.z = aVar;
                StaticAdActivity.y = kVar.b;
                StaticAdActivity.B = aVar2;
                StaticAdActivity.C = dVar;
                Intent intent = new Intent(context, (Class<?>) StaticAdActivity.class);
                intent.putExtra("CLOSE_DELAY_SECONDS", kVar.a);
                intent.setFlags(268435456);
                context.startActivity(intent);
                f0 f0Var = StaticAdActivity.D;
                StaticAdActivity$a$b staticAdActivity$a$b = new StaticAdActivity$a$b(null);
                staticAdActivity$a$a.a = this;
                staticAdActivity$a$a.d = 1;
                objK = e.k(f0Var, staticAdActivity$a$b, staticAdActivity$a$a);
                if (objK == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objK);
            }
            ((Boolean) objK).getClass();
            StaticAdActivity.D.j(Boxing.boxBoolean(false));
            StaticAdActivity.B = null;
            StaticAdActivity.C = null;
            StaticAdActivity.z = null;
            StaticAdActivity.y = null;
            StaticAdActivity.F = null;
            StaticAdActivity.G = null;
            StaticAdActivity staticAdActivity = StaticAdActivity.A;
            if (staticAdActivity != null) {
                staticAdActivity.finish();
            }
            return Unit.a;
        } catch (Throwable th) {
            StaticAdActivity.D.j(Boxing.boxBoolean(false));
            StaticAdActivity.B = null;
            StaticAdActivity.C = null;
            StaticAdActivity.z = null;
            StaticAdActivity.y = null;
            StaticAdActivity.F = null;
            StaticAdActivity.G = null;
            StaticAdActivity staticAdActivity2 = StaticAdActivity.A;
            if (staticAdActivity2 != null) {
                staticAdActivity2.finish();
            }
            throw th;
        }
    }
}
