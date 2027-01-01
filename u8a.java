package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u8a extends c0 {
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public u8a(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.tv_index);
        viewFindViewById.getClass();
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.tv_name);
        viewFindViewById2.getClass();
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tv_desc);
        viewFindViewById3.getClass();
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tv_status);
        viewFindViewById4.getClass();
        this.f = (TextView) viewFindViewById4;
    }
}
