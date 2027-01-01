package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rq9 implements jdb {
    public static final int[] d = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, VttCssStyle.STYLE_HAS_SHADOW_WIDTH};
    public boolean a;
    public int b;
    public Object c = {Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};

    @Override // defpackage.jdb
    public void a() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.jdb
    public void b() {
        this.a = true;
    }

    @Override // defpackage.jdb
    public void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    public void d(float f, int i2) {
        float[] fArr = (float[]) this.c;
        if (tv.o(fArr[i2], f)) {
            return;
        }
        fArr[i2] = f;
        boolean zT = c0.t(f);
        int i3 = this.b;
        int[] iArr = d;
        int i4 = zT ? (~iArr[i2]) & i3 : iArr[i2] | i3;
        this.b = i4;
        this.a = ((iArr[8] & i4) == 0 && (iArr[7] & i4) == 0 && (iArr[6] & i4) == 0 && (i4 & iArr[9]) == 0) ? false : true;
    }
}
