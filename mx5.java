package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.common.internal.ImmutableMap;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class mx5 extends sv9 {
    public final /* synthetic */ d88 f;
    public final /* synthetic */ og0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ut4 f3680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f3681i;
    public final /* synthetic */ nx5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx5(nx5 nx5Var, jd0 jd0Var, d88 d88Var, og0 og0Var, d88 d88Var2, og0 og0Var2, ut4 ut4Var, CancellationSignal cancellationSignal) {
        super(jd0Var, d88Var, og0Var, "LocalThumbnailBitmapSdk29Producer");
        this.j = nx5Var;
        this.f = d88Var2;
        this.g = og0Var2;
        this.f3680h = ut4Var;
        this.f3681i = cancellationSignal;
    }

    @Override // defpackage.sv9
    public final void c(Object obj) {
        u62.p((u62) obj);
    }

    @Override // defpackage.sv9
    public final Map d(Object obj) {
        return ImmutableMap.of("createdThumbnail", String.valueOf(((u62) obj) != null));
    }

    @Override // defpackage.sv9
    public final Object e() throws IOException {
        String strA;
        Bitmap bitmapLoadThumbnail;
        ContentResolver contentResolver = this.j.c;
        ut4 ut4Var = this.f3680h;
        dw8 dw8Var = ut4Var.f4322h;
        int i2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        int i3 = dw8Var != null ? dw8Var.a : 2048;
        Uri uri = ut4Var.b;
        if (dw8Var != null) {
            i2 = dw8Var.b;
        }
        Size size = new Size(i3, i2);
        try {
            strA = qwa.a(contentResolver, uri);
        } catch (IllegalArgumentException unused) {
            strA = null;
        }
        CancellationSignal cancellationSignal = this.f3681i;
        if (strA != null) {
            String strA2 = dg6.a(strA);
            bitmapLoadThumbnail = strA2 != null ? d.y(strA2, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(strA), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(strA), size, cancellationSignal);
        } else {
            bitmapLoadThumbnail = null;
        }
        if (bitmapLoadThumbnail == null) {
            bitmapLoadThumbnail = contentResolver.loadThumbnail(uri, size, cancellationSignal);
        }
        if (bitmapLoadThumbnail == null) {
            return null;
        }
        if (ib9.f == null) {
            ib9.f = new ib9(16);
        }
        ib9 ib9Var = ib9.f;
        qv4 qv4Var = qv4.d;
        int i4 = v62.f4357i;
        v62 v62Var = new v62(bitmapLoadThumbnail, ib9Var, qv4Var);
        og0 og0Var = this.g;
        og0Var.h("thumbnail", "image_format");
        v62Var.a(og0Var.f);
        return u62.Y(v62Var);
    }

    @Override // defpackage.sv9
    public final void f() {
        super.f();
        this.f3681i.cancel();
    }

    @Override // defpackage.sv9
    public final void g(Exception exc) {
        super.g(exc);
        d88 d88Var = this.f;
        og0 og0Var = this.g;
        d88Var.d(og0Var, "LocalThumbnailBitmapSdk29Producer", false);
        og0Var.j("local", "thumbnail_bitmap");
    }

    @Override // defpackage.sv9
    public final void h(Object obj) {
        u62 u62Var = (u62) obj;
        super.h(u62Var);
        boolean z = u62Var != null;
        d88 d88Var = this.f;
        og0 og0Var = this.g;
        d88Var.d(og0Var, "LocalThumbnailBitmapSdk29Producer", z);
        og0Var.j("local", "thumbnail_bitmap");
    }
}
