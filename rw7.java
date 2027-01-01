package defpackage;

import android.widget.ImageView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rw7 extends dx7 {
    public final /* synthetic */ int l;
    public final /* synthetic */ PlayerControlView m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw7(PlayerControlView playerControlView, int i2) {
        super(playerControlView);
        this.l = i2;
        this.m = playerControlView;
    }

    @Override // defpackage.dx7
    public void a(bx7 bx7Var, int i2) {
        switch (this.l) {
            case 1:
                super.a(bx7Var, i2);
                if (i2 > 0) {
                    cx7 cx7Var = (cx7) this.j.get(i2 - 1);
                    bx7Var.d.setVisibility(cx7Var.a.e[cx7Var.b] ? 0 : 4);
                }
                break;
            default:
                super.a(bx7Var, i2);
                break;
        }
    }

    @Override // defpackage.dx7
    public final void c(bx7 bx7Var) {
        boolean z;
        switch (this.l) {
            case 0:
                bx7Var.c.setText(R.string.exo_track_selection_auto);
                uu7 uu7Var = this.m.j0;
                uu7Var.getClass();
                bx7Var.d.setVisibility(f(((rf3) uu7Var).r()) ? 4 : 0);
                bx7Var.itemView.setOnClickListener(new e15(this, 18));
                break;
            default:
                bx7Var.c.setText(R.string.exo_track_selection_none);
                int i2 = 0;
                while (true) {
                    if (i2 >= this.j.size()) {
                        z = true;
                        break;
                    }
                    cx7 cx7Var = (cx7) this.j.get(i2);
                    if (cx7Var.a.e[cx7Var.b]) {
                        z = false;
                        break;
                    }
                    i2++;
                }
                bx7Var.d.setVisibility(z ? 0 : 4);
                bx7Var.itemView.setOnClickListener(new e15(this, 20));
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

    public boolean f(pb2 pb2Var) {
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (pb2Var.s.containsKey(((cx7) this.j.get(i2)).a.b)) {
                return true;
            }
        }
        return false;
    }

    public void g(List list) {
        PlayerControlView playerControlView = this.m;
        ImageView imageView = playerControlView.w;
        boolean z = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            cx7 cx7Var = (cx7) list.get(i2);
            if (cx7Var.a.e[cx7Var.b]) {
                z = true;
                break;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? playerControlView.b0 : playerControlView.c0);
            imageView.setContentDescription(z ? playerControlView.d0 : playerControlView.e0);
        }
        this.j = list;
    }

    @Override // defpackage.dx7, androidx.recyclerview.widget.q
    public /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, int i2) {
        switch (this.l) {
            case 1:
                a((bx7) c0Var, i2);
                break;
            default:
                super.onBindViewHolder(c0Var, i2);
                break;
        }
    }

    private final void h(String str) {
    }
}
