package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hhc extends wec {
    public static final String[] j = {"firebase_", "google_", "ga_"};
    public static final String[] k = {"_err"};
    public SecureRandom d;
    public final AtomicLong e;
    public int f;
    public MeasurementManagerFutures$Api33Ext5JavaImpl g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f2939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f2940i;

    public hhc(oec oecVar) {
        super(oecVar);
        this.f2940i = null;
        this.e = new AtomicLong(0L);
    }

    public static ArrayList C0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzag zzagVar = (zzag) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.APP_ID, zzagVar.zza);
            bundle.putString("origin", zzagVar.zzb);
            bundle.putLong("creation_timestamp", zzagVar.zzd);
            bundle.putString("name", zzagVar.zzc.zza);
            f6c.R(bundle, Preconditions.checkNotNull(zzagVar.zzc.zza()));
            bundle.putBoolean(AppStateModule.APP_STATE_ACTIVE, zzagVar.zze);
            String str = zzagVar.zzf;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbl zzblVar = zzagVar.zzg;
            if (zzblVar != null) {
                bundle.putString("timed_out_event_name", zzblVar.zza);
                zzbg zzbgVar = zzblVar.zzb;
                if (zzbgVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbgVar.zzb());
                }
            }
            bundle.putLong("trigger_timeout", zzagVar.zzh);
            zzbl zzblVar2 = zzagVar.zzi;
            if (zzblVar2 != null) {
                bundle.putString("triggered_event_name", zzblVar2.zza);
                zzbg zzbgVar2 = zzblVar2.zzb;
                if (zzbgVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbgVar2.zzb());
                }
            }
            bundle.putLong("triggered_timestamp", zzagVar.zzc.zzb);
            bundle.putLong("time_to_live", zzagVar.zzj);
            zzbl zzblVar3 = zzagVar.zzk;
            if (zzblVar3 != null) {
                bundle.putString("expired_event_name", zzblVar3.zza);
                zzbg zzbgVar3 = zzblVar3.zzb;
                if (zzbgVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbgVar3.zzb());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean D0(int i2, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i2);
        return true;
    }

    public static int F0() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static boolean J0(String str) {
        String str2 = (String) vbc.l0.a(null);
        return str2.equals(Marker.ANY_MARKER) || Arrays.asList(str2.split(",")).contains(str);
    }

    public static boolean M0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean O0(String str) {
        Preconditions.checkNotEmpty(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static long P(zzbg zzbgVar) {
        long length = 0;
        if (zzbgVar == null) {
            return 0L;
        }
        Iterator<String> it = zzbgVar.iterator();
        while (it.hasNext()) {
            Object objP = zzbgVar.p(it.next());
            if (objP instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) objP).length;
            }
        }
        return length;
    }

    public static int P0(String str) {
        if ("_ldl".equals(str)) {
            return VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        }
        if (DynamicRoomEventStore.ID_COLUMN.equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    public static long Q(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        int i2 = 0;
        Preconditions.checkState(bArr.length > 0);
        long j2 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j2 += (((long) bArr[length]) & 255) << i2;
            i2 += 8;
        }
        return j2;
    }

    public static MessageDigest T0() {
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static Bundle U(List list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzpm zzpmVar = (zzpm) it.next();
                String str = zzpmVar.zzd;
                if (str != null) {
                    bundle.putString(zzpmVar.zza, str);
                } else {
                    Long l = zzpmVar.zzc;
                    if (l != null) {
                        bundle.putLong(zzpmVar.zza, l.longValue());
                    } else {
                        Double d = zzpmVar.zzf;
                        if (d != null) {
                            bundle.putDouble(zzpmVar.zza, d.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static String X(int i2, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i2) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i2)).concat("...");
        }
        return null;
    }

    public static void Z(Bundle bundle, int i2, String str, Object obj) {
        if (D0(i2, bundle)) {
            bundle.putString("_ev", X(40, str, true));
            if (obj != null) {
                Preconditions.checkNotNull(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static void l0(sfc sfcVar, Bundle bundle, boolean z) {
        if (bundle == null || sfcVar == null || (bundle.containsKey("_sc") && !z)) {
            if (bundle != null && sfcVar == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = sfcVar.a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = sfcVar.b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", sfcVar.c);
    }

    public static void m0(jhc jhcVar, String str, int i2, String str2, String str3, int i3) {
        Bundle bundle = new Bundle();
        D0(i2, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i2 == 6 || i2 == 7 || i2 == 2) {
            bundle.putLong("_el", i3);
        }
        jhcVar.a(str, "_err", bundle);
    }

    public static boolean p0(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.checkNotNull(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean q0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean r0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean v0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            Preconditions.checkNotNull(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean w0(String str, String[] strArr) {
        Preconditions.checkNotNull(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] y0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public final int A0(String str) {
        if (!E0("user property", str)) {
            return 6;
        }
        if (x0("user property", ki1.k, null, str)) {
            return !o0(24, "user property", str) ? 6 : 0;
        }
        return 15;
    }

    public final Object B0(Object obj, String str) {
        oec oecVar = (oec) this.b;
        int iMax = 500;
        if ("_ev".equals(str)) {
            oecVar.g.getClass();
            return W(Math.max(500, 256), obj, true, true);
        }
        if (M0(str)) {
            oecVar.g.getClass();
            iMax = Math.max(500, 256);
        } else {
            oecVar.g.getClass();
        }
        return W(iMax, obj, false, true);
    }

    public final boolean E0(String str, String str2) {
        if (str2 == null) {
            zzj().f3793i.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f3793i.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            zzj().f3793i.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().f3793i.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object G0(Object obj, String str) {
        return "_ldl".equals(str) ? W(P0(str), obj, true, false) : W(P0(str), obj, false, false);
    }

    public final boolean H0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            zzj().g.b("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            zzj().g.b("Error obtaining certificate", e2);
            return true;
        }
    }

    public final boolean I0(String str, String str2) {
        if (str2 == null) {
            zzj().f3793i.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzj().f3793i.b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            zzj().f3793i.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzj().f3793i.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean K0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((oec) this.b).g.K("debug.firebase.analytics.app").equals(str);
    }

    @Override // defpackage.wec
    public final boolean L() {
        return true;
    }

    public final boolean L0(String str) {
        I();
        if (Wrappers.packageManager(((oec) this.b).a).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        zzj().n.b("Permission not granted", str);
        return false;
    }

    public final int M(Object obj, String str) {
        return "_ldl".equals(str) ? t0("user property referrer", P0(str), str, obj) : t0("user property", P0(str), str, obj) ? 0 : 7;
    }

    public final int N(String str) {
        if (!E0(NotificationCompat.CATEGORY_EVENT, str)) {
            return 2;
        }
        if (x0(NotificationCompat.CATEGORY_EVENT, c94.m, c94.n, str)) {
            return !o0(40, NotificationCompat.CATEGORY_EVENT, str) ? 2 : 0;
        }
        return 13;
    }

    public final int N0() {
        if (this.f2940i == null) {
            this.f2940i = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(((oec) this.b).a) / 1000);
        }
        return this.f2940i.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    public final int O(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i2;
        int size;
        oec oecVar = (oec) this.b;
        I();
        int i3 = 0;
        if (!r0(obj)) {
            i2 = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!w0(str2, w34.k)) {
                return 20;
            }
            xfc xfcVarN = oecVar.n();
            xfcVarN.I();
            xfcVarN.N();
            if (xfcVarN.X() && xfcVarN.H().N0() < 200900) {
                return 25;
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i2 = 0;
            }
            if (size > 200) {
                zzj().l.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i2 = 17;
            } else {
                i2 = 0;
            }
        }
        int iMax = 500;
        if (M0(str) || M0(str2)) {
            oecVar.g.getClass();
            iMax = Math.max(500, 256);
        } else {
            oecVar.g.getClass();
        }
        if (!t0("param", iMax, str2, obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                k0(str, str2, (Bundle) obj, list, z);
                return i2;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        zzj().l.c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return 4;
                    }
                    k0(str, str2, (Bundle) parcelable, list, z);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    int i4 = i3 + 1;
                    if (!(obj2 instanceof Bundle)) {
                        zzj().l.c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str2);
                        return 4;
                    }
                    k0(str, str2, (Bundle) obj2, list, z);
                    i3 = i4;
                }
            }
        }
        return i2;
    }

    public final long Q0() {
        long j2;
        boolean zBooleanValue;
        Integer num;
        I();
        oec oecVar = (oec) this.b;
        if (!J0(oecVar.j().P())) {
            return 0L;
        }
        Integer num2 = null;
        if (Build.VERSION.SDK_INT < 30) {
            j2 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j2 = 8;
        } else {
            j2 = F0() < ((Integer) vbc.f0.a(null)).intValue() ? 16L : 0L;
        }
        if (!L0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j2 |= 2;
        }
        if (j2 == 0) {
            if (this.f2939h != null) {
                zBooleanValue = this.f2939h.booleanValue();
            } else {
                if (this.g == null) {
                    this.g = ra6.a(oecVar.a);
                }
                MeasurementManagerFutures$Api33Ext5JavaImpl measurementManagerFutures$Api33Ext5JavaImpl = this.g;
                zBooleanValue = false;
                if (measurementManagerFutures$Api33Ext5JavaImpl != null) {
                    try {
                        num = (Integer) measurementManagerFutures$Api33Ext5JavaImpl.b().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException e) {
                                e = e;
                                num2 = num;
                                zzj().j.b("Measurement manager api exception", e);
                                this.f2939h = Boolean.FALSE;
                                num = num2;
                            } catch (CancellationException e2) {
                                e = e2;
                                num2 = num;
                                zzj().j.b("Measurement manager api exception", e);
                                this.f2939h = Boolean.FALSE;
                                num = num2;
                            } catch (ExecutionException e3) {
                                e = e3;
                                num2 = num;
                                zzj().j.b("Measurement manager api exception", e);
                                this.f2939h = Boolean.FALSE;
                                num = num2;
                            } catch (TimeoutException e4) {
                                e = e4;
                                num2 = num;
                                zzj().j.b("Measurement manager api exception", e);
                                this.f2939h = Boolean.FALSE;
                                num = num2;
                            }
                        }
                        this.f2939h = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException e5) {
                        e = e5;
                    } catch (CancellationException e6) {
                        e = e6;
                    } catch (ExecutionException e7) {
                        e = e7;
                    } catch (TimeoutException e8) {
                        e = e8;
                    }
                    zzj().o.b("Measurement manager api status result", num);
                    zBooleanValue = this.f2939h.booleanValue();
                }
            }
            if (!zBooleanValue) {
                j2 |= 64;
            }
        }
        if (j2 == 0) {
            return 1L;
        }
        return j2;
    }

    public final Bundle R(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            zzj().j.b("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    public final long R0() {
        long andIncrement;
        long j2;
        long j3 = this.e.get();
        AtomicLong atomicLong = this.e;
        if (j3 != 0) {
            synchronized (atomicLong) {
                this.e.compareAndSet(-1L, 1L);
                andIncrement = this.e.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ ((oec) this.b).n.currentTimeMillis()).nextLong();
            int i2 = this.f + 1;
            this.f = i2;
            j2 = jNextLong + ((long) i2);
        }
        return j2;
    }

    public final Bundle S(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objB0 = B0(bundle.get(str), str);
                if (objB0 == null) {
                    zzj().l.b("Param value can't be null", ((oec) this.b).m.f(str));
                } else {
                    j0(str, objB0, bundle2);
                }
            }
        }
        return bundle2;
    }

    public final String S0() {
        byte[] bArr = new byte[16];
        U0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    public final Bundle T(String str, Bundle bundle, List list, boolean z) {
        int i2;
        int i3;
        hhc hhcVar = this;
        oec oecVar = (oec) hhcVar.b;
        boolean zW0 = w0(str, c94.p);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        fac facVar = oecVar.g;
        ldc ldcVar = oecVar.m;
        int i4 = facVar.H().z0(201500000) ? 100 : 25;
        int i5 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str2)) {
                int i6 = 14;
                if (z) {
                    i2 = 0;
                } else if (!hhcVar.I0("event param", str2)) {
                    i2 = 3;
                } else if (!hhcVar.x0("event param", null, null, str2)) {
                    i2 = 14;
                } else if (hhcVar.o0(40, "event param", str2)) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
                if (i2 == 0) {
                    if (!hhcVar.E0("event param", str2)) {
                        i6 = 3;
                    } else if (hhcVar.x0("event param", null, null, str2)) {
                        if (hhcVar.o0(40, "event param", str2)) {
                            i6 = 0;
                        } else {
                            i6 = 3;
                        }
                    }
                    i3 = i6;
                } else {
                    i3 = i2;
                }
            } else {
                i3 = 0;
            }
            if (i3 != 0) {
                Z(bundle2, i3, str2, i3 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iO = hhcVar.O(str, str2, bundle.get(str2), bundle2, list, z, zW0);
                if (iO == 17) {
                    Z(bundle2, iO, str2, Boolean.FALSE);
                } else if (iO != 0 && !"_ev".equals(str2)) {
                    Z(bundle2, iO, iO == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (O0(str2) && (i5 = i5 + 1) > i4) {
                    zzj().f3793i.c(ij6.k(i4, "Event can't contain more than ", " params"), ldcVar.c(str), ldcVar.a(bundle));
                    D0(5, bundle2);
                    bundle2.remove(str2);
                }
            }
            hhcVar = this;
        }
        return bundle2;
    }

    public final SecureRandom U0() {
        I();
        if (this.d == null) {
            this.d = new SecureRandom();
        }
        return this.d;
    }

    public final zzbl V(String str, Bundle bundle, String str2, long j2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (N(str) != 0) {
            zzj().g.b("Invalid conditional property event name", ((oec) this.b).m.g(str));
            gx8.c();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleT = T(str, bundle2, CollectionUtils.listOf("_o"), true);
        if (z) {
            bundleT = S(bundleT);
        }
        Preconditions.checkNotNull(bundleT);
        return new zzbl(str, new zzbg(bundleT), str2, j2);
    }

    public final Object W(int i2, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return X(i2, String.valueOf(obj), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleS = S((Bundle) parcelable);
                if (!bundleS.isEmpty()) {
                    arrayList.add(bundleS);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void Y(q53 q53Var, int i2) {
        oec oecVar = (oec) this.b;
        Bundle bundle = (Bundle) q53Var.e;
        int i3 = 0;
        for (String str : new TreeSet(bundle.keySet())) {
            if (O0(str) && (i3 = i3 + 1) > i2) {
                zzj().f3793i.c(ij6.k(i2, "Event can't contain more than ", " params"), oecVar.m.c((String) q53Var.c), oecVar.m.a(bundle));
                D0(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void a0(Bundle bundle, long j2) {
        long j3 = bundle.getLong("_et");
        if (j3 != 0) {
            zzj().j.b("Params already contained engagement", Long.valueOf(j3));
        }
        bundle.putLong("_et", j2 + j3);
    }

    public final void b0(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                H().j0(str, bundle2.get(str), bundle);
            }
        }
    }

    public final void c0(zzdq zzdqVar, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i2);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning int value to wrapper", e);
        }
    }

    public final void d0(zzdq zzdqVar, long j2) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j2);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning long value to wrapper", e);
        }
    }

    public final void e0(zzdq zzdqVar, Bundle bundle) {
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning bundle value to wrapper", e);
        }
    }

    public final void f0(zzdq zzdqVar, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning bundle list to wrapper", e);
        }
    }

    public final void g0(zzdq zzdqVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning boolean value to wrapper", e);
        }
    }

    public final void h0(zzdq zzdqVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning byte array to wrapper", e);
        }
    }

    public final void i0(String str, zzdq zzdqVar) {
        try {
            zzdqVar.zza(k5c.f("r", str));
        } catch (RemoteException e) {
            odc odcVar = ((oec) this.b).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning string value to wrapper", e);
        }
    }

    public final void j0(String str, Object obj, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            zzj().l.c("Not putting event parameter. Invalid value type. name, type", ((oec) this.b).m.f(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    public final void k0(String str, String str2, Bundle bundle, List list, boolean z) {
        int i2;
        int i3;
        int iO;
        oec oecVar = (oec) this.b;
        if (bundle == null) {
            return;
        }
        fac facVar = oecVar.g;
        ldc ldcVar = oecVar.m;
        int i4 = facVar.H().z0(231100000) ? 35 : 0;
        int i5 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                i2 = 14;
                if (z) {
                    i3 = 0;
                } else if (!I0("event param", str3)) {
                    i3 = 3;
                } else if (!x0("event param", null, null, str3)) {
                    i3 = 14;
                } else if (o0(40, "event param", str3)) {
                    i3 = 0;
                } else {
                    i3 = 3;
                }
                if (i3 != 0) {
                    i2 = i3;
                } else if (!E0("event param", str3)) {
                    i2 = 3;
                } else if (x0("event param", null, null, str3)) {
                    if (o0(40, "event param", str3)) {
                        i2 = 0;
                    } else {
                        i2 = 3;
                    }
                }
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                Z(bundle, i2, str3, i2 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (r0(bundle.get(str3))) {
                    zzj().l.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iO = 22;
                } else {
                    iO = O(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (iO != 0 && !"_ev".equals(str3)) {
                    Z(bundle, iO, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (O0(str3) && !w0(str3, w34.l)) {
                    i5++;
                    if (!z0(231100000)) {
                        zzj().f3793i.c("Item array not supported on client's version of Google Play Services (Android Only)", ldcVar.c(str), ldcVar.a(bundle));
                        D0(23, bundle);
                        bundle.remove(str3);
                    } else if (i5 > i4) {
                        zzj().f3793i.c(ij6.k(i4, "Item can't contain more than ", " item-scoped custom params"), ldcVar.c(str), ldcVar.a(bundle));
                        D0(28, bundle);
                        bundle.remove(str3);
                    }
                }
            }
        }
    }

    public final void n0(Parcelable[] parcelableArr, int i2) {
        oec oecVar = (oec) this.b;
        Preconditions.checkNotNull(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i3 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (O0(str) && !w0(str, w34.l) && (i3 = i3 + 1) > i2) {
                    zzj().f3793i.c(ij6.k(i2, "Param can't contain more than ", " item-scoped custom parameters"), oecVar.m.f(str), oecVar.m.a(bundle));
                    D0(28, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean o0(int i2, String str, String str2) {
        if (str2 == null) {
            zzj().f3793i.b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i2) {
            return true;
        }
        zzj().f3793i.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i2), str2);
        return false;
    }

    public final boolean s0(String str, double d) {
        try {
            SharedPreferences.Editor editorEdit = ((oec) this.b).a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return editorEdit.commit();
        } catch (RuntimeException e) {
            zzj().g.b("Failed to persist Deferred Deep Link. exception", e);
            return false;
        }
    }

    public final boolean t0(String str, int i2, String str2, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.codePointCount(0, strValueOf.length()) <= i2) {
            return true;
        }
        zzj().l.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
        return false;
    }

    public final boolean u0(String str, String str2) {
        oec oecVar = (oec) this.b;
        if (!TextUtils.isEmpty(str)) {
            Preconditions.checkNotNull(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(oecVar.b)) {
                zzj().f3793i.b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", odc.O(str));
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                Preconditions.checkNotNull(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                zzj().f3793i.b("Invalid admob_app_id. Analytics disabled.", odc.O(str2));
                return false;
            }
            if (TextUtils.isEmpty(oecVar.b)) {
                zzj().f3793i.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    public final boolean x0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            zzj().f3793i.b("Name is required and can't be null. Type", str);
            return false;
        }
        Preconditions.checkNotNull(str2);
        for (int i2 = 0; i2 < 3; i2++) {
            if (str2.startsWith(j[i2])) {
                zzj().f3793i.c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !w0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && w0(str2, strArr2)) {
            return true;
        }
        zzj().f3793i.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final boolean z0(int i2) {
        Boolean bool = ((oec) this.b).n().f;
        if (N0() < i2 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }
}
