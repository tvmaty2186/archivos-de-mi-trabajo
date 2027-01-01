package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yz9 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f4673i;
    public final String[] j;
    public final Drawable[] k;
    public final /* synthetic */ StyledPlayerControlView l;

    public yz9(StyledPlayerControlView styledPlayerControlView, String[] strArr, Drawable[] drawableArr) {
        this.l = styledPlayerControlView;
        this.f4673i = strArr;
        this.j = new String[strArr.length];
        this.k = drawableArr;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f4673i.length;
    }

    @Override // androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        xz9 xz9Var = (xz9) c0Var;
        xz9Var.c.setText(this.f4673i[i2]);
        String str = this.j[i2];
        TextView textView = xz9Var.d;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.k[i2];
        ImageView imageView = xz9Var.e;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        StyledPlayerControlView styledPlayerControlView = this.l;
        return new xz9(styledPlayerControlView, LayoutInflater.from(styledPlayerControlView.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }
}
