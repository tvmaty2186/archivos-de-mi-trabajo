package androidx.compose.material;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import defpackage.al1;
import defpackage.bm6;
import defpackage.cba;
import defpackage.ck6;
import defpackage.i9a;
import defpackage.kd1;
import defpackage.l43;
import defpackage.mv3;
import defpackage.pv3;
import defpackage.raa;
import defpackage.rb8;
import defpackage.to8;
import defpackage.uu3;
import defpackage.xaa;
import defpackage.z8a;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final l43 a = new l43(ck6.e, new Function0<xaa>() { // from class: androidx.compose.material.TextKt$LocalTextStyle$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final xaa invoke() {
            xaa xaaVar = xaa.c;
            return xaa.c;
        }
    });

    public static final void a(final xaa xaaVar, final Function2 function2, al1 al1Var, final int i2) {
        int i3;
        xaaVar.getClass();
        function2.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1772272796);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(xaaVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(function2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && dVar.x()) {
            dVar.J();
        } else {
            l43 l43Var = a;
            androidx.compose.runtime.e.a(new rb8[]{l43Var.a(((xaa) dVar.j(l43Var)).a(xaaVar))}, function2, dVar, (i3 & 112) | 8);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$ProvideTextStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                i.a(xaaVar, function2, al1Var2, i2 | 1);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0141  */
    /* JADX WARN: Code duplicated, block: B:102:0x014b  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0156  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0161  */
    /* JADX WARN: Code duplicated, block: B:112:0x0167  */
    /* JADX WARN: Code duplicated, block: B:113:0x016a  */
    /* JADX WARN: Code duplicated, block: B:115:0x016f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0177  */
    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0182  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:125:0x018f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0194  */
    /* JADX WARN: Code duplicated, block: B:130:0x019d  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01be  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01db  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:163:0x0201  */
    /* JADX WARN: Code duplicated, block: B:167:0x020c  */
    /* JADX WARN: Code duplicated, block: B:170:0x021a  */
    /* JADX WARN: Code duplicated, block: B:176:0x024b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0255  */
    /* JADX WARN: Code duplicated, block: B:185:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x027e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0281  */
    /* JADX WARN: Code duplicated, block: B:189:0x0285  */
    /* JADX WARN: Code duplicated, block: B:190:0x0288  */
    /* JADX WARN: Code duplicated, block: B:192:0x028c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0291  */
    /* JADX WARN: Code duplicated, block: B:197:0x0294  */
    /* JADX WARN: Code duplicated, block: B:199:0x0297  */
    /* JADX WARN: Code duplicated, block: B:201:0x029a  */
    /* JADX WARN: Code duplicated, block: B:202:0x029d  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:205:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:211:0x02af  */
    /* JADX WARN: Code duplicated, block: B:214:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:218:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:220:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:221:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:223:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:224:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:228:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:232:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:234:0x0303  */
    /* JADX WARN: Code duplicated, block: B:235:0x0308  */
    /* JADX WARN: Code duplicated, block: B:239:0x0398 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:240:0x0399  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    /* JADX WARN: Code duplicated, block: B:91:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x012a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0132  */
    /* JADX WARN: Code duplicated, block: B:98:0x013b  */
    public static final void b(final String str, bm6 bm6Var, long j, long j2, mv3 mv3Var, pv3 pv3Var, uu3 uu3Var, long j3, i9a i9aVar, z8a z8aVar, long j4, int i2, boolean z, int i3, Function1 function1, xaa xaaVar, al1 al1Var, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        long j5;
        int i11;
        int i12;
        mv3 mv3Var2;
        int i13;
        int i14;
        int i15;
        pv3 pv3Var2;
        int i16;
        int i17;
        uu3 uu3Var2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z2;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        bm6 bm6Var2;
        long j6;
        long j7;
        i9a i9aVar2;
        z8a z8aVar2;
        long j8;
        int i38;
        boolean z3;
        int i39;
        Function1 function2;
        xaa xaaVar2;
        long j9;
        long jA;
        bm6 bm6Var3;
        androidx.compose.runtime.d dVar;
        final z8a z8aVar3;
        final pv3 pv3Var3;
        final int i40;
        final Function1 function3;
        final mv3 mv3Var3;
        final boolean z4;
        final uu3 uu3Var3;
        final i9a i9aVar3;
        final long j10;
        final long j11;
        final int i41;
        final long j12;
        final xaa xaaVar3;
        to8 to8VarR;
        str.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(-366126944);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i7 = (dVar2.e(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i42 = i6 & 2;
        if (i42 == 0) {
            if ((i4 & 112) == 0) {
                i7 |= dVar2.e(bm6Var) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                i7 |= 384;
            } else if ((i4 & 896) == 0) {
                if (dVar2.d(j)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                i7 |= 3072;
                j5 = j2;
            } else {
                j5 = j2;
                if ((i4 & 7168) == 0) {
                    if (dVar2.d(j5)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
            }
            i12 = i6 & 16;
            if (i12 != 0) {
                i7 |= 24576;
                mv3Var2 = mv3Var;
            } else {
                mv3Var2 = mv3Var;
                if ((i4 & 57344) == 0) {
                    if (dVar2.e(mv3Var2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 32;
            i15 = 65536;
            if (i14 != 0) {
                i7 |= 196608;
                pv3Var2 = pv3Var;
            } else {
                pv3Var2 = pv3Var;
                if ((i4 & 458752) == 0) {
                    if (dVar2.e(pv3Var2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i7 |= i16;
                }
            }
            i17 = i6 & 64;
            if (i17 != 0) {
                i7 |= 1572864;
                uu3Var2 = uu3Var;
            } else {
                uu3Var2 = uu3Var;
                if ((i4 & 3670016) == 0) {
                    if (dVar2.e(uu3Var2)) {
                        i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
            }
            i19 = i6 & 128;
            if (i19 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 29360128) == 0) {
                if (dVar2.d(j3)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 234881024) == 0) {
                if (dVar2.e(i9aVar)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i7 |= i22;
            }
            i23 = i6 & 512;
            if (i23 != 0) {
                if ((i4 & 1879048192) == 0) {
                    if (dVar2.e(z8aVar)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i7 |= i24;
                }
                i25 = i6 & 1024;
                if (i25 != 0) {
                    i26 = i5 | 6;
                } else if ((i5 & 14) == 0) {
                    if (dVar2.d(j4)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i5 | i27;
                } else {
                    i26 = i5;
                }
                i28 = i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i5 & 112) != 0) {
                    if (dVar2.c(i2)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i6 & 4096;
                if (i31 != 0) {
                    if ((i5 & 896) == 0) {
                        z2 = z;
                        if (dVar2.f(z2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i6 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i5 & 7168) == 0) {
                            i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i6 & 16384;
                    if (i36 != 0) {
                        if ((i5 & 57344) == 0) {
                            i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                        }
                        if ((i5 & 458752) != 0) {
                            if ((i6 & 32768) == 0 && dVar2.e(xaaVar)) {
                                i15 = 131072;
                            }
                            i37 |= i15;
                        }
                        if ((i7 & 1533916891) != 306783378 && (i37 & 374491) == 74898 && dVar2.x()) {
                            dVar2.J();
                            j6 = j;
                            i9aVar3 = i9aVar;
                            i41 = i2;
                            i40 = i3;
                            function3 = function1;
                            xaaVar3 = xaaVar;
                            dVar = dVar2;
                            z4 = z2;
                            mv3Var3 = mv3Var2;
                            j10 = j5;
                            pv3Var3 = pv3Var2;
                            uu3Var3 = uu3Var2;
                            bm6Var3 = bm6Var;
                            j11 = j3;
                            z8aVar3 = z8aVar;
                            j12 = j4;
                        } else {
                            dVar2.L();
                            if ((i4 & 1) != 0 || dVar2.w()) {
                                if (i42 != 0) {
                                    bm6Var2 = zl6.a;
                                } else {
                                    bm6Var2 = bm6Var;
                                }
                                if (i8 != 0) {
                                    j6 = kd1.f3479i;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = cba.c;
                                }
                                if (i12 != 0) {
                                    mv3Var2 = null;
                                }
                                if (i14 != 0) {
                                    pv3Var2 = null;
                                }
                                if (i17 != 0) {
                                    uu3Var2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = cba.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    i9aVar2 = null;
                                } else {
                                    i9aVar2 = i9aVar;
                                }
                                z8aVar2 = i23 == 0 ? z8aVar : null;
                                if (i25 != 0) {
                                    j8 = cba.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i38 = 1;
                                } else {
                                    i38 = i2;
                                }
                                z3 = i31 == 0 ? z2 : true;
                                if (i33 != 0) {
                                    i39 = Integer.MAX_VALUE;
                                } else {
                                    i39 = i3;
                                }
                                if (i36 != 0) {
                                    function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((raa) obj);
                                            return Unit.a;
                                        }

                                        public final void invoke(@NotNull raa raaVar) {
                                            raaVar.getClass();
                                        }
                                    };
                                } else {
                                    function2 = function1;
                                }
                                if ((i6 & 32768) != 0) {
                                    xaaVar2 = (xaa) dVar2.j(a);
                                    i37 &= -458753;
                                } else {
                                    xaaVar2 = xaaVar;
                                }
                            } else {
                                dVar2.J();
                                if ((i6 & 32768) != 0) {
                                    i37 &= -458753;
                                }
                                bm6Var2 = bm6Var;
                                j6 = j;
                                j7 = j3;
                                i9aVar2 = i9aVar;
                                z8aVar2 = z8aVar;
                                j8 = j4;
                                i38 = i2;
                                i39 = i3;
                                xaaVar2 = xaaVar;
                                z3 = z2;
                                function2 = function1;
                            }
                            dVar2.q();
                            bm6 bm6Var4 = bm6Var2;
                            dVar2.O(1557613088);
                            j9 = kd1.f3479i;
                            if (j6 != j9) {
                                jA = j6;
                            } else {
                                jA = xaaVar2.a.a.a();
                                if (jA == j9) {
                                    jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                                }
                            }
                            dVar2.p(false);
                            int i43 = i37 << 9;
                            int i44 = i39;
                            Function1 function4 = function2;
                            androidx.compose.foundation.text.a.a(str, bm6Var4, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function4, i38, z3, i44, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016), 0);
                            bm6Var3 = bm6Var4;
                            dVar = dVar2;
                            pv3 pv3Var4 = pv3Var2;
                            z8aVar3 = z8aVar2;
                            pv3Var3 = pv3Var4;
                            i40 = i44;
                            function3 = function4;
                            mv3Var3 = mv3Var2;
                            z4 = z3;
                            uu3Var3 = uu3Var2;
                            i9aVar3 = i9aVar2;
                            j10 = j5;
                            j11 = j7;
                            i41 = i38;
                            j12 = j8;
                            xaaVar3 = xaaVar2;
                        }
                        to8VarR = dVar.r();
                        if (to8VarR == null) {
                            return;
                        }
                        final bm6 bm6Var5 = bm6Var3;
                        final long j13 = j6;
                        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public final void invoke(@Nullable al1 al1Var2, int i45) {
                                i.b(str, bm6Var5, j13, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((al1) obj, ((Number) obj2).intValue());
                                return Unit.a;
                            }
                        };
                    }
                    i35 |= 24576;
                    i37 = i35;
                    if ((i5 & 458752) != 0) {
                        if ((i6 & 32768) == 0) {
                            i15 = 131072;
                        }
                        i37 |= i15;
                    }
                    if ((i7 & 1533916891) != 306783378) {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var6 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i45 = i37 << 9;
                        int i46 = i39;
                        Function1 function5 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var6, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function5, i38, z3, i46, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i45 & 57344) | (i45 & 458752) | (i45 & 3670016), 0);
                        bm6Var3 = bm6Var6;
                        dVar = dVar2;
                        pv3 pv3Var5 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var5;
                        i40 = i46;
                        function3 = function5;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    } else {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var7 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i47 = i37 << 9;
                        int i48 = i39;
                        Function1 function6 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var7, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function6, i38, z3, i48, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i47 & 57344) | (i47 & 458752) | (i47 & 3670016), 0);
                        bm6Var3 = bm6Var7;
                        dVar = dVar2;
                        pv3 pv3Var6 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var6;
                        i40 = i48;
                        function3 = function6;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    }
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    final bm6 bm6Var8 = bm6Var3;
                    final long j14 = j6;
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i49) {
                            i.b(str, bm6Var8, j14, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i30 |= 384;
                z2 = z;
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 7168) == 0) {
                        i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    if ((i5 & 57344) == 0) {
                        i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                    }
                    if ((i5 & 458752) != 0) {
                        if ((i6 & 32768) == 0) {
                            i15 = 131072;
                        }
                        i37 |= i15;
                    }
                    if ((i7 & 1533916891) != 306783378) {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var9 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i49 = i37 << 9;
                        int i410 = i39;
                        Function1 function7 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var9, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function7, i38, z3, i410, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i49 & 57344) | (i49 & 458752) | (i49 & 3670016), 0);
                        bm6Var3 = bm6Var9;
                        dVar = dVar2;
                        pv3 pv3Var7 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var7;
                        i40 = i410;
                        function3 = function7;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    } else {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var10 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i411 = i37 << 9;
                        int i412 = i39;
                        Function1 function8 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var10, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function8, i38, z3, i412, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411 & 57344) | (i411 & 458752) | (i411 & 3670016), 0);
                        bm6Var3 = bm6Var10;
                        dVar = dVar2;
                        pv3 pv3Var8 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var8;
                        i40 = i412;
                        function3 = function8;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    }
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    final bm6 bm6Var11 = bm6Var3;
                    final long j15 = j6;
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i413) {
                            i.b(str, bm6Var11, j15, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i35 |= 24576;
                i37 = i35;
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var12 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i413 = i37 << 9;
                    int i414 = i39;
                    Function1 function9 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var12, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function9, i38, z3, i414, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016), 0);
                    bm6Var3 = bm6Var12;
                    dVar = dVar2;
                    pv3 pv3Var9 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var9;
                    i40 = i414;
                    function3 = function9;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var13 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i415 = i37 << 9;
                    int i416 = i39;
                    Function1 function10 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var13, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function10, i38, z3, i416, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i415 & 57344) | (i415 & 458752) | (i415 & 3670016), 0);
                    bm6Var3 = bm6Var13;
                    dVar = dVar2;
                    pv3 pv3Var10 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var10;
                    i40 = i416;
                    function3 = function10;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var14 = bm6Var3;
                final long j16 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i417) {
                        i.b(str, bm6Var14, j16, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i7 |= 805306368;
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 14) == 0) {
                if (dVar2.d(j4)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i5 & 112) != 0) {
                if (dVar2.c(i2)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                if ((i5 & 896) == 0) {
                    z2 = z;
                    if (dVar2.f(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 7168) == 0) {
                        i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    if ((i5 & 57344) == 0) {
                        i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                    }
                    if ((i5 & 458752) != 0) {
                        if ((i6 & 32768) == 0) {
                            i15 = 131072;
                        }
                        i37 |= i15;
                    }
                    if ((i7 & 1533916891) != 306783378) {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var15 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i417 = i37 << 9;
                        int i418 = i39;
                        Function1 function11 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var15, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function11, i38, z3, i418, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i417 & 57344) | (i417 & 458752) | (i417 & 3670016), 0);
                        bm6Var3 = bm6Var15;
                        dVar = dVar2;
                        pv3 pv3Var11 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var11;
                        i40 = i418;
                        function3 = function11;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    } else {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var16 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i419 = i37 << 9;
                        int i4110 = i39;
                        Function1 function12 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var16, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function12, i38, z3, i4110, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i419 & 57344) | (i419 & 458752) | (i419 & 3670016), 0);
                        bm6Var3 = bm6Var16;
                        dVar = dVar2;
                        pv3 pv3Var12 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var12;
                        i40 = i4110;
                        function3 = function12;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    }
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    final bm6 bm6Var17 = bm6Var3;
                    final long j17 = j6;
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i4111) {
                            i.b(str, bm6Var17, j17, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i35 |= 24576;
                i37 = i35;
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var18 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i4111 = i37 << 9;
                    int i4112 = i39;
                    Function1 function13 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var18, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function13, i38, z3, i4112, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111 & 57344) | (i4111 & 458752) | (i4111 & 3670016), 0);
                    bm6Var3 = bm6Var18;
                    dVar = dVar2;
                    pv3 pv3Var13 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var13;
                    i40 = i4112;
                    function3 = function13;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var19 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i4113 = i37 << 9;
                    int i4114 = i39;
                    Function1 function14 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var19, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function14, i38, z3, i4114, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4113 & 57344) | (i4113 & 458752) | (i4113 & 3670016), 0);
                    bm6Var3 = bm6Var19;
                    dVar = dVar2;
                    pv3 pv3Var14 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var14;
                    i40 = i4114;
                    function3 = function14;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var110 = bm6Var3;
                final long j18 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i4115) {
                        i.b(str, bm6Var110, j18, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i30 |= 384;
            z2 = z;
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 7168) == 0) {
                    i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                if ((i5 & 57344) == 0) {
                    i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                }
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var111 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i4115 = i37 << 9;
                    int i4116 = i39;
                    Function1 function15 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var111, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function15, i38, z3, i4116, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4115 & 57344) | (i4115 & 458752) | (i4115 & 3670016), 0);
                    bm6Var3 = bm6Var111;
                    dVar = dVar2;
                    pv3 pv3Var15 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var15;
                    i40 = i4116;
                    function3 = function15;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var112 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i4117 = i37 << 9;
                    int i4118 = i39;
                    Function1 function16 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var112, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function16, i38, z3, i4118, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4117 & 57344) | (i4117 & 458752) | (i4117 & 3670016), 0);
                    bm6Var3 = bm6Var112;
                    dVar = dVar2;
                    pv3 pv3Var16 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var16;
                    i40 = i4118;
                    function3 = function16;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var113 = bm6Var3;
                final long j19 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i4119) {
                        i.b(str, bm6Var113, j19, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i35 |= 24576;
            i37 = i35;
            if ((i5 & 458752) != 0) {
                if ((i6 & 32768) == 0) {
                    i15 = 131072;
                }
                i37 |= i15;
            }
            if ((i7 & 1533916891) != 306783378) {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var114 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i4119 = i37 << 9;
                int i41110 = i39;
                Function1 function17 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var114, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function17, i38, z3, i41110, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4119 & 57344) | (i4119 & 458752) | (i4119 & 3670016), 0);
                bm6Var3 = bm6Var114;
                dVar = dVar2;
                pv3 pv3Var17 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var17;
                i40 = i41110;
                function3 = function17;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            } else {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var115 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i41111 = i37 << 9;
                int i41112 = i39;
                Function1 function18 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var115, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function18, i38, z3, i41112, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41111 & 57344) | (i41111 & 458752) | (i41111 & 3670016), 0);
                bm6Var3 = bm6Var115;
                dVar = dVar2;
                pv3 pv3Var18 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var18;
                i40 = i41112;
                function3 = function18;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            final bm6 bm6Var116 = bm6Var3;
            final long j110 = j6;
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i41113) {
                    i.b(str, bm6Var116, j110, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i7 |= 48;
        i8 = i6 & 4;
        if (i8 != 0) {
            i7 |= 384;
        } else if ((i4 & 896) == 0) {
            if (dVar2.d(j)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i7 |= i9;
        }
        i10 = i6 & 8;
        if (i10 != 0) {
            i7 |= 3072;
            j5 = j2;
        } else {
            j5 = j2;
            if ((i4 & 7168) == 0) {
                if (dVar2.d(j5)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i7 |= i11;
            }
        }
        i12 = i6 & 16;
        if (i12 != 0) {
            i7 |= 24576;
            mv3Var2 = mv3Var;
        } else {
            mv3Var2 = mv3Var;
            if ((i4 & 57344) == 0) {
                if (dVar2.e(mv3Var2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i7 |= i13;
            }
        }
        i14 = i6 & 32;
        i15 = 65536;
        if (i14 != 0) {
            i7 |= 196608;
            pv3Var2 = pv3Var;
        } else {
            pv3Var2 = pv3Var;
            if ((i4 & 458752) == 0) {
                if (dVar2.e(pv3Var2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i7 |= i16;
            }
        }
        i17 = i6 & 64;
        if (i17 != 0) {
            i7 |= 1572864;
            uu3Var2 = uu3Var;
        } else {
            uu3Var2 = uu3Var;
            if ((i4 & 3670016) == 0) {
                if (dVar2.e(uu3Var2)) {
                    i18 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
        }
        i19 = i6 & 128;
        if (i19 != 0) {
            i7 |= 12582912;
        } else if ((i4 & 29360128) == 0) {
            if (dVar2.d(j3)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i7 |= i20;
        }
        i21 = i6 & 256;
        if (i21 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 234881024) == 0) {
            if (dVar2.e(i9aVar)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i7 |= i22;
        }
        i23 = i6 & 512;
        if (i23 != 0) {
            if ((i4 & 1879048192) == 0) {
                if (dVar2.e(z8aVar)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i7 |= i24;
            }
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 14) == 0) {
                if (dVar2.d(j4)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i5 & 112) != 0) {
                if (dVar2.c(i2)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                if ((i5 & 896) == 0) {
                    z2 = z;
                    if (dVar2.f(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 7168) == 0) {
                        i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    if ((i5 & 57344) == 0) {
                        i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                    }
                    if ((i5 & 458752) != 0) {
                        if ((i6 & 32768) == 0) {
                            i15 = 131072;
                        }
                        i37 |= i15;
                    }
                    if ((i7 & 1533916891) != 306783378) {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var117 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i41113 = i37 << 9;
                        int i41114 = i39;
                        Function1 function19 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var117, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function19, i38, z3, i41114, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41113 & 57344) | (i41113 & 458752) | (i41113 & 3670016), 0);
                        bm6Var3 = bm6Var117;
                        dVar = dVar2;
                        pv3 pv3Var19 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var19;
                        i40 = i41114;
                        function3 = function19;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    } else {
                        dVar2.L();
                        if ((i4 & 1) != 0) {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        } else {
                            if (i42 != 0) {
                                bm6Var2 = zl6.a;
                            } else {
                                bm6Var2 = bm6Var;
                            }
                            if (i8 != 0) {
                                j6 = kd1.f3479i;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = cba.c;
                            }
                            if (i12 != 0) {
                                mv3Var2 = null;
                            }
                            if (i14 != 0) {
                                pv3Var2 = null;
                            }
                            if (i17 != 0) {
                                uu3Var2 = null;
                            }
                            if (i19 != 0) {
                                j7 = cba.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                i9aVar2 = null;
                            } else {
                                i9aVar2 = i9aVar;
                            }
                            if (i23 == 0) {
                            }
                            if (i25 != 0) {
                                j8 = cba.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i31 == 0) {
                            }
                            if (i33 != 0) {
                                i39 = Integer.MAX_VALUE;
                            } else {
                                i39 = i3;
                            }
                            if (i36 != 0) {
                                function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((raa) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull raa raaVar) {
                                        raaVar.getClass();
                                    }
                                };
                            } else {
                                function2 = function1;
                            }
                            if ((i6 & 32768) != 0) {
                                xaaVar2 = (xaa) dVar2.j(a);
                                i37 &= -458753;
                            } else {
                                xaaVar2 = xaaVar;
                            }
                        }
                        dVar2.q();
                        bm6 bm6Var118 = bm6Var2;
                        dVar2.O(1557613088);
                        j9 = kd1.f3479i;
                        if (j6 != j9) {
                            jA = j6;
                        } else {
                            jA = xaaVar2.a.a.a();
                            if (jA == j9) {
                                jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                            }
                        }
                        dVar2.p(false);
                        int i41115 = i37 << 9;
                        int i41116 = i39;
                        Function1 function110 = function2;
                        androidx.compose.foundation.text.a.a(str, bm6Var118, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function110, i38, z3, i41116, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41115 & 57344) | (i41115 & 458752) | (i41115 & 3670016), 0);
                        bm6Var3 = bm6Var118;
                        dVar = dVar2;
                        pv3 pv3Var110 = pv3Var2;
                        z8aVar3 = z8aVar2;
                        pv3Var3 = pv3Var110;
                        i40 = i41116;
                        function3 = function110;
                        mv3Var3 = mv3Var2;
                        z4 = z3;
                        uu3Var3 = uu3Var2;
                        i9aVar3 = i9aVar2;
                        j10 = j5;
                        j11 = j7;
                        i41 = i38;
                        j12 = j8;
                        xaaVar3 = xaaVar2;
                    }
                    to8VarR = dVar.r();
                    if (to8VarR == null) {
                        return;
                    }
                    final bm6 bm6Var119 = bm6Var3;
                    final long j111 = j6;
                    to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var2, int i41117) {
                            i.b(str, bm6Var119, j111, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    };
                }
                i35 |= 24576;
                i37 = i35;
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var1110 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i41117 = i37 << 9;
                    int i41118 = i39;
                    Function1 function111 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var1110, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function111, i38, z3, i41118, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41117 & 57344) | (i41117 & 458752) | (i41117 & 3670016), 0);
                    bm6Var3 = bm6Var1110;
                    dVar = dVar2;
                    pv3 pv3Var111 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var111;
                    i40 = i41118;
                    function3 = function111;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var1111 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i41119 = i37 << 9;
                    int i411110 = i39;
                    Function1 function112 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var1111, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function112, i38, z3, i411110, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41119 & 57344) | (i41119 & 458752) | (i41119 & 3670016), 0);
                    bm6Var3 = bm6Var1111;
                    dVar = dVar2;
                    pv3 pv3Var112 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var112;
                    i40 = i411110;
                    function3 = function112;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var1112 = bm6Var3;
                final long j112 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i411111) {
                        i.b(str, bm6Var1112, j112, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i30 |= 384;
            z2 = z;
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 7168) == 0) {
                    i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                if ((i5 & 57344) == 0) {
                    i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                }
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var1113 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i411111 = i37 << 9;
                    int i411112 = i39;
                    Function1 function113 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var1113, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function113, i38, z3, i411112, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411111 & 57344) | (i411111 & 458752) | (i411111 & 3670016), 0);
                    bm6Var3 = bm6Var1113;
                    dVar = dVar2;
                    pv3 pv3Var113 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var113;
                    i40 = i411112;
                    function3 = function113;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var1114 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i411113 = i37 << 9;
                    int i411114 = i39;
                    Function1 function114 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var1114, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function114, i38, z3, i411114, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411113 & 57344) | (i411113 & 458752) | (i411113 & 3670016), 0);
                    bm6Var3 = bm6Var1114;
                    dVar = dVar2;
                    pv3 pv3Var114 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var114;
                    i40 = i411114;
                    function3 = function114;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var1115 = bm6Var3;
                final long j113 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i411115) {
                        i.b(str, bm6Var1115, j113, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i35 |= 24576;
            i37 = i35;
            if ((i5 & 458752) != 0) {
                if ((i6 & 32768) == 0) {
                    i15 = 131072;
                }
                i37 |= i15;
            }
            if ((i7 & 1533916891) != 306783378) {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var1116 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i411115 = i37 << 9;
                int i411116 = i39;
                Function1 function115 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var1116, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function115, i38, z3, i411116, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411115 & 57344) | (i411115 & 458752) | (i411115 & 3670016), 0);
                bm6Var3 = bm6Var1116;
                dVar = dVar2;
                pv3 pv3Var115 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var115;
                i40 = i411116;
                function3 = function115;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            } else {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var1117 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i411117 = i37 << 9;
                int i411118 = i39;
                Function1 function116 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var1117, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function116, i38, z3, i411118, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411117 & 57344) | (i411117 & 458752) | (i411117 & 3670016), 0);
                bm6Var3 = bm6Var1117;
                dVar = dVar2;
                pv3 pv3Var116 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var116;
                i40 = i411118;
                function3 = function116;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            final bm6 bm6Var1118 = bm6Var3;
            final long j114 = j6;
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i411119) {
                    i.b(str, bm6Var1118, j114, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i7 |= 805306368;
        i25 = i6 & 1024;
        if (i25 != 0) {
            i26 = i5 | 6;
        } else if ((i5 & 14) == 0) {
            if (dVar2.d(j4)) {
                i27 = 4;
            } else {
                i27 = 2;
            }
            i26 = i5 | i27;
        } else {
            i26 = i5;
        }
        i28 = i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        if (i28 != 0) {
            i26 |= 48;
        } else if ((i5 & 112) != 0) {
            if (dVar2.c(i2)) {
                i29 = 32;
            } else {
                i29 = 16;
            }
            i26 |= i29;
        }
        i30 = i26;
        i31 = i6 & 4096;
        if (i31 != 0) {
            if ((i5 & 896) == 0) {
                z2 = z;
                if (dVar2.f(z2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i30 |= i32;
            }
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 7168) == 0) {
                    i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                if ((i5 & 57344) == 0) {
                    i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
                }
                if ((i5 & 458752) != 0) {
                    if ((i6 & 32768) == 0) {
                        i15 = 131072;
                    }
                    i37 |= i15;
                }
                if ((i7 & 1533916891) != 306783378) {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var1119 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i411119 = i37 << 9;
                    int i4111110 = i39;
                    Function1 function117 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var1119, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function117, i38, z3, i4111110, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i411119 & 57344) | (i411119 & 458752) | (i411119 & 3670016), 0);
                    bm6Var3 = bm6Var1119;
                    dVar = dVar2;
                    pv3 pv3Var117 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var117;
                    i40 = i4111110;
                    function3 = function117;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                } else {
                    dVar2.L();
                    if ((i4 & 1) != 0) {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    } else {
                        if (i42 != 0) {
                            bm6Var2 = zl6.a;
                        } else {
                            bm6Var2 = bm6Var;
                        }
                        if (i8 != 0) {
                            j6 = kd1.f3479i;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = cba.c;
                        }
                        if (i12 != 0) {
                            mv3Var2 = null;
                        }
                        if (i14 != 0) {
                            pv3Var2 = null;
                        }
                        if (i17 != 0) {
                            uu3Var2 = null;
                        }
                        if (i19 != 0) {
                            j7 = cba.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            i9aVar2 = null;
                        } else {
                            i9aVar2 = i9aVar;
                        }
                        if (i23 == 0) {
                        }
                        if (i25 != 0) {
                            j8 = cba.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i31 == 0) {
                        }
                        if (i33 != 0) {
                            i39 = Integer.MAX_VALUE;
                        } else {
                            i39 = i3;
                        }
                        if (i36 != 0) {
                            function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((raa) obj);
                                    return Unit.a;
                                }

                                public final void invoke(@NotNull raa raaVar) {
                                    raaVar.getClass();
                                }
                            };
                        } else {
                            function2 = function1;
                        }
                        if ((i6 & 32768) != 0) {
                            xaaVar2 = (xaa) dVar2.j(a);
                            i37 &= -458753;
                        } else {
                            xaaVar2 = xaaVar;
                        }
                    }
                    dVar2.q();
                    bm6 bm6Var11110 = bm6Var2;
                    dVar2.O(1557613088);
                    j9 = kd1.f3479i;
                    if (j6 != j9) {
                        jA = j6;
                    } else {
                        jA = xaaVar2.a.a.a();
                        if (jA == j9) {
                            jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                        }
                    }
                    dVar2.p(false);
                    int i4111111 = i37 << 9;
                    int i4111112 = i39;
                    Function1 function118 = function2;
                    androidx.compose.foundation.text.a.a(str, bm6Var11110, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function118, i38, z3, i4111112, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111111 & 57344) | (i4111111 & 458752) | (i4111111 & 3670016), 0);
                    bm6Var3 = bm6Var11110;
                    dVar = dVar2;
                    pv3 pv3Var118 = pv3Var2;
                    z8aVar3 = z8aVar2;
                    pv3Var3 = pv3Var118;
                    i40 = i4111112;
                    function3 = function118;
                    mv3Var3 = mv3Var2;
                    z4 = z3;
                    uu3Var3 = uu3Var2;
                    i9aVar3 = i9aVar2;
                    j10 = j5;
                    j11 = j7;
                    i41 = i38;
                    j12 = j8;
                    xaaVar3 = xaaVar2;
                }
                to8VarR = dVar.r();
                if (to8VarR == null) {
                    return;
                }
                final bm6 bm6Var11111 = bm6Var3;
                final long j115 = j6;
                to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable al1 al1Var2, int i4111113) {
                        i.b(str, bm6Var11111, j115, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((al1) obj, ((Number) obj2).intValue());
                        return Unit.a;
                    }
                };
            }
            i35 |= 24576;
            i37 = i35;
            if ((i5 & 458752) != 0) {
                if ((i6 & 32768) == 0) {
                    i15 = 131072;
                }
                i37 |= i15;
            }
            if ((i7 & 1533916891) != 306783378) {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var11112 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i4111113 = i37 << 9;
                int i4111114 = i39;
                Function1 function119 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var11112, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function119, i38, z3, i4111114, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111113 & 57344) | (i4111113 & 458752) | (i4111113 & 3670016), 0);
                bm6Var3 = bm6Var11112;
                dVar = dVar2;
                pv3 pv3Var119 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var119;
                i40 = i4111114;
                function3 = function119;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            } else {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var11113 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i4111115 = i37 << 9;
                int i4111116 = i39;
                Function1 function1110 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var11113, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function1110, i38, z3, i4111116, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111115 & 57344) | (i4111115 & 458752) | (i4111115 & 3670016), 0);
                bm6Var3 = bm6Var11113;
                dVar = dVar2;
                pv3 pv3Var1110 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var1110;
                i40 = i4111116;
                function3 = function1110;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            final bm6 bm6Var11114 = bm6Var3;
            final long j116 = j6;
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i4111117) {
                    i.b(str, bm6Var11114, j116, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i30 |= 384;
        z2 = z;
        i33 = i6 & 8192;
        if (i33 != 0) {
            i35 = i30 | 3072;
        } else {
            i34 = i30;
            if ((i5 & 7168) == 0) {
                i35 = i34 | (dVar2.c(i3) ? 2048 : 1024);
            } else {
                i35 = i34;
            }
        }
        i36 = i6 & 16384;
        if (i36 != 0) {
            if ((i5 & 57344) == 0) {
                i37 = i35 | (dVar2.e(function1) ? 16384 : 8192);
            }
            if ((i5 & 458752) != 0) {
                if ((i6 & 32768) == 0) {
                    i15 = 131072;
                }
                i37 |= i15;
            }
            if ((i7 & 1533916891) != 306783378) {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var11115 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i4111117 = i37 << 9;
                int i4111118 = i39;
                Function1 function1111 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var11115, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function1111, i38, z3, i4111118, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111117 & 57344) | (i4111117 & 458752) | (i4111117 & 3670016), 0);
                bm6Var3 = bm6Var11115;
                dVar = dVar2;
                pv3 pv3Var1111 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var1111;
                i40 = i4111118;
                function3 = function1111;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            } else {
                dVar2.L();
                if ((i4 & 1) != 0) {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                } else {
                    if (i42 != 0) {
                        bm6Var2 = zl6.a;
                    } else {
                        bm6Var2 = bm6Var;
                    }
                    if (i8 != 0) {
                        j6 = kd1.f3479i;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = cba.c;
                    }
                    if (i12 != 0) {
                        mv3Var2 = null;
                    }
                    if (i14 != 0) {
                        pv3Var2 = null;
                    }
                    if (i17 != 0) {
                        uu3Var2 = null;
                    }
                    if (i19 != 0) {
                        j7 = cba.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        i9aVar2 = null;
                    } else {
                        i9aVar2 = i9aVar;
                    }
                    if (i23 == 0) {
                    }
                    if (i25 != 0) {
                        j8 = cba.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i31 == 0) {
                    }
                    if (i33 != 0) {
                        i39 = Integer.MAX_VALUE;
                    } else {
                        i39 = i3;
                    }
                    if (i36 != 0) {
                        function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((raa) obj);
                                return Unit.a;
                            }

                            public final void invoke(@NotNull raa raaVar) {
                                raaVar.getClass();
                            }
                        };
                    } else {
                        function2 = function1;
                    }
                    if ((i6 & 32768) != 0) {
                        xaaVar2 = (xaa) dVar2.j(a);
                        i37 &= -458753;
                    } else {
                        xaaVar2 = xaaVar;
                    }
                }
                dVar2.q();
                bm6 bm6Var11116 = bm6Var2;
                dVar2.O(1557613088);
                j9 = kd1.f3479i;
                if (j6 != j9) {
                    jA = j6;
                } else {
                    jA = xaaVar2.a.a.a();
                    if (jA == j9) {
                        jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                    }
                }
                dVar2.p(false);
                int i4111119 = i37 << 9;
                int i41111110 = i39;
                Function1 function1112 = function2;
                androidx.compose.foundation.text.a.a(str, bm6Var11116, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function1112, i38, z3, i41111110, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i4111119 & 57344) | (i4111119 & 458752) | (i4111119 & 3670016), 0);
                bm6Var3 = bm6Var11116;
                dVar = dVar2;
                pv3 pv3Var1112 = pv3Var2;
                z8aVar3 = z8aVar2;
                pv3Var3 = pv3Var1112;
                i40 = i41111110;
                function3 = function1112;
                mv3Var3 = mv3Var2;
                z4 = z3;
                uu3Var3 = uu3Var2;
                i9aVar3 = i9aVar2;
                j10 = j5;
                j11 = j7;
                i41 = i38;
                j12 = j8;
                xaaVar3 = xaaVar2;
            }
            to8VarR = dVar.r();
            if (to8VarR == null) {
                return;
            }
            final bm6 bm6Var11117 = bm6Var3;
            final long j117 = j6;
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public final void invoke(@Nullable al1 al1Var2, int i41111111) {
                    i.b(str, bm6Var11117, j117, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
        i35 |= 24576;
        i37 = i35;
        if ((i5 & 458752) != 0) {
            if ((i6 & 32768) == 0) {
                i15 = 131072;
            }
            i37 |= i15;
        }
        if ((i7 & 1533916891) != 306783378) {
            dVar2.L();
            if ((i4 & 1) != 0) {
                if (i42 != 0) {
                    bm6Var2 = zl6.a;
                } else {
                    bm6Var2 = bm6Var;
                }
                if (i8 != 0) {
                    j6 = kd1.f3479i;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = cba.c;
                }
                if (i12 != 0) {
                    mv3Var2 = null;
                }
                if (i14 != 0) {
                    pv3Var2 = null;
                }
                if (i17 != 0) {
                    uu3Var2 = null;
                }
                if (i19 != 0) {
                    j7 = cba.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    i9aVar2 = null;
                } else {
                    i9aVar2 = i9aVar;
                }
                if (i23 == 0) {
                }
                if (i25 != 0) {
                    j8 = cba.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i31 == 0) {
                }
                if (i33 != 0) {
                    i39 = Integer.MAX_VALUE;
                } else {
                    i39 = i3;
                }
                if (i36 != 0) {
                    function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((raa) obj);
                            return Unit.a;
                        }

                        public final void invoke(@NotNull raa raaVar) {
                            raaVar.getClass();
                        }
                    };
                } else {
                    function2 = function1;
                }
                if ((i6 & 32768) != 0) {
                    xaaVar2 = (xaa) dVar2.j(a);
                    i37 &= -458753;
                } else {
                    xaaVar2 = xaaVar;
                }
            } else {
                if (i42 != 0) {
                    bm6Var2 = zl6.a;
                } else {
                    bm6Var2 = bm6Var;
                }
                if (i8 != 0) {
                    j6 = kd1.f3479i;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = cba.c;
                }
                if (i12 != 0) {
                    mv3Var2 = null;
                }
                if (i14 != 0) {
                    pv3Var2 = null;
                }
                if (i17 != 0) {
                    uu3Var2 = null;
                }
                if (i19 != 0) {
                    j7 = cba.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    i9aVar2 = null;
                } else {
                    i9aVar2 = i9aVar;
                }
                if (i23 == 0) {
                }
                if (i25 != 0) {
                    j8 = cba.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i31 == 0) {
                }
                if (i33 != 0) {
                    i39 = Integer.MAX_VALUE;
                } else {
                    i39 = i3;
                }
                if (i36 != 0) {
                    function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((raa) obj);
                            return Unit.a;
                        }

                        public final void invoke(@NotNull raa raaVar) {
                            raaVar.getClass();
                        }
                    };
                } else {
                    function2 = function1;
                }
                if ((i6 & 32768) != 0) {
                    xaaVar2 = (xaa) dVar2.j(a);
                    i37 &= -458753;
                } else {
                    xaaVar2 = xaaVar;
                }
            }
            dVar2.q();
            bm6 bm6Var11118 = bm6Var2;
            dVar2.O(1557613088);
            j9 = kd1.f3479i;
            if (j6 != j9) {
                jA = j6;
            } else {
                jA = xaaVar2.a.a.a();
                if (jA == j9) {
                    jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                }
            }
            dVar2.p(false);
            int i41111111 = i37 << 9;
            int i41111112 = i39;
            Function1 function1113 = function2;
            androidx.compose.foundation.text.a.a(str, bm6Var11118, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function1113, i38, z3, i41111112, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41111111 & 57344) | (i41111111 & 458752) | (i41111111 & 3670016), 0);
            bm6Var3 = bm6Var11118;
            dVar = dVar2;
            pv3 pv3Var1113 = pv3Var2;
            z8aVar3 = z8aVar2;
            pv3Var3 = pv3Var1113;
            i40 = i41111112;
            function3 = function1113;
            mv3Var3 = mv3Var2;
            z4 = z3;
            uu3Var3 = uu3Var2;
            i9aVar3 = i9aVar2;
            j10 = j5;
            j11 = j7;
            i41 = i38;
            j12 = j8;
            xaaVar3 = xaaVar2;
        } else {
            dVar2.L();
            if ((i4 & 1) != 0) {
                if (i42 != 0) {
                    bm6Var2 = zl6.a;
                } else {
                    bm6Var2 = bm6Var;
                }
                if (i8 != 0) {
                    j6 = kd1.f3479i;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = cba.c;
                }
                if (i12 != 0) {
                    mv3Var2 = null;
                }
                if (i14 != 0) {
                    pv3Var2 = null;
                }
                if (i17 != 0) {
                    uu3Var2 = null;
                }
                if (i19 != 0) {
                    j7 = cba.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    i9aVar2 = null;
                } else {
                    i9aVar2 = i9aVar;
                }
                if (i23 == 0) {
                }
                if (i25 != 0) {
                    j8 = cba.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i31 == 0) {
                }
                if (i33 != 0) {
                    i39 = Integer.MAX_VALUE;
                } else {
                    i39 = i3;
                }
                if (i36 != 0) {
                    function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((raa) obj);
                            return Unit.a;
                        }

                        public final void invoke(@NotNull raa raaVar) {
                            raaVar.getClass();
                        }
                    };
                } else {
                    function2 = function1;
                }
                if ((i6 & 32768) != 0) {
                    xaaVar2 = (xaa) dVar2.j(a);
                    i37 &= -458753;
                } else {
                    xaaVar2 = xaaVar;
                }
            } else {
                if (i42 != 0) {
                    bm6Var2 = zl6.a;
                } else {
                    bm6Var2 = bm6Var;
                }
                if (i8 != 0) {
                    j6 = kd1.f3479i;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = cba.c;
                }
                if (i12 != 0) {
                    mv3Var2 = null;
                }
                if (i14 != 0) {
                    pv3Var2 = null;
                }
                if (i17 != 0) {
                    uu3Var2 = null;
                }
                if (i19 != 0) {
                    j7 = cba.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    i9aVar2 = null;
                } else {
                    i9aVar2 = i9aVar;
                }
                if (i23 == 0) {
                }
                if (i25 != 0) {
                    j8 = cba.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i31 == 0) {
                }
                if (i33 != 0) {
                    i39 = Integer.MAX_VALUE;
                } else {
                    i39 = i3;
                }
                if (i36 != 0) {
                    function2 = new Function1<raa, Unit>() { // from class: androidx.compose.material.TextKt$Text$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((raa) obj);
                            return Unit.a;
                        }

                        public final void invoke(@NotNull raa raaVar) {
                            raaVar.getClass();
                        }
                    };
                } else {
                    function2 = function1;
                }
                if ((i6 & 32768) != 0) {
                    xaaVar2 = (xaa) dVar2.j(a);
                    i37 &= -458753;
                } else {
                    xaaVar2 = xaaVar;
                }
            }
            dVar2.q();
            bm6 bm6Var11119 = bm6Var2;
            dVar2.O(1557613088);
            j9 = kd1.f3479i;
            if (j6 != j9) {
                jA = j6;
            } else {
                jA = xaaVar2.a.a.a();
                if (jA == j9) {
                    jA = kd1.a(((kd1) dVar2.j(d.a)).a, ((Number) dVar2.j(c.a)).floatValue());
                }
            }
            dVar2.p(false);
            int i41111113 = i37 << 9;
            int i41111114 = i39;
            Function1 function1114 = function2;
            androidx.compose.foundation.text.a.a(str, bm6Var11119, xaaVar2.a(new xaa(jA, j5, pv3Var2, mv3Var2, uu3Var2, j7, i9aVar2, z8aVar2, j8, 175952)), function1114, i38, z3, i41111114, dVar2, (i7 & 126) | ((i37 >> 3) & 7168) | (i41111113 & 57344) | (i41111113 & 458752) | (i41111113 & 3670016), 0);
            bm6Var3 = bm6Var11119;
            dVar = dVar2;
            pv3 pv3Var1114 = pv3Var2;
            z8aVar3 = z8aVar2;
            pv3Var3 = pv3Var1114;
            i40 = i41111114;
            function3 = function1114;
            mv3Var3 = mv3Var2;
            z4 = z3;
            uu3Var3 = uu3Var2;
            i9aVar3 = i9aVar2;
            j10 = j5;
            j11 = j7;
            i41 = i38;
            j12 = j8;
            xaaVar3 = xaaVar2;
        }
        to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        final bm6 bm6Var111110 = bm6Var3;
        final long j118 = j6;
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.material.TextKt$Text$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public final void invoke(@Nullable al1 al1Var2, int i41111115) {
                i.b(str, bm6Var111110, j118, j10, mv3Var3, pv3Var3, uu3Var3, j11, i9aVar3, z8aVar3, j12, i41, z4, i40, function3, xaaVar3, al1Var2, i4 | 1, i5, i6);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((al1) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        };
    }
}
