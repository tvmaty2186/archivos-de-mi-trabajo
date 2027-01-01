package io.bidmachine.util.viewabilitytracker.metric;

import android.content.Context;
import android.view.View;
import defpackage.ci2;
import defpackage.d7a;
import defpackage.mk6;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements mk6 {
    public static final d7a e = new d7a("GeometryMetric");
    public final boolean a;
    public final Float b;
    public final Float c;
    public final Float d;

    public a(boolean z, Float f, Float f2, Float f3) {
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // defpackage.mk6
    public final boolean a(final View view) {
        boolean zIsShown = view.isShown();
        boolean z = this.a;
        d7a d7aVar = e;
        if (z && !zIsShown) {
            d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityGeometryMetric$check$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Check failed: view visibility (false), must be true - " + view;
                }
            });
            return false;
        }
        final float alpha = view.getAlpha();
        Float f = this.b;
        if (f != null && alpha < f.floatValue()) {
            d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityGeometryMetric$check$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Check failed: view alpha (" + alpha + "), must be more then " + this.b + " - " + view;
                }
            });
            return false;
        }
        Context context = view.getContext();
        context.getClass();
        final int width = (int) ((view.getWidth() / ci2.e(context).density) + 0.5f);
        Float f2 = this.c;
        if (f2 != null && width < f2.floatValue()) {
            d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityGeometryMetric$check$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Check failed: view width (" + width + "), must be more then " + this.c + " - " + view;
                }
            });
            return false;
        }
        Context context2 = view.getContext();
        context2.getClass();
        final int height = (int) ((view.getHeight() / ci2.e(context2).density) + 0.5f);
        Float f3 = this.d;
        if (f3 == null || height >= f3.floatValue()) {
            return true;
        }
        d7aVar.a(null, new Function0<String>() { // from class: io.bidmachine.util.viewabilitytracker.metric.ViewabilityGeometryMetric$check$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Check failed: view height (" + height + "), must be more then " + this.d + " - " + view;
            }
        });
        return false;
    }
}
