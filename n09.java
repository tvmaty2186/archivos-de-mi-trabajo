package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.newleaf.app.android.victor.player.media.ExoTextureView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n09 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final float b;

    public n09(float f) {
        this.a = 2;
        this.b = f;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i2;
        int height;
        switch (this.a) {
            case 0:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                break;
            case 1:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                break;
            case 2:
                view.getClass();
                outline.getClass();
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                int i3 = rect.right - rect.left;
                int i4 = rect.bottom - rect.top;
                ExoTextureView exoTextureView = view instanceof ExoTextureView ? (ExoTextureView) view : null;
                float f = this.b;
                if (exoTextureView == null || (height = ((ExoTextureView) view).getHeight()) == 0) {
                    i2 = 0;
                } else if (height > i4) {
                    i2 = (height - i4) / 2;
                    i4 += i2;
                } else if (height == i4) {
                    i2 = -((int) f);
                    i4 += (int) f;
                } else {
                    i2 = 0;
                }
                outline.setRoundRect(new Rect(0, i2, i3, i4), f);
                break;
            default:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                break;
        }
    }

    public /* synthetic */ n09(float f, int i2) {
        this.a = i2;
        this.b = f;
    }
}
