package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import defpackage.xw5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class NativeLoadingModule$loadingController$2 extends FunctionReferenceImpl implements Function1<xw5, Boolean> {
    public static final NativeLoadingModule$loadingController$2 INSTANCE = new NativeLoadingModule$loadingController$2();

    public NativeLoadingModule$loadingController$2() {
        super(1, xw5.class, "isShowing", "isShowing()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(xw5 xw5Var) {
        xw5Var.getClass();
        return Boolean.valueOf(xw5Var.isShowing());
    }
}
