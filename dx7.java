package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dx7 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2648i = 1;
    public List j = new ArrayList();
    public final /* synthetic */ FrameLayout k;

    public dx7(StyledPlayerControlView styledPlayerControlView) {
        this.k = styledPlayerControlView;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public void a(bx7 bx7Var, int i2) {
        boolean z;
        uu7 uu7Var = ((PlayerControlView) this.k).j0;
        if (uu7Var == null) {
            return;
        }
        if (i2 == 0) {
            c(bx7Var);
            return;
        }
        cx7 cx7Var = (cx7) this.j.get(i2 - 1);
        uga ugaVar = cx7Var.a.b;
        if (((rf3) uu7Var).r().s.get(ugaVar) != null) {
            z = cx7Var.a.e[cx7Var.b];
        }
        bx7Var.c.setText(cx7Var.c);
        bx7Var.d.setVisibility(z ? 0 : 4);
        bx7Var.itemView.setOnClickListener(new ju2(this, uu7Var, ugaVar, cx7Var, 2));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public void b(zz9 zz9Var, int i2) {
        boolean z;
        tu7 tu7Var = ((StyledPlayerControlView) this.k).h0;
        if (tu7Var == null) {
            return;
        }
        if (i2 == 0) {
            d(zz9Var);
            return;
        }
        a0a a0aVar = (a0a) this.j.get(i2 - 1);
        vga vgaVar = a0aVar.a.b;
        if (((sf3) tu7Var).t().y.get(vgaVar) != null) {
            z = a0aVar.a.e[a0aVar.b];
        }
        zz9Var.c.setText(a0aVar.c);
        zz9Var.d.setVisibility(z ? 0 : 4);
        zz9Var.itemView.setOnClickListener(new ju2(this, tu7Var, vgaVar, a0aVar, 4));
    }

    public abstract void c(bx7 bx7Var);

    public abstract void d(zz9 zz9Var);

    public abstract void e(String str);

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.f2648i) {
            case 0:
                if (this.j.isEmpty()) {
                    return 0;
                }
                return this.j.size() + 1;
            default:
                if (this.j.isEmpty()) {
                    return 0;
                }
                return this.j.size() + 1;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, int i2) {
        switch (this.f2648i) {
            case 0:
                a((bx7) c0Var, i2);
                break;
            default:
                b((zz9) c0Var, i2);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = this.f2648i;
        FrameLayout frameLayout = this.k;
        switch (i3) {
            case 0:
                return new bx7(LayoutInflater.from(((PlayerControlView) frameLayout).getContext()).inflate(R.layout.bm_exo_styled_sub_settings_list_item, viewGroup, false));
            default:
                return new zz9(LayoutInflater.from(((StyledPlayerControlView) frameLayout).getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    public dx7(PlayerControlView playerControlView) {
        this.k = playerControlView;
    }
}
