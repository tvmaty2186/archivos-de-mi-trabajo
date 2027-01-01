package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.NotificationHandlerActivity;
import com.google.android.gms.ads.impl.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.k77;
import defpackage.lp4;
import defpackage.oy1;
import defpackage.qub;
import defpackage.r77;
import defpackage.r87;
import defpackage.vb7;
import defpackage.y87;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzemc extends zzbzx {
    final Map zza = new HashMap();
    private final Context zzb;
    private final zzeaw zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzelr zze;
    private String zzf;
    private String zzg;

    public zzemc(Context context, zzelr zzelrVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzeaw zzeawVar) {
        this.zzb = context;
        this.zzc = zzeawVar;
        this.zzd = zzuVar;
        this.zze = zzelrVar;
    }

    public static void zzc(Context context, zzeaw zzeawVar, zzelr zzelrVar, String str, String str2) {
        zzd(context, zzeawVar, zzelrVar, str, str2, new HashMap());
    }

    public static void zzd(Context context, zzeaw zzeawVar, zzelr zzelrVar, String str, String str2, Map map) {
        String strZzg;
        String str3 = true != com.google.android.gms.ads.internal.zzt.zzh().zzt(context) ? "offline" : oy1.ONLINE_EXTRAS_KEY;
        if (zzeawVar != null) {
            zzeav zzeavVarZza = zzeawVar.zza();
            zzeavVarZza.zzc("gqi", str);
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, str2);
            zzeavVarZza.zzc("device_connectivity", str3);
            zzeavVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                zzeavVarZza.zzc((String) entry.getKey(), (String) entry.getValue());
            }
            strZzg = zzeavVarZza.zzg();
        } else {
            strZzg = "";
        }
        zzelrVar.zze(new zzelt(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis(), str, strZzg, 2));
    }

    public static final PendingIntent zzq(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        intent.setData(new Uri.Builder().scheme("offline").authority(str2).build());
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, AdService.CLASS_NAME);
            return zzgsy.zzb(context, 0, intent, 1140850688, 0);
        }
        intent.setClassName(context, NotificationHandlerActivity.CLASS_NAME);
        return zzgsy.zza(context, 0, intent, 201326592, 0);
    }

    private final void zzr(final Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzt.zzc();
        if (r87.a(new y87(activity).b)) {
            zzs();
            zzt(activity, zzmVar);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
                zzv(this.zzf, "asnpdi", zzgze.zza());
                return;
            }
            com.google.android.gms.ads.internal.zzt.zzc();
            AlertDialog.Builder builderZzN = com.google.android.gms.ads.internal.util.zzs.zzN(activity);
            builderZzN.setTitle(zzw(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(zzw(R.string.notifications_permission_confirm, "Allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzelx
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                    this.zza.zzn(activity, zzmVar, dialogInterface, i2);
                }
            }).setNegativeButton(zzw(R.string.notifications_permission_decline, "Don't allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzely
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                    this.zza.zzo(zzmVar, dialogInterface, i2);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzelz
                @Override // android.content.DialogInterface.OnCancelListener
                public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                    this.zza.zzp(zzmVar, dialogInterface);
                }
            });
            builderZzN.create().show();
            zzv(this.zzf, "rtsdi", zzgze.zza());
        }
    }

    private final void zzs() {
        boolean zZzg;
        boolean zZze;
        try {
            com.google.android.gms.ads.internal.zzt.zzc();
            Context context = this.zzb;
            com.google.android.gms.ads.internal.util.zzbo zzboVarZzC = com.google.android.gms.ads.internal.util.zzs.zzC(context);
            vb7 vb7Var = new vb7(context);
            String str = this.zzg;
            String str2 = this.zzf;
            zzelj zzeljVar = (zzelj) this.zza.get(str2);
            zZzg = zzboVarZzC.zzg(vb7Var, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, zzeljVar == null ? "" : zzeljVar.zzb()));
            if (zZzg) {
                zZze = true;
            } else {
                try {
                    zZze = zzboVarZzC.zze(new vb7(context), this.zzg, this.zzf);
                } catch (RemoteException e) {
                    e = e;
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to schedule offline notification poster.", e);
                    zZze = zZzg;
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            zZzg = false;
        }
        if (zZze) {
            return;
        }
        this.zze.zzd(this.zzf);
        zzv(this.zzf, "offline_notification_worker_not_scheduled", zzgze.zza());
    }

    private final void zzt(Activity activity, @Nullable com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        AlertDialog alertDialogZzu = zzu(activity, zzmVar);
        alertDialogZzu.show();
        Timer timer = new Timer();
        timer.schedule(new zzelu(this, alertDialogZzu, timer, zzmVar), 3000L);
    }

    private final AlertDialog zzu(Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzt.zzc();
        AlertDialog.Builder onCancelListener = com.google.android.gms.ads.internal.util.zzs.zzN(activity).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzema
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                com.google.android.gms.ads.internal.overlay.zzm zzmVar2 = zzmVar;
                if (zzmVar2 != null) {
                    zzmVar2.zza();
                }
            }
        });
        XmlResourceParser xmlResourceParserZzx = zzx(R.layout.offline_ads_dialog);
        if (xmlResourceParserZzx == null) {
            onCancelListener.setMessage(zzw(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
        try {
            View viewInflate = activity.getLayoutInflater().inflate(xmlResourceParserZzx, (ViewGroup) null);
            onCancelListener.setView(viewInflate);
            String strZzy = zzy();
            if (!TextUtils.isEmpty(strZzy)) {
                TextView textView = (TextView) viewInflate.findViewById(R.id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(strZzy);
            }
            zzelj zzeljVar = (zzelj) this.zza.get(this.zzf);
            Drawable drawableZzc = zzeljVar != null ? zzeljVar.zzc() : null;
            if (drawableZzc != null) {
                ((ImageView) viewInflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawableZzc);
            }
            AlertDialog alertDialogCreate = onCancelListener.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            return alertDialogCreate;
        } catch (Resources.NotFoundException unused) {
            onCancelListener.setMessage(zzw(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
    }

    private final void zzv(String str, String str2, Map map) {
        zzd(this.zzb, this.zzc, this.zze, str, str2, map);
    }

    private static String zzw(int i2, String str) {
        Resources resourcesZzg = com.google.android.gms.ads.internal.zzt.zzh().zzg();
        if (resourcesZzg == null) {
            return str;
        }
        try {
            return resourcesZzg.getString(i2);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    @Nullable
    private static XmlResourceParser zzx(int i2) {
        Resources resourcesZzg = com.google.android.gms.ads.internal.zzt.zzh().zzg();
        if (resourcesZzg == null) {
            return null;
        }
        try {
            return resourcesZzg.getLayout(i2);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Nullable
    private final String zzy() {
        zzelj zzeljVar = (zzelj) this.zza.get(this.zzf);
        return zzeljVar == null ? "" : zzeljVar.zza();
    }

    public final void zzb(String str, zzdre zzdreVar) {
        String strZzQ = zzdreVar.zzQ();
        String strZzB = zzdreVar.zzB();
        String string = "";
        if (TextUtils.isEmpty(strZzQ)) {
            strZzQ = strZzB != null ? strZzB : "";
        }
        zzbng zzbngVarZzD = zzdreVar.zzD();
        if (zzbngVarZzD != null) {
            try {
                string = zzbngVarZzD.zzb().toString();
            } catch (RemoteException unused) {
            }
        }
        zzbng zzbngVarZzP = zzdreVar.zzP();
        Drawable drawable = null;
        if (zzbngVarZzP != null) {
            try {
                lp4 lp4VarZza = zzbngVarZzP.zza();
                if (lp4VarZza != null) {
                    drawable = (Drawable) vb7.G(lp4VarZza);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.zza.put(str, new zzelg(strZzQ, string, drawable));
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                Context context = this.zzb;
                boolean zZzt = com.google.android.gms.ads.internal.zzt.zzh().zzt(context);
                HashMap map = new HashMap();
                char c = 2;
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c = true == zZzt ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith(HttpHost.DEFAULT_SCHEME_NAME)));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                zzv(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = this.zze.getWritableDatabase();
                    if (c == 1) {
                        this.zze.zzb(writableDatabase, this.zzd, stringExtra2);
                    } else {
                        zzelr.zzi(writableDatabase, stringExtra2);
                    }
                } catch (SQLiteException e) {
                    String strConcat = "Failed to get writable offline buffering database: ".concat(e.toString());
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf(strConcat);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzf(lp4 lp4Var, String str, String str2) {
        zzj(lp4Var, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzg() {
        final com.google.android.gms.ads.internal.util.client.zzu zzuVar = this.zzd;
        this.zze.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzelp
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) throws Throwable {
                zzelr.zzf(zzuVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzh(lp4 lp4Var) {
        zzeme zzemeVar = (zzeme) vb7.G(lp4Var);
        final Activity activityZza = zzemeVar.zza();
        final com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzemeVar.zzb();
        this.zzf = zzemeVar.zzc();
        this.zzg = zzemeVar.zzd();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjX)).booleanValue()) {
            zzr(activityZza, zzmVarZzb);
            return;
        }
        zzv(this.zzf, "dialog_impression", zzgze.zza());
        com.google.android.gms.ads.internal.zzt.zzc();
        AlertDialog.Builder builderZzN = com.google.android.gms.ads.internal.util.zzs.zzN(activityZza);
        builderZzN.setTitle(zzw(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(zzw(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(zzw(R.string.offline_opt_in_confirm, "OK"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzemb
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                this.zza.zzk(activityZza, zzmVarZzb, dialogInterface, i2);
            }
        }).setNegativeButton(zzw(R.string.offline_opt_in_decline, "No thanks"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzelv
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                this.zza.zzl(zzmVarZzb, dialogInterface, i2);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzelw
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                this.zza.zzm(zzmVarZzb, dialogInterface);
            }
        });
        builderZzN.create().show();
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzi(String[] strArr, int[] iArr, lp4 lp4Var) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].equals("android.permission.POST_NOTIFICATIONS")) {
                zzeme zzemeVar = (zzeme) vb7.G(lp4Var);
                Activity activityZza = zzemeVar.zza();
                com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzemeVar.zzb();
                HashMap map = new HashMap();
                if (iArr[i2] == 0) {
                    map.put("dialog_action", "confirm");
                    zzs();
                    zzt(activityZza, zzmVarZzb);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (zzmVarZzb != null) {
                        zzmVarZzb.zza();
                    }
                }
                zzv(this.zzf, "asnpdc", map);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzy
    public final void zzj(lp4 lp4Var, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        String str;
        Context context = (Context) vb7.G(lp4Var);
        String str2 = zzaVar.zza;
        String str3 = zzaVar.zzb;
        String str4 = zzaVar.zzc;
        String strZzy = zzy();
        com.google.android.gms.ads.internal.zzt.zzf().zze(context, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent pendingIntentZzq = zzq(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentZzq2 = zzq(context, "offline_notification_dismissed", str3, str2);
        r77 r77Var = new r77(context, "offline_notification_channel");
        if (TextUtils.isEmpty(strZzy)) {
            r77Var.h(zzw(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            r77Var.h(String.format(zzw(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), strZzy));
        }
        r77Var.j(16, true);
        Notification notification = r77Var.P;
        notification.deleteIntent = pendingIntentZzq2;
        r77Var.g = pendingIntentZzq;
        notification.icon = context.getApplicationInfo().icon;
        r77Var.l = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjY)).intValue();
        Bitmap bitmapDecodeStream = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzka)).booleanValue() && !str4.isEmpty()) {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                r77Var.k(bitmapDecodeStream);
                k77 k77Var = new k77();
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.b = bitmapDecodeStream;
                k77Var.e = iconCompat;
                k77Var.m();
                r77Var.q(k77Var);
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, r77Var.b());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e) {
            map.put("notification_not_shown_reason", e.getMessage());
            str = "offline_notification_failed";
        }
        zzv(str3, str, map);
    }

    public final /* synthetic */ void zzk(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i2) {
        zzv(this.zzf, "dialog_click", qub.l("dialog_action", "confirm"));
        zzr(activity, zzmVar);
    }

    public final /* synthetic */ void zzl(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i2) {
        this.zze.zzd(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zza();
        }
    }

    public final /* synthetic */ void zzm(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.zze.zzd(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zza();
        }
    }

    public final /* synthetic */ void zzn(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i2) {
        zzv(this.zzf, "rtsdc", qub.l("dialog_action", "confirm"));
        activity.startActivity(com.google.android.gms.ads.internal.zzt.zzf().zzg(activity));
        zzs();
        if (zzmVar != null) {
            zzmVar.zza();
        }
    }

    public final /* synthetic */ void zzo(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i2) {
        this.zze.zzd(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zza();
        }
    }

    public final /* synthetic */ void zzp(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.zze.zzd(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zza();
        }
    }
}
