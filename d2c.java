package defpackage;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import defpackage.fra;
import defpackage.t78;
import defpackage.yna;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.utils.Logger$LogLevel;
import io.bidmachine.util.SystemComponent;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d2c implements x0c {
    public final /* synthetic */ int a = 0;

    public /* synthetic */ d2c() {
    }

    /* JADX WARN: Type inference failed for: r6v20, types: [io.bidmachine.rendering.internal.x$a] */
    @Override // defpackage.x0c
    public final void a(Context context, Uri uri, final ud3 ud3Var) {
        Uri uri2;
        long jEnqueue;
        int i2 = this.a;
        t78 t78Var = t78.d;
        context.getClass();
        switch (i2) {
            case 0:
                yna ynaVar = fra.a;
                Uri.Builder builderPath = new Uri.Builder().scheme("https").authority("play.google.com").path("/d");
                builderPath.getClass();
                f94.d(builderPath, uri, EmptyList.INSTANCE);
                Uri uriBuild = builderPath.build();
                uriBuild.getClass();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
                    intent.setPackage("com.android.vending");
                    intent.putExtra("overlay", true);
                    intent.putExtra("callerId", context.getPackageName());
                    if (intent.resolveActivity(context.getPackageManager()) != null) {
                        if (context instanceof Activity) {
                            ((Activity) context).startActivityForResult(intent, 0);
                        } else {
                            context.startActivity(intent);
                        }
                        t78Var = new t78(true, SystemComponent.InlineInstall);
                    } else {
                        Unit unit = Unit.a;
                    }
                } catch (Throwable unused) {
                }
                fra.b(t78Var, ud3Var);
                break;
            default:
                DownloadManager downloadManager = null;
                try {
                    uri2 = Uri.parse(Uri.decode(uri.getQueryParameter("url")));
                } catch (Exception e) {
                    e.d("MraidNativeFeatureUrlParser", e);
                    uri2 = null;
                }
                if (uri2 != null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    applicationContext2.getClass();
                    try {
                        Object systemService = applicationContext2.getSystemService("download");
                        if (!(systemService instanceof DownloadManager)) {
                            systemService = null;
                        }
                        downloadManager = (DownloadManager) systemService;
                    } catch (Throwable unused2) {
                    }
                    if (downloadManager == null) {
                        jEnqueue = -1;
                    } else {
                        try {
                            DownloadManager.Request notificationVisibility = new DownloadManager.Request(uri2).setNotificationVisibility(1);
                            notificationVisibility.getClass();
                            jEnqueue = downloadManager.enqueue(notificationVisibility);
                        } catch (Exception e2) {
                            mq5.h(e2);
                            jEnqueue = -1;
                        }
                    }
                    if (jEnqueue != -1) {
                        x20.J(applicationContext2, new BroadcastReceiver() { // from class: io.bidmachine.rendering.internal.x$a
                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context2, Intent intent2) {
                                context2.getClass();
                                intent2.getClass();
                                context2.unregisterReceiver(this);
                                yna ynaVar2 = fra.a;
                                fra.b(t78.c, ud3Var);
                            }
                        }, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
                    } else {
                        yna ynaVar2 = fra.a;
                        fra.b(t78Var, ud3Var);
                    }
                } else {
                    bz5 bz5Var = bi1.a;
                    bz5Var.getClass();
                    bz5Var.a(Logger$LogLevel.error, "MraidStorePictureDeeplinkProcessor", "processUrl (storePictureUri is null)", new Object[0]);
                    yna ynaVar3 = fra.a;
                    fra.b(t78Var, ud3Var);
                }
                break;
        }
    }

    public d2c(ph6 ph6Var, v57 v57Var) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.b(r4.getPath(), "/store/apps/details") != false) goto L27;
     */
    @Override // defpackage.x0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.net.Uri r4) {
        /*
            r3 = this;
            int r3 = r3.a
            switch(r3) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = r4.getScheme()
            java.lang.String r4 = "storePicture"
            boolean r3 = r4.equals(r3)
            return r3
        L10:
            java.lang.String r3 = r4.getScheme()     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "id"
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()     // Catch: java.lang.Throwable -> L71
            r2 = -1081306052(0xffffffffbf8c943c, float:-1.0982738)
            if (r1 == r2) goto L22
            goto L41
        L22:
            java.lang.String r1 = "market"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L41
            java.lang.String r3 = r4.getHost()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = "details"
            boolean r3 = kotlin.jvm.internal.Intrinsics.b(r3, r1)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L71
            java.util.Set r3 = r4.getQueryParameterNames()     // Catch: java.lang.Throwable -> L71
            boolean r3 = r3.contains(r0)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L71
            goto L6f
        L41:
            java.lang.String r3 = r4.getHost()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = "play.google.com"
            boolean r3 = kotlin.jvm.internal.Intrinsics.b(r3, r1)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L71
            java.util.Set r3 = r4.getQueryParameterNames()     // Catch: java.lang.Throwable -> L71
            boolean r3 = r3.contains(r0)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L71
            java.lang.String r3 = r4.getPath()     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "/d"
            boolean r3 = kotlin.jvm.internal.Intrinsics.b(r3, r0)     // Catch: java.lang.Throwable -> L71
            if (r3 != 0) goto L6f
            java.lang.String r3 = r4.getPath()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = "/store/apps/details"
            boolean r3 = kotlin.jvm.internal.Intrinsics.b(r3, r4)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L71
        L6f:
            r3 = 1
            goto L72
        L71:
            r3 = 0
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d2c.a(android.net.Uri):boolean");
    }
}
