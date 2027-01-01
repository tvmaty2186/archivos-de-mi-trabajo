package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import io.bidmachine.rendering.internal.adform.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.internal.view.c;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.rendering.model.HorizontalGravity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ryb extends a {
    public final /* synthetic */ int x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ryb(Context context, Object obj, hu8 hu8Var, mc mcVar, q3c q3cVar, b bVar, io.bidmachine.rendering.internal.detector.brokencreative.b bVar2, int i2) {
        super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
        this.x = i2;
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        switch (i2) {
            case 1:
                super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
                this.y = new TextView(context);
                break;
            case 2:
                super(context, obj, hu8Var, mcVar, q3cVar, bVar, bVar2);
                this.y = new c(context);
                break;
            default:
                io.bidmachine.rendering.internal.view.b bVar3 = new io.bidmachine.rendering.internal.view.b(context);
                bVar3.setListener(new e1b(this, 3));
                this.y = bVar3;
                break;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void A(boolean z) {
        switch (this.x) {
            case 0:
                io.bidmachine.rendering.internal.view.b bVar = (io.bidmachine.rendering.internal.view.b) this.y;
                if (!z) {
                    bVar.c();
                } else {
                    bVar.d();
                }
                break;
        }
    }

    @Override // defpackage.i54, defpackage.ji3
    public void a(String str) {
        switch (this.x) {
            case 0:
                io.bidmachine.rendering.internal.view.b bVar = (io.bidmachine.rendering.internal.view.b) this.y;
                Long lV = x20.V(str);
                if (lV != null) {
                    bVar.setDurationMs(lV.longValue());
                    bVar.f3265i.set(true);
                    bVar.f3264h.set(false);
                    o0c o0cVar = bVar.g;
                    o0cVar.c = 0L;
                    o0cVar.d = SystemClock.elapsedRealtime();
                    bVar.d();
                } else {
                    mq5.b(null, ij6.h(')', "Can't obtain time to start (", str), true, new Object[0]);
                }
                break;
        }
    }

    @Override // defpackage.i54, defpackage.k8c
    public void c(long j, long j2, float f) {
        switch (this.x) {
            case 2:
                ((c) this.y).c(j, j2, f);
                break;
        }
    }

    @Override // defpackage.v0c
    public final void f() {
        int i2 = this.x;
        q3c q3cVar = this.g;
        switch (i2) {
            case 0:
                q3cVar.c(this);
                q();
                break;
            case 1:
                TextView textView = (TextView) this.y;
                textView.setText(this.f.d);
                jx jxVar = this.j;
                Integer num = jxVar.f3441i;
                if (num != null) {
                    textView.setTextColor(num.intValue());
                }
                Float f = jxVar.e;
                if (f != null && f.floatValue() > 0.0f) {
                    textView.setTextSize(1, f.floatValue());
                }
                FontStyleType fontStyleType = jxVar.f;
                if (fontStyleType != null) {
                    textView.setTypeface(Typeface.create(Typeface.DEFAULT, fontStyleType.getTypeface()));
                }
                Integer num2 = jxVar.n;
                if (num2 != null && num2.intValue() > 0) {
                    textView.setMaxLines(num2.intValue());
                }
                jxVar.getClass();
                Context context = this.f3234i;
                context.getClass();
                Float f2 = jxVar.o;
                Integer numValueOf = f2 != null ? Integer.valueOf(x20.j(context, f2.floatValue())) : null;
                if (numValueOf != null) {
                    textView.setLineSpacing(numValueOf.intValue(), 1.0f);
                }
                textView.setGravity(jxVar.p.getValue() | 16);
                Integer num3 = jxVar.k;
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    float fJ = x20.j(context, 1.0f);
                    textView.setShadowLayer(x20.j(context, 1.0f), fJ, fJ, iIntValue);
                }
                textView.setIncludeFontPadding(false);
                q3cVar.c(this);
                q();
                break;
            default:
                q3cVar.c(this);
                q();
                break;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public final View p() {
        switch (this.x) {
            case 0:
                return (io.bidmachine.rendering.internal.view.b) this.y;
            case 1:
                return (TextView) this.y;
            default:
                return (c) this.y;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void r() {
        switch (this.x) {
            case 0:
                io.bidmachine.rendering.internal.view.b bVar = (io.bidmachine.rendering.internal.view.b) this.y;
                bVar.c();
                bVar.j = null;
                break;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void t() {
        switch (this.x) {
            case 0:
                super.t();
                h(false);
                break;
            default:
                super.t();
                break;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void u() {
        switch (this.x) {
            case 0:
                h(true);
                s();
                break;
            default:
                super.u();
                break;
        }
    }

    @Override // io.bidmachine.rendering.internal.adform.a
    public void y(View view, io.bidmachine.rendering.internal.a aVar) {
        switch (this.x) {
            case 1:
                TextView textView = (TextView) this.y;
                HorizontalGravity horizontalGravity = jx.q;
                jx jxVar = this.j;
                jxVar.getClass();
                Context context = this.f3234i;
                context.getClass();
                Float f = jxVar.m;
                int iJ = f != null ? x20.j(context, f.floatValue()) : 0;
                Integer num = jxVar.f3441i;
                jq0 jq0Var = null;
                if (Intrinsics.b(jxVar.g, Boolean.TRUE) && num != null) {
                    Float f2 = jxVar.f3440h;
                    Integer numValueOf = f2 != null ? Integer.valueOf(x20.j(context, f2.floatValue())) : null;
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        jq0Var = new jq0(numValueOf.intValue(), num.intValue());
                    }
                }
                jq0 jq0Var2 = jq0Var;
                if (aVar == null) {
                    io.bidmachine.util.gradient.a aVar2 = new io.bidmachine.util.gradient.a();
                    aVar2.c(iJ);
                    if (jq0Var2 != null) {
                        int i2 = jq0Var2.a;
                        io.bidmachine.util.gradient.a.d(aVar2, i2, jq0Var2.b);
                        textView.setPadding(i2, i2 - x20.j(context, 2.0f), i2, x20.j(context, 2.0f) + i2);
                    }
                    textView.setBackground(aVar2);
                } else {
                    io.bidmachine.rendering.internal.a.g(aVar, this.d, textView, Integer.valueOf(iJ), jq0Var2, null, 48);
                }
                break;
            default:
                super.y(view, aVar);
                break;
        }
    }
}
