package com.newleaf.app.android.victor.base.multitype;

import defpackage.yz0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/DelegateNotFoundException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DelegateNotFoundException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateNotFoundException(@NotNull Class<?> cls) {
        super(yz0.h("Have you registered the ", cls.getName(), " type and its delegate or binder?"));
        cls.getClass();
    }
}
