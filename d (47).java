package io.bidmachine.util.viewabilitytracker.metric;

import android.graphics.Rect;
import android.view.View;
import defpackage.d7a;
import defpackage.mk6;
import defpackage.zfb;
import io.bidmachine.util.e;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements mk6 {
    public static final d7a c = new d7a("VisibilityMetric");
    public final ViewabilityVisibilityMetric$Scope a;
    public final float b;

    public d(ViewabilityVisibilityMetric$Scope viewabilityVisibilityMetric$Scope, float f) {
        viewabilityVisibilityMetric$Scope.getClass();
        this.a = viewabilityVisibilityMetric$Scope;
        this.b = f;
    }

    @Override // defpackage.mk6
    public final boolean a(final View view) {
        int i2 = zfb.$EnumSwitchMapping$0[this.a.ordinal()];
        d7a d7aVar = c;
        if (i2 == 1) {
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check failed: view is completely clipped - " + view;
                    }
                });
                return false;
            }
            final float fHeight = ((rect.height() * rect.width()) / (view.getHeight() * view.getWidth())) * 100.0f;
            if (fHeight < this.b) {
                d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check failed: view not completely visible (" + fHeight + "%), must be more then " + this.b + "% - " + view;
                    }
                });
                return false;
            }
            View viewE = e.e(view);
            if (viewE == null) {
                d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check failed: content or root layout not found - " + view;
                    }
                });
                return false;
            }
            Rect rect2 = new Rect();
            viewE.getGlobalVisibleRect(rect2);
            if (!Rect.intersects(rect, rect2)) {
                d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check failed: view is out of current window - " + view;
                    }
                });
                return false;
            }
        } else {
            if (i2 == 2) {
                d7aVar.b(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check not supported (scope - " + this.this$0.a.name() + ')';
                    }
                });
                return true;
            }
            if (i2 == 3) {
                d7aVar.b(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$check$6
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Check not supported (scope - " + this.this$0.a.name() + ')';
                    }
                });
                return true;
            }
        }
        return true;
    }
}
