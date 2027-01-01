package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.view.UserAvatarView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w65 extends w7b {
    public final ImageView q;
    public final UserAvatarView r;
    public final AppCompatTextView s;

    public w65(x02 x02Var, View view, ImageView imageView, UserAvatarView userAvatarView, AppCompatTextView appCompatTextView) {
        super(view, 0, x02Var);
        this.q = imageView;
        this.r = userAvatarView;
        this.s = appCompatTextView;
    }
}
