package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s8b extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ s8b(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                if (outline != null) {
                    outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, i3);
                }
                break;
            default:
                if (outline != null) {
                    outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() + i3 : 0, i3);
                }
                break;
        }
    }
}
