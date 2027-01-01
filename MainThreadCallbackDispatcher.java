package com.crazymaple.im.core;

import android.os.Handler;
import android.os.Looper;
import defpackage.px8;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/crazymaple/im/core/MainThreadCallbackDispatcher;", "Lcom/crazymaple/im/core/CallbackDispatcher;", "<init>", "()V", "Ljava/lang/Runnable;", "block", "", "dispatch", "(Ljava/lang/Runnable;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainThreadCallbackDispatcher implements CallbackDispatcher {
    public final Handler a;

    public MainThreadCallbackDispatcher() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(new Handler(Looper.getMainLooper()));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        this.a = (Handler) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    @Override // com.crazymaple.im.core.CallbackDispatcher
    public void dispatch(@NotNull Runnable block) {
        Object objH;
        block.getClass();
        Handler handler = this.a;
        if (handler != null) {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Boolean.valueOf(Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m812isFailureimpl(objH)) {
                objH = bool;
            }
            if (!((Boolean) objH).booleanValue()) {
                handler.post(block);
                return;
            }
        }
        block.run();
    }
}
