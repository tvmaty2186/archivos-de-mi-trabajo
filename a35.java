package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a35 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a35(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        TextView textView;
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ((InteractPlayerControlView) ((yn4) ((b35) obj).p.invoke())).i(i2, z);
                break;
            case 1:
                a aVar = (a) obj;
                if (z) {
                    long j = i2;
                    long j2 = 1000 * j;
                    wi wiVar = aVar.e;
                    if (wiVar != null) {
                        wiVar.q(j2);
                    }
                    deb debVar = (deb) aVar.t.getValue();
                    if (debVar != null && (textView = debVar.r) != null) {
                        HallBookBean hallBookBean = (HallBookBean) this.c;
                        v23 v23Var = new v23();
                        v23Var.a(mq5.b0(j).concat(" / "), null);
                        v23Var.a(mq5.b0(hallBookBean.getDuration()), new p2b(14));
                        Unit unit = Unit.a;
                        textView.setText(v23Var.a);
                        break;
                    }
                }
                break;
            default:
                ((l) obj).t.b.R.I(i2, z);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        View view;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                y25 y25Var = (y25) obj;
                if (seekBar != null) {
                    ConcurrentHashMap concurrentHashMap = m03.a;
                    Context context = seekBar.getContext();
                    context.getClass();
                    seekBar.setProgressDrawable(m03.b(context, R.drawable.player_progress_bar_touch_bg));
                    dz7 dz7Var = y25Var.c;
                    dz7 dz7Var2 = y25Var.c;
                    ImageView imageView = dz7Var.s;
                    imageView.getClass();
                    imageView.setVisibility(0);
                    ConstraintLayout constraintLayout = dz7Var2.r.x;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(8);
                    LinearLayout linearLayout = dz7Var2.r.y;
                    linearLayout.getClass();
                    linearLayout.setVisibility(8);
                    InteractPlayerControlView interactPlayerControlView = (InteractPlayerControlView) ((yn4) ((b35) obj2).p.invoke());
                    interactPlayerControlView.d = true;
                    interactPlayerControlView.h();
                    RelativeLayout relativeLayout = interactPlayerControlView.mBinding.s;
                    relativeLayout.getClass();
                    relativeLayout.setVisibility(0);
                    break;
                }
                break;
            case 1:
                a aVar = (a) obj2;
                if (seekBar != null) {
                    View view2 = aVar.m.q.d;
                    view2.getClass();
                    view2.setVisibility(4);
                    aVar.s = true;
                    ConcurrentHashMap concurrentHashMap2 = m03.a;
                    Context context2 = seekBar.getContext();
                    context2.getClass();
                    seekBar.setProgressDrawable(m03.b(context2, R.drawable.player_progress_bar_touch_bg));
                    deb debVar = (deb) aVar.t.getValue();
                    if (debVar != null && (view = debVar.d) != null) {
                        view.setVisibility(0);
                        break;
                    }
                }
                break;
            default:
                dz7 dz7Var3 = ((k5b) obj).l;
                if (seekBar != null) {
                    ConcurrentHashMap concurrentHashMap3 = m03.a;
                    Context context3 = seekBar.getContext();
                    context3.getClass();
                    seekBar.setProgressDrawable(m03.b(context3, R.drawable.player_progress_bar_touch_bg));
                    ImageView imageView2 = dz7Var3.s;
                    imageView2.getClass();
                    imageView2.setVisibility(0);
                    ConstraintLayout constraintLayout2 = dz7Var3.r.x;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(8);
                    LinearLayout linearLayout2 = dz7Var3.r.y;
                    linearLayout2.getClass();
                    linearLayout2.setVisibility(8);
                    ((l) obj2).t.b.R.G();
                    break;
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                y25 y25Var = (y25) obj;
                if (seekBar != null) {
                    ConcurrentHashMap concurrentHashMap = m03.a;
                    Context context = seekBar.getContext();
                    context.getClass();
                    seekBar.setProgressDrawable(m03.b(context, R.drawable.player_progress_bar_bg));
                    dz7 dz7Var = y25Var.c;
                    dz7 dz7Var2 = y25Var.c;
                    ImageView imageView = dz7Var.s;
                    imageView.getClass();
                    imageView.setVisibility(8);
                    ConstraintLayout constraintLayout = dz7Var2.r.x;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(0);
                    LinearLayout linearLayout = dz7Var2.r.y;
                    linearLayout.getClass();
                    linearLayout.setVisibility(0);
                    ((InteractPlayerControlView) ((yn4) ((b35) obj2).p.invoke())).j(seekBar);
                    break;
                }
                break;
            case 1:
                a aVar = (a) obj2;
                if (seekBar != null) {
                    View view = aVar.m.q.d;
                    view.getClass();
                    view.setVisibility(0);
                    aVar.s = false;
                    ConcurrentHashMap concurrentHashMap2 = m03.a;
                    Context context2 = seekBar.getContext();
                    context2.getClass();
                    seekBar.setProgressDrawable(m03.b(context2, R.drawable.player_progress_bar_bg));
                    aVar.j(((long) seekBar.getProgress()) * 1000, true);
                    deb debVar = (deb) aVar.t.getValue();
                    if (debVar != null) {
                        RoundImageView roundImageView = debVar.q;
                        View view2 = debVar.d;
                        view2.getClass();
                        view2.setVisibility(8);
                        roundImageView.getClass();
                        roundImageView.setVisibility(8);
                        roundImageView.setImageBitmap(null);
                        debVar.r.setText("");
                    }
                    break;
                }
                break;
            default:
                k5b k5bVar = (k5b) obj;
                dz7 dz7Var3 = k5bVar.l;
                if (seekBar != null) {
                    ConcurrentHashMap concurrentHashMap3 = m03.a;
                    Context context3 = seekBar.getContext();
                    context3.getClass();
                    seekBar.setProgressDrawable(m03.b(context3, R.drawable.player_progress_bar_bg));
                    ImageView imageView2 = dz7Var3.s;
                    imageView2.getClass();
                    imageView2.setVisibility(8);
                    h hVar = k5bVar.n;
                    if (hVar != null) {
                        if (hVar.d0()) {
                            Object value = hVar.E1.getValue();
                            value.getClass();
                            if (((Boolean) value).booleanValue()) {
                                ConstraintLayout constraintLayout2 = dz7Var3.r.x;
                                constraintLayout2.getClass();
                                constraintLayout2.setVisibility(8);
                                LinearLayout linearLayout2 = dz7Var3.r.y;
                                linearLayout2.getClass();
                                linearLayout2.setVisibility(8);
                            } else {
                                ConstraintLayout constraintLayout3 = dz7Var3.r.x;
                                constraintLayout3.getClass();
                                constraintLayout3.setVisibility(0);
                                LinearLayout linearLayout3 = dz7Var3.r.y;
                                linearLayout3.getClass();
                                linearLayout3.setVisibility(0);
                            }
                        } else {
                            ConstraintLayout constraintLayout4 = dz7Var3.r.x;
                            constraintLayout4.getClass();
                            constraintLayout4.setVisibility(0);
                            LinearLayout linearLayout4 = dz7Var3.r.y;
                            linearLayout4.getClass();
                            linearLayout4.setVisibility(0);
                        }
                    }
                    ((l) obj2).t.b.R.onStopTrackingTouch(seekBar);
                    break;
                }
                break;
        }
    }
}
