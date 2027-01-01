package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import io.bidmachine.iab.vast.activity.VastView;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i0b extends Thread {
    public final WeakReference a;
    public final Uri b;
    public final String c;
    public Bitmap d;
    public boolean e;
    public final /* synthetic */ WeakReference f;
    public final /* synthetic */ VastView g;

    public i0b(VastView vastView, Context context, Uri uri, String str, WeakReference weakReference) {
        this.g = vastView;
        this.f = weakReference;
        this.a = new WeakReference(context);
        this.b = uri;
        this.c = str;
        if (str == null && (uri == null || TextUtils.isEmpty(uri.getPath()) || !new File(uri.getPath()).exists())) {
            a(null);
        } else {
            start();
        }
    }

    public final void a(Bitmap bitmap) {
        ImageView imageView = (ImageView) this.f.get();
        if (imageView != null) {
            if (bitmap == null) {
                imageView.setOnClickListener(new h0b(this, 0));
                return;
            }
            imageView.setImageBitmap(bitmap);
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(100L).setListener(new i5(this, 21)).start();
            imageView.setOnClickListener(new h0b(this, 1));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Context context = (Context) this.a.get();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        int i2 = 2;
        if (context != null) {
            try {
                Uri uri = this.b;
                if (uri != null) {
                    mediaMetadataRetriever.setDataSource(context, uri);
                } else {
                    String str = this.c;
                    if (str != null) {
                        mediaMetadataRetriever.setDataSource(str, new HashMap());
                    }
                }
                this.d = mediaMetadataRetriever.getFrameAtTime((Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) / 2) * 1000, 2);
            } catch (Exception e) {
                uza.b("MediaFrameRetriever", e.getMessage(), new Object[0]);
            }
        }
        try {
            mediaMetadataRetriever.release();
        } catch (IOException e2) {
            uza.b("MediaFrameRetriever", e2.getMessage(), new Object[0]);
        }
        if (this.e) {
            return;
        }
        sya.g(new cfa(this, i2));
    }
}
