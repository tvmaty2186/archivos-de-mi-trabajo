package defpackage;

import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nq7 implements View.OnLayoutChangeListener {
    public final /* synthetic */ oq7 a;
    public final /* synthetic */ AppCompatActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    public nq7(oq7 oq7Var, EpisodePlayerActivity episodePlayerActivity, int i2, int i3, int i4) {
        this.a = oq7Var;
        this.b = episodePlayerActivity;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            oq7.i(this.a, this.b, this.c, this.d, this.e, 48);
        }
    }
}
