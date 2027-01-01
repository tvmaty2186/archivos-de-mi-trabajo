package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Size;
import android.widget.ImageView;
import androidx.media.MediaBrowserServiceCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzp;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ns4 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ns4(Context context, Uri uri, ImageView imageView, t57 t57Var) {
        this.a = 0;
        this.c = context;
        this.b = uri;
        this.d = new WeakReference(imageView);
        this.e = t57Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v29, types: [ve, xfc] */
    /* JADX WARN: Type inference failed for: r12v30, types: [ve] */
    /* JADX WARN: Type inference failed for: r12v32, types: [ve] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:200:0x0064). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        switch (this.a) {
            case 0:
                t57 t57Var = (t57) this.e;
                Uri uri = (Uri) this.b;
                Context context = (Context) this.c;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int i3 = 1;
                    options.inJustDecodeBounds = true;
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        rya.a(inputStreamOpenInputStream);
                        if (options.outWidth != 0 && options.outHeight != 0) {
                            Size sizeI = ci2.i(context);
                            int iMin = Math.min(1200, Math.min(sizeI.getWidth(), sizeI.getHeight()));
                            int i4 = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                            if (iMin <= 700) {
                                i4 = iMin;
                            }
                            int i5 = options.outWidth;
                            int i6 = options.outHeight;
                            while (true) {
                                if (i5 / i3 <= iMin && i6 / i3 <= i4) {
                                    options.inSampleSize = i3;
                                    options.inJustDecodeBounds = false;
                                    InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                                    try {
                                        this.f = new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options));
                                        rya.a(inputStreamOpenInputStream2);
                                        rya.l(new c6(this, 28));
                                        return;
                                    } catch (Throwable th) {
                                        rya.a(inputStreamOpenInputStream2);
                                        throw th;
                                    }
                                }
                                i3 *= 2;
                            }
                        }
                        t57Var.getClass();
                        az5.d("Image size is (0;0)");
                        return;
                    } catch (Throwable th2) {
                        rya.a(inputStreamOpenInputStream);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    String message = th3.getMessage();
                    if (message == null) {
                        message = "ImagePreparation error";
                    }
                    t57Var.getClass();
                    az5.d(message);
                    return;
                }
            case 1:
                IBinder binder = ((Messenger) ((si5) this.b).b).getBinder();
                fo4 fo4Var = (fo4) this.f;
                bb6 bb6Var = (bb6) ((MediaBrowserServiceCompat) fo4Var.a).c.get(binder);
                if (bb6Var == null) {
                    return;
                }
                HashMap map = bb6Var.e;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) fo4Var.a;
                String str = (String) this.c;
                IBinder iBinder = (IBinder) this.d;
                Bundle bundle = (Bundle) this.e;
                List arrayList = (List) map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(new xj7(iBinder, bundle));
                        map.put(str, arrayList);
                        if (bundle == null) {
                            mediaBrowserServiceCompat.b();
                        } else {
                            mediaBrowserServiceCompat.b();
                        }
                        j2b.h(ij6.q(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), bb6Var.a, " id=", str));
                        return;
                    }
                    xj7 xj7Var = (xj7) it.next();
                    if (iBinder == xj7Var.a) {
                        Bundle bundle2 = (Bundle) xj7Var.b;
                        if (bundle == bundle2) {
                            return;
                        }
                        if (bundle == null) {
                            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle2 == null) {
                            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                            return;
                        }
                    }
                }
                break;
            case 2:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.d;
                try {
                    if (HttpResponseCache.getInstalled() == null) {
                        ((mk3) this.b).getClass();
                    }
                    URLConnection uRLConnectionOpenConnection = ((URL) this.c).openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        uRLConnectionOpenConnection = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setRequestProperty("Connection", "close");
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[4096];
                                while (!ref$BooleanRef.element && (i2 = inputStream.read(bArr, 0, 4096)) != -1) {
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                                if (ref$BooleanRef.element) {
                                    byteArrayOutputStream.close();
                                    l8c.b(inputStream, null);
                                    return;
                                }
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                try {
                                    ((Function1) this.e).invoke(byteArrayInputStream);
                                    Unit unit = Unit.a;
                                    byteArrayInputStream.close();
                                    byteArrayOutputStream.close();
                                    l8c.b(inputStream, null);
                                    return;
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        l8c.b(byteArrayInputStream, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                try {
                                    throw th6;
                                } catch (Throwable th7) {
                                    l8c.b(byteArrayOutputStream, th6);
                                    throw th7;
                                }
                            }
                        } catch (Throwable th8) {
                            throw th8;
                        }
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            l8c.b(inputStream, th8);
                            throw th9;
                        }
                    }
                    return;
                } catch (Exception e) {
                    new StringBuilder("error: ").append(e.getMessage());
                    e.printStackTrace();
                    ((Function1) this.f).invoke(e);
                    return;
                }
            case 3:
                ((lac) this.b).g.f();
                ((Activity) this.c).startActivityForResult(hya.x0((String) this.d, (String) this.e, (Map) this.f), 0);
                return;
            case 4:
                pec pecVar = (pec) this.b;
                zzp zzpVar = (zzp) this.c;
                Bundle bundle3 = (Bundle) this.d;
                edc edcVar = (edc) this.e;
                String str2 = (String) this.f;
                b bVar = pecVar.a;
                bVar.e0();
                try {
                    edcVar.zza(bVar.h(bundle3, zzpVar));
                    return;
                } catch (RemoteException e2) {
                    bVar.zzj().g.c("Failed to return trigger URIs for app", str2, e2);
                    return;
                }
            case 5:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        try {
                            xfc xfcVar = (xfc) this.f;
                            adc adcVar = xfcVar.e;
                            if (adcVar == null) {
                                xfcVar.zzj().g.d("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.c, (String) this.d);
                                ((AtomicReference) this.b).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.b).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    Preconditions.checkNotNull((zzp) this.e);
                                    ((AtomicReference) this.b).set(adcVar.c((String) this.c, (String) this.d, (zzp) this.e));
                                } else {
                                    ((AtomicReference) this.b).set(adcVar.g(null, (String) this.c, (String) this.d));
                                }
                                ((xfc) this.f).Z();
                                ((AtomicReference) this.b).notify();
                                return;
                            }
                        } catch (Throwable th10) {
                            ((AtomicReference) this.b).notify();
                            throw th10;
                        }
                    } catch (RemoteException e3) {
                        ((xfc) this.f).zzj().g.d("(legacy) Failed to get conditional properties; remote exception", null, (String) this.c, e3);
                        ((AtomicReference) this.b).set(Collections.EMPTY_LIST);
                        ((AtomicReference) this.b).notify();
                    }
                }
                break;
            default:
                zzp zzpVar2 = (zzp) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.b;
                zzdq zzdqVar = (zzdq) this.e;
                ?? r12 = (xfc) this.f;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        adc adcVar2 = r12.e;
                        if (adcVar2 == null) {
                            r12.zzj().g.c("Failed to get conditional properties; not connected to service", str4, str3);
                            hhc hhcVarH = r12.H();
                            hhcVarH.f0(zzdqVar, arrayList2);
                            r12 = hhcVarH;
                        } else {
                            Preconditions.checkNotNull(zzpVar2);
                            arrayList2 = hhc.C0(adcVar2.c(str4, str3, zzpVar2));
                            r12.Z();
                            hhc hhcVarH2 = r12.H();
                            hhcVarH2.f0(zzdqVar, arrayList2);
                            r12 = hhcVarH2;
                        }
                    } catch (RemoteException e4) {
                        r12.zzj().g.d("Failed to get conditional properties; remote exception", str4, str3, e4);
                        hhc hhcVarH3 = r12.H();
                        hhcVarH3.f0(zzdqVar, arrayList2);
                        r12 = hhcVarH3;
                    }
                    return;
                } catch (Throwable th11) {
                    r12.H().f0(zzdqVar, arrayList2);
                    throw th11;
                }
        }
    }

    public /* synthetic */ ns4(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = serializable;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ns4(Object obj, Object obj2, String str, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.f = obj;
        this.b = obj2;
        this.c = str;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ns4() {
        this.a = 4;
    }
}
