package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class NativeLoadingModule$loadingController$4 extends FunctionReferenceImpl implements Function1<xw5, Unit> {
    public static final NativeLoadingModule$loadingController$4 INSTANCE = new NativeLoadingModule$loadingController$4();

    public NativeLoadingModule$loadingController$4() {
        super(1, xw5.class, "dismiss", "dismiss()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((xw5) obj);
        return Unit.a;
    }

    public final void invoke(xw5 xw5Var) {
        xw5Var.getClass();
        xw5Var.dismiss();
    }
}
