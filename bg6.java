package defpackage;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bg6 implements ql6 {
    public final /* synthetic */ int a;
    public final Context b;

    public bg6(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = context.getApplicationContext();
                break;
            case 2:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context;
                break;
        }
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        Long l;
        int i4 = this.a;
        Context context = this.b;
        switch (i4) {
            case 0:
                Uri uri = (Uri) obj;
                return new pl6(new tb7(uri), new ag6(0, context, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384) {
                    return null;
                }
                return new pl6(new tb7(uri2), vl3.e(context, uri2, new oz6(context.getContentResolver(), 1)));
            default:
                Uri uri3 = (Uri) obj;
                if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || i2 > 512 || i3 > 384 || (l = (Long) ih7Var.a(b.d)) == null || l.longValue() != -1) {
                    return null;
                }
                return new pl6(new tb7(uri3), vl3.e(context, uri3, new wt9(context.getContentResolver(), 1)));
        }
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return in7.w0((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return in7.w0(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return in7.w0(uri2) && uri2.getPathSegments().contains("video");
        }
    }
}
