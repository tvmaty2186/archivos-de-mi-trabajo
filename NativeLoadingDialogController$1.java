package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class NativeLoadingDialogController$1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public static final NativeLoadingDialogController$1 INSTANCE = new NativeLoadingDialogController$1();

    public NativeLoadingDialogController$1() {
        super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.a;
    }

    public final void invoke(Throwable th) {
        th.getClass();
        th.printStackTrace();
    }
}
