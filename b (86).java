package io.bidmachine.util.viewabilitytracker.metric;

import android.view.View;
import defpackage.d7a;
import defpackage.mk6;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b implements mk6 {
    public static final d7a b = new d7a("LifecycleMetric");
    public final List a;

    public b(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.mk6
    public final boolean a(final View view) {
        if (!this.a.contains(ViewabilityLifecycleMetric$State.HAS_WINDOW_FOCUS) || view.hasWindowFocus()) {
            return true;
        }
        b.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityLifecycleMetric$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Check failed: view window focus (false), must be true - " + view;
            }
        });
        return false;
    }
}
