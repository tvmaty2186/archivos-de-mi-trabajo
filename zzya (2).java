package com.google.ads.interactivemedia.v3.internal;

import defpackage.k5c;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzya extends zzvp {
    public static final zzvq zza = new zzxx();
    private final zzxz zzb;
    private final List zzc;

    public /* synthetic */ zzya(zzxz zzxzVar, int i2, int i3, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        this.zzc = arrayList;
        Objects.requireNonNull(zzxzVar);
        this.zzb = zzxzVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (zzwu.zza()) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    private final Date zza(zzabb zzabbVar) throws IOException {
        List list = this.zzc;
        String strZzg = zzabbVar.zzg();
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            return zzaal.zza(strZzg, new ParsePosition(0));
                        } catch (ParseException e) {
                            throw new zzvk(zzyt.zzd((byte) 35, strZzg, zzabbVar, "Failed parsing '", "' as Date; at path "), e);
                        }
                    }
                    DateFormat dateFormat = (DateFormat) it.next();
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strZzg);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th) {
                            dateFormat.setTimeZone(timeZone);
                            throw th;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        return this.zzb.zza(zza(zzabbVar));
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.zzc.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            String pattern = ((SimpleDateFormat) dateFormat).toPattern();
            StringBuilder sb = new StringBuilder(k5c.d(24, pattern));
            sb.append("DefaultDateTypeAdapter(");
            sb.append(pattern);
            sb.append(")");
            return sb.toString();
        }
        String simpleName = dateFormat.getClass().getSimpleName();
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 24);
        sb2.append("DefaultDateTypeAdapter(");
        sb2.append(simpleName);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            zzabdVar.zzm();
            return;
        }
        List list = this.zzc;
        DateFormat dateFormat = (DateFormat) list.get(0);
        synchronized (list) {
            str = dateFormat.format(date);
        }
        zzabdVar.zzg(str);
    }
}
