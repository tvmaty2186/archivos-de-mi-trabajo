package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.utils.Logger$LogLevel;
import io.bidmachine.iab.vast.VideoType;
import io.bidmachine.iab.vast.a;
import io.bidmachine.iab.vast.processor.DefaultMediaPicker;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.VastTag;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yza {
    public static int v = 5;
    public Uri c;
    public VastAd d;
    public hm9 f;
    public VastAdMeasurer g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Float f4675i;
    public float j;
    public boolean k;
    public CacheControl b = CacheControl.FullLoad;
    public VideoType e = VideoType.NonRewarded;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4674h = 3.0f;
    public int l = 0;
    public boolean m = false;
    public boolean n = true;
    public final boolean o = true;
    public boolean p = false;
    public boolean q = false;
    public int r = -1;
    public float s = 5.0f;
    public final AtomicBoolean t = new AtomicBoolean(false);
    public final AtomicBoolean u = new AtomicBoolean(false);
    public final String a = UUID.randomUUID().toString();

    public static Uri a(Context context, String str) throws IOException {
        File externalFilesDir = context.getExternalFilesDir(null);
        String strE = externalFilesDir != null ? v10.e(externalFilesDir, new StringBuilder(), "/vast_rtb_cache/") : null;
        if (strE == null) {
            l57.r("No dir for caching file");
            return null;
        }
        File file = new File(strE);
        if (!file.exists()) {
            file.mkdirs();
        }
        int length = 230 - file.getPath().length();
        String str2 = "temp" + System.currentTimeMillis();
        String strReplace = str.substring(0, Math.min(length, str.length())).replace("/", "").replace(":", "");
        File file2 = new File(file, strReplace);
        if (file2.exists()) {
            return Uri.fromFile(file2);
        }
        File file3 = new File(file, str2);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        InputStream inputStream = httpURLConnection.getInputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        long contentLength = httpURLConnection.getContentLength();
        byte[] bArr = new byte[1024];
        long j = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                break;
            }
            fileOutputStream.write(bArr, 0, i2);
            j += (long) i2;
        }
        fileOutputStream.close();
        if (contentLength == j) {
            file3.renameTo(new File(file, strReplace));
            return Uri.fromFile(new File(file, strReplace));
        }
        j2b.h("The downloaded file size does not match the stated size");
        return null;
    }

    public static void g(List list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        if (list == null) {
            uza.a("VastRequest", "Url list is null", new Object[0]);
            return;
        }
        List list2 = a.a;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA = a.a(bundle2, (String) it.next());
            uza.a("VastRequest", "Fire url: %s", strA);
            Handler handler = sya.a;
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            if (TextUtils.isEmpty(strA)) {
                bi1.a("url is null or empty", new Object[0]);
            } else {
                try {
                    executorServiceNewSingleThreadExecutor.execute(new e0(strA, 6));
                } catch (Exception e) {
                    bz5 bz5Var = bi1.a;
                    bz5Var.getClass();
                    bz5Var.a(Logger$LogLevel.error, "Utils", e.toString(), new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0031 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.yq4 r10, defpackage.qza r11) {
        /*
            r9 = this;
            java.lang.Object[] r0 = new java.lang.Object[]{r10}
            java.lang.String r1 = "VastRequest"
            java.lang.String r2 = "sendLoadFailed - %s"
            defpackage.uza.a(r1, r2, r0)
            monitor-enter(r9)
            hm9 r0 = r9.f     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L12
            monitor-exit(r9)
            goto L1d
        L12:
            y7a r0 = new y7a     // Catch: java.lang.Throwable -> L2c
            r1 = 5
            r2 = 0
            r0.<init>(r9, r1, r10, r2)     // Catch: java.lang.Throwable -> L2c
            defpackage.sya.g(r0)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r9)
        L1d:
            ky0 r3 = new ky0
            r8 = 14
            r7 = 0
            r4 = r9
            r5 = r10
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            defpackage.sya.g(r3)
            return
        L2c:
            r0 = move-exception
            r4 = r9
        L2e:
            r9 = r0
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
            throw r9
        L31:
            r0 = move-exception
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yza.b(yq4, qza):void");
    }

    public final void c(qza qzaVar) {
        if (this.t.getAndSet(true)) {
            return;
        }
        uza.a("VastRequest", "sendLoaded", new Object[0]);
        if (qzaVar != null) {
            sya.g(new cfa(this, qzaVar));
        }
    }

    public final void d(Context context) {
        File[] fileArrListFiles;
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            String str = externalFilesDir != null ? externalFilesDir.getPath() + "/vast_rtb_cache/" : null;
            if (str == null || (fileArrListFiles = new File(str).listFiles()) == null || fileArrListFiles.length <= v) {
                return;
            }
            xza[] xzaVarArr = new xza[fileArrListFiles.length];
            for (int i2 = 0; i2 < fileArrListFiles.length; i2++) {
                File file = fileArrListFiles[i2];
                xza xzaVar = new xza();
                xzaVar.b = file;
                xzaVar.a = file.lastModified();
                xzaVarArr[i2] = xzaVar;
            }
            Arrays.sort(xzaVarArr);
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                fileArrListFiles[i3] = xzaVarArr[i3].b;
            }
            for (int i4 = v; i4 < fileArrListFiles.length; i4++) {
                if (!Uri.fromFile(fileArrListFiles[i4]).equals(this.c)) {
                    fileArrListFiles[i4].delete();
                }
            }
        } catch (Exception e) {
            uza.c("VastRequest", e);
        }
    }

    public final void e(Context context, VastAd vastAd, qza qzaVar) {
        try {
            Uri uriA = a(context, vastAd.getPickedMediaFileTag().getText());
            boolean z = false;
            if (uriA != null && !TextUtils.isEmpty(uriA.getPath()) && new File(uriA.getPath()).exists()) {
                Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(uriA.getPath(), 1);
                if (bitmapCreateVideoThumbnail == null) {
                    uza.a("VastRequest", "Video file not supported", new Object[0]);
                    i(a0b.f15i);
                    b(new yq4(3, "Failed to get thumbnail by file URI"), qzaVar);
                } else if (bitmapCreateVideoThumbnail.equals(Bitmap.createBitmap(bitmapCreateVideoThumbnail.getWidth(), bitmapCreateVideoThumbnail.getHeight(), bitmapCreateVideoThumbnail.getConfig()))) {
                    uza.a("VastRequest", "Empty thumbnail", new Object[0]);
                    i(a0b.f15i);
                    b(new yq4(3, "Thumbnail is empty"), qzaVar);
                } else {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(context, uriA);
                        Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                        this.c = uriA;
                        synchronized (this) {
                            if (this.f != null) {
                                sya.g(new y7a(this, 4, vastAd, z));
                            }
                        }
                        c(qzaVar);
                    } catch (Exception e) {
                        uza.c("VastRequest", e);
                        i(a0b.f15i);
                        b(yq4.b("Exception during metadata retrieval", e), qzaVar);
                    }
                }
                d(context);
                return;
            }
            uza.a("VastRequest", "fileUri is null", new Object[0]);
            i(a0b.f);
            b(new yq4(3, "Can't find video by local URI"), qzaVar);
        } catch (Exception e2) {
            uza.c("VastRequest", e2);
            i(a0b.f);
            b(yq4.b("Exception during caching media file", e2), qzaVar);
        }
    }

    public final boolean f() {
        try {
            Uri uri = this.c;
            return (uri == null || TextUtils.isEmpty(uri.getPath()) || !new File(this.c.getPath()).exists()) ? false : true;
        } catch (Exception unused) {
        }
    }

    public final void h(Context context, String str, qza qzaVar) {
        String strH;
        wj1 wj1Var = new wj1(this, new DefaultMediaPicker(context));
        uza.a("VastProcessor", "process", new Object[0]);
        h20 h20Var = new h20(11);
        try {
            VastTag vastTagM = ofa.M(str);
            if (vastTagM == null || !vastTagM.hasAd()) {
                h20Var.d = a0b.d;
            } else {
                h20Var = wj1Var.a(null, vastTagM, new wo1(true, true, true));
            }
        } catch (Exception unused) {
            h20Var.d = a0b.c;
        }
        VastAd vastAd = (VastAd) h20Var.c;
        this.d = vastAd;
        if (vastAd == null) {
            a0b a0bVar = (a0b) h20Var.d;
            if (a0bVar != null) {
                i(a0bVar);
                strH = dv9.h("VastAd is null during loadVideoWithDataSync with VastSpecCode - ", a0bVar.b);
            } else {
                strH = "VastAd is null during loadVideoWithDataSync without VastSpecCode";
            }
            b(new yq4(3, strH), qzaVar);
            return;
        }
        vastAd.setVastRequest(this);
        AppodealExtensionTag appodealExtension = this.d.getAppodealExtension();
        if (appodealExtension != null) {
            Boolean boolIsAutoRotate = appodealExtension.isAutoRotate();
            if (boolIsAutoRotate != null) {
                if (boolIsAutoRotate.booleanValue()) {
                    this.m = false;
                    this.n = false;
                } else {
                    this.m = true;
                    this.n = true;
                }
            }
            if (appodealExtension.getPostBannerTag().getCloseTimeSec() > 0.0f) {
                this.j = appodealExtension.getPostBannerTag().getCloseTimeSec();
            }
            this.p = appodealExtension.isR1();
            this.q = appodealExtension.isR2();
            Integer forceOrientation = appodealExtension.getForceOrientation();
            if (forceOrientation != null) {
                this.r = forceOrientation.intValue();
            }
        }
        VastAd vastAd2 = this.d;
        Float closeTimeSec = appodealExtension != null ? appodealExtension.getCloseTimeSec() : null;
        if (this.k) {
            Float fValueOf = this.f4675i;
            Handler handler = sya.a;
            if (closeTimeSec == null) {
                closeTimeSec = fValueOf;
            } else if (fValueOf != null) {
                fValueOf = Float.valueOf(Math.max(closeTimeSec.floatValue(), fValueOf.floatValue()));
                closeTimeSec = fValueOf;
            }
        }
        Float durationSec = vastAd2.getDurationSec();
        Handler handler2 = sya.a;
        if (closeTimeSec == null) {
            closeTimeSec = durationSec;
        } else if (durationSec != null) {
            closeTimeSec = Float.valueOf(Math.min(closeTimeSec.floatValue(), durationSec.floatValue()));
        }
        if (closeTimeSec == null) {
            closeTimeSec = Float.valueOf(5.0f);
        }
        this.s = closeTimeSec.floatValue();
        VastAdMeasurer vastAdMeasurer = this.g;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.onVastModelLoaded(this);
        }
        int i2 = vza.a[this.b.ordinal()];
        if (i2 == 1) {
            e(context, this.d, qzaVar);
            return;
        }
        if (i2 == 2) {
            c(qzaVar);
        } else {
            if (i2 != 3) {
                return;
            }
            c(qzaVar);
            e(context, this.d, qzaVar);
        }
    }

    public final void i(a0b a0bVar) {
        uza.a("VastRequest", "sendVastSpecError - %s", a0bVar);
        try {
            if (this.d != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("params_error_code", a0bVar.b);
                g(this.d.getErrorUrlList(), bundle);
            }
        } catch (Exception e) {
            uza.c("VastRequest", e);
        }
    }
}
