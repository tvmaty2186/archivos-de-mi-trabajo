package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import defpackage.xw5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class NativeLoadingModule$loadingController$1 extends FunctionReferenceImpl implements Function0<xw5> {
    public NativeLoadingModule$loadingController$1(Object obj) {
        super(0, obj, NativeLoadingModule.class, "createLoadingDialog", "createLoadingDialog()Lcom/newleaf/app/android/victor/dialog/LoadingDialog;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final xw5 invoke() {
        return ((NativeLoadingModule) this.receiver).createLoadingDialog();
    }
}
