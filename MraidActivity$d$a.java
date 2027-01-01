package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import defpackage.ki1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class MraidActivity$d$a extends FunctionReferenceImpl implements Function0<Unit> {
    public MraidActivity$d$a(Object obj) {
        super(0, obj, m.class, "onSkipOrClose", "onSkipOrClose()V", 0);
    }

    public final void a() {
        m mVar = (m) this.receiver;
        mVar.getClass();
        ki1.C(mVar.b, null, null, new k.a(mVar, l.SkipOrClose, null), 3);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar = mVar.d;
        if (lVar != null) {
            lVar.c("");
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }
}
