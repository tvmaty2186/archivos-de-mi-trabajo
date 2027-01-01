package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q9a {
    public float c;
    public float d;
    public final WeakReference f;
    public d9a g;
    public final TextPaint a = new TextPaint(1);
    public final h61 b = new h61(this, 1);
    public boolean e = true;

    public q9a(p9a p9aVar) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(p9aVar);
    }

    public final float a(String str) {
        if (!this.e) {
            return this.c;
        }
        b(str);
        return this.c;
    }

    public final void b(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void c(d9a d9aVar, Context context) {
        if (this.g != d9aVar) {
            this.g = d9aVar;
            WeakReference weakReference = this.f;
            if (d9aVar != null) {
                TextPaint textPaint = this.a;
                h61 h61Var = this.b;
                d9aVar.f(context, textPaint, h61Var);
                p9a p9aVar = (p9a) weakReference.get();
                if (p9aVar != null) {
                    textPaint.drawableState = p9aVar.getState();
                }
                d9aVar.e(context, textPaint, h61Var);
                this.e = true;
            }
            p9a p9aVar2 = (p9a) weakReference.get();
            if (p9aVar2 != null) {
                p9aVar2.a();
                p9aVar2.onStateChange(p9aVar2.getState());
            }
        }
    }
}
