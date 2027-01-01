package com.newleaf.app.android.victor.login.rstvauth;

import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.l;
import defpackage.j2b;
import defpackage.m55;
import defpackage.v19;
import defpackage.xxa;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static boolean b() {
        l lVar = xxa.a;
        if (!lVar.f2145h || lVar.z() <= 0 || StringsKt.V(lVar.v())) {
            return false;
        }
        UserInfo userInfoB = lVar.B();
        return ((userInfoB != null ? userInfoB.getUser_info() : null) == null || lVar.o0()) ? false : true;
    }

    public static boolean c(v19 v19Var) {
        v19Var.getClass();
        l lVar = xxa.a;
        return lVar.z() == v19Var.a && lVar.v().equals(v19Var.b) && !lVar.o0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, boolean z2, ContinuationImpl continuationImpl) {
        RstvAuthRepository$account$1 rstvAuthRepository$account$1;
        l lVar;
        l lVar2;
        if (continuationImpl instanceof RstvAuthRepository$account$1) {
            rstvAuthRepository$account$1 = (RstvAuthRepository$account$1) continuationImpl;
            int i2 = rstvAuthRepository$account$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rstvAuthRepository$account$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rstvAuthRepository$account$1 = new RstvAuthRepository$account$1(this, continuationImpl);
            }
        } else {
            rstvAuthRepository$account$1 = new RstvAuthRepository$account$1(this, continuationImpl);
        }
        Object obj = rstvAuthRepository$account$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = rstvAuthRepository$account$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            lVar = xxa.a;
            if (z || !b()) {
                if (!z2) {
                    j2b.h("RsApp login pending");
                    return null;
                }
                RstvAuthRepository$account$success$1 rstvAuthRepository$account$success$1 = new RstvAuthRepository$account$success$1(lVar, null);
                rstvAuthRepository$account$1.L$0 = lVar;
                rstvAuthRepository$account$1.Z$0 = z;
                rstvAuthRepository$account$1.Z$1 = z2;
                rstvAuthRepository$account$1.label = 1;
                Object objK = kotlinx.coroutines.c.k(30000L, rstvAuthRepository$account$success$1, rstvAuthRepository$account$1);
                if (objK == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lVar2 = lVar;
                obj = objK;
            }
            if (lVar.z() <= 0 && !StringsKt.V(lVar.v()) && !lVar.o0()) {
                return new v19(lVar.z(), lVar.v(), lVar.w() == 0);
            }
            j2b.h("RsApp account unavailable");
            return null;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        lVar2 = (l) rstvAuthRepository$account$1.L$0;
        kotlin.b.b(obj);
        Boolean bool = (Boolean) obj;
        if (!(bool != null ? bool.booleanValue() : false)) {
            j2b.h("RsApp login unavailable");
            return null;
        }
        lVar = lVar2;
        if (lVar.z() <= 0) {
        }
        j2b.h("RsApp account unavailable");
        return null;
    }
}
