package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zw7 extends c0 {
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final /* synthetic */ PlayerControlView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw7(PlayerControlView playerControlView, View view) {
        super(view);
        this.f = playerControlView;
        if (jya.a < 26) {
            view.setFocusable(true);
        }
        this.c = (TextView) view.findViewById(R.id.exo_main_text);
        this.d = (TextView) view.findViewById(R.id.exo_sub_text);
        this.e = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new e15(this, 19));
    }
}
