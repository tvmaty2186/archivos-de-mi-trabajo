package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vu extends lu0 {
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ WeakReference r;
    public final /* synthetic */ av s;

    public vu(av avVar, int i2, int i3, WeakReference weakReference) {
        this.s = avVar;
        this.p = i2;
        this.q = i3;
        this.r = weakReference;
    }

    @Override // defpackage.lu0
    public final void g0(Typeface typeface) {
        int i2;
        if (Build.VERSION.SDK_INT >= 28 && (i2 = this.p) != -1) {
            typeface = zu.a(typeface, i2, (this.q & 2) != 0);
        }
        av avVar = this.s;
        if (avVar.m) {
            avVar.l = typeface;
            TextView textView = (TextView) this.r.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i3 = avVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new wu(textView, typeface, i3, 0));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }

    @Override // defpackage.lu0
    public final void f0(int i2) {
    }
}
