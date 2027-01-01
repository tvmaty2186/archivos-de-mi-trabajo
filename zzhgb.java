package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ho3;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgb implements zzhgp {
    private static final Charset zza = Charset.forName(C.UTF8_NAME);
    private final InputStream zzb;

    private zzhgb(InputStream inputStream) {
        this.zzb = inputStream;
    }

    public static zzhgb zza(String str) {
        return new zzhgb(new ByteArrayInputStream(str.getBytes(zza)));
    }

    private static int zzc(zziee zzieeVar) throws IOException {
        if (!(zzieeVar instanceof zziei)) {
            ho3.h("invalid key id: not a JSON primitive");
            return 0;
        }
        if (!zzieeVar.zzg().zzc()) {
            ho3.h("invalid key id: not a JSON number");
            return 0;
        }
        try {
            long jZzc = zzhoi.zzc(zzieeVar.zzg().zzh());
            if (jZzc <= 4294967295L && jZzc >= -2147483648L) {
                return (int) jZzc;
            }
            ho3.h("invalid key id");
            return 0;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01ee A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x012e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:71:0x0150 A[Catch: all -> 0x0033, UnsupportedOperationException -> 0x0036, IllegalStateException -> 0x0039, zzieh -> 0x003c, TryCatch #1 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:15:0x003f, B:17:0x0056, B:19:0x005e, B:21:0x0068, B:23:0x0072, B:25:0x007e, B:27:0x0084, B:29:0x0092, B:31:0x0098, B:33:0x009e, B:35:0x00a4, B:37:0x00ac, B:53:0x00f7, B:69:0x0143, B:71:0x0150, B:73:0x0156, B:75:0x015c, B:89:0x01be, B:90:0x01dc, B:91:0x01e5, B:92:0x01e6, B:93:0x01ed, B:94:0x01ee, B:95:0x01f7, B:96:0x01f8, B:97:0x0201, B:98:0x0202, B:99:0x0209, B:100:0x020a, B:101:0x0211, B:102:0x0212, B:105:0x021e, B:106:0x0225, B:107:0x0226, B:108:0x022d, B:109:0x022e, B:110:0x0235, B:111:0x0236, B:112:0x023b), top: B:115:0x0014 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzhgp
    public final zzhvp zzb() throws IOException {
        int i2;
        String strZzd;
        int i3;
        zzieg zziegVarZze;
        String str = NotificationCompat.CATEGORY_STATUS;
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.zzb;
                int i4 = zzhhk.zza;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i5 = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (i5 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i5);
                    inputStream = inputStream2;
                }
                zzieg zziegVarZze2 = zzhoi.zzb(new String(byteArrayOutputStream.toByteArray(), zza)).zze();
                if (!zziegVarZze2.zzc(TJKeyValueStorageKt.KEY)) {
                    throw new zzieh("invalid keyset: no key");
                }
                zziee zzieeVarZzh = zziegVarZze2.zzh(TJKeyValueStorageKt.KEY);
                if (!(zzieeVarZzh instanceof zzied)) {
                    throw new zzieh("invalid keyset: key must be an array");
                }
                zzied zziedVarZzf = zzieeVarZzh.zzf();
                if (zziedVarZzf.zzb() == 0) {
                    throw new zzieh("invalid keyset: key is empty");
                }
                zzhvm zzhvmVarZzg = zzhvp.zzg();
                if (zziegVarZze2.zzc("primaryKeyId")) {
                    zzhvmVarZzg.zza(zzc(zziegVarZze2.zzh("primaryKeyId")));
                }
                int i6 = 0;
                while (i6 < zziedVarZzf.zzb()) {
                    zzieg zziegVarZze3 = zziedVarZzf.zzc(i6).zze();
                    if (!zziegVarZze3.zzc(str2) || !zziegVarZze3.zzc(str) || !zziegVarZze3.zzc("keyId") || !zziegVarZze3.zzc("outputPrefixType")) {
                        throw new zzieh("invalid key");
                    }
                    zziee zzieeVarZzh2 = zziegVarZze3.zzh(str2);
                    if (!(zzieeVarZzh2 instanceof zzieg)) {
                        throw new zzieh("invalid key: keyData must be an object");
                    }
                    zzhvn zzhvnVarZzc = zzhvo.zzc();
                    String strZzd2 = zziegVarZze3.zzh(str).zzd();
                    String str3 = str;
                    int iHashCode = strZzd2.hashCode();
                    String str4 = str2;
                    if (iHashCode == -891611359) {
                        if (!strZzd2.equals("ENABLED")) {
                            throw new zzieh("unknown status: ".concat(strZzd2));
                        }
                        i2 = 3;
                        zzhvnVarZzc.zzd(i2);
                        zzhvnVarZzc.zzc(zzc(zziegVarZze3.zzh("keyId")));
                        strZzd = zziegVarZze3.zzh("outputPrefixType").zzd();
                        int i7 = 6;
                        switch (strZzd.hashCode()) {
                            case -2053249079:
                                if (strZzd.equals("LEGACY")) {
                                    i3 = 4;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strZzd.equals("RAW")) {
                                    i3 = 5;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strZzd.equals("TINK")) {
                                    i3 = 3;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strZzd.equals("CRUNCHY")) {
                                    i3 = 6;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                        }
                        throw new zzieh("unknown output prefix type: ".concat(strZzd));
                    }
                    if (iHashCode == 478389753) {
                        if (!strZzd2.equals("DESTROYED")) {
                            throw new zzieh("unknown status: ".concat(strZzd2));
                        }
                        i2 = 5;
                        zzhvnVarZzc.zzd(i2);
                        zzhvnVarZzc.zzc(zzc(zziegVarZze3.zzh("keyId")));
                        strZzd = zziegVarZze3.zzh("outputPrefixType").zzd();
                        int i8 = 6;
                        switch (strZzd.hashCode()) {
                            case -2053249079:
                                if (strZzd.equals("LEGACY")) {
                                    i3 = 4;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strZzd.equals("RAW")) {
                                    i3 = 5;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strZzd.equals("TINK")) {
                                    i3 = 3;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strZzd.equals("CRUNCHY")) {
                                    i3 = 6;
                                    zzhvnVarZzc.zze(i3);
                                    zziegVarZze = zzieeVarZzh2.zze();
                                    if (zziegVarZze.zzc("typeUrl")) {
                                    }
                                    throw new zzieh("invalid keyData");
                                }
                                break;
                        }
                        throw new zzieh("unknown output prefix type: ".concat(strZzd));
                    }
                    if (iHashCode != 1053567612 || !strZzd2.equals("DISABLED")) {
                        throw new zzieh("unknown status: ".concat(strZzd2));
                    }
                    i2 = 4;
                    zzhvnVarZzc.zzd(i2);
                    zzhvnVarZzc.zzc(zzc(zziegVarZze3.zzh("keyId")));
                    strZzd = zziegVarZze3.zzh("outputPrefixType").zzd();
                    int i9 = 6;
                    switch (strZzd.hashCode()) {
                        case -2053249079:
                            if (strZzd.equals("LEGACY")) {
                                i3 = 4;
                                zzhvnVarZzc.zze(i3);
                                zziegVarZze = zzieeVarZzh2.zze();
                                if (zziegVarZze.zzc("typeUrl") || !zziegVarZze.zzc("value") || !zziegVarZze.zzc("keyMaterialType")) {
                                    throw new zzieh("invalid keyData");
                                }
                                byte[] bArrZza = zzici.zza(zziegVarZze.zzh("value").zzd(), 2);
                                zzhvf zzhvfVarZzc = zzhvg.zzc();
                                zzhvfVarZzc.zza(zziegVarZze.zzh("typeUrl").zzd());
                                zzifx zzifxVar = zzifx.zza;
                                zzhvfVarZzc.zzb(zzifx.zzt(bArrZza, 0, bArrZza.length));
                                String strZzd3 = zziegVarZze.zzh("keyMaterialType").zzd();
                                switch (strZzd3.hashCode()) {
                                    case -1881281466:
                                        if (!strZzd3.equals("REMOTE")) {
                                            throw new zzieh("unknown key material type: ".concat(strZzd3));
                                        }
                                        break;
                                        break;
                                    case -1609477353:
                                        if (!strZzd3.equals("SYMMETRIC")) {
                                            throw new zzieh("unknown key material type: ".concat(strZzd3));
                                        }
                                        i9 = 3;
                                        break;
                                        break;
                                    case 249237018:
                                        if (!strZzd3.equals("ASYMMETRIC_PRIVATE")) {
                                            throw new zzieh("unknown key material type: ".concat(strZzd3));
                                        }
                                        i9 = 4;
                                        break;
                                        break;
                                    case 1534613202:
                                        if (!strZzd3.equals("ASYMMETRIC_PUBLIC")) {
                                            throw new zzieh("unknown key material type: ".concat(strZzd3));
                                        }
                                        i9 = 5;
                                        break;
                                        break;
                                    default:
                                        throw new zzieh("unknown key material type: ".concat(strZzd3));
                                }
                                zzhvfVarZzc.zzc(i9);
                                zzhvnVarZzc.zza((zzhvg) zzhvfVarZzc.zzbu());
                                zzhvmVarZzg.zzb((zzhvo) zzhvnVarZzc.zzbu());
                                i6++;
                                str = str3;
                                str2 = str4;
                            }
                            break;
                        case 80904:
                            if (strZzd.equals("RAW")) {
                                i3 = 5;
                                zzhvnVarZzc.zze(i3);
                                zziegVarZze = zzieeVarZzh2.zze();
                                if (zziegVarZze.zzc("typeUrl")) {
                                }
                                throw new zzieh("invalid keyData");
                            }
                            break;
                        case 2575090:
                            if (strZzd.equals("TINK")) {
                                i3 = 3;
                                zzhvnVarZzc.zze(i3);
                                zziegVarZze = zzieeVarZzh2.zze();
                                if (zziegVarZze.zzc("typeUrl")) {
                                }
                                throw new zzieh("invalid keyData");
                            }
                            break;
                        case 1761684556:
                            if (strZzd.equals("CRUNCHY")) {
                                i3 = 6;
                                zzhvnVarZzc.zze(i3);
                                zziegVarZze = zzieeVarZzh2.zze();
                                if (zziegVarZze.zzc("typeUrl")) {
                                }
                                throw new zzieh("invalid keyData");
                            }
                            break;
                    }
                    throw new zzieh("unknown output prefix type: ".concat(strZzd));
                }
                zzhvp zzhvpVar = (zzhvp) zzhvmVarZzg.zzbu();
                this.zzb.close();
                return zzhvpVar;
            } catch (Throwable th) {
                this.zzb.close();
                throw th;
            }
        } catch (zzieh e) {
            e = e;
            throw new IOException(e);
        } catch (IllegalStateException e2) {
            e = e2;
            throw new IOException(e);
        } catch (UnsupportedOperationException e3) {
            e = e3;
            throw new IOException(e);
        }
    }
}
