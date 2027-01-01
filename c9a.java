package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c9a extends yzb {
    public final /* synthetic */ Context t;
    public final /* synthetic */ TextPaint u;
    public final /* synthetic */ yzb v;
    public final /* synthetic */ d9a w;

    public c9a(d9a d9aVar, Context context, TextPaint textPaint, yzb yzbVar) {
        this.w = d9aVar;
        this.t = context;
        this.u = textPaint;
        this.v = yzbVar;
    }

    @Override // defpackage.yzb
    public final void y(int i2) {
        this.v.y(i2);
    }

    @Override // defpackage.yzb
    public final void z(Typeface typeface, boolean z) {
        this.w.g(this.t, this.u, typeface);
        this.v.z(typeface, z);
    }
}
