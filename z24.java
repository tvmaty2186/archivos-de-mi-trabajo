package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z24 implements ci3 {
    public static final byte[] E = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final ox3 F;
    public boolean D;
    public final byte[] f;
    public final hl7 g;
    public int l;
    public int m;
    public long n;
    public int o;
    public hl7 p;
    public long q;
    public int r;
    public x24 v;
    public int w;
    public int x;
    public int y;
    public boolean z;
    public final List a = Collections.unmodifiableList(Collections.EMPTY_LIST);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j72 f4685h = new j72(10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hl7 f4686i = new hl7(16);
    public final hl7 c = new hl7(jna.b);
    public final hl7 d = new hl7(5);
    public final hl7 e = new hl7();
    public final ArrayDeque j = new ArrayDeque();
    public final ArrayDeque k = new ArrayDeque();
    public final SparseArray b = new SparseArray();
    public long t = C.TIME_UNSET;
    public long s = C.TIME_UNSET;
    public long u = C.TIME_UNSET;
    public gi3 A = gi3.c9;
    public dha[] B = new dha[0];
    public dha[] C = new dha[0];

    static {
        nx3 nx3Var = new nx3();
        nx3Var.k = MimeTypes.APPLICATION_EMSG;
        F = new ox3(nx3Var);
    }

    public z24() {
        byte[] bArr = new byte[16];
        this.f = bArr;
        this.g = new hl7(bArr);
    }

    public static DrmInitData a(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            o10 o10Var = (o10) list.get(i2);
            if (o10Var.b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = o10Var.c.a;
                du4 du4VarO = d12.O(bArr);
                UUID uuid = du4VarO == null ? null : (UUID) du4VarO.a;
                if (uuid == null) {
                    hw6.u0();
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static void e(hl7 hl7Var, int i2, tga tgaVar) throws ParserException {
        hl7Var.A(i2 + 8);
        int iD = hl7Var.d();
        if ((iD & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iD & 2) != 0;
        int iT = hl7Var.t();
        if (iT == 0) {
            Arrays.fill(tgaVar.k, 0, tgaVar.d, false);
            return;
        }
        int i3 = tgaVar.d;
        hl7 hl7Var2 = (hl7) tgaVar.q;
        if (iT != i3) {
            StringBuilder sbM = js1.m(iT, "Senc sample count ", " is different from fragment sample count");
            sbM.append(tgaVar.d);
            throw ParserException.createForMalformedContainer(sbM.toString(), null);
        }
        Arrays.fill(tgaVar.k, 0, iT, z);
        hl7Var2.x(hl7Var.a());
        tgaVar.j = true;
        tgaVar.l = true;
        hl7Var.c(hl7Var2.a, 0, hl7Var2.c);
        hl7Var2.A(0);
        tgaVar.l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r5v19, types: [z72] */
    /* JADX WARN: Type inference failed for: r7v32, types: [dha] */
    /* JADX WARN: Type inference failed for: r9v25, types: [hl7] */
    /* JADX WARN: Type inference failed for: r9v26, types: [hl7] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        ?? r10;
        ArrayDeque arrayDeque;
        String strL;
        String strL2;
        long j;
        long jD;
        long jD2;
        long jR;
        long jU;
        long jU2;
        x24 x24Var;
        char c;
        int i2;
        int i3;
        char c2;
        boolean z;
        int iA;
        loop0: while (true) {
            while (true) {
                int i4 = this.l;
                ArrayDeque arrayDeque2 = this.j;
                SparseArray sparseArray = this.b;
                char c3 = 2;
                r10 = 0;
                if (i4 == 0) {
                    int i5 = this.o;
                    hl7 hl7Var = this.f4686i;
                    if (i5 == 0) {
                        if (!((z72) ei3Var).readFully(hl7Var.a, 0, 8, true)) {
                            return -1;
                        }
                        this.o = 8;
                        hl7Var.A(0);
                        this.n = hl7Var.r();
                        this.m = hl7Var.d();
                    }
                    long j2 = this.n;
                    if (j2 == 1) {
                        ((z72) ei3Var).readFully(hl7Var.a, 8, 8, false);
                        this.o += 8;
                        this.n = hl7Var.u();
                    } else if (j2 == 0) {
                        long j3 = ((z72) ei3Var).c;
                        if (j3 == -1 && !arrayDeque2.isEmpty()) {
                            j3 = ((n10) arrayDeque2.peek()).c;
                        }
                        if (j3 != -1) {
                            this.n = (j3 - ((z72) ei3Var).d) + ((long) this.o);
                        }
                    }
                    long j4 = this.n;
                    int i6 = this.o;
                    if (j4 < i6) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    long j5 = ((z72) ei3Var).d - ((long) i6);
                    int i7 = this.m;
                    if ((i7 == 1836019558 || i7 == 1835295092) && !this.D) {
                        this.A.h(new oa0(this.t, j5));
                        this.D = true;
                    }
                    if (this.m == 1836019558) {
                        int size = sparseArray.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            tga tgaVar = ((x24) sparseArray.valueAt(i8)).b;
                            tgaVar.getClass();
                            tgaVar.b = j5;
                            tgaVar.a = j5;
                        }
                    }
                    int i9 = this.m;
                    if (i9 == 1835295092) {
                        this.v = null;
                        this.q = j5 + this.n;
                        this.l = 2;
                        break;
                    }
                    if (i9 == 1836019574 || i9 == 1953653099 || i9 == 1835297121 || i9 == 1835626086 || i9 == 1937007212 || i9 == 1836019558 || i9 == 1953653094 || i9 == 1836475768 || i9 == 1701082227) {
                        long j6 = (((z72) ei3Var).d + this.n) - 8;
                        arrayDeque2.push(new n10(i9, j6));
                        if (this.n != this.o) {
                            this.l = 0;
                            this.o = 0;
                            break;
                        }
                        f(j6);
                        break;
                    }
                    if (i9 != 1751411826 && i9 != 1835296868 && i9 != 1836476516 && i9 != 1936286840 && i9 != 1937011556 && i9 != 1937011827 && i9 != 1668576371 && i9 != 1937011555 && i9 != 1937011578 && i9 != 1937013298 && i9 != 1937007471 && i9 != 1668232756 && i9 != 1937011571 && i9 != 1952867444 && i9 != 1952868452 && i9 != 1953196132 && i9 != 1953654136 && i9 != 1953658222 && i9 != 1886614376 && i9 != 1935763834 && i9 != 1935763823 && i9 != 1936027235 && i9 != 1970628964 && i9 != 1935828848 && i9 != 1936158820 && i9 != 1701606260 && i9 != 1835362404 && i9 != 1701671783) {
                        if (this.n > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.p = null;
                        this.l = 1;
                        break;
                    }
                    if (this.o != 8) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                    }
                    long j7 = this.n;
                    if (j7 > 2147483647L) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    hl7 hl7Var2 = new hl7((int) j7);
                    System.arraycopy(hl7Var.a, 0, hl7Var2.a, 0, 8);
                    this.p = hl7Var2;
                    this.l = 1;
                    break;
                }
                arrayDeque = this.k;
                if (i4 == 1) {
                    int i10 = ((int) this.n) - this.o;
                    hl7 hl7Var3 = this.p;
                    if (hl7Var3 != null) {
                        ((z72) ei3Var).readFully(hl7Var3.a, 8, i10, false);
                        int i11 = this.m;
                        o10 o10Var = new o10(i11, hl7Var3);
                        long j8 = ((z72) ei3Var).d;
                        if (!arrayDeque2.isEmpty()) {
                            ((n10) arrayDeque2.peek()).d.add(o10Var);
                        } else if (i11 == 1936286840) {
                            hl7Var3.A(8);
                            int iF = p10.f(hl7Var3.d());
                            hl7Var3.B(4);
                            long jR2 = hl7Var3.r();
                            if (iF == 0) {
                                jU = hl7Var3.r();
                                jU2 = hl7Var3.r();
                            } else {
                                jU = hl7Var3.u();
                                jU2 = hl7Var3.u();
                            }
                            long j9 = jU2 + j8;
                            long j10 = jU;
                            long jD3 = iya.D(j10, 1000000L, jR2);
                            hl7Var3.B(2);
                            int iV = hl7Var3.v();
                            int[] iArr = new int[iV];
                            long[] jArr = new long[iV];
                            long[] jArr2 = new long[iV];
                            long[] jArr3 = new long[iV];
                            long jD4 = jD3;
                            long j11 = j10;
                            int i12 = 0;
                            while (i12 < iV) {
                                int iD = hl7Var3.d();
                                if ((iD & Integer.MIN_VALUE) != 0) {
                                    throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
                                }
                                long jR3 = hl7Var3.r();
                                iArr[i12] = iD & Integer.MAX_VALUE;
                                jArr[i12] = j9;
                                jArr3[i12] = jD4;
                                long j12 = j11 + jR3;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int i13 = i12;
                                jD4 = iya.D(j12, 1000000L, jR2);
                                jArr4[i13] = jD4 - jArr5[i13];
                                hl7Var3.B(4);
                                j9 += (long) iArr[i13];
                                jArr3 = jArr5;
                                jD3 = jD3;
                                j11 = j12;
                                i12 = i13 + 1;
                                jArr2 = jArr4;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jD3), new u61(iArr, jArr, jArr2, jArr3));
                            this.u = ((Long) pairCreate.first).longValue();
                            this.A.h((n99) pairCreate.second);
                            this.D = true;
                        } else if (i11 == 1701671783 && this.B.length != 0) {
                            hl7Var3.A(8);
                            int iF2 = p10.f(hl7Var3.d());
                            if (iF2 == 0) {
                                strL = hl7Var3.l();
                                strL.getClass();
                                strL2 = hl7Var3.l();
                                strL2.getClass();
                                long jR4 = hl7Var3.r();
                                long jD5 = iya.D(hl7Var3.r(), 1000000L, jR4);
                                long j13 = this.u;
                                long j14 = j13 != C.TIME_UNSET ? j13 + jD5 : -9223372036854775807L;
                                j = jD5;
                                jD = j14;
                                jD2 = iya.D(hl7Var3.r(), 1000L, jR4);
                                jR = hl7Var3.r();
                            } else if (iF2 != 1) {
                                hw6.u0();
                            } else {
                                long jR5 = hl7Var3.r();
                                jD = iya.D(hl7Var3.u(), 1000000L, jR5);
                                long jD6 = iya.D(hl7Var3.r(), 1000L, jR5);
                                long jR6 = hl7Var3.r();
                                strL = hl7Var3.l();
                                strL.getClass();
                                strL2 = hl7Var3.l();
                                strL2.getClass();
                                jD2 = jD6;
                                jR = jR6;
                                j = -9223372036854775807L;
                            }
                            String str = strL;
                            String str2 = strL2;
                            byte[] bArr = new byte[hl7Var3.a()];
                            hl7Var3.c(bArr, 0, hl7Var3.a());
                            EventMessage eventMessage = new EventMessage(str, str2, jD2, jR, bArr);
                            j72 j72Var = this.f4685h;
                            DataOutputStream dataOutputStream = (DataOutputStream) j72Var.c;
                            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) j72Var.b;
                            byteArrayOutputStream.reset();
                            try {
                                dataOutputStream.writeBytes(eventMessage.schemeIdUri);
                                dataOutputStream.writeByte(0);
                                String str3 = eventMessage.value;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                dataOutputStream.writeBytes(str3);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeLong(eventMessage.durationMs);
                                dataOutputStream.writeLong(eventMessage.id);
                                dataOutputStream.write(eventMessage.messageData);
                                dataOutputStream.flush();
                                hl7 hl7Var4 = new hl7(byteArrayOutputStream.toByteArray());
                                int iA2 = hl7Var4.a();
                                for (dha dhaVar : this.B) {
                                    hl7Var4.A(0);
                                    dhaVar.d(iA2, hl7Var4);
                                }
                                if (jD == C.TIME_UNSET) {
                                    arrayDeque.addLast(new v24(j, true, iA2));
                                    this.r += iA2;
                                } else if (arrayDeque.isEmpty()) {
                                    for (dha dhaVar2 : this.B) {
                                        dhaVar2.c(jD, 1, iA2, 0, null);
                                    }
                                } else {
                                    arrayDeque.addLast(new v24(jD, false, iA2));
                                    this.r += iA2;
                                }
                            } catch (IOException e) {
                                kd4.k(e);
                                return 0;
                            }
                        }
                    } else {
                        ((z72) ei3Var).skipFully(i10);
                    }
                    f(((z72) ei3Var).d);
                    break;
                }
                long j15 = Long.MAX_VALUE;
                if (i4 != 2) {
                    x24Var = this.v;
                    if (x24Var != null) {
                        c = 2;
                        i2 = 8;
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    long j16 = Long.MAX_VALUE;
                    x24 x24Var2 = null;
                    int i14 = 0;
                    while (i14 < size2) {
                        char c4 = c3;
                        x24 x24Var3 = (x24) sparseArray.valueAt(i14);
                        boolean z2 = x24Var3.l;
                        tga tgaVar2 = x24Var3.b;
                        if ((z2 || x24Var3.f != x24Var3.d.b) && (!z2 || x24Var3.f4540h != tgaVar2.c)) {
                            long j17 = !z2 ? x24Var3.d.c[x24Var3.f] : tgaVar2.e[x24Var3.f4540h];
                            if (j17 < j16) {
                                x24Var2 = x24Var3;
                                j16 = j17;
                            }
                        }
                        i14++;
                        c3 = c4;
                    }
                    c = c3;
                    i2 = 8;
                    if (x24Var2 != null) {
                        int i15 = (int) ((!x24Var2.l ? x24Var2.d.c[x24Var2.f] : x24Var2.b.e[x24Var2.f4540h]) - ((z72) ei3Var).d);
                        if (i15 < 0) {
                            hw6.u0();
                            i15 = 0;
                        }
                        ((z72) ei3Var).skipFully(i15);
                        this.v = x24Var2;
                        x24Var = x24Var2;
                        break loop0;
                    }
                    int i16 = (int) (this.q - ((z72) ei3Var).d);
                    if (i16 < 0) {
                        throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                    }
                    ((z72) ei3Var).skipFully(i16);
                    this.l = 0;
                    this.o = 0;
                } else {
                    int size3 = sparseArray.size();
                    x24 x24Var4 = null;
                    for (int i17 = 0; i17 < size3; i17++) {
                        tga tgaVar3 = ((x24) sparseArray.valueAt(i17)).b;
                        if (tgaVar3.l) {
                            long j18 = tgaVar3.b;
                            if (j18 < j15) {
                                x24Var4 = (x24) sparseArray.valueAt(i17);
                                j15 = j18;
                            }
                        }
                    }
                    if (x24Var4 == null) {
                        this.l = 3;
                    } else {
                        int i18 = (int) (j15 - ((z72) ei3Var).d);
                        if (i18 < 0) {
                            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
                        }
                        z72 z72Var = (z72) ei3Var;
                        z72Var.skipFully(i18);
                        tga tgaVar4 = x24Var4.b;
                        hl7 hl7Var5 = (hl7) tgaVar4.q;
                        z72Var.readFully(hl7Var5.a, 0, hl7Var5.c, false);
                        hl7Var5.A(0);
                        tgaVar4.l = false;
                    }
                }
            }
        }
        tga tgaVar5 = x24Var.b;
        if (this.l == 3) {
            int i19 = !x24Var.l ? x24Var.d.d[x24Var.f] : tgaVar5.g[x24Var.f];
            this.w = i19;
            if (x24Var.f < x24Var.f4541i) {
                ((z72) ei3Var).skipFully(i19);
                rga rgaVarA = x24Var.a();
                if (rgaVarA != null) {
                    hl7 hl7Var6 = (hl7) tgaVar5.q;
                    int i20 = rgaVarA.d;
                    if (i20 != 0) {
                        hl7Var6.B(i20);
                    }
                    int i21 = x24Var.f;
                    if (tgaVar5.j && tgaVar5.k[i21]) {
                        hl7Var6.B(hl7Var6.v() * 6);
                    }
                }
                if (!x24Var.b()) {
                    this.v = null;
                }
                this.l = 3;
                return 0;
            }
            if (x24Var.d.a.g == 1) {
                this.w = i19 - 8;
                ((z72) ei3Var).skipFully(i2);
            }
            boolean zEquals = "audio/ac4".equals(x24Var.d.a.f.l);
            int i22 = this.w;
            if (zEquals) {
                this.x = x24Var.c(i22, 7);
                int i23 = this.w;
                hl7 hl7Var7 = this.g;
                d12.z(i23, hl7Var7);
                x24Var.a.d(7, hl7Var7);
                this.x += 7;
            } else {
                this.x = x24Var.c(i22, 0);
            }
            this.w += this.x;
            this.l = 4;
            this.y = 0;
        }
        fha fhaVar = x24Var.d;
        pga pgaVar = fhaVar.a;
        ?? r7 = x24Var.a;
        long j19 = x24Var.l ? tgaVar5.f4199h[x24Var.f] : fhaVar.f[x24Var.f];
        int i24 = pgaVar.j;
        ox3 ox3Var = pgaVar.f;
        if (i24 == 0) {
            while (true) {
                int i25 = this.x;
                int i26 = this.w;
                if (i25 >= i26) {
                    break;
                }
                this.x += r7.a(ei3Var, i26 - i25, false);
            }
        } else {
            ?? r9 = this.d;
            byte[] bArr2 = r9.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[c] = 0;
            int i27 = i24 + 1;
            int i28 = 4 - i24;
            while (this.x < this.w) {
                int i29 = this.y;
                if (i29 == 0) {
                    ((z72) ei3Var).readFully(bArr2, i28, i27, r10);
                    r9.A(r10);
                    int iD2 = r9.d();
                    if (iD2 < 1) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.y = iD2 - 1;
                    hl7 hl7Var8 = this.c;
                    hl7Var8.A(0);
                    r7.d(4, hl7Var8);
                    r7.d(1, r9);
                    if (this.C.length > 0) {
                        String str4 = ox3Var.l;
                        byte b = bArr2[4];
                        if ("video/avc".equals(str4)) {
                            i3 = i28;
                            c2 = 6;
                            if ((b & 31) != 6) {
                            }
                            z = true;
                            this.z = z;
                            this.x += 5;
                            this.w += i3;
                            r10 = 0;
                            i28 = i3;
                        } else {
                            i3 = i28;
                            c2 = 6;
                        }
                        if ("video/hevc".equals(str4) && ((b & 126) >> 1) == 39) {
                            z = true;
                        }
                        this.z = z;
                        this.x += 5;
                        this.w += i3;
                        r10 = 0;
                        i28 = i3;
                    } else {
                        i3 = i28;
                        c2 = 6;
                    }
                    z = false;
                    this.z = z;
                    this.x += 5;
                    this.w += i3;
                    r10 = 0;
                    i28 = i3;
                } else {
                    int i30 = i28;
                    if (this.z) {
                        hl7 hl7Var9 = this.e;
                        hl7Var9.x(i29);
                        ((z72) ei3Var).readFully(hl7Var9.a, 0, this.y, false);
                        r7.d(this.y, hl7Var9);
                        iA = this.y;
                        int iF0 = jna.f0(hl7Var9.a, hl7Var9.c);
                        hl7Var9.A("video/hevc".equals(ox3Var.l) ? 1 : 0);
                        hl7Var9.z(iF0);
                        e94.o(j19, hl7Var9, this.C);
                    } else {
                        iA = r7.a(ei3Var, i29, false);
                    }
                    this.x += iA;
                    this.y -= iA;
                    i28 = i30;
                    r9 = r9;
                    bArr2 = bArr2;
                    r10 = 0;
                }
            }
        }
        int i31 = x24Var.l ? tgaVar5.f4200i[x24Var.f] ? 1 : 0 : x24Var.d.g[x24Var.f];
        if (x24Var.a() != null) {
            i31 |= 1073741824;
        }
        int i32 = i31;
        rga rgaVarA2 = x24Var.a();
        long j20 = j19;
        r7.c(j20, i32, this.w, 0, rgaVarA2 != null ? rgaVarA2.c : null);
        while (!arrayDeque.isEmpty()) {
            v24 v24Var = (v24) arrayDeque.removeFirst();
            this.r -= v24Var.c;
            long j21 = v24Var.a;
            if (v24Var.b) {
                j21 += j20;
            }
            long j22 = j21;
            for (dha dhaVar3 : this.B) {
                dhaVar3.c(j22, 1, v24Var.c, this.r, null);
            }
        }
        if (!x24Var.b()) {
            this.v = null;
        }
        this.l = 3;
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.A = gi3Var;
        int i2 = 0;
        this.l = 0;
        this.o = 0;
        dha[] dhaVarArr = new dha[2];
        this.B = dhaVarArr;
        dha[] dhaVarArr2 = (dha[]) iya.A(dhaVarArr, 0);
        this.B = dhaVarArr2;
        for (dha dhaVar : dhaVarArr2) {
            dhaVar.b(F);
        }
        List list = this.a;
        this.C = new dha[list.size()];
        int i3 = 100;
        while (i2 < this.C.length) {
            int i4 = i3 + 1;
            dha dhaVarMo564track = this.A.mo564track(i3, 3);
            dhaVarMo564track.b((ox3) list.get(i2));
            this.C[i2] = dhaVarMo564track;
            i2++;
            i3 = i4;
        }
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        return iw6.X(ei3Var, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:236:0x0552  */
    public final void f(long j) throws ParserException {
        oa2 oa2Var;
        oa2 oa2Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        int i4;
        int i5;
        boolean z;
        while (true) {
            ArrayDeque arrayDeque = this.j;
            if (arrayDeque.isEmpty() || ((n10) arrayDeque.peek()).c != j) {
                break;
            }
            n10 n10Var = (n10) arrayDeque.pop();
            int i6 = n10Var.b;
            ArrayList arrayList3 = n10Var.e;
            ArrayList arrayList4 = n10Var.d;
            int i7 = 1;
            int i8 = 12;
            SparseArray sparseArray = this.b;
            if (i6 == 1836019574) {
                DrmInitData drmInitDataA = a(arrayList4);
                n10 n10VarG = n10Var.g(1836475768);
                n10VarG.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList5 = n10VarG.d;
                int size = arrayList5.size();
                long jR = C.TIME_UNSET;
                int i9 = 0;
                while (i9 < size) {
                    o10 o10Var = (o10) arrayList5.get(i9);
                    int i10 = o10Var.b;
                    hl7 hl7Var = o10Var.c;
                    if (i10 == 1953654136) {
                        hl7Var.A(i8);
                        Pair pairCreate = Pair.create(Integer.valueOf(hl7Var.d()), new oa2(hl7Var.d() - i7, hl7Var.d(), hl7Var.d(), hl7Var.d()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (oa2) pairCreate.second);
                    } else if (i10 == 1835362404) {
                        hl7Var.A(8);
                        jR = p10.f(hl7Var.d()) == 0 ? hl7Var.r() : hl7Var.u();
                    }
                    i9++;
                    i8 = 12;
                    i7 = 1;
                }
                ArrayList arrayListE = u10.e(n10Var, new m64(), jR, drmInitDataA, false, false, new ho3(this, 19));
                int size2 = arrayListE.size();
                if (sparseArray.size() == 0) {
                    for (int i11 = 0; i11 < size2; i11++) {
                        fha fhaVar = (fha) arrayListE.get(i11);
                        pga pgaVar = fhaVar.a;
                        gi3 gi3Var = this.A;
                        int i12 = pgaVar.b;
                        int i13 = pgaVar.a;
                        dha dhaVarMo564track = gi3Var.mo564track(i11, i12);
                        if (sparseArray2.size() == 1) {
                            oa2Var = (oa2) sparseArray2.valueAt(0);
                        } else {
                            oa2Var = (oa2) sparseArray2.get(i13);
                            oa2Var.getClass();
                        }
                        sparseArray.put(i13, new x24(dhaVarMo564track, fhaVar, oa2Var));
                        this.t = Math.max(this.t, pgaVar.e);
                    }
                    this.A.endTracks();
                } else {
                    jna.h(sparseArray.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        fha fhaVar2 = (fha) arrayListE.get(i14);
                        pga pgaVar2 = fhaVar2.a;
                        x24 x24Var = (x24) sparseArray.get(pgaVar2.a);
                        int i15 = pgaVar2.a;
                        if (sparseArray2.size() == 1) {
                            oa2Var2 = (oa2) sparseArray2.valueAt(0);
                        } else {
                            oa2Var2 = (oa2) sparseArray2.get(i15);
                            oa2Var2.getClass();
                        }
                        x24Var.d = fhaVar2;
                        x24Var.e = oa2Var2;
                        x24Var.a.b(fhaVar2.a.f);
                        x24Var.d();
                    }
                }
            } else if (i6 == 1836019558) {
                int size3 = arrayList3.size();
                int i16 = 0;
                while (i16 < size3) {
                    n10 n10Var2 = (n10) arrayList3.get(i16);
                    if (n10Var2.b == 1953653094) {
                        o10 o10VarH = n10Var2.h(1952868452);
                        ArrayList arrayList6 = n10Var2.d;
                        o10VarH.getClass();
                        hl7 hl7Var2 = o10VarH.c;
                        hl7Var2.A(8);
                        int iD = hl7Var2.d();
                        x24 x24Var2 = (x24) sparseArray.get(hl7Var2.d());
                        if (x24Var2 == null) {
                            x24Var2 = null;
                        } else {
                            tga tgaVar = x24Var2.b;
                            if ((iD & 1) != 0) {
                                long jU = hl7Var2.u();
                                tgaVar.a = jU;
                                tgaVar.b = jU;
                            }
                            oa2 oa2Var3 = x24Var2.e;
                            tgaVar.o = new oa2((iD & 2) != 0 ? hl7Var2.d() - 1 : oa2Var3.a, (iD & 8) != 0 ? hl7Var2.d() : oa2Var3.b, (iD & 16) != 0 ? hl7Var2.d() : oa2Var3.c, (iD & 32) != 0 ? hl7Var2.d() : oa2Var3.d);
                        }
                        if (x24Var2 != null) {
                            tga tgaVar2 = x24Var2.b;
                            long j2 = tgaVar2.m;
                            boolean z2 = tgaVar2.n;
                            x24Var2.d();
                            x24Var2.l = true;
                            o10 o10VarH2 = n10Var2.h(1952867444);
                            if (o10VarH2 != null) {
                                hl7 hl7Var3 = o10VarH2.c;
                                hl7Var3.A(8);
                                tgaVar2.m = p10.f(hl7Var3.d()) == 1 ? hl7Var3.u() : hl7Var3.r();
                                tgaVar2.n = true;
                            } else {
                                tgaVar2.m = j2;
                                tgaVar2.n = z2;
                            }
                            int size4 = arrayList6.size();
                            int i17 = 0;
                            int i18 = 0;
                            int i19 = 0;
                            while (true) {
                                i4 = 1953658222;
                                if (i17 >= size4) {
                                    break;
                                }
                                o10 o10Var2 = (o10) arrayList6.get(i17);
                                int i20 = size3;
                                if (o10Var2.b == 1953658222) {
                                    hl7 hl7Var4 = o10Var2.c;
                                    hl7Var4.A(12);
                                    int iT = hl7Var4.t();
                                    if (iT > 0) {
                                        i19 += iT;
                                        i18++;
                                    }
                                }
                                i17++;
                                size3 = i20;
                            }
                            i2 = size3;
                            x24Var2.f4540h = 0;
                            x24Var2.g = 0;
                            x24Var2.f = 0;
                            tgaVar2.c = i18;
                            tgaVar2.d = i19;
                            if (tgaVar2.f.length < i18) {
                                tgaVar2.e = new long[i18];
                                tgaVar2.f = new int[i18];
                            }
                            if (tgaVar2.g.length < i19) {
                                int i21 = (i19 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
                                tgaVar2.g = new int[i21];
                                tgaVar2.f4199h = new long[i21];
                                tgaVar2.f4200i = new boolean[i21];
                                tgaVar2.k = new boolean[i21];
                            }
                            int i22 = 0;
                            int i23 = 0;
                            int i24 = 0;
                            while (true) {
                                long j3 = 0;
                                if (i22 >= size4) {
                                    arrayList = arrayList3;
                                    arrayList2 = arrayList4;
                                    i3 = i16;
                                    pga pgaVar3 = x24Var2.d.a;
                                    oa2 oa2Var4 = (oa2) tgaVar2.o;
                                    oa2Var4.getClass();
                                    rga rgaVar = pgaVar3.k[oa2Var4.a];
                                    o10 o10VarH3 = n10Var2.h(1935763834);
                                    if (o10VarH3 != null) {
                                        rgaVar.getClass();
                                        hl7 hl7Var5 = o10VarH3.c;
                                        int i25 = rgaVar.d;
                                        hl7Var5.A(8);
                                        if ((hl7Var5.d() & 1) == 1) {
                                            hl7Var5.B(8);
                                        }
                                        int iQ = hl7Var5.q();
                                        int iT2 = hl7Var5.t();
                                        if (iT2 > tgaVar2.d) {
                                            StringBuilder sbM = js1.m(iT2, "Saiz sample count ", " is greater than fragment sample count");
                                            sbM.append(tgaVar2.d);
                                            throw ParserException.createForMalformedContainer(sbM.toString(), null);
                                        }
                                        if (iQ == 0) {
                                            boolean[] zArr = tgaVar2.k;
                                            i5 = 0;
                                            for (int i26 = 0; i26 < iT2; i26++) {
                                                int iQ2 = hl7Var5.q();
                                                i5 += iQ2;
                                                zArr[i26] = iQ2 > i25;
                                            }
                                            z = false;
                                        } else {
                                            boolean z3 = iQ > i25;
                                            i5 = iQ * iT2;
                                            z = false;
                                            Arrays.fill(tgaVar2.k, 0, iT2, z3);
                                        }
                                        Arrays.fill(tgaVar2.k, iT2, tgaVar2.d, z);
                                        if (i5 > 0) {
                                            ((hl7) tgaVar2.q).x(i5);
                                            tgaVar2.j = true;
                                            tgaVar2.l = true;
                                        }
                                    }
                                    o10 o10VarH4 = n10Var2.h(1935763823);
                                    if (o10VarH4 != null) {
                                        hl7 hl7Var6 = o10VarH4.c;
                                        hl7Var6.A(8);
                                        int iD2 = hl7Var6.d();
                                        if ((iD2 & 1) == 1) {
                                            hl7Var6.B(8);
                                        }
                                        int iT3 = hl7Var6.t();
                                        if (iT3 != 1) {
                                            throw ParserException.createForMalformedContainer("Unexpected saio entry count: " + iT3, null);
                                        }
                                        tgaVar2.b += p10.f(iD2) == 0 ? hl7Var6.r() : hl7Var6.u();
                                    }
                                    byte[] bArr = null;
                                    o10 o10VarH5 = n10Var2.h(1936027235);
                                    if (o10VarH5 != null) {
                                        e(o10VarH5.c, 0, tgaVar2);
                                    }
                                    String str = rgaVar != null ? rgaVar.b : null;
                                    hl7 hl7Var7 = null;
                                    hl7 hl7Var8 = null;
                                    for (int i27 = 0; i27 < arrayList6.size(); i27++) {
                                        o10 o10Var3 = (o10) arrayList6.get(i27);
                                        hl7 hl7Var9 = o10Var3.c;
                                        int i28 = o10Var3.b;
                                        if (i28 == 1935828848) {
                                            hl7Var9.A(12);
                                            if (hl7Var9.d() == 1936025959) {
                                                hl7Var7 = hl7Var9;
                                            }
                                        } else if (i28 == 1936158820) {
                                            hl7Var9.A(12);
                                            if (hl7Var9.d() == 1936025959) {
                                                hl7Var8 = hl7Var9;
                                            }
                                        }
                                    }
                                    if (hl7Var7 != null && hl7Var8 != null) {
                                        hl7Var7.A(8);
                                        int iF = p10.f(hl7Var7.d());
                                        hl7Var7.B(4);
                                        if (iF == 1) {
                                            hl7Var7.B(4);
                                        }
                                        if (hl7Var7.d() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        hl7Var8.A(8);
                                        int iF2 = p10.f(hl7Var8.d());
                                        hl7Var8.B(4);
                                        if (iF2 == 1) {
                                            if (hl7Var8.r() == 0) {
                                                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iF2 >= 2) {
                                            hl7Var8.B(4);
                                        }
                                        if (hl7Var8.r() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        hl7Var8.B(1);
                                        int iQ3 = hl7Var8.q();
                                        int i29 = (iQ3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                        int i30 = iQ3 & 15;
                                        boolean z4 = hl7Var8.q() == 1;
                                        if (z4) {
                                            int iQ4 = hl7Var8.q();
                                            byte[] bArr2 = new byte[16];
                                            hl7Var8.c(bArr2, 0, 16);
                                            if (iQ4 == 0) {
                                                int iQ5 = hl7Var8.q();
                                                bArr = new byte[iQ5];
                                                hl7Var8.c(bArr, 0, iQ5);
                                            }
                                            tgaVar2.j = true;
                                            tgaVar2.p = new rga(z4, str, iQ4, bArr2, i29, i30, bArr);
                                        }
                                    }
                                    int size5 = arrayList6.size();
                                    for (int i31 = 0; i31 < size5; i31++) {
                                        o10 o10Var4 = (o10) arrayList6.get(i31);
                                        if (o10Var4.b == 1970628964) {
                                            hl7 hl7Var10 = o10Var4.c;
                                            hl7Var10.A(8);
                                            byte[] bArr3 = this.f;
                                            hl7Var10.c(bArr3, 0, 16);
                                            if (Arrays.equals(bArr3, E)) {
                                                e(hl7Var10, 16, tgaVar2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                o10 o10Var5 = (o10) arrayList6.get(i22);
                                if (o10Var5.b == i4) {
                                    int i32 = i23 + 1;
                                    hl7 hl7Var11 = o10Var5.c;
                                    hl7Var11.A(8);
                                    int iD3 = hl7Var11.d();
                                    pga pgaVar4 = x24Var2.d.a;
                                    oa2 oa2Var5 = (oa2) tgaVar2.o;
                                    int i33 = iya.a;
                                    tgaVar2.f[i23] = hl7Var11.t();
                                    long[] jArr = tgaVar2.e;
                                    long j4 = tgaVar2.a;
                                    jArr[i23] = j4;
                                    if ((iD3 & 1) != 0) {
                                        jArr[i23] = j4 + ((long) hl7Var11.d());
                                    }
                                    boolean z5 = (iD3 & 4) != 0;
                                    int iD4 = oa2Var5.d;
                                    if (z5) {
                                        iD4 = hl7Var11.d();
                                    }
                                    boolean z6 = z5;
                                    boolean z7 = (iD3 & 256) != 0;
                                    boolean z8 = (iD3 & 512) != 0;
                                    boolean z9 = (iD3 & 1024) != 0;
                                    boolean z10 = (iD3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0;
                                    boolean z11 = z9;
                                    long[] jArr2 = pgaVar4.f3884h;
                                    int i34 = iD4;
                                    if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
                                        j3 = pgaVar4.f3885i[0];
                                    }
                                    int[] iArr = tgaVar2.g;
                                    long[] jArr3 = tgaVar2.f4199h;
                                    boolean[] zArr2 = tgaVar2.f4200i;
                                    int i35 = tgaVar2.f[i23] + i24;
                                    long j5 = pgaVar4.c;
                                    long j6 = tgaVar2.m;
                                    while (i24 < i35) {
                                        int iD5 = z7 ? hl7Var11.d() : oa2Var5.b;
                                        int i36 = i35;
                                        if (iD5 < 0) {
                                            throw ParserException.createForMalformedContainer("Unexpected negative value: " + iD5, null);
                                        }
                                        int iD6 = z8 ? hl7Var11.d() : oa2Var5.c;
                                        if (iD6 < 0) {
                                            throw ParserException.createForMalformedContainer("Unexpected negative value: " + iD6, null);
                                        }
                                        int iD7 = z11 ? hl7Var11.d() : (i24 == 0 && z6) ? i34 : oa2Var5.d;
                                        long jD = iya.D((((long) (z10 ? hl7Var11.d() : 0)) + j6) - j3, 1000000L, j5);
                                        jArr3[i24] = jD;
                                        if (!tgaVar2.n) {
                                            jArr3[i24] = jD + x24Var2.d.f2770h;
                                        }
                                        iArr[i24] = iD6;
                                        zArr2[i24] = ((iD7 >> 16) & 1) == 0;
                                        j6 += (long) iD5;
                                        i24++;
                                        i35 = i36;
                                        jArr3 = jArr3;
                                        oa2Var5 = oa2Var5;
                                    }
                                    tgaVar2.m = j6;
                                    i23 = i32;
                                    i24 = i35;
                                }
                                i22++;
                                size4 = size4;
                                arrayList3 = arrayList3;
                                arrayList4 = arrayList4;
                                i16 = i16;
                                i4 = 1953658222;
                            }
                        } else {
                            i2 = size3;
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            i3 = i16;
                        }
                    } else {
                        i2 = size3;
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i3 = i16;
                    }
                    i16 = i3 + 1;
                    size3 = i2;
                    arrayList3 = arrayList;
                    arrayList4 = arrayList2;
                }
                DrmInitData drmInitDataA2 = a(arrayList4);
                if (drmInitDataA2 != null) {
                    int size6 = sparseArray.size();
                    for (int i37 = 0; i37 < size6; i37++) {
                        x24 x24Var3 = (x24) sparseArray.valueAt(i37);
                        pga pgaVar5 = x24Var3.d.a;
                        oa2 oa2Var6 = (oa2) x24Var3.b.o;
                        int i38 = iya.a;
                        rga rgaVar2 = pgaVar5.k[oa2Var6.a];
                        DrmInitData drmInitDataCopyWithSchemeType = drmInitDataA2.copyWithSchemeType(rgaVar2 != null ? rgaVar2.b : null);
                        nx3 nx3VarA = x24Var3.d.a.f.a();
                        nx3VarA.n = drmInitDataCopyWithSchemeType;
                        x24Var3.a.b(new ox3(nx3VarA));
                    }
                }
                if (this.s != C.TIME_UNSET) {
                    int size7 = sparseArray.size();
                    for (int i39 = 0; i39 < size7; i39++) {
                        x24 x24Var4 = (x24) sparseArray.valueAt(i39);
                        long j7 = this.s;
                        int i40 = x24Var4.f;
                        while (true) {
                            tga tgaVar3 = x24Var4.b;
                            if (i40 >= tgaVar3.d || tgaVar3.f4199h[i40] >= j7) {
                                break;
                            }
                            if (tgaVar3.f4200i[i40]) {
                                x24Var4.f4541i = i40;
                            }
                            i40++;
                        }
                    }
                    this.s = C.TIME_UNSET;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((n10) arrayDeque.peek()).e.add(n10Var);
            }
        }
        this.l = 0;
        this.o = 0;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((x24) sparseArray.valueAt(i2)).d();
        }
        this.k.clear();
        this.r = 0;
        this.s = j2;
        this.j.clear();
        this.l = 0;
        this.o = 0;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
