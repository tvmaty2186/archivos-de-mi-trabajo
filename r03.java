package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.google.accompanist.drawablepainter.a;
import com.google.accompanist.drawablepainter.b;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r03 implements Drawable.Callback {
    public final /* synthetic */ a a;

    public r03(a aVar) {
        this.a = aVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        a aVar = this.a;
        aVar.f966h.setValue(Integer.valueOf(((Number) aVar.f966h.getValue()).intValue() + 1));
        Drawable drawable2 = aVar.g;
        Lazy lazy = b.a;
        aVar.f967i.setValue(new mm9((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? mm9.c : bxb.b(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) b.a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) b.a.getValue()).removeCallbacks(runnable);
    }
}
