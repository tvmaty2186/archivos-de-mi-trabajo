package defpackage;

import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tz9 extends dx7 {
    public final /* synthetic */ int l;
    public final /* synthetic */ StyledPlayerControlView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tz9(StyledPlayerControlView styledPlayerControlView, int i2) {
        super(styledPlayerControlView);
        this.l = i2;
        this.m = styledPlayerControlView;
    }

    @Override // defpackage.dx7
    public void b(zz9 zz9Var, int i2) {
        switch (this.l) {
            case 1:
                super.b(zz9Var, i2);
                if (i2 > 0) {
                    a0a a0aVar = (a0a) this.j.get(i2 - 1);
                    zz9Var.d.setVisibility(a0aVar.a.e[a0aVar.b] ? 0 : 4);
                }
                break;
            default:
                super.b(zz9Var, i2);
                break;
        }
    }

    @Override // defpackage.dx7
    public final void d(zz9 zz9Var) {
        int i2 = 1;
        switch (this.l) {
            case 0:
                zz9Var.c.setText(R.string.exo_track_selection_auto);
                tu7 tu7Var = this.m.h0;
                tu7Var.getClass();
                zz9Var.d.setVisibility(f(((sf3) tu7Var).t()) ? 4 : 0);
                zz9Var.itemView.setOnClickListener(new sz9(this, i2));
                break;
            default:
                zz9Var.c.setText(R.string.exo_track_selection_none);
                for (int i3 = 0; i3 < this.j.size(); i3++) {
                    a0a a0aVar = (a0a) this.j.get(i3);
                    if (a0aVar.a.e[a0aVar.b]) {
                        i2 = 0;
                        break;
                    }
                }
                zz9Var.d.setVisibility(i2 != 0 ? 0 : 4);
                zz9Var.itemView.setOnClickListener(new sz9(this, 3));
                break;
        }
    }

    @Override // defpackage.dx7
    public final void e(String str) {
        switch (this.l) {
            case 0:
                this.m.f.j[1] = str;
                break;
        }
    }

    public boolean f(qb2 qb2Var) {
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (qb2Var.y.containsKey(((a0a) this.j.get(i2)).a.b)) {
                return true;
            }
        }
        return false;
    }

    public void g(List list) {
        StyledPlayerControlView styledPlayerControlView = this.m;
        ImageView imageView = styledPlayerControlView.w;
        boolean z = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            a0a a0aVar = (a0a) list.get(i2);
            if (a0aVar.a.e[a0aVar.b]) {
                z = true;
                break;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? styledPlayerControlView.W : styledPlayerControlView.a0);
            imageView.setContentDescription(z ? styledPlayerControlView.b0 : styledPlayerControlView.c0);
        }
        this.j = list;
    }

    @Override // defpackage.dx7, androidx.recyclerview.widget.q
    public /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, int i2) {
        switch (this.l) {
            case 1:
                b((zz9) c0Var, i2);
                break;
            default:
                super.onBindViewHolder(c0Var, i2);
                break;
        }
    }

    private final void h(String str) {
    }
}
