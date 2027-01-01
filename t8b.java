package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.bumptech.glide.load.engine.GlideException;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t8b implements iv8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ t8b(TextView textView, int i2) {
        this.a = i2;
        this.b = textView;
    }

    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) {
        int i2 = this.a;
        TextView textView = this.b;
        switch (i2) {
            case 0:
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) obj, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setTag(R.id.key_loading_image_def, null);
                break;
            default:
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) obj, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setTag(R.id.key_loading_image, null);
                break;
        }
        return true;
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        switch (this.a) {
        }
        return true;
    }
}
