package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xea extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final View c;
    public final ImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xea(Context context) {
        super(context);
        context.getClass();
        LayoutInflater.from(context).inflate(R.layout.com_facebook_tooltip_bubble, this);
        View viewFindViewById = findViewById(R.id.com_facebook_tooltip_bubble_view_top_pointer);
        viewFindViewById.getClass();
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.com_facebook_tooltip_bubble_view_bottom_pointer);
        viewFindViewById2.getClass();
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.com_facebook_body_frame);
        viewFindViewById3.getClass();
        this.c = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.com_facebook_button_xout);
        viewFindViewById4.getClass();
        this.d = (ImageView) viewFindViewById4;
    }
}
