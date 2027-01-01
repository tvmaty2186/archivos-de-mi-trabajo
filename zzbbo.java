package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbo {
    private static final String[] zzc = {"/aclk", "/pcs/click", "/dbm/clk"};
    private final String zza = "ad.doubleclick.net";
    private final String[] zzb = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private final zzbbj zzd;

    @Deprecated
    public zzbbo(zzbbj zzbbjVar) {
        this.zzd = zzbbjVar;
    }

    private final Uri zzf(Uri uri, String str) throws zzbbp {
        try {
            if (uri == null) {
                throw null;
            }
            int i2 = 0;
            try {
                if (uri.getHost().equals(this.zza) && uri.getPath().contains(";")) {
                    if (uri.toString().contains("dc_ms=")) {
                        throw new zzbbp("Parameter already exists: dc_ms");
                    }
                    String string = uri.toString();
                    int iIndexOf = string.indexOf(35);
                    String strSubstring = iIndexOf == -1 ? string : string.substring(0, iIndexOf);
                    String strSubstring2 = iIndexOf == -1 ? "" : string.substring(iIndexOf);
                    String[] strArrSplit = strSubstring.split(";", -1);
                    int i3 = 1;
                    if (strArrSplit.length <= 1) {
                        StringBuilder sb = new StringBuilder(strSubstring.length() + 7 + String.valueOf(str).length() + 1 + strSubstring2.length());
                        sb.append(strSubstring);
                        sb.append(";dc_ms=");
                        sb.append(str);
                        sb.append(";");
                        sb.append(strSubstring2);
                        return Uri.parse(sb.toString());
                    }
                    int i4 = 1;
                    while (true) {
                        if (i4 >= strArrSplit.length) {
                            i4 = -1;
                            break;
                        }
                        if (strArrSplit[i4].startsWith("adurl=") || strArrSplit[i4].equals("adurl")) {
                            break;
                            break;
                        }
                        i4++;
                    }
                    StringBuilder sb2 = new StringBuilder(strArrSplit[0]);
                    if (i4 != -1) {
                        while (i3 < strArrSplit.length) {
                            sb2.append(";");
                            if (i3 == i4) {
                                sb2.append("dc_ms");
                                sb2.append("=");
                                sb2.append(str);
                                sb2.append(";");
                            }
                            sb2.append(strArrSplit[i3]);
                            i3++;
                        }
                    } else {
                        while (i3 < strArrSplit.length) {
                            sb2.append(";");
                            sb2.append(strArrSplit[i3]);
                            i3++;
                        }
                        sb2.append(";");
                        sb2.append("dc_ms");
                        sb2.append("=");
                        sb2.append(str);
                        sb2.append(";");
                    }
                    sb2.append(strSubstring2);
                    return Uri.parse(sb2.toString());
                }
            } catch (NullPointerException unused) {
            }
            if (uri.getQueryParameter("ms") != null) {
                throw new zzbbp("Query parameter already exists: ms");
            }
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null && !encodedQuery.isEmpty()) {
                String[] strArrSplit2 = encodedQuery.split("&", -1);
                int i5 = 0;
                while (true) {
                    if (i5 >= strArrSplit2.length) {
                        i5 = -1;
                        break;
                    }
                    if (strArrSplit2[i5].startsWith("adurl=") || strArrSplit2[i5].equals("adurl")) {
                        break;
                        break;
                    }
                    i5++;
                }
                if (i5 == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", str).build();
                }
                StringBuilder sb3 = new StringBuilder();
                while (true) {
                    int length = strArrSplit2.length;
                    if (i2 >= length) {
                        return uri.buildUpon().encodedQuery(sb3.toString()).build();
                    }
                    if (i2 == i5) {
                        sb3.append("ms");
                        sb3.append("=");
                        sb3.append(str);
                        sb3.append("&");
                    }
                    sb3.append(strArrSplit2[i2]);
                    if (i2 < length - 1) {
                        sb3.append("&");
                    }
                    i2++;
                }
            }
            return uri.buildUpon().appendQueryParameter("ms", str).build();
        } catch (UnsupportedOperationException unused2) {
            throw new zzbbp("Provided Uri is not in a valid state");
        }
    }

    public final boolean zza(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.zzb;
            for (int i2 = 0; i2 < 3; i2++) {
                if (host.endsWith(strArr[i2])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    @Deprecated
    public final zzbbj zzb() {
        return this.zzd;
    }

    @Deprecated
    public final void zzc(MotionEvent motionEvent) {
        this.zzd.zzd(motionEvent);
    }

    @Deprecated
    public final Uri zzd(Uri uri, Context context, View view, Activity activity) throws zzbbp {
        try {
            return zzf(uri, this.zzd.zzf(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new zzbbp("Provided Uri is not in a valid state");
        }
    }

    public final boolean zze(Uri uri) {
        if (zza(uri)) {
            String[] strArr = zzc;
            for (int i2 = 0; i2 < 3; i2++) {
                if (uri.getPath().endsWith(strArr[i2])) {
                    return true;
                }
            }
        }
        return false;
    }
}
