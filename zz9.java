package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zz9 extends c0 {
    public final TextView c;
    public final View d;

    public zz9(View view) {
        super(view);
        if (iya.a < 26) {
            view.setFocusable(true);
        }
        this.c = (TextView) view.findViewById(R.id.exo_text);
        this.d = view.findViewById(R.id.exo_check);
    }
}
