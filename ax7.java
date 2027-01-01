package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ax7 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f305i;
    public final String[] j;
    public final Drawable[] k;
    public final /* synthetic */ PlayerControlView l;

    public ax7(PlayerControlView playerControlView, String[] strArr, Drawable[] drawableArr) {
        this.l = playerControlView;
        this.f305i = strArr;
        this.j = new String[strArr.length];
        this.k = drawableArr;
    }

    public final boolean a(int i2) {
        PlayerControlView playerControlView = this.l;
        uu7 uu7Var = playerControlView.j0;
        if (uu7Var == null) {
            return false;
        }
        if (i2 != 0) {
            return i2 != 1 || (((rf3) uu7Var).s(30) && ((rf3) playerControlView.j0).s(29));
        }
        return ((rf3) uu7Var).s(13);
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f305i.length;
    }

    @Override // androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        zw7 zw7Var = (zw7) c0Var;
        if (a(i2)) {
            zw7Var.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        } else {
            zw7Var.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
        }
        zw7Var.c.setText(this.f305i[i2]);
        String str = this.j[i2];
        TextView textView = zw7Var.d;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.k[i2];
        ImageView imageView = zw7Var.e;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        PlayerControlView playerControlView = this.l;
        return new zw7(playerControlView, LayoutInflater.from(playerControlView.getContext()).inflate(R.layout.bm_exo_styled_settings_list_item, viewGroup, false));
    }
}
