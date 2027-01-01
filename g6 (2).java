package io.adjoe.core.net;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.eya;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g6 extends Lambda implements Function0 {
    public final /* synthetic */ h6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(h6 h6Var) {
        super(0);
        this.a = h6Var;
    }

    public static final void a(h6 h6Var, AppSetIdInfo appSetIdInfo) {
        h6Var.getClass();
        appSetIdInfo.getClass();
        h6Var.b.a("ADJOE_APP_SET_IO", appSetIdInfo.getId());
        h6Var.b.a("ADJOE_APP_SET_SCOPE", appSetIdInfo.getScope() == 1 ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : "developer");
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }

    public final void a() {
        h6 h6Var = this.a;
        io.adjoe.sdk.internal.o.a(h6Var.a, (OnSuccessListener) new eya(h6Var, 19));
    }
}
