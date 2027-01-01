package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.search.SearchView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class xv7 implements qea, ud7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xv7(int i2, Activity activity, int i3) {
        this.a = 0;
        this.b = i2;
        this.d = activity;
        this.c = i3;
    }

    @Override // defpackage.qea
    public void c(View view) {
        Activity activity = (Activity) this.d;
        int i2 = PlayerContainerView2.m0;
        View viewFindViewById = view.findViewById(R.id.layout_bonus);
        viewFindViewById.getClass();
        viewFindViewById.setVisibility(8);
        ((ImageView) view.findViewById(R.id.img_coins)).setImageResource(this.b == 1 ? R.drawable.icon_coins_16 : R.drawable.rstv_player_gems);
        ((TextView) view.findViewById(R.id.tv_coins)).setText(activity.getString(R.string.rstv_player_reward_added, String.valueOf(this.c)));
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = this.a;
        int i3 = this.c;
        int i4 = this.b;
        Object obj = this.d;
        switch (i2) {
            case 1:
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
                int i5 = SearchView.D;
                marginLayoutParams.leftMargin = ktbVar.b() + i4;
                marginLayoutParams.rightMargin = ktbVar.c() + i3;
                break;
            default:
                rea.a((ViewGroup) obj, view, ktbVar, i4, i3);
                break;
        }
        return ktbVar;
    }

    public /* synthetic */ xv7(int i2, int i3, int i4, Object obj) {
        this.a = i4;
        this.d = obj;
        this.b = i2;
        this.c = i3;
    }
}
