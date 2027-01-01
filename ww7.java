package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ww7 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4522i;
    public final String[] j;
    public final float[] k;
    public int l;
    public final /* synthetic */ FrameLayout m;

    public /* synthetic */ ww7(FrameLayout frameLayout, String[] strArr, float[] fArr, int i2) {
        this.f4522i = i2;
        this.m = frameLayout;
        this.j = strArr;
        this.k = fArr;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.f4522i) {
            case 0:
                break;
        }
        return this.j.length;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        int i3 = this.f4522i;
        String[] strArr = this.j;
        switch (i3) {
            case 0:
                bx7 bx7Var = (bx7) c0Var;
                if (i2 < strArr.length) {
                    bx7Var.c.setText(strArr[i2]);
                }
                if (i2 == this.l) {
                    bx7Var.itemView.setSelected(true);
                    bx7Var.d.setVisibility(0);
                } else {
                    bx7Var.itemView.setSelected(false);
                    bx7Var.d.setVisibility(4);
                }
                bx7Var.itemView.setOnClickListener(new vw7(this, i2, 0));
                break;
            default:
                zz9 zz9Var = (zz9) c0Var;
                if (i2 < strArr.length) {
                    zz9Var.c.setText(strArr[i2]);
                }
                if (i2 == this.l) {
                    zz9Var.itemView.setSelected(true);
                    zz9Var.d.setVisibility(0);
                } else {
                    zz9Var.itemView.setSelected(false);
                    zz9Var.d.setVisibility(4);
                }
                zz9Var.itemView.setOnClickListener(new vw7(this, i2, 1));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = this.f4522i;
        FrameLayout frameLayout = this.m;
        switch (i3) {
            case 0:
                return new bx7(LayoutInflater.from(((PlayerControlView) frameLayout).getContext()).inflate(R.layout.bm_exo_styled_sub_settings_list_item, viewGroup, false));
            default:
                return new zz9(LayoutInflater.from(((StyledPlayerControlView) frameLayout).getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }
}
