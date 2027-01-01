package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.flexbox.FlexItem;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class no6 implements ci3, n99 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3741i;
    public long j;
    public int k;
    public hl7 l;
    public int n;
    public int o;
    public int p;
    public long[][] s;
    public int t;
    public long u;
    public int v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3740h = 0;
    public final z99 f = new z99();
    public final ArrayList g = new ArrayList();
    public final hl7 d = new hl7(16);
    public final ArrayDeque e = new ArrayDeque();
    public final hl7 a = new hl7(jna.b);
    public final hl7 b = new hl7(4);
    public final hl7 c = new hl7();
    public int m = -1;
    public gi3 q = gi3.c9;
    public lo6[] r = new lo6[0];

    public no6(int i2) {
    }

    /* JADX WARN: Code duplicated, block: B:331:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0158 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException {
        int i2;
        byte b;
        char c;
        int i3;
        ArrayList arrayList;
        List listR;
        int i4;
        List listR2;
        boolean z;
        n10 n10Var;
        while (true) {
            int i5 = this.f3740h;
            ArrayDeque arrayDeque = this.e;
            hl7 hl7Var = this.c;
            int i6 = 4;
            if (i5 != 0) {
                int i7 = 2;
                if (i5 != 1) {
                    if (i5 == 2) {
                        long position = ei3Var.getPosition();
                        if (this.m == -1) {
                            int i8 = -1;
                            int i9 = -1;
                            boolean z2 = true;
                            boolean z3 = true;
                            int i10 = 0;
                            long j = Long.MAX_VALUE;
                            long j2 = Long.MAX_VALUE;
                            long j3 = Long.MAX_VALUE;
                            while (true) {
                                lo6[] lo6VarArr = this.r;
                                if (i10 >= lo6VarArr.length) {
                                    break;
                                }
                                lo6 lo6Var = lo6VarArr[i10];
                                int i11 = lo6Var.e;
                                fha fhaVar = lo6Var.b;
                                if (i11 != fhaVar.b) {
                                    long j4 = fhaVar.c[i11];
                                    long[][] jArr = this.s;
                                    int i12 = iya.a;
                                    long j5 = jArr[i10][i11];
                                    long j6 = j4 - position;
                                    boolean z4 = j6 < 0 || j6 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                    if ((!z4 && z3) || (z4 == z3 && j6 < j3)) {
                                        z3 = z4;
                                        i9 = i10;
                                        j3 = j6;
                                        j2 = j5;
                                    }
                                    if (j5 < j) {
                                        z2 = z4;
                                        i8 = i10;
                                        j = j5;
                                    }
                                }
                                i10++;
                            }
                            if (j == Long.MAX_VALUE || !z2 || j2 < j + 10485760) {
                                i8 = i9;
                            }
                            this.m = i8;
                            if (i8 == -1) {
                                return -1;
                            }
                        }
                        lo6 lo6Var2 = this.r[this.m];
                        dha dhaVar = lo6Var2.c;
                        pga pgaVar = lo6Var2.a;
                        fha fhaVar2 = lo6Var2.b;
                        int i13 = lo6Var2.e;
                        long j7 = fhaVar2.c[i13];
                        int i14 = fhaVar2.d[i13];
                        zka zkaVar = lo6Var2.d;
                        long j8 = (j7 - position) + ((long) this.n);
                        if (j8 < 0 || j8 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                            sp3Var.b = j7;
                            return 1;
                        }
                        if (pgaVar.g == 1) {
                            j8 += 8;
                            i14 -= 8;
                        }
                        ei3Var.skipFully((int) j8);
                        int i15 = pgaVar.j;
                        if (i15 == 0) {
                            if ("audio/ac4".equals(pgaVar.f.l)) {
                                if (this.o == 0) {
                                    d12.z(i14, hl7Var);
                                    dhaVar.d(7, hl7Var);
                                    this.o += 7;
                                }
                                i14 += 7;
                            } else if (zkaVar != null) {
                                zkaVar.f(ei3Var);
                            }
                            while (true) {
                                int i16 = this.o;
                                if (i16 >= i14) {
                                    break;
                                }
                                int iA = dhaVar.a(ei3Var, i14 - i16, false);
                                this.n += iA;
                                this.o += iA;
                                this.p -= iA;
                            }
                        } else {
                            hl7 hl7Var2 = this.b;
                            byte[] bArr = hl7Var2.a;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i17 = 4 - i15;
                            while (true) {
                                if (this.o >= i14) {
                                    break;
                                }
                                int i18 = this.p;
                                if (i18 == 0) {
                                    ei3Var.readFully(bArr, i17, i15);
                                    this.n += i15;
                                    hl7Var2.A(0);
                                    int iD = hl7Var2.d();
                                    if (iD < 0) {
                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                    }
                                    this.p = iD;
                                    hl7 hl7Var3 = this.a;
                                    hl7Var3.A(0);
                                    dhaVar.d(4, hl7Var3);
                                    this.o += 4;
                                    i14 += i17;
                                } else {
                                    int iA2 = dhaVar.a(ei3Var, i18, false);
                                    this.n += iA2;
                                    this.o += iA2;
                                    this.p -= iA2;
                                }
                            }
                        }
                        int i19 = i14;
                        long j9 = fhaVar2.f[i13];
                        int i20 = fhaVar2.g[i13];
                        if (zkaVar != null) {
                            zkaVar.d(dhaVar, j9, i20, i19, 0, null);
                            if (i13 + 1 == fhaVar2.b) {
                                zkaVar.b(dhaVar, null);
                            }
                        } else {
                            dhaVar.c(j9, i20, i19, 0, null);
                        }
                        lo6Var2.e++;
                        this.m = -1;
                        this.n = 0;
                        this.o = 0;
                        this.p = 0;
                        return 0;
                    }
                    if (i5 != 3) {
                        g0.e();
                        return 0;
                    }
                    z99 z99Var = this.f;
                    ArrayList arrayList2 = z99Var.a;
                    int i21 = z99Var.b;
                    if (i21 != 0) {
                        if (i21 != 1) {
                            int i22 = 8;
                            short s = 2816;
                            short s2 = 2192;
                            if (i21 == 2) {
                                long length = ei3Var.getLength();
                                int i23 = z99Var.c - 20;
                                hl7 hl7Var4 = new hl7(i23);
                                ei3Var.readFully(hl7Var4.a, 0, i23);
                                int i24 = 0;
                                while (i24 < i23 / 12) {
                                    hl7Var4.B(i7);
                                    byte[] bArr2 = hl7Var4.a;
                                    int i25 = hl7Var4.b;
                                    int i26 = i7;
                                    int i27 = i25 + 1;
                                    hl7Var4.b = i27;
                                    int i28 = bArr2[i25] & 255;
                                    hl7Var4.b = i25 + 2;
                                    short s3 = (short) (((bArr2[i27] & 255) << 8) | i28);
                                    if (s3 != s2 && s3 != s) {
                                        if (s3 != 2817) {
                                            if (s3 != 2819 && s3 != 2820) {
                                                hl7Var4.B(i22);
                                            }
                                            i24++;
                                            i7 = i26;
                                            s2 = 2192;
                                            s = 2816;
                                            i22 = 8;
                                        }
                                        arrayList2.add(new x99((length - ((long) z99Var.c)) - ((long) hl7Var4.f()), hl7Var4.f()));
                                        i24++;
                                        i7 = i26;
                                        s2 = 2192;
                                        s = 2816;
                                        i22 = 8;
                                    }
                                    arrayList2.add(new x99((length - ((long) z99Var.c)) - ((long) hl7Var4.f()), hl7Var4.f()));
                                    i24++;
                                    i7 = i26;
                                    s2 = 2192;
                                    s = 2816;
                                    i22 = 8;
                                }
                                if (arrayList2.isEmpty()) {
                                    sp3Var.b = 0L;
                                } else {
                                    z99Var.b = 3;
                                    sp3Var.b = ((x99) arrayList2.get(0)).a;
                                }
                            } else {
                                if (i21 != 3) {
                                    g0.e();
                                    return 0;
                                }
                                long position2 = ei3Var.getPosition();
                                int length2 = (int) ((ei3Var.getLength() - ei3Var.getPosition()) - ((long) z99Var.c));
                                hl7 hl7Var5 = new hl7(length2);
                                ei3Var.readFully(hl7Var5.a, 0, length2);
                                int i29 = 0;
                                while (true) {
                                    if (i29 >= arrayList2.size()) {
                                        sp3Var.b = 0L;
                                        break;
                                    }
                                    x99 x99Var = (x99) arrayList2.get(i29);
                                    hl7Var5.A((int) (x99Var.a - position2));
                                    hl7Var5.B(i6);
                                    int iF = hl7Var5.f();
                                    Charset charset = w51.c;
                                    String strO = hl7Var5.o(iF, charset);
                                    switch (strO.hashCode()) {
                                        case -1711564334:
                                            if (strO.equals("SlowMotion_Data")) {
                                                b = 0;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i3 = x99Var.b - (iF + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listR = z99.e.r(hl7Var5.o(i3, charset));
                                                for (i4 = 0; i4 < listR.size(); i4++) {
                                                    listR2 = z99.d.r((CharSequence) listR.get(i4));
                                                    if (listR2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                    } catch (NumberFormatException e) {
                                                        throw ParserException.createForMalformedContainer(null, e);
                                                    }
                                                }
                                                this.g.add(new SlowMotionData(arrayList));
                                            } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                                g0.e();
                                                return 0;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -1332107749:
                                            if (strO.equals("Super_SlowMotion_Edit_Data")) {
                                                b = 1;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i3 = x99Var.b - (iF + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listR = z99.e.r(hl7Var5.o(i3, charset));
                                                while (i4 < listR.size()) {
                                                    listR2 = z99.d.r((CharSequence) listR.get(i4));
                                                    if (listR2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                }
                                                this.g.add(new SlowMotionData(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -1251387154:
                                            if (strO.equals("Super_SlowMotion_Data")) {
                                                b = 2;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i3 = x99Var.b - (iF + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listR = z99.e.r(hl7Var5.o(i3, charset));
                                                while (i4 < listR.size()) {
                                                    listR2 = z99.d.r((CharSequence) listR.get(i4));
                                                    if (listR2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                }
                                                this.g.add(new SlowMotionData(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -830665521:
                                            if (strO.equals("Super_SlowMotion_Deflickering_On")) {
                                                b = 3;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i3 = x99Var.b - (iF + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listR = z99.e.r(hl7Var5.o(i3, charset));
                                                while (i4 < listR.size()) {
                                                    listR2 = z99.d.r((CharSequence) listR.get(i4));
                                                    if (listR2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                }
                                                this.g.add(new SlowMotionData(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case 1760745220:
                                            if (strO.equals("Super_SlowMotion_BGM")) {
                                                b = 4;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i3 = x99Var.b - (iF + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listR = z99.e.r(hl7Var5.o(i3, charset));
                                                while (i4 < listR.size()) {
                                                    listR2 = z99.d.r((CharSequence) listR.get(i4));
                                                    if (listR2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                }
                                                this.g.add(new SlowMotionData(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                    }
                                    b = -1;
                                    switch (b) {
                                        case 0:
                                            c = 2192;
                                            break;
                                        case 1:
                                            c = 2819;
                                            break;
                                        case 2:
                                            c = 2816;
                                            break;
                                        case 3:
                                            c = 2820;
                                            break;
                                        case 4:
                                            c = 2817;
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                    }
                                    i3 = x99Var.b - (iF + 8);
                                    if (c != 2192) {
                                        arrayList = new ArrayList();
                                        listR = z99.e.r(hl7Var5.o(i3, charset));
                                        while (i4 < listR.size()) {
                                            listR2 = z99.d.r((CharSequence) listR.get(i4));
                                            if (listR2.size() == 3) {
                                                throw ParserException.createForMalformedContainer(null, null);
                                            }
                                            arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listR2.get(0)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                        }
                                        this.g.add(new SlowMotionData(arrayList));
                                    } else if (c != 2816) {
                                        continue;
                                    }
                                    i29++;
                                    i6 = 4;
                                }
                            }
                        } else {
                            hl7 hl7Var6 = new hl7(8);
                            ei3Var.readFully(hl7Var6.a, 0, 8);
                            z99Var.c = hl7Var6.f() + 8;
                            if (hl7Var6.d() != 1397048916) {
                                sp3Var.b = 0L;
                            } else {
                                sp3Var.b = ei3Var.getPosition() - ((long) (z99Var.c - 12));
                                z99Var.b = 2;
                            }
                        }
                        i2 = 1;
                    } else {
                        long length3 = ei3Var.getLength();
                        sp3Var.b = (length3 == -1 || length3 < 8) ? 0L : length3 - 8;
                        i2 = 1;
                        z99Var.b = 1;
                    }
                    if (sp3Var.b != 0) {
                        return i2;
                    }
                    this.f3740h = 0;
                    this.k = 0;
                    return i2;
                }
                long j10 = this.j - ((long) this.k);
                long position3 = ei3Var.getPosition() + j10;
                hl7 hl7Var7 = this.l;
                if (hl7Var7 != null) {
                    ei3Var.readFully(hl7Var7.a, this.k, (int) j10);
                    if (this.f3741i == 1718909296) {
                        hl7Var7.A(8);
                        int iD2 = hl7Var7.d();
                        int i30 = iD2 != 1751476579 ? iD2 != 1903435808 ? 0 : 1 : 2;
                        if (i30 == 0) {
                            hl7Var7.B(4);
                            do {
                                if (hl7Var7.a() <= 0) {
                                    i30 = 0;
                                    break;
                                }
                                int iD3 = hl7Var7.d();
                                i30 = iD3 != 1751476579 ? iD3 != 1903435808 ? 0 : 1 : 2;
                            } while (i30 == 0);
                        }
                        this.v = i30;
                    } else if (!arrayDeque.isEmpty()) {
                        ((n10) arrayDeque.peek()).d.add(new o10(this.f3741i, hl7Var7));
                    }
                } else {
                    if (j10 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        ei3Var.skipFully((int) j10);
                    } else {
                        sp3Var.b = ei3Var.getPosition() + j10;
                        z = true;
                    }
                    e(position3);
                    if (z && this.f3740h != 2) {
                        return 1;
                    }
                }
                z = false;
                e(position3);
                if (z) {
                    continue;
                }
            } else {
                int i31 = this.k;
                hl7 hl7Var8 = this.d;
                if (i31 == 0) {
                    if (!ei3Var.readFully(hl7Var8.a, 0, 8, true)) {
                        return -1;
                    }
                    this.k = 8;
                    hl7Var8.A(0);
                    this.j = hl7Var8.r();
                    this.f3741i = hl7Var8.d();
                }
                long j11 = this.j;
                if (j11 == 1) {
                    ei3Var.readFully(hl7Var8.a, 8, 8);
                    this.k += 8;
                    this.j = hl7Var8.u();
                } else if (j11 == 0) {
                    long length4 = ei3Var.getLength();
                    if (length4 == -1 && (n10Var = (n10) arrayDeque.peek()) != null) {
                        length4 = n10Var.c;
                    }
                    if (length4 != -1) {
                        this.j = (length4 - ei3Var.getPosition()) + ((long) this.k);
                    }
                }
                long j12 = this.j;
                int i32 = this.k;
                if (j12 < i32) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                int i33 = this.f3741i;
                if (i33 == 1836019574 || i33 == 1953653099 || i33 == 1835297121 || i33 == 1835626086 || i33 == 1937007212 || i33 == 1701082227 || i33 == 1835365473) {
                    long position4 = ei3Var.getPosition();
                    long j13 = this.j;
                    long j14 = this.k;
                    long j15 = (position4 + j13) - j14;
                    if (j13 != j14 && this.f3741i == 1835365473) {
                        hl7Var.x(8);
                        ei3Var.peekFully(hl7Var.a, 0, 8);
                        byte[] bArr3 = u10.a;
                        int i34 = hl7Var.b;
                        hl7Var.B(4);
                        if (hl7Var.d() != 1751411826) {
                            i34 += 4;
                        }
                        hl7Var.A(i34);
                        ei3Var.skipFully(hl7Var.b);
                        ei3Var.resetPeekPosition();
                    }
                    arrayDeque.push(new n10(this.f3741i, j15));
                    if (this.j == this.k) {
                        e(j15);
                    } else {
                        this.f3740h = 0;
                        this.k = 0;
                    }
                } else if (i33 == 1835296868 || i33 == 1836476516 || i33 == 1751411826 || i33 == 1937011556 || i33 == 1937011827 || i33 == 1937011571 || i33 == 1668576371 || i33 == 1701606260 || i33 == 1937011555 || i33 == 1937011578 || i33 == 1937013298 || i33 == 1937007471 || i33 == 1668232756 || i33 == 1953196132 || i33 == 1718909296 || i33 == 1969517665 || i33 == 1801812339 || i33 == 1768715124) {
                    jna.h(i32 == 8);
                    jna.h(this.j <= 2147483647L);
                    hl7 hl7Var9 = new hl7((int) this.j);
                    System.arraycopy(hl7Var8.a, 0, hl7Var9.a, 0, 8);
                    this.l = hl7Var9;
                    this.f3740h = 1;
                } else {
                    long position5 = ei3Var.getPosition();
                    long j16 = this.k;
                    long j17 = position5 - j16;
                    if (this.f3741i == 1836086884) {
                        new MotionPhotoMetadata(0L, j17, C.TIME_UNSET, j17 + j16, this.j - j16);
                    }
                    this.l = null;
                    this.f3740h = 1;
                }
            }
        }
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.q = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        return iw6.X(ei3Var, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:251:0x0510  */
    /* JADX WARN: Code duplicated, block: B:288:0x05d9 A[PHI: r1
      0x05d9: PHI (r1v13 com.google.android.exoplayer2.metadata.Metadata) = 
      (r1v4 com.google.android.exoplayer2.metadata.Metadata)
      (r1v4 com.google.android.exoplayer2.metadata.Metadata)
      (r1v8 com.google.android.exoplayer2.metadata.Metadata)
      (r1v4 com.google.android.exoplayer2.metadata.Metadata)
     binds: [B:290:0x05dd, B:291:0x05df, B:382:0x05d9, B:286:0x05d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    public final void e(long j) {
        ArrayDeque arrayDeque;
        int i2;
        Metadata metadata;
        Metadata metadata2;
        n10 n10Var;
        m64 m64Var;
        Metadata metadata3;
        int i3;
        Metadata metadata4;
        int i4;
        int i5;
        n10 n10Var2;
        m64 m64Var2;
        MdtaMetadataEntry mdtaMetadataEntry;
        ArrayDeque arrayDeque2;
        ArrayDeque arrayDeque3;
        int i6;
        Id3Frame id3FrameB;
        String str;
        TextInformationFrame textInformationFrame;
        Id3Frame id3FrameC;
        while (true) {
            ArrayDeque arrayDeque4 = this.e;
            if (arrayDeque4.isEmpty() || ((n10) arrayDeque4.peek()).c != j) {
                break;
            }
            n10 n10Var3 = (n10) arrayDeque4.pop();
            if (n10Var3.b == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z = this.v == 1;
                m64 m64Var3 = new m64();
                o10 o10VarH = n10Var3.h(1969517665);
                int i7 = 1751411826;
                int i8 = 4;
                int i9 = 1768715124;
                int i10 = 16;
                int i11 = 1835365473;
                int i12 = 8;
                if (o10VarH != null) {
                    byte[] bArr = u10.a;
                    hl7 hl7Var = o10VarH.c;
                    hl7Var.A(8);
                    Metadata metadata5 = null;
                    Metadata metadata6 = null;
                    while (hl7Var.a() >= i12) {
                        int i13 = hl7Var.b;
                        int iD = hl7Var.d();
                        int iD2 = hl7Var.d();
                        if (iD2 == i11) {
                            hl7Var.A(i13);
                            int i14 = i13 + iD;
                            hl7Var.B(i12);
                            int i15 = hl7Var.b;
                            hl7Var.B(i8);
                            if (hl7Var.d() != i7) {
                                i15 += 4;
                            }
                            hl7Var.A(i15);
                            while (true) {
                                int i16 = hl7Var.b;
                                if (i16 < i14) {
                                    int iD3 = hl7Var.d();
                                    if (hl7Var.d() == i9) {
                                        hl7Var.A(i16);
                                        int i17 = i16 + iD3;
                                        hl7Var.B(i12);
                                        ArrayList arrayList2 = new ArrayList();
                                        while (true) {
                                            int i18 = hl7Var.b;
                                            if (i18 >= i17) {
                                                break;
                                            }
                                            int iD4 = hl7Var.d() + i18;
                                            int iD5 = hl7Var.d();
                                            int i19 = (iD5 >> 24) & 255;
                                            if (i19 == 169 || i19 == 253) {
                                                arrayDeque3 = arrayDeque4;
                                                i6 = i17;
                                                int i20 = iD5 & FlexItem.MAX_SIZE;
                                                if (i20 == 6516084) {
                                                    int iD6 = hl7Var.d();
                                                    if (hl7Var.d() == 1684108385) {
                                                        hl7Var.B(8);
                                                        String strM = hl7Var.m(iD6 - 16);
                                                        id3FrameB = new CommentFrame(C.LANGUAGE_UNDETERMINED, strM, strM);
                                                    } else {
                                                        "Failed to parse comment attribute: ".concat(p10.b(iD5));
                                                        hw6.u0();
                                                        id3FrameB = null;
                                                    }
                                                } else if (i20 == 7233901 || i20 == 7631467) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TIT2");
                                                } else if (i20 == 6516589 || i20 == 7828084) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TCOM");
                                                } else if (i20 == 6578553) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TDRC");
                                                } else if (i20 == 4280916) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TPE1");
                                                } else if (i20 == 7630703) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TSSE");
                                                } else if (i20 == 6384738) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TALB");
                                                } else if (i20 == 7108978) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "USLT");
                                                } else if (i20 == 6776174) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TCON");
                                                } else if (i20 == 6779504) {
                                                    id3FrameB = gk6.b(iD5, hl7Var, "TIT1");
                                                } else {
                                                    "Skipped unknown metadata entry: ".concat(p10.b(iD5));
                                                    hw6.V();
                                                    hl7Var.A(iD4);
                                                    id3FrameB = null;
                                                }
                                                hl7Var.A(iD4);
                                            } else if (iD5 == 1735291493) {
                                                try {
                                                    int iD7 = gk6.d(hl7Var);
                                                    if (iD7 > 0) {
                                                        String[] strArr = gk6.a;
                                                        if (iD7 <= 192) {
                                                            str = strArr[iD7 - 1];
                                                        } else {
                                                            str = null;
                                                        }
                                                    } else {
                                                        str = null;
                                                    }
                                                    if (str != null) {
                                                        textInformationFrame = new TextInformationFrame("TCON", null, str);
                                                    } else {
                                                        hw6.u0();
                                                        textInformationFrame = null;
                                                    }
                                                    hl7Var.A(iD4);
                                                    arrayDeque3 = arrayDeque4;
                                                    i6 = i17;
                                                    id3FrameB = textInformationFrame;
                                                } catch (Throwable th) {
                                                    hl7Var.A(iD4);
                                                    throw th;
                                                }
                                            } else {
                                                if (iD5 == 1684632427) {
                                                    id3FrameB = gk6.a(iD5, hl7Var, "TPOS");
                                                } else if (iD5 == 1953655662) {
                                                    id3FrameB = gk6.a(iD5, hl7Var, "TRCK");
                                                } else {
                                                    if (iD5 == 1953329263) {
                                                        id3FrameC = gk6.c(iD5, "TBPM", hl7Var, true, false);
                                                    } else if (iD5 == 1668311404) {
                                                        id3FrameC = gk6.c(iD5, "TCMP", hl7Var, true, true);
                                                    } else if (iD5 == 1668249202) {
                                                        int iD8 = hl7Var.d();
                                                        if (hl7Var.d() == 1684108385) {
                                                            int iD9 = hl7Var.d() & FlexItem.MAX_SIZE;
                                                            String str2 = iD9 == 13 ? "image/jpeg" : iD9 == 14 ? "image/png" : null;
                                                            if (str2 == null) {
                                                                hw6.u0();
                                                                id3FrameB = null;
                                                            } else {
                                                                hl7Var.B(4);
                                                                int i21 = iD8 - 16;
                                                                byte[] bArr2 = new byte[i21];
                                                                hl7Var.c(bArr2, 0, i21);
                                                                id3FrameB = new ApicFrame(str2, null, 3, bArr2);
                                                            }
                                                        } else {
                                                            hw6.u0();
                                                            id3FrameB = null;
                                                        }
                                                    } else if (iD5 == 1631670868) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TPE2");
                                                    } else if (iD5 == 1936682605) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TSOT");
                                                    } else if (iD5 == 1936679276) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TSO2");
                                                    } else if (iD5 == 1936679282) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TSOA");
                                                    } else if (iD5 == 1936679265) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TSOP");
                                                    } else if (iD5 == 1936679791) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TSOC");
                                                    } else if (iD5 == 1920233063) {
                                                        id3FrameB = gk6.c(iD5, "ITUNESADVISORY", hl7Var, false, false);
                                                    } else if (iD5 == 1885823344) {
                                                        id3FrameC = gk6.c(iD5, "ITUNESGAPLESS", hl7Var, false, true);
                                                    } else if (iD5 == 1936683886) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TVSHOWSORT");
                                                    } else if (iD5 == 1953919848) {
                                                        id3FrameB = gk6.b(iD5, hl7Var, "TVSHOW");
                                                    } else if (iD5 == 757935405) {
                                                        String strM2 = null;
                                                        String strM3 = null;
                                                        int i22 = -1;
                                                        int i23 = -1;
                                                        while (true) {
                                                            int i24 = hl7Var.b;
                                                            if (i24 >= iD4) {
                                                                break;
                                                            }
                                                            int iD10 = hl7Var.d();
                                                            ArrayDeque arrayDeque5 = arrayDeque4;
                                                            int iD11 = hl7Var.d();
                                                            int i25 = i17;
                                                            hl7Var.B(4);
                                                            if (iD11 == 1835360622) {
                                                                strM3 = hl7Var.m(iD10 - 12);
                                                            } else if (iD11 == 1851878757) {
                                                                strM2 = hl7Var.m(iD10 - 12);
                                                            } else {
                                                                if (iD11 == 1684108385) {
                                                                    i22 = i24;
                                                                    i23 = iD10;
                                                                }
                                                                hl7Var.B(iD10 - 12);
                                                            }
                                                            arrayDeque4 = arrayDeque5;
                                                            i17 = i25;
                                                        }
                                                        arrayDeque3 = arrayDeque4;
                                                        i6 = i17;
                                                        if (strM3 == null || strM2 == null || i22 == -1) {
                                                            id3FrameB = null;
                                                        } else {
                                                            hl7Var.A(i22);
                                                            hl7Var.B(i10);
                                                            id3FrameB = new InternalFrame(strM3, strM2, hl7Var.m(i23 - 16));
                                                        }
                                                        hl7Var.A(iD4);
                                                    } else {
                                                        arrayDeque3 = arrayDeque4;
                                                        i6 = i17;
                                                        "Skipped unknown metadata entry: ".concat(p10.b(iD5));
                                                        hw6.V();
                                                        hl7Var.A(iD4);
                                                        id3FrameB = null;
                                                    }
                                                    hl7Var.A(iD4);
                                                    arrayDeque3 = arrayDeque4;
                                                    i6 = i17;
                                                    id3FrameB = id3FrameC;
                                                }
                                                hl7Var.A(iD4);
                                                arrayDeque3 = arrayDeque4;
                                                i6 = i17;
                                            }
                                            if (id3FrameB != null) {
                                                arrayList2.add(id3FrameB);
                                            }
                                            arrayDeque4 = arrayDeque3;
                                            i17 = i6;
                                            i10 = 16;
                                        }
                                        arrayDeque2 = arrayDeque4;
                                        if (!arrayList2.isEmpty()) {
                                            metadata5 = new Metadata(arrayList2);
                                            break;
                                        }
                                    } else {
                                        hl7Var.A(i16 + iD3);
                                        i9 = 1768715124;
                                        i12 = 8;
                                        i10 = 16;
                                    }
                                } else {
                                    arrayDeque2 = arrayDeque4;
                                }
                                metadata5 = null;
                                break;
                            }
                        } else {
                            arrayDeque2 = arrayDeque4;
                            if (iD2 == 1936553057) {
                                hl7Var.A(i13);
                                int i26 = i13 + iD;
                                hl7Var.B(12);
                                while (true) {
                                    int i27 = hl7Var.b;
                                    if (i27 < i26) {
                                        int iD12 = hl7Var.d();
                                        if (hl7Var.d() != 1935766900) {
                                            hl7Var.A(i27 + iD12);
                                        } else if (iD12 >= 14) {
                                            hl7Var.B(5);
                                            int iQ = hl7Var.q();
                                            if (iQ == 12 || iQ == 13) {
                                                float f = iQ == 12 ? 240.0f : 120.0f;
                                                hl7Var.B(1);
                                                metadata6 = new Metadata(new SmtaMetadataEntry(f, hl7Var.q()));
                                                break;
                                            }
                                        }
                                    }
                                    metadata6 = null;
                                    break;
                                }
                            }
                        }
                        hl7Var.A(i13 + iD);
                        arrayDeque4 = arrayDeque2;
                        i8 = 4;
                        i9 = 1768715124;
                        i7 = 1751411826;
                        i11 = 1835365473;
                        i12 = 8;
                        i10 = 16;
                    }
                    arrayDeque = arrayDeque4;
                    Pair pairCreate = Pair.create(metadata5, metadata6);
                    metadata2 = (Metadata) pairCreate.first;
                    metadata = (Metadata) pairCreate.second;
                    if (metadata2 != null) {
                        m64Var3.b(metadata2);
                    }
                    i2 = 1835365473;
                } else {
                    arrayDeque = arrayDeque4;
                    i2 = 1835365473;
                    metadata = null;
                    metadata2 = null;
                }
                n10 n10VarG = n10Var3.g(i2);
                if (n10VarG != null) {
                    byte[] bArr3 = u10.a;
                    o10 o10VarH2 = n10VarG.h(1751411826);
                    o10 o10VarH3 = n10VarG.h(1801812339);
                    o10 o10VarH4 = n10VarG.h(1768715124);
                    if (o10VarH2 == null || o10VarH3 == null || o10VarH4 == null) {
                        n10Var = n10Var3;
                        m64Var = m64Var3;
                        metadata3 = null;
                    } else {
                        hl7 hl7Var2 = o10VarH2.c;
                        hl7Var2.A(16);
                        if (hl7Var2.d() != 1835299937) {
                            n10Var = n10Var3;
                            m64Var = m64Var3;
                        } else {
                            hl7 hl7Var3 = o10VarH3.c;
                            hl7Var3.A(12);
                            int iD13 = hl7Var3.d();
                            String[] strArr2 = new String[iD13];
                            for (int i28 = 0; i28 < iD13; i28++) {
                                int iD14 = hl7Var3.d();
                                hl7Var3.B(4);
                                strArr2[i28] = hl7Var3.o(iD14 - 8, w51.c);
                            }
                            hl7 hl7Var4 = o10VarH4.c;
                            hl7Var4.A(8);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i29 = 8; hl7Var4.a() > i29; i29 = 8) {
                                int i30 = hl7Var4.b;
                                int iD15 = hl7Var4.d();
                                int iD16 = hl7Var4.d() - 1;
                                if (iD16 < 0 || iD16 >= iD13) {
                                    n10Var2 = n10Var3;
                                    m64Var2 = m64Var3;
                                    iD13 = iD13;
                                    hw6.u0();
                                } else {
                                    String str3 = strArr2[iD16];
                                    int i31 = i30 + iD15;
                                    while (true) {
                                        int i32 = hl7Var4.b;
                                        if (i32 >= i31) {
                                            n10Var2 = n10Var3;
                                            m64Var2 = m64Var3;
                                            mdtaMetadataEntry = null;
                                            break;
                                        }
                                        int iD17 = hl7Var4.d();
                                        n10Var2 = n10Var3;
                                        m64Var2 = m64Var3;
                                        if (hl7Var4.d() == 1684108385) {
                                            int iD18 = hl7Var4.d();
                                            int iD19 = hl7Var4.d();
                                            int i33 = iD17 - 16;
                                            byte[] bArr4 = new byte[i33];
                                            hl7Var4.c(bArr4, 0, i33);
                                            mdtaMetadataEntry = new MdtaMetadataEntry(str3, bArr4, iD19, iD18);
                                            break;
                                        }
                                        hl7Var4.A(i32 + iD17);
                                        n10Var3 = n10Var2;
                                        m64Var3 = m64Var2;
                                    }
                                    if (mdtaMetadataEntry != null) {
                                        arrayList3.add(mdtaMetadataEntry);
                                    }
                                }
                                hl7Var4.A(i30 + iD15);
                                n10Var3 = n10Var2;
                                m64Var3 = m64Var2;
                                iD13 = iD13;
                            }
                            n10Var = n10Var3;
                            m64Var = m64Var3;
                            if (!arrayList3.isEmpty()) {
                                metadata3 = new Metadata(arrayList3);
                            }
                        }
                        metadata3 = null;
                    }
                } else {
                    n10Var = n10Var3;
                    m64Var = m64Var3;
                    metadata3 = null;
                }
                m64 m64Var4 = m64Var;
                ArrayList arrayListE = u10.e(n10Var, m64Var4, C.TIME_UNSET, null, false, z, new ed6(12));
                int size = arrayListE.size();
                int size2 = -1;
                int i34 = 0;
                long j2 = C.TIME_UNSET;
                while (i34 < size) {
                    fha fhaVar = (fha) arrayListE.get(i34);
                    if (fhaVar.b == 0) {
                        metadata4 = metadata;
                    } else {
                        pga pgaVar = fhaVar.a;
                        long j3 = pgaVar.e;
                        ox3 ox3Var = pgaVar.f;
                        int i35 = pgaVar.b;
                        if (j3 == C.TIME_UNSET) {
                            j3 = fhaVar.f2770h;
                        }
                        long jMax = Math.max(j2, j3);
                        lo6 lo6Var = new lo6(pgaVar, fhaVar, this.q.mo564track(i34, i35));
                        boolean zEquals = MimeTypes.AUDIO_TRUEHD.equals(ox3Var.l);
                        int i36 = fhaVar.e;
                        int i37 = zEquals ? i36 * 16 : i36 + 30;
                        nx3 nx3VarA = ox3Var.a();
                        nx3VarA.l = i37;
                        if (i35 != 2 || j3 <= 0) {
                            i3 = 1;
                        } else {
                            int i38 = fhaVar.b;
                            i3 = 1;
                            if (i38 > 1) {
                                nx3VarA.r = i38 / (j3 / 1000000.0f);
                            }
                        }
                        if (i35 == i3 && (i4 = m64Var4.a) != -1 && (i5 = m64Var4.b) != -1) {
                            nx3VarA.A = i4;
                            nx3VarA.B = i5;
                        }
                        ArrayList arrayList4 = this.g;
                        Metadata[] metadataArr = {metadata, arrayList4.isEmpty() ? null : new Metadata(arrayList4)};
                        Metadata metadata7 = new Metadata(new Metadata.Entry[0]);
                        if (i35 != 1) {
                            if (i35 != 2 || metadata3 == null) {
                                metadata4 = metadata;
                                break;
                            }
                            int i39 = 0;
                            while (true) {
                                if (i39 >= metadata3.length()) {
                                    metadata4 = metadata;
                                    break;
                                }
                                Metadata.Entry entry = metadata3.get(i39);
                                if (entry instanceof MdtaMetadataEntry) {
                                    MdtaMetadataEntry mdtaMetadataEntry2 = (MdtaMetadataEntry) entry;
                                    metadata4 = metadata;
                                    if (MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS.equals(mdtaMetadataEntry2.key)) {
                                        metadata7 = new Metadata(mdtaMetadataEntry2);
                                        break;
                                    }
                                } else {
                                    metadata4 = metadata;
                                }
                                i39++;
                                metadata = metadata4;
                            }
                        } else if (metadata2 == null) {
                            metadata4 = metadata;
                            break;
                        } else {
                            metadata4 = metadata;
                            metadata7 = metadata2;
                        }
                        for (int i40 = 0; i40 < 2; i40++) {
                            metadata7 = metadata7.copyWithAppendedEntriesFrom(metadataArr[i40]);
                        }
                        if (metadata7.length() > 0) {
                            nx3VarA.f3763i = metadata7;
                        }
                        lo6Var.c.b(new ox3(nx3VarA));
                        if (i35 == 2 && size2 == -1) {
                            size2 = arrayList.size();
                        }
                        arrayList.add(lo6Var);
                        j2 = jMax;
                    }
                    i34++;
                    arrayListE = arrayListE;
                    size = size;
                    metadata = metadata4;
                }
                long j4 = 0;
                this.t = size2;
                this.u = j2;
                lo6[] lo6VarArr = (lo6[]) arrayList.toArray(new lo6[0]);
                this.r = lo6VarArr;
                long[][] jArr = new long[lo6VarArr.length][];
                int[] iArr = new int[lo6VarArr.length];
                long[] jArr2 = new long[lo6VarArr.length];
                boolean[] zArr = new boolean[lo6VarArr.length];
                for (int i41 = 0; i41 < lo6VarArr.length; i41++) {
                    jArr[i41] = new long[lo6VarArr[i41].b.b];
                    jArr2[i41] = lo6VarArr[i41].b.f[0];
                }
                int i42 = 0;
                while (i42 < lo6VarArr.length) {
                    long j5 = Long.MAX_VALUE;
                    int i43 = -1;
                    for (int i44 = 0; i44 < lo6VarArr.length; i44++) {
                        if (!zArr[i44]) {
                            long j6 = jArr2[i44];
                            if (j6 <= j5) {
                                i43 = i44;
                                j5 = j6;
                            }
                        }
                    }
                    int i45 = iArr[i43];
                    long[] jArr3 = jArr[i43];
                    jArr3[i45] = j4;
                    fha fhaVar2 = lo6VarArr[i43].b;
                    j4 += (long) fhaVar2.d[i45];
                    int i46 = i45 + 1;
                    iArr[i43] = i46;
                    if (i46 < jArr3.length) {
                        jArr2[i43] = fhaVar2.f[i46];
                    } else {
                        zArr[i43] = true;
                        i42++;
                    }
                }
                this.s = jArr;
                this.q.endTracks();
                this.q.h(this);
                arrayDeque.clear();
                this.f3740h = 2;
            } else if (!arrayDeque4.isEmpty()) {
                ((n10) arrayDeque4.peek()).e.add(n10Var3);
            }
        }
        if (this.f3740h != 2) {
            this.f3740h = 0;
            this.k = 0;
        }
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092 A[LOOP:2: B:37:0x0087->B:41:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[LOOP:3: B:51:0x00b2->B:55:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4 A[EDGE_INSN: B:73:0x00e4->B:65:0x00e4 BREAK  A[LOOP:1: B:32:0x006b->B:64:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ba A[EDGE_INSN: B:81:0x00ba->B:54:0x00ba BREAK  A[LOOP:3: B:51:0x00b2->B:55:0x00bc], SYNTHETIC] */
    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        long j2;
        long j3;
        long j4;
        int i2;
        long jMin;
        lo6[] lo6VarArr;
        int i3;
        fha fhaVar;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iE;
        int iA;
        int iE2;
        int iA2;
        lo6[] lo6VarArr2 = this.r;
        int length = lo6VarArr2.length;
        r99 r99Var = r99.c;
        if (length == 0) {
            return new l99(r99Var, r99Var);
        }
        int i4 = this.t;
        boolean z = false;
        int i5 = -1;
        long jMin2 = -1;
        if (i4 != -1) {
            fha fhaVar2 = lo6VarArr2[i4].b;
            long[] jArr3 = fhaVar2.f;
            int iE3 = iya.e(jArr3, j, false);
            while (true) {
                if (iE3 < 0) {
                    iE3 = -1;
                    break;
                }
                if ((fhaVar2.g[iE3] & 1) != 0) {
                    break;
                }
                iE3--;
            }
            if (iE3 == -1) {
                iE3 = fhaVar2.a(j);
            }
            long[] jArr4 = fhaVar2.c;
            if (iE3 == -1) {
                return new l99(r99Var, r99Var);
            }
            j3 = jArr3[iE3];
            j2 = jArr4[iE3];
            if (j3 < j && iE3 < fhaVar2.b - 1 && (iA2 = fhaVar2.a(j)) != -1 && iA2 != iE3) {
                j4 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i2 = 0;
            jMin = j2;
            while (true) {
                lo6VarArr = this.r;
                if (i2 < lo6VarArr.length) {
                    break;
                }
                if (i2 != this.t) {
                    fhaVar = lo6VarArr[i2].b;
                    jArr = fhaVar.c;
                    iArr = fhaVar.g;
                    jArr2 = fhaVar.f;
                    iE = iya.e(jArr2, j3, z);
                    while (true) {
                        if (iE >= 0) {
                            iA = i5;
                            break;
                        }
                        if ((iArr[iE] & 1) != 0) {
                            iA = iE;
                            break;
                        }
                        iE--;
                    }
                    if (iA == i5) {
                        iA = fhaVar.a(j3);
                    }
                    if (iA == i5) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j4 != C.TIME_UNSET) {
                        z = false;
                        iE2 = iya.e(jArr2, j4, false);
                        while (true) {
                            if (iE2 >= 0) {
                                iE2 = -1;
                                break;
                            }
                            if ((iArr[iE2] & 1) != 0) {
                                break;
                            }
                            iE2--;
                        }
                        i3 = -1;
                        if (iE2 == -1) {
                            iE2 = fhaVar.a(j4);
                        }
                        if (iE2 == -1) {
                            jMin2 = jMin2;
                        } else {
                            jMin2 = Math.min(jArr[iE2], jMin2);
                        }
                    } else {
                        jMin2 = jMin2;
                        z = false;
                        i3 = -1;
                    }
                } else {
                    i3 = i5;
                }
                i2++;
                i5 = i3;
            }
            r99 r99Var2 = new r99(j3, jMin);
            return j4 == C.TIME_UNSET ? new l99(r99Var2, r99Var2) : new l99(r99Var2, new r99(j4, jMin2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = C.TIME_UNSET;
        i2 = 0;
        jMin = j2;
        while (true) {
            lo6VarArr = this.r;
            if (i2 < lo6VarArr.length) {
                break;
                break;
            }
            if (i2 != this.t) {
                fhaVar = lo6VarArr[i2].b;
                jArr = fhaVar.c;
                iArr = fhaVar.g;
                jArr2 = fhaVar.f;
                iE = iya.e(jArr2, j3, z);
                while (true) {
                    if (iE >= 0) {
                        iA = i5;
                        break;
                    }
                    if ((iArr[iE] & 1) != 0) {
                        iA = iE;
                        break;
                    }
                    iE--;
                }
                if (iA == i5) {
                    iA = fhaVar.a(j3);
                }
                if (iA == i5) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j4 != C.TIME_UNSET) {
                    z = false;
                    iE2 = iya.e(jArr2, j4, false);
                    while (true) {
                        if (iE2 >= 0) {
                            iE2 = -1;
                            break;
                        }
                        if ((iArr[iE2] & 1) != 0) {
                            break;
                            break;
                        }
                        iE2--;
                    }
                    i3 = -1;
                    if (iE2 == -1) {
                        iE2 = fhaVar.a(j4);
                    }
                    if (iE2 == -1) {
                        jMin2 = jMin2;
                    } else {
                        jMin2 = Math.min(jArr[iE2], jMin2);
                    }
                } else {
                    jMin2 = jMin2;
                    z = false;
                    i3 = -1;
                }
            } else {
                i3 = i5;
            }
            i2++;
            i5 = i3;
        }
        r99 r99Var3 = new r99(j3, jMin);
        if (j4 == C.TIME_UNSET) {
        }
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.e.clear();
        this.k = 0;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            if (this.f3740h != 3) {
                this.f3740h = 0;
                this.k = 0;
                return;
            } else {
                z99 z99Var = this.f;
                z99Var.a.clear();
                z99Var.b = 0;
                this.g.clear();
                return;
            }
        }
        for (lo6 lo6Var : this.r) {
            fha fhaVar = lo6Var.b;
            int iE = iya.e(fhaVar.f, j2, false);
            while (true) {
                if (iE < 0) {
                    iE = -1;
                    break;
                } else if ((fhaVar.g[iE] & 1) != 0) {
                    break;
                } else {
                    iE--;
                }
            }
            if (iE == -1) {
                iE = fhaVar.a(j2);
            }
            lo6Var.e = iE;
            zka zkaVar = lo6Var.d;
            if (zkaVar != null) {
                zkaVar.b = false;
                zkaVar.c = 0;
            }
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
