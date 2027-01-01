package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.preference.SeekBarPreference;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.LandControlView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pn5 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pn5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ((LandControlView) obj).j(i2, z);
                break;
            default:
                SeekBarPreference seekBarPreference = (SeekBarPreference) obj;
                if (z) {
                    if (seekBarPreference.s || !seekBarPreference.q) {
                        seekBarPreference.k(seekBar);
                    }
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        tp4 tp4Var;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                LandControlView landControlView = (LandControlView) obj;
                landControlView.f = true;
                gx7 gx7Var = landControlView.f2244i;
                gx7Var.B.setThumb(null);
                SeekBar seekBar2 = gx7Var.B;
                ConcurrentHashMap concurrentHashMap = m03.a;
                Context context = landControlView.getContext();
                context.getClass();
                seekBar2.setProgressDrawable(m03.b(context, R.drawable.seekbar_bg_dragged));
                gx7Var.x.setBackgroundColor(pq1.getColor(landControlView.getContext(), R.color.color_800000));
                RelativeLayout relativeLayout = gx7Var.z;
                relativeLayout.getClass();
                relativeLayout.setVisibility(0);
                LinearLayout linearLayout = gx7Var.y;
                linearLayout.getClass();
                linearLayout.setVisibility(4);
                TextView textView = gx7Var.H;
                textView.getClass();
                textView.setVisibility(8);
                TextView textView2 = gx7Var.I;
                textView2.getClass();
                textView2.setVisibility(8);
                TextView textView3 = gx7Var.K;
                textView3.getClass();
                textView3.setVisibility(8);
                ImageView imageView = gx7Var.t;
                imageView.getClass();
                imageView.setVisibility(8);
                ConstraintLayout constraintLayout = gx7Var.w;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                ConstraintLayout constraintLayout2 = gx7Var.A;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                Function0 function0 = landControlView.getPlayerControl;
                if (function0 != null && (tp4Var = (tp4) function0.invoke()) != null) {
                    tp4Var.G();
                    break;
                }
                break;
            default:
                ((SeekBarPreference) obj).q = true;
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((LandControlView) obj).k(seekBar);
                break;
            default:
                SeekBarPreference seekBarPreference = (SeekBarPreference) obj;
                seekBarPreference.q = false;
                if (seekBar.getProgress() + seekBarPreference.n != seekBarPreference.m) {
                    seekBarPreference.k(seekBar);
                }
                break;
        }
    }
}
