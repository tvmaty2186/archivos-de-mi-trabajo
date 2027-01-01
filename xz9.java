package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xz9 extends c0 {
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final /* synthetic */ StyledPlayerControlView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz9(StyledPlayerControlView styledPlayerControlView, View view) {
        super(view);
        this.f = styledPlayerControlView;
        if (iya.a < 26) {
            view.setFocusable(true);
        }
        this.c = (TextView) view.findViewById(R.id.exo_main_text);
        this.d = (TextView) view.findViewById(R.id.exo_sub_text);
        this.e = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new sz9(this, 2));
    }
}
