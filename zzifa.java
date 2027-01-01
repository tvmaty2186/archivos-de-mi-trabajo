package com.google.android.gms.internal.ads;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.v10;
import defpackage.zg0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzifa implements Closeable {
    private final Reader zzb;
    private long zzi;
    private int zzj;
    private int[] zzk;
    private String[] zzm;
    private int[] zzn;
    private zziej zzc = zziej.LEGACY_STRICT;
    private final char[] zzd = new char[1024];
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = 0;
    int zza = 0;
    private int zzl = 1;

    static {
        zziel.zza = new zziez();
    }

    public zzifa(Reader reader) {
        int[] iArr = new int[32];
        this.zzk = iArr;
        iArr[0] = 6;
        this.zzm = new String[32];
        this.zzn = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.zzb = reader;
    }

    private final boolean zzn(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        zzt();
        return false;
    }

    private final String zzo(char c) throws IOException {
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.zze;
            int i4 = this.zzf;
            int i5 = i3;
            while (true) {
                cArr = this.zzd;
                if (i3 < i4) {
                    int i6 = i3 + 1;
                    char c2 = cArr[i3];
                    zziej zziejVar = this.zzc;
                    zziej zziejVar2 = zziej.STRICT;
                    if (zziejVar == zziejVar2 && c2 < ' ') {
                        throw zzv("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                    }
                    if (c2 == c) {
                        int i7 = (i6 - i5) - 1;
                        this.zze = i6;
                        if (sb == null) {
                            return new String(cArr, i5, i7);
                        }
                        sb.append(cArr, i5, i7);
                        return sb.toString();
                    }
                    char c3 = '\n';
                    if (c2 == '\\') {
                        int i8 = i6 - i5;
                        int i9 = i8 - 1;
                        this.zze = i6;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i8 + i8, 16));
                        }
                        sb.append(cArr, i5, i9);
                        if (this.zze == this.zzf && !zzr(1)) {
                            throw zzv("Unterminated escape sequence");
                        }
                        int i10 = this.zze;
                        int i11 = i10 + 1;
                        this.zze = i11;
                        char c4 = cArr[i10];
                        if (c4 != '\n') {
                            if (c4 == '\"') {
                                c3 = c4;
                            } else {
                                if (c4 != '\'') {
                                    if (c4 != '/' && c4 != '\\') {
                                        if (c4 == 'b') {
                                            c3 = '\b';
                                        } else if (c4 == 'f') {
                                            c3 = '\f';
                                        } else if (c4 != 'n') {
                                            if (c4 == 'r') {
                                                c3 = '\r';
                                            } else if (c4 == 't') {
                                                c3 = '\t';
                                            } else {
                                                if (c4 != 'u') {
                                                    throw zzv("Invalid escape sequence");
                                                }
                                                if (i10 + 5 > this.zzf && !zzr(4)) {
                                                    throw zzv("Unterminated escape sequence");
                                                }
                                                int i12 = this.zze;
                                                int i13 = i12 + 4;
                                                int i14 = 0;
                                                while (i12 < i13) {
                                                    int i15 = i14 << 4;
                                                    char c5 = cArr[i12];
                                                    if (c5 >= '0' && c5 <= '9') {
                                                        i2 = c5 - '0';
                                                    } else if (c5 >= 'a' && c5 <= 'f') {
                                                        i2 = c5 - 'W';
                                                    } else {
                                                        if (c5 < 'A' || c5 > 'F') {
                                                            throw zzv("Malformed Unicode escape \\u".concat(new String(cArr, this.zze, 4)));
                                                        }
                                                        i2 = c5 - '7';
                                                    }
                                                    i14 = i2 + i15;
                                                    i12++;
                                                }
                                                this.zze += 4;
                                                c3 = (char) i14;
                                            }
                                        }
                                    }
                                }
                                c3 = c4;
                            }
                            sb.append(c3);
                            i5 = this.zze;
                            i4 = this.zzf;
                            i3 = i5;
                        } else {
                            if (this.zzc == zziejVar2) {
                                throw zzv("Cannot escape a newline character in strict mode");
                            }
                            this.zzg++;
                            this.zzh = i11;
                        }
                        if (this.zzc == zziejVar2) {
                            throw zzv("Invalid escaped character \"'\" in strict mode");
                        }
                        c3 = c4;
                        sb.append(c3);
                        i5 = this.zze;
                        i4 = this.zzf;
                        i3 = i5;
                    } else {
                        if (c2 == '\n') {
                            this.zzg++;
                            this.zzh = i6;
                        }
                        i3 = i6;
                    }
                }
            }
            int i16 = i3 - i5;
            if (sb == null) {
                sb = new StringBuilder(Math.max(i16 + i16, 16));
            }
            sb.append(cArr, i5, i16);
            this.zze = i3;
        } while (zzr(1));
        throw zzv("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    private final String zzp() throws IOException {
        String string;
        int i2 = 0;
        StringBuilder sb = null;
        while (true) {
            int i3 = 0;
            while (true) {
                int i4 = this.zze + i3;
                if (i4 < this.zzf) {
                    char c = this.zzd[i4];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        zzt();
                    }
                    i2 = i3;
                } else if (i3 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i3, 16));
                    }
                    sb.append(this.zzd, this.zze, i3);
                    this.zze += i3;
                    if (!zzr(1)) {
                    }
                } else if (!zzr(i3 + 1)) {
                    i2 = i3;
                }
                char[] cArr = this.zzd;
                if (sb == null) {
                    string = new String(cArr, this.zze, i2);
                } else {
                    sb.append(cArr, this.zze, i2);
                    string = sb.toString();
                }
                this.zze += i2;
                return string;
            }
        }
    }

    private final void zzq(int i2) throws zzifd {
        int i3 = this.zzl;
        if (i3 - 1 >= 1280) {
            String strZzl = zzl();
            throw new zzifd(dv9.l(new StringBuilder(strZzl.length() + 26), "Nesting limit 1280 reached", strZzl));
        }
        int[] iArr = this.zzk;
        if (i3 == iArr.length) {
            int i4 = i3 + i3;
            this.zzk = Arrays.copyOf(iArr, i4);
            this.zzn = Arrays.copyOf(this.zzn, i4);
            this.zzm = (String[]) Arrays.copyOf(this.zzm, i4);
        }
        int[] iArr2 = this.zzk;
        int i5 = this.zzl;
        this.zzl = i5 + 1;
        iArr2[i5] = i2;
    }

    private final boolean zzr(int i2) throws IOException {
        int i3;
        int i4 = this.zzh;
        int i5 = this.zze;
        this.zzh = i4 - i5;
        char[] cArr = this.zzd;
        int i6 = this.zzf;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.zzf = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.zzf = 0;
        }
        this.zze = 0;
        do {
            Reader reader = this.zzb;
            int i8 = this.zzf;
            int i9 = reader.read(cArr, i8, 1024 - i8);
            if (i9 == -1) {
                return false;
            }
            i3 = this.zzf + i9;
            this.zzf = i3;
            if (this.zzg == 0 && this.zzh == 0 && i3 > 0 && cArr[0] == 65279) {
                this.zze++;
                this.zzh = 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    private final int zzs(boolean z) throws IOException {
        int i2 = this.zze;
        int i3 = this.zzf;
        while (true) {
            if (i2 == i3) {
                this.zze = i2;
                if (!zzr(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(zzl()));
                    }
                    return -1;
                }
                i2 = this.zze;
                i3 = this.zzf;
            }
            char[] cArr = this.zzd;
            int i4 = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i4;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.zze = i4;
                    if (i4 == i3) {
                        this.zze = i2;
                        boolean zZzr = zzr(2);
                        this.zze++;
                        if (!zZzr) {
                            return 47;
                        }
                    }
                    zzt();
                    int i5 = this.zze;
                    char c2 = cArr[i5];
                    if (c2 == '*') {
                        this.zze = i5 + 1;
                        while (true) {
                            if (this.zze + 2 > this.zzf && !zzr(2)) {
                                throw zzv("Unterminated comment");
                            }
                            int i6 = this.zze;
                            if (cArr[i6] != '\n') {
                                int i7 = 0;
                                while (true) {
                                    int i8 = this.zze;
                                    if (i7 >= 2) {
                                        i2 = i8 + 2;
                                        i3 = this.zzf;
                                        break;
                                    }
                                    if (cArr[i8 + i7] != "*/".charAt(i7)) {
                                        break;
                                    }
                                    i7++;
                                }
                            } else {
                                this.zzg++;
                                this.zzh = i6 + 1;
                            }
                            this.zze++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.zze = i5 + 1;
                        zzu();
                        i2 = this.zze;
                        i3 = this.zzf;
                    }
                } else {
                    if (c != '#') {
                        this.zze = i4;
                        return c;
                    }
                    this.zze = i4;
                    zzt();
                    zzu();
                    i2 = this.zze;
                    i3 = this.zzf;
                }
            }
            i2 = i4;
        }
    }

    private final void zzt() throws zzifd {
        if (this.zzc != zziej.LENIENT) {
            throw zzv("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private final void zzu() throws IOException {
        char c;
        do {
            if (this.zze >= this.zzf && !zzr(1)) {
                return;
            }
            char[] cArr = this.zzd;
            int i2 = this.zze;
            int i3 = i2 + 1;
            this.zze = i3;
            c = cArr[i2];
            if (c == '\n') {
                this.zzg++;
                this.zzh = i3;
                return;
            }
        } while (c != '\r');
    }

    private final zzifd zzv(String str) throws zzifd {
        String strZzl = zzl();
        throw new zzifd(ij6.q(new StringBuilder(str.length() + strZzl.length() + 79), str, strZzl, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    private final IllegalStateException zzw(String str) throws IOException {
        int iZzm = zzm();
        String strZza = zzifb.zza(zzm());
        String strZzl = zzl();
        int iD = js1.d(str.length() + 18, strZzl.length(), strZza);
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzm == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(strConcat.length() + iD + 5);
        dv9.x(sb, "Expected ", str, " but was ", strZza);
        return new IllegalStateException(ij6.q(sb, strZzl, "\nSee ", strConcat));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza = 0;
        this.zzk[0] = 8;
        this.zzl = 1;
        this.zzb.close();
    }

    public final String toString() {
        return "zzifa".concat(zzl());
    }

    public final void zza(zziej zziejVar) {
        Objects.requireNonNull(zziejVar);
        this.zzc = zziejVar;
    }

    public final void zzb() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 3) {
            throw zzw("BEGIN_ARRAY");
        }
        zzq(1);
        this.zzn[this.zzl - 1] = 0;
        this.zza = 0;
    }

    public final void zzc() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 4) {
            throw zzw("END_ARRAY");
        }
        int i2 = this.zzl;
        this.zzl = i2 - 1;
        int[] iArr = this.zzn;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.zza = 0;
    }

    public final void zzd() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 1) {
            throw zzw("BEGIN_OBJECT");
        }
        zzq(3);
        this.zza = 0;
    }

    public final void zze() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 2) {
            throw zzw("END_OBJECT");
        }
        int i2 = this.zzl;
        int i3 = i2 - 1;
        this.zzl = i3;
        this.zzm[i3] = null;
        int[] iArr = this.zzn;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.zza = 0;
    }

    public final boolean zzf() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        return (iZzg == 2 || iZzg == 4 || iZzg == 17) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0191  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ba A[PHI: r1 r11
      0x01ba: PHI (r1v43 int) = (r1v42 int), (r1v58 int) binds: [B:113:0x01a0, B:121:0x01b6] A[DONT_GENERATE, DONT_INLINE]
      0x01ba: PHI (r11v10 int) = (r11v9 int), (r11v11 int) binds: [B:113:0x01a0, B:121:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x023e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0240  */
    /* JADX WARN: Code duplicated, block: B:172:0x0246 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0248  */
    /* JADX WARN: Code duplicated, block: B:175:0x024d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x0266 A[DONT_INVERT, PHI: r6 r7
      0x0266: PHI (r6v19 char) = (r6v9 char), (r6v20 char) binds: [B:168:0x023c, B:174:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x0266: PHI (r7v23 char) = (r7v22 char), (r7v24 char) binds: [B:168:0x023c, B:174:0x024a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0268  */
    /* JADX WARN: Code duplicated, block: B:198:0x0285  */
    /* JADX WARN: Code duplicated, block: B:200:0x0289  */
    /* JADX WARN: Code duplicated, block: B:203:0x028e  */
    /* JADX WARN: Code duplicated, block: B:208:0x029b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x029c  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x0317  */
    /* JADX WARN: Code duplicated, block: B:250:0x031b  */
    /* JADX WARN: Code duplicated, block: B:252:0x032d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0330  */
    /* JADX WARN: Code duplicated, block: B:255:0x0335 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x0338  */
    /* JADX WARN: Code duplicated, block: B:259:0x033d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0345  */
    /* JADX WARN: Code duplicated, block: B:270:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0252, code lost:
    
        if (r3 == false) goto L182;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzg() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzifa.zzg():int");
    }

    public final String zzh() throws IOException {
        String strZzo;
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 14) {
            strZzo = zzp();
        } else if (iZzg == 12) {
            strZzo = zzo('\'');
        } else {
            if (iZzg != 13) {
                throw zzw("a name");
            }
            strZzo = zzo('\"');
        }
        this.zza = 0;
        this.zzm[this.zzl - 1] = strZzo;
        return strZzo;
    }

    public final String zzi() throws IOException {
        String string;
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 10) {
            string = zzp();
        } else if (iZzg == 8) {
            string = zzo('\'');
        } else if (iZzg == 9) {
            string = zzo('\"');
        } else if (iZzg == 11) {
            string = null;
        } else if (iZzg == 15) {
            string = Long.toString(this.zzi);
        } else {
            if (iZzg != 16) {
                throw zzw("a string");
            }
            String str = new String(this.zzd, this.zze, this.zzj);
            this.zze += this.zzj;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i2 = this.zzl - 1;
        iArr[i2] = iArr[i2] + 1;
        return string;
    }

    public final boolean zzj() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg == 5) {
            this.zza = 0;
            int[] iArr = this.zzn;
            int i2 = this.zzl - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iZzg != 6) {
            throw zzw("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzn;
        int i3 = this.zzl - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public final void zzk() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        if (iZzg != 7) {
            throw zzw("null");
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i2 = this.zzl - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final String zzl() {
        int i2 = this.zzg + 1;
        int i3 = this.zze - this.zzh;
        StringBuilder sb = new StringBuilder("$");
        for (int i4 = 0; i4 < this.zzl; i4++) {
            int i5 = this.zzk[i4];
            switch (i5) {
                case 1:
                case 2:
                    int i6 = this.zzn[i4];
                    sb.append('[');
                    sb.append(i6);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.zzm[i4];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    zg0.o(jl5.j(new StringBuilder(String.valueOf(i5).length() + 21), "Unknown scope value: ", i5));
                    return null;
            }
        }
        int i7 = i3 + 1;
        String string = sb.toString();
        int length = String.valueOf(i2).length();
        int length2 = String.valueOf(i7).length();
        StringBuilder sb2 = new StringBuilder(string.length() + length2 + length + 17 + 6);
        v10.p(i2, i7, " at line ", " column ", sb2);
        return dv9.l(sb2, " path ", string);
    }

    public final int zzm() throws IOException {
        int iZzg = this.zza;
        if (iZzg == 0) {
            iZzg = zzg();
        }
        switch (iZzg) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }
}
