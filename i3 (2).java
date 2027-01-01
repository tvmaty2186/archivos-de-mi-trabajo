package io.adjoe.core.net;

import io.adjoe.localization.Localization;
import io.adjoe.utils.widget.notification.AdjoeNotification;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i3 extends Lambda implements Function0 {
    public static final i3 a = new i3();

    public i3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new dd((Localization) z3.r.getValue(), (x1) z3.p.getValue(), (AdjoeNotification) z3.A.getValue());
    }
}
