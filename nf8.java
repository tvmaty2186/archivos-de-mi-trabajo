package defpackage;

import com.crazymaple.im.callback.CompletionCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nf8 implements CompletionCallback {
    public nf8(oya oyaVar) {
    }

    @Override // com.crazymaple.im.callback.CompletionCallback
    public final void onFail(Throwable th) {
        th.getClass();
        oya.m(1001, th.getMessage());
    }

    @Override // com.crazymaple.im.callback.CompletionCallback
    public final void onSuccess() {
    }
}
