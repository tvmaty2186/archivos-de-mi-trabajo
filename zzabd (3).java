package com.google.ads.interactivemedia.v3.internal;

import com.tapjoy.TJAdUnitConstants;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.v10;
import defpackage.zg0;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zzabd implements Closeable, Flushable {
    private static final Pattern zza = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] zzb = new String[128];
    private static final String[] zzc;
    private final Writer zzd;
    private int[] zze = new int[32];
    private int zzf = 0;
    private zzur zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private zzvm zzk;
    private boolean zzl;
    private String zzm;
    private boolean zzn;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            zzb[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = zzb;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        zzc = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public zzabd(Writer writer) {
        zzw(6);
        this.zzk = zzvm.LEGACY_STRICT;
        this.zzn = true;
        Objects.requireNonNull(writer, "out == null");
        this.zzd = writer;
        zzn(zzur.zza);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    private final void zzA(String str) throws IOException {
        String str2;
        String[] strArr = this.zzl ? zzc : zzb;
        Writer writer = this.zzd;
        writer.write(34);
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i3 < i2) {
                        writer.write(str, i3, i2 - i3);
                    }
                    writer.write(str2);
                    i3 = i4;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i2) {
                    writer.write(str, i3, i2 - i3);
                }
                writer.write(str2);
                i3 = i4;
            }
            i2 = i4;
        }
        if (i3 < length) {
            writer.write(str, i3, length - i3);
        }
        writer.write(34);
    }

    private final void zzB() throws IOException {
        if (this.zzj) {
            return;
        }
        Writer writer = this.zzd;
        writer.write(this.zzg.zza());
        int i2 = this.zzf;
        for (int i3 = 1; i3 < i2; i3++) {
            writer.write(this.zzg.zzb());
        }
    }

    private final void zzC() throws IOException {
        int iZzx = zzx();
        if (iZzx == 1) {
            zzy(2);
            zzB();
            return;
        }
        if (iZzx == 2) {
            this.zzd.append((CharSequence) this.zzi);
            zzB();
            return;
        }
        if (iZzx == 4) {
            this.zzd.append((CharSequence) this.zzh);
            zzy(5);
            return;
        }
        if (iZzx != 6) {
            if (iZzx != 7) {
                j2b.h("Nesting problem.");
                return;
            } else if (this.zzk != zzvm.LENIENT) {
                j2b.h("JSON must have only one top-level value.");
                return;
            }
        }
        zzy(7);
    }

    private final zzabd zza(int i2, char c) throws IOException {
        zzC();
        zzw(i2);
        this.zzd.write(c);
        return this;
    }

    private final zzabd zzv(int i2, int i3, char c) throws IOException {
        int iZzx = zzx();
        if (iZzx != i3 && iZzx != i2) {
            j2b.h("Nesting problem.");
            return null;
        }
        String str = this.zzm;
        if (str != null) {
            j2b.h("Dangling name: ".concat(str));
            return null;
        }
        this.zzf--;
        if (iZzx == i3) {
            zzB();
        }
        this.zzd.write(c);
        return this;
    }

    private final void zzw(int i2) {
        int i3 = this.zzf;
        int[] iArr = this.zze;
        if (i3 == iArr.length) {
            this.zze = Arrays.copyOf(iArr, i3 + i3);
        }
        int[] iArr2 = this.zze;
        int i4 = this.zzf;
        this.zzf = i4 + 1;
        iArr2[i4] = i2;
    }

    private final int zzx() {
        int i2 = this.zzf;
        if (i2 != 0) {
            return this.zze[i2 - 1];
        }
        j2b.h("JsonWriter is closed.");
        return 0;
    }

    private final void zzy(int i2) {
        this.zze[this.zzf - 1] = i2;
    }

    private final void zzz() throws IOException {
        if (this.zzm != null) {
            int iZzx = zzx();
            if (iZzx == 5) {
                this.zzd.write(this.zzi);
            } else if (iZzx != 3) {
                j2b.h("Nesting problem.");
                return;
            }
            zzB();
            zzy(4);
            zzA(this.zzm);
            this.zzm = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.zzd.close();
        int i2 = this.zzf;
        if (i2 > 1 || (i2 == 1 && this.zze[0] != 7)) {
            ho3.h("Incomplete document");
        } else {
            this.zzf = 0;
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.zzf != 0) {
            this.zzd.flush();
        } else {
            j2b.h("JsonWriter is closed.");
        }
    }

    public zzabd zzb() throws IOException {
        zzz();
        zza(1, '[');
        return this;
    }

    public zzabd zzc() throws IOException {
        zzv(1, 2, ']');
        return this;
    }

    public zzabd zzd() throws IOException {
        zzz();
        zza(3, '{');
        return this;
    }

    public zzabd zze() throws IOException {
        zzv(3, 5, '}');
        return this;
    }

    public zzabd zzf(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.zzm != null) {
            j2b.h("Already wrote a name, expecting a value.");
            return null;
        }
        int iZzx = zzx();
        if (iZzx == 3 || iZzx == 5) {
            this.zzm = str;
            return this;
        }
        j2b.h("Please begin an object before writing a name.");
        return null;
    }

    public zzabd zzg(String str) throws IOException {
        if (str == null) {
            zzm();
            return this;
        }
        zzz();
        zzC();
        zzA(str);
        return this;
    }

    public zzabd zzh(boolean z) throws IOException {
        zzz();
        zzC();
        this.zzd.write(true != z ? TJAdUnitConstants.String.FALSE : "true");
        return this;
    }

    public zzabd zzi(Boolean bool) throws IOException {
        if (bool == null) {
            zzm();
            return this;
        }
        zzz();
        zzC();
        this.zzd.write(true != bool.booleanValue() ? TJAdUnitConstants.String.FALSE : "true");
        return this;
    }

    public zzabd zzj(double d) throws IOException {
        zzz();
        if (this.zzk == zzvm.LENIENT || !(Double.isNaN(d) || Double.isInfinite(d))) {
            zzC();
            this.zzd.append((CharSequence) Double.toString(d));
            return this;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 39);
        sb.append("Numeric values must be finite, but was ");
        sb.append(d);
        throw new IllegalArgumentException(sb.toString());
    }

    public zzabd zzk(long j) throws IOException {
        zzz();
        zzC();
        this.zzd.write(Long.toString(j));
        return this;
    }

    public zzabd zzl(Number number) throws IOException {
        if (number == null) {
            zzm();
            return this;
        }
        zzz();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.zzk != zzvm.LENIENT) {
                    zg0.p("Numeric values must be finite, but was ".concat(string));
                    return null;
                }
            } else if (cls != Float.class && cls != Double.class && !zza.matcher(string).matches()) {
                String strValueOf = String.valueOf(cls);
                zg0.p(v10.j(new StringBuilder(strValueOf.length() + 47 + string.length()), "String created by ", strValueOf, " is not a valid JSON number: ", string));
                return null;
            }
        }
        zzC();
        this.zzd.append((CharSequence) string);
        return this;
    }

    public zzabd zzm() throws IOException {
        if (this.zzm != null) {
            if (!this.zzn) {
                this.zzm = null;
                return this;
            }
            zzz();
        }
        zzC();
        this.zzd.write("null");
        return this;
    }

    public final void zzn(zzur zzurVar) {
        Objects.requireNonNull(zzurVar);
        this.zzg = zzurVar;
        this.zzi = ",";
        if (zzurVar.zzc()) {
            this.zzh = ": ";
            if (this.zzg.zza().isEmpty()) {
                this.zzi = ", ";
            }
        } else {
            this.zzh = ":";
        }
        boolean z = false;
        if (this.zzg.zza().isEmpty() && this.zzg.zzb().isEmpty()) {
            z = true;
        }
        this.zzj = z;
    }

    public final boolean zzo() {
        return this.zzk == zzvm.LENIENT;
    }

    public final void zzp(zzvm zzvmVar) {
        Objects.requireNonNull(zzvmVar);
        this.zzk = zzvmVar;
    }

    public final zzvm zzq() {
        return this.zzk;
    }

    public final void zzr(boolean z) {
        this.zzl = z;
    }

    public final boolean zzs() {
        return this.zzl;
    }

    public final void zzt(boolean z) {
        this.zzn = z;
    }

    public final boolean zzu() {
        return this.zzn;
    }
}
