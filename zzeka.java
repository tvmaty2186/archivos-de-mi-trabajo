package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeka implements zzfpv {
    private static final Pattern zze = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    private final String zza;
    private final zzfrj zzb;
    private final zzfrt zzc;
    private final zzcol zzd;

    public zzeka(String str, zzfrt zzfrtVar, zzfrj zzfrjVar, zzcol zzcolVar) {
        this.zza = str;
        this.zzc = zzfrtVar;
        this.zzb = zzfrjVar;
        this.zzd = zzcolVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfpv
    public final /* bridge */ /* synthetic */ Object zza(Object obj) throws Exception {
        zzefo zzefoVar;
        String strJoin;
        byte[] bArr;
        JSONObject jSONObjectZza;
        String strConcat;
        zzejz zzejzVar = (zzejz) obj;
        int iOptInt = zzejzVar.zza().optInt("http_timeout_millis", 60000);
        zzccj zzccjVarZzb = zzejzVar.zzb();
        if (zzccjVarZzb.zza() != -2) {
            if (zzccjVarZzb.zza() == 1) {
                if (zzccjVarZzb.zzb() != null) {
                    strJoin = TextUtils.join(", ", zzccjVarZzb.zzb());
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf(strJoin);
                } else {
                    strJoin = "";
                }
                zzefoVar = new zzefo(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                zzefoVar = new zzefo(1);
            }
            zzfrt zzfrtVar = this.zzc;
            zzfrj zzfrjVar = this.zzb;
            zzfrjVar.zzj(zzefoVar);
            zzfrjVar.zzd(false);
            zzfrtVar.zza(zzfrjVar);
            throw zzefoVar;
        }
        HashMap map = new HashMap();
        if (zzejzVar.zzb().zzg()) {
            String str = this.zza;
            if (!TextUtils.isEmpty(str)) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbI)).booleanValue()) {
                    if (TextUtils.isEmpty(str)) {
                        strConcat = "";
                    } else {
                        Matcher matcher = zze.matcher(str);
                        strConcat = "";
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                Locale locale = Locale.ROOT;
                                if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(strConcat)) {
                                        strConcat = strConcat.concat("; ");
                                    }
                                    strConcat = strConcat.concat(strGroup);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strConcat)) {
                        map.put("Cookie", strConcat);
                    }
                } else {
                    map.put("Cookie", str);
                }
            }
        }
        if (zzejzVar.zzb().zzf() && (jSONObjectZza = zzejzVar.zza()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObjectZza.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                com.google.android.gms.ads.internal.util.zze.zza("DSID signal does not exist.");
            }
        }
        if (((Boolean) zzbld.zza.zze()).booleanValue()) {
            zzcol zzcolVar = this.zzd;
            zzcolVar.zza();
            String strZzb = zzcolVar.zzb();
            if (!TextUtils.isEmpty(strZzb)) {
                map.put((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkw), strZzb);
            }
        }
        byte[] byteArray = new byte[0];
        if (TextUtils.isEmpty(zzejzVar.zzb().zzd())) {
            bArr = byteArray;
        } else {
            byte[] bytes = zzejzVar.zzb().zzd().getBytes(StandardCharsets.UTF_8);
            if (zzejzVar.zzb().zzm()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bytes);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    com.google.android.gms.ads.internal.util.zze.zzb("gzip compression failed, sending uncompressed.", e);
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "PrepareRequestFunction.apply");
                    byteArray = null;
                }
                if (byteArray != null) {
                    map.put(HttpHeaders.CONTENT_ENCODING, "gzip");
                    bArr = byteArray;
                }
            }
            bArr = bytes;
        }
        String strZzl = !TextUtils.isEmpty(zzejzVar.zzb().zzl()) ? zzejzVar.zzb().zzl() : "";
        zzfrt zzfrtVar2 = this.zzc;
        zzfrj zzfrjVar2 = this.zzb;
        zzfrjVar2.zzd(true);
        zzfrtVar2.zza(zzfrjVar2);
        return new zzejv(zzejzVar.zzb().zze(), iOptInt, map, bArr, strZzl, zzejzVar.zzb().zzf());
    }
}
