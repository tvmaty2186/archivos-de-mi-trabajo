package defpackage;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.k;
import com.facebook.d;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.a;
import com.facebook.internal.h;
import com.facebook.internal.j;
import com.facebook.internal.l;
import com.facebook.j0;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.model.ShareContent;
import com.facebook.share.widget.ShareDialog$Mode;
import com.facebook.y0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class mi9 extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3641i = CallbackManagerImpl$RequestCodeOffset.Share.toRequestCode();
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3642h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi9(Activity activity, int i2) {
        super(activity, i2);
        activity.getClass();
        this.g = true;
        this.f3642h = cd1.e(new ki9(this, 2), new ki9(this, 1), new ki9(this, 4), new ki9(this, 0), new ki9(this, 3));
        h.b.p(i2, new ri9(i2));
    }

    public static final void e(mi9 mi9Var, Activity activity, ShareContent shareContent, ShareDialog$Mode shareDialog$Mode) {
        String str;
        if (mi9Var.g) {
            shareDialog$Mode = ShareDialog$Mode.AUTOMATIC;
        }
        int i2 = li9.$EnumSwitchMapping$0[shareDialog$Mode.ordinal()];
        String str2 = "unknown";
        if (i2 == 1) {
            str = "automatic";
        } else if (i2 != 2) {
            str = i2 != 3 ? "unknown" : "native";
        } else {
            str = "web";
        }
        j jVarV = yk7.v(shareContent.getClass());
        if (jVarV == ShareDialogFeature.SHARE_DIALOG) {
            str2 = NotificationCompat.CATEGORY_STATUS;
        } else if (jVarV == ShareDialogFeature.PHOTOS) {
            str2 = "photo";
        } else if (jVarV == ShareDialogFeature.VIDEO) {
            str2 = "video";
        }
        k kVar = new k(activity, j0.b());
        Bundle bundleC = yz0.c("fb_share_dialog_show", str, "fb_share_dialog_content_type", str2);
        if (y0.c()) {
            kVar.g(bundleC, "fb_share_dialog_show");
        }
    }

    @Override // com.facebook.internal.l
    public a a() {
        return new a(this.d);
    }

    @Override // com.facebook.internal.l
    public List c() {
        return this.f3642h;
    }

    public boolean f() {
        return false;
    }

    public mi9(d dVar, int i2) {
        super(dVar, i2);
        this.g = true;
        this.f3642h = cd1.e(new ki9(this, 2), new ki9(this, 1), new ki9(this, 4), new ki9(this, 0), new ki9(this, 3));
        h.b.p(i2, new ri9(i2));
    }
}
