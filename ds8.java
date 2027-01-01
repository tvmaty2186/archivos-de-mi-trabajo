package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import coil.a;
import coil.b;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$EventType;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$ServiceResult;
import com.facebook.g0;
import com.facebook.internal.g1;
import com.facebook.internal.p;
import com.facebook.j0;
import com.facebook.react.runtime.internal.bolts.ExecutorException;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.google.android.gms.internal.measurement.zznp;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ds8 implements g, mn0, w35, x35, fi3, ycc {
    public static Boolean c;
    public static b e;
    public final /* synthetic */ int a;
    public static final ds8 b = new ds8(0);
    public static final ds8 d = new ds8(1);
    public static final /* synthetic */ ds8 f = new ds8(2);
    public static final ds8 g = new ds8(3);

    public ds8() {
        this.a = 13;
        ImmutableMap.of();
        ImmutableList.of();
    }

    public static final void a(ph6 ph6Var, ar1 ar1Var, b8a b8aVar, Executor executor) {
        b8a b8aVar2 = b8a.g;
        try {
            executor.execute(new a8a(ar1Var, b8aVar, ph6Var, 0));
        } catch (Exception e2) {
            ph6Var.l(new ExecutorException(e2));
        }
    }

    public static b8a h(Callable callable, Executor executor) {
        executor.getClass();
        ph6 ph6Var = new ph6(21);
        try {
            executor.execute(new iw9(8, callable, ph6Var));
        } catch (Exception e2) {
            ph6Var.l(new ExecutorException(e2));
        }
        return (b8a) ph6Var.b;
    }

    public static b8a i(Exception exc) {
        b8a b8aVar = new b8a();
        synchronized (b8aVar.a) {
            if (b8aVar.b) {
                j2b.h("Cannot set the error on a completed task.");
                return null;
            }
            b8aVar.b = true;
            b8aVar.e = exc;
            b8aVar.a.notifyAll();
            b8aVar.h();
            return b8aVar;
        }
    }

    public static b8a j(Object obj) {
        if (obj == null) {
            b8a b8aVar = b8a.g;
            b8aVar.getClass();
            return b8aVar;
        }
        if (obj instanceof Boolean) {
            b8a b8aVar2 = ((Boolean) obj).booleanValue() ? b8a.f323h : b8a.f324i;
            b8aVar2.getClass();
            return b8aVar2;
        }
        b8a b8aVar3 = new b8a();
        if (b8aVar3.j(obj)) {
            return b8aVar3;
        }
        j2b.h("Cannot set the result of a completed task.");
        return null;
    }

    public static final b l(Context context) {
        b bVar = e;
        if (bVar != null) {
            return bVar;
        }
        synchronized (d) {
            b bVar2 = e;
            if (bVar2 != null) {
                return bVar2;
            }
            context.getApplicationContext();
            b bVarA = a.a(context);
            e = bVarA;
            return bVarA;
        }
    }

    public static void r(ShareVideo shareVideo) {
        if (shareVideo == null) {
            g0.f("Cannot share a null ShareVideo");
            return;
        }
        Uri localUrl = shareVideo.getLocalUrl();
        if (localUrl == null) {
            g0.f("ShareVideo does not have a LocalUrl specified");
        } else {
            if ("content".equalsIgnoreCase(localUrl.getScheme()) || "file".equalsIgnoreCase(localUrl.getScheme())) {
                return;
            }
            g0.f("ShareVideo must reference a video that is on the device");
        }
    }

    @Override // defpackage.mn0
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.mn0
    public Bitmap d(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    @Override // defpackage.mn0
    public Bitmap g(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    public Intent k(Context context) {
        if (!st1.a.contains(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    Intent intent = new Intent("ReceiverService");
                    intent.setPackage(FbValidationUtils.FB_PACKAGE);
                    if (packageManager.resolveService(intent, 0) != null && p.a(context, FbValidationUtils.FB_PACKAGE)) {
                        return intent;
                    }
                    Intent intent2 = new Intent("ReceiverService");
                    intent2.setPackage(FbValidationUtils.DEBUG_FB_PACKAGE);
                    if (packageManager.resolveService(intent2, 0) != null && p.a(context, FbValidationUtils.DEBUG_FB_PACKAGE)) {
                        return intent2;
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public RemoteServiceWrapper$ServiceResult m(RemoteServiceWrapper$EventType remoteServiceWrapper$EventType, String str, List list) {
        RemoteServiceWrapper$ServiceResult remoteServiceWrapper$ServiceResult;
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            RemoteServiceWrapper$ServiceResult remoteServiceWrapper$ServiceResult2 = RemoteServiceWrapper$ServiceResult.SERVICE_NOT_AVAILABLE;
            Context contextA = j0.a();
            Intent intentK = k(contextA);
            if (intentK == null) {
                return remoteServiceWrapper$ServiceResult2;
            }
            cs8 cs8Var = new cs8();
            try {
                if (!contextA.bindService(intentK, cs8Var, 1)) {
                    return RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                }
                try {
                    cs8Var.a.await(5L, TimeUnit.SECONDS);
                    IBinder iBinder = cs8Var.b;
                    if (iBinder != null) {
                        wp4 wp4VarF = vp4.F(iBinder);
                        Bundle bundleF = bs8.f(remoteServiceWrapper$EventType, str, list);
                        if (bundleF != null) {
                            ((up4) wp4VarF).F(bundleF);
                            bundleF.toString();
                        }
                        remoteServiceWrapper$ServiceResult2 = RemoteServiceWrapper$ServiceResult.OPERATION_SUCCESS;
                    }
                    contextA.unbindService(cs8Var);
                    return remoteServiceWrapper$ServiceResult2;
                } catch (RemoteException unused) {
                    remoteServiceWrapper$ServiceResult = RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                    j0 j0Var = j0.a;
                    contextA.unbindService(cs8Var);
                    return remoteServiceWrapper$ServiceResult;
                } catch (InterruptedException unused2) {
                    remoteServiceWrapper$ServiceResult = RemoteServiceWrapper$ServiceResult.SERVICE_ERROR;
                    j0 j0Var2 = j0.a;
                    contextA.unbindService(cs8Var);
                    return remoteServiceWrapper$ServiceResult;
                }
            } catch (Throwable th) {
                contextA.unbindService(cs8Var);
                j0 j0Var3 = j0.a;
                throw th;
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
            return null;
        }
    }

    public void n(ShareMedia shareMedia) {
        shareMedia.getClass();
        if (shareMedia instanceof SharePhoto) {
            p((SharePhoto) shareMedia);
        } else if (shareMedia instanceof ShareVideo) {
            r((ShareVideo) shareMedia);
        } else {
            g0.f(String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{shareMedia.getClass().getSimpleName()}, 1)));
        }
    }

    public void o(ShareMediaContent shareMediaContent) {
        shareMediaContent.getClass();
        List<ShareMedia<?, ?>> media = shareMediaContent.getMedia();
        if (media == null || media.isEmpty()) {
            g0.f("Must specify at least one medium in ShareMediaContent.");
        } else {
            if (media.size() > 6) {
                g0.f(String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1)));
                return;
            }
            Iterator<ShareMedia<?, ?>> it = media.iterator();
            while (it.hasNext()) {
                n(it.next());
            }
        }
    }

    public void p(SharePhoto sharePhoto) {
        sharePhoto.getClass();
        Bitmap bitmap = sharePhoto.getBitmap();
        Uri imageUrl = sharePhoto.getImageUrl();
        if (bitmap == null && imageUrl == null) {
            g0.f("SharePhoto does not have a Bitmap or ImageUrl specified");
            return;
        }
        Bitmap bitmap2 = sharePhoto.getBitmap();
        Uri imageUrl2 = sharePhoto.getImageUrl();
        if (bitmap2 == null && g1.z(imageUrl2)) {
            g0.f("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
            return;
        }
        if (sharePhoto.getBitmap() == null && g1.z(sharePhoto.getImageUrl())) {
            return;
        }
        Context contextA = j0.a();
        String strB = j0.b();
        PackageManager packageManager = contextA.getPackageManager();
        if (packageManager != null) {
            String strConcat = "com.facebook.app.FacebookContentProvider".concat(strB);
            if (packageManager.resolveContentProvider(strConcat, 0) == null) {
                throw new IllegalStateException(String.format("A ContentProvider for this app was not set up in the AndroidManifest.xml, please add %s as a provider to your AndroidManifest.xml file. See https://developers.facebook.com/docs/sharing/android for more info.", Arrays.copyOf(new Object[]{strConcat}, 1)).toString());
            }
        }
    }

    public void q(ShareStoryContent shareStoryContent) {
        if (shareStoryContent == null || (shareStoryContent.getBackgroundAsset() == null && shareStoryContent.getStickerAsset() == null)) {
            g0.f("Must pass the Facebook app a background asset, a sticker asset, or both");
            return;
        }
        if (shareStoryContent.getBackgroundAsset() != null) {
            n(shareStoryContent.getBackgroundAsset());
        }
        if (shareStoryContent.getStickerAsset() != null) {
            p(shareStoryContent.getStickerAsset());
        }
    }

    public void s(ShareVideoContent shareVideoContent) {
        shareVideoContent.getClass();
        r(shareVideoContent.getVideo());
        SharePhoto previewPhoto = shareVideoContent.getPreviewPhoto();
        if (previewPhoto != null) {
            p(previewPhoto);
        }
    }

    @Override // defpackage.fi3
    public cha track(int i2, int i3) {
        return new yn2();
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzd());
            case 20:
                return Long.valueOf(zznu.zzaa());
            case 21:
                return Boolean.valueOf(zznp.zzb());
            case 22:
                return zznu.zzbj();
            default:
                return Boolean.valueOf(zzpl.zzc());
        }
    }

    public /* synthetic */ ds8(int i2) {
        this.a = i2;
    }

    @Override // defpackage.mn0
    public void e() {
    }

    @Override // defpackage.fi3
    public void endTracks() {
    }

    @Override // defpackage.mn0
    public void b(int i2) {
    }

    @Override // defpackage.fi3
    public void f(m99 m99Var) {
    }
}
