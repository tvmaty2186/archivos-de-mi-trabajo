package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.MenuItem;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzpr;
import com.google.android.material.navigation.NavigationView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.webReward.b;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v57 implements z28, mp9, nza, a6c, hwb, x35, w35, x49, fh6, ve7, ne7, ze7, x1a, xw2, ycc {
    public static v57 b;
    public static final v57 c;
    public static final v57 d;
    public static final v57 e = new v57(2);
    public static final v57 f = new v57(3);
    public final /* synthetic */ int a;

    static {
        int i2 = 1;
        c = new v57(i2);
        d = new v57(i2);
    }

    public v57(NavigationView navigationView) {
        this.a = 13;
    }

    public static final File i() {
        Lazy lazy = b.d;
        return (File) b.e.getValue();
    }

    public static final PointF j(Map map) {
        Float fR = x20.R(map != null ? map.get("x") : null);
        Float fR2 = x20.R(map != null ? map.get("y") : null);
        if (fR == null) {
            return null;
        }
        float fFloatValue = fR.floatValue();
        if (fFloatValue < 0.0f || fFloatValue > 1.0f || fR2 == null) {
            return null;
        }
        float fFloatValue2 = fR2.floatValue();
        if (fFloatValue2 < 0.0f || fFloatValue2 > 1.0f) {
            return null;
        }
        return new PointF(fR.floatValue(), fR2.floatValue());
    }

    public static synchronized v57 n() {
        try {
            if (b == null) {
                b = new v57(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static b p() {
        return (b) b.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    public static LotteryWebDialog q(LotteryPopupConfig lotteryPopupConfig, int i2, String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        String str7;
        String str8;
        boolean zEquals;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        Integer numValueOf;
        String str14;
        String str15;
        lotteryPopupConfig.getClass();
        boolean z = i2 == 1 || i2 == 101;
        if (i2 == 1 || i2 == 101) {
            str7 = "discover";
        } else {
            if (i2 != 106) {
                if (i2 != 107) {
                    str8 = "player";
                } else {
                    str7 = "my_vip";
                }
                zEquals = str8.equals("player");
                LotteryWebDialog lotteryWebDialog = new LotteryWebDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("argument_lottery_popup_config", lotteryPopupConfig);
                bundle.putInt("argument_lottery_trigger_timing", i2);
                if (zEquals) {
                    str9 = "chap_play_scene";
                } else {
                    str9 = "main_scene";
                }
                String str16 = str9;
                if (z && str6 != null) {
                    str10 = str6;
                } else {
                    str10 = "";
                }
                if (zEquals) {
                    str11 = null;
                } else if (str == null) {
                    str11 = "";
                } else {
                    str11 = str;
                }
                if (zEquals) {
                    str12 = null;
                } else if (str2 == null) {
                    str12 = "";
                } else {
                    str12 = str2;
                }
                if (zEquals) {
                    str13 = null;
                } else if (str3 == null) {
                    str13 = "";
                } else {
                    str13 = str3;
                }
                if (zEquals) {
                    numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                } else {
                    numValueOf = null;
                }
                if (zEquals) {
                    str14 = null;
                } else if (str4 == null) {
                    str14 = "";
                } else {
                    str14 = str4;
                }
                if (zEquals) {
                    str15 = null;
                } else if (str5 == null) {
                    str15 = "";
                } else {
                    str15 = str5;
                }
                bundle.putParcelable("argument_lottery_web_page_params", new WebPageParams(null, null, str8, str16, null, false, 0, null, str10, str11, str12, str13, numValueOf, null, str14, str15, Integer.valueOf(i2), false, null, false, 925939, null));
                lotteryWebDialog.setArguments(bundle);
                return lotteryWebDialog;
            }
            str7 = "store";
        }
        str8 = str7;
        zEquals = str8.equals("player");
        LotteryWebDialog lotteryWebDialog2 = new LotteryWebDialog();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("argument_lottery_popup_config", lotteryPopupConfig);
        bundle2.putInt("argument_lottery_trigger_timing", i2);
        if (zEquals) {
            str9 = "chap_play_scene";
        } else {
            str9 = "main_scene";
        }
        String str17 = str9;
        if (z) {
            str10 = "";
        } else {
            str10 = str6;
        }
        if (zEquals) {
            str11 = null;
        } else if (str == null) {
            str11 = "";
        } else {
            str11 = str;
        }
        if (zEquals) {
            str12 = null;
        } else if (str2 == null) {
            str12 = "";
        } else {
            str12 = str2;
        }
        if (zEquals) {
            str13 = null;
        } else if (str3 == null) {
            str13 = "";
        } else {
            str13 = str3;
        }
        if (zEquals) {
            numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
        } else {
            numValueOf = null;
        }
        if (zEquals) {
            str14 = null;
        } else if (str4 == null) {
            str14 = "";
        } else {
            str14 = str4;
        }
        if (zEquals) {
            str15 = null;
        } else if (str5 == null) {
            str15 = "";
        } else {
            str15 = str5;
        }
        bundle2.putParcelable("argument_lottery_web_page_params", new WebPageParams(null, null, str8, str17, null, false, 0, null, str10, str11, str12, str13, numValueOf, null, str14, str15, Integer.valueOf(i2), false, null, false, 925939, null));
        lotteryWebDialog2.setArguments(bundle2);
        return lotteryWebDialog2;
    }

    @Override // defpackage.ze7
    public void b(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        refreshState.getClass();
        refreshState2.getClass();
    }

    @Override // defpackage.x1a
    public boolean c(io.bidmachine.media3.common.b bVar) {
        return false;
    }

    @Override // defpackage.a6c
    public int d(Context context, int i2, int i3, int i4, int i5) {
        float f2 = i5;
        float fV = r34.v(i4, f2, f2 / Math.max(i2, i3));
        if (fV < 0.0f) {
            fV = 0.0f;
        }
        return (int) fV;
    }

    @Override // defpackage.x49
    public int f(b72 b72Var, k42 k42Var, int i2) {
        k42Var.b = 4;
        return -4;
    }

    @Override // defpackage.x49
    public boolean isReady() {
        return true;
    }

    @Override // defpackage.nza
    public Object k(a aVar, float f2) {
        boolean z = aVar.Z() == JsonReader$Token.BEGIN_ARRAY;
        if (z) {
            aVar.d();
        }
        float fS = (float) aVar.s();
        float fS2 = (float) aVar.s();
        while (aVar.p()) {
            aVar.m0();
        }
        if (z) {
            aVar.k();
        }
        return new c69((fS / 100.0f) * f2, (fS2 / 100.0f) * f2);
    }

    @Override // defpackage.x1a
    public int l(io.bidmachine.media3.common.b bVar) {
        return 1;
    }

    @Override // defpackage.x1a
    public z1a m(io.bidmachine.media3.common.b bVar) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.x49
    public int skipData(long j) {
        return 0;
    }

    @Override // defpackage.fh6
    public boolean w(hh6 hh6Var, MenuItem menuItem) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:225:0x052b  */
    /* JADX WARN: Code duplicated, block: B:341:0x070e  */
    /* JADX WARN: Code duplicated, block: B:342:0x0724  */
    /* JADX WARN: Code duplicated, block: B:345:0x073b  */
    /* JADX WARN: Code duplicated, block: B:348:0x0744  */
    /* JADX WARN: Code duplicated, block: B:350:0x0748 A[LOOP:23: B:349:0x0746->B:350:0x0748, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:352:0x074f  */
    /* JADX WARN: Code duplicated, block: B:354:0x0762 A[LOOP:33: B:353:0x0760->B:354:0x0762, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x0785  */
    /* JADX WARN: Code duplicated, block: B:359:0x078b  */
    /* JADX WARN: Code duplicated, block: B:360:0x078e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0795  */
    /* JADX WARN: Code duplicated, block: B:365:0x079b  */
    /* JADX WARN: Code duplicated, block: B:367:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:370:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:373:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:376:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:382:0x0818  */
    /* JADX WARN: Code duplicated, block: B:385:0x081d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0826  */
    /* JADX WARN: Code duplicated, block: B:390:0x0833  */
    /* JADX WARN: Code duplicated, block: B:393:0x0840  */
    /* JADX WARN: Code duplicated, block: B:396:0x084d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0855  */
    /* JADX WARN: Code duplicated, block: B:400:0x085b  */
    /* JADX WARN: Code duplicated, block: B:402:0x0867  */
    /* JADX WARN: Code duplicated, block: B:405:0x0874  */
    /* JADX WARN: Code duplicated, block: B:408:0x0881  */
    /* JADX WARN: Code duplicated, block: B:411:0x088e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0898  */
    /* JADX WARN: Code duplicated, block: B:415:0x089d  */
    /* JADX WARN: Code duplicated, block: B:418:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:420:0x08b2 A[LOOP:31: B:419:0x08b0->B:420:0x08b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:426:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:428:0x0902  */
    /* JADX WARN: Code duplicated, block: B:499:0x07ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x0852 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x0905 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x0893 A[SYNTHETIC] */
    @Override // defpackage.hwb
    public um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        int i2;
        tm0 tm0VarF0;
        int i3;
        tm0 tm0VarF1;
        boolean z;
        int iAbs;
        int i4;
        tm0 tm0VarQ;
        int i5;
        tm0 tm0Var;
        tm0 tm0VarQ2;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        um0 um0Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iMin;
        int i21;
        int i22;
        um0 um0Var2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        um0 um0Var3;
        int i36;
        um0 um0Var4;
        int i37;
        int i38 = 9;
        int i39 = 4;
        int i40 = 1;
        int i41 = 0;
        int i42 = 5;
        switch (this.a) {
            case 4:
                Charset charsetForName = StandardCharsets.ISO_8859_1;
                EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
                if (enumMap.containsKey(encodeHintType)) {
                    charsetForName = Charset.forName(enumMap.get(encodeHintType).toString());
                }
                EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
                int i43 = enumMap.containsKey(encodeHintType2) ? Integer.parseInt(enumMap.get(encodeHintType2).toString()) : 33;
                EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
                int i44 = enumMap.containsKey(encodeHintType3) ? Integer.parseInt(enumMap.get(encodeHintType3).toString()) : 0;
                if (barcodeFormat == BarcodeFormat.AZTEC) {
                    byte[] bytes = str.getBytes(charsetForName);
                    int[] iArr2 = tv.d;
                    List<yu9> listSingletonList = Collections.singletonList(yu9.e);
                    int i45 = 0;
                    while (true) {
                        if (i45 >= bytes.length) {
                            break;
                        }
                        int i46 = i45 + 1;
                        byte b2 = i46 < bytes.length ? bytes[i46] : (byte) 0;
                        byte b3 = bytes[i45];
                        if (b3 != 13) {
                            if (b3 != 44) {
                                if (b3 != 46) {
                                    if (b3 == 58 && b2 == 32) {
                                        i35 = 5;
                                    } else {
                                        i35 = 0;
                                    }
                                } else if (b2 == 32) {
                                    i35 = 3;
                                } else {
                                    i35 = 0;
                                }
                            } else if (b2 == 32) {
                                i35 = 4;
                            } else {
                                i35 = 0;
                            }
                        } else if (b2 == 10) {
                            i35 = 2;
                        } else {
                            i35 = 0;
                        }
                        if (i35 > 0) {
                            LinkedList linkedList = new LinkedList();
                            for (yu9 yu9Var : listSingletonList) {
                                yu9 yu9VarB = yu9Var.b(i45);
                                linkedList.add(yu9VarB.d(4, i35));
                                if (yu9Var.a != 4) {
                                    linkedList.add(yu9VarB.e(4, i35));
                                }
                                if (i35 == 3 || i35 == 4) {
                                    linkedList.add(yu9VarB.d(2, 16 - i35).d(2, 1));
                                }
                                if (yu9Var.c > 0) {
                                    linkedList.add(yu9Var.a(i45).a(i46));
                                }
                            }
                            listSingletonList = yi4.a(linkedList);
                            i45 = i46;
                        } else {
                            LinkedList linkedList2 = new LinkedList();
                            for (yu9 yu9Var2 : listSingletonList) {
                                char c2 = (char) (bytes[i45] & 255);
                                int[][] iArr3 = yi4.c;
                                int i47 = yu9Var2.a;
                                boolean z2 = iArr3[i47][c2] > 0;
                                yu9 yu9VarB2 = null;
                                for (int i48 = 0; i48 <= 4; i48++) {
                                    int i49 = iArr3[i48][c2];
                                    if (i49 > 0) {
                                        if (yu9VarB2 == null) {
                                            yu9VarB2 = yu9Var2.b(i45);
                                        }
                                        if (!z2 || i48 == i47 || i48 == 2) {
                                            linkedList2.add(yu9VarB2.d(i48, i49));
                                        }
                                        if (!z2 && yi4.d[i47][i48] >= 0) {
                                            linkedList2.add(yu9VarB2.e(i48, i49));
                                        }
                                    }
                                }
                                if (yu9Var2.c > 0 || iArr3[i47][c2] == 0) {
                                    linkedList2.add(yu9Var2.a(i45));
                                }
                            }
                            listSingletonList = yi4.a(linkedList2);
                        }
                        i45++;
                    }
                    yu9 yu9Var3 = (yu9) Collections.min(listSingletonList, new se7(17));
                    yu9Var3.getClass();
                    LinkedList linkedList3 = new LinkedList();
                    for (sea seaVar = yu9Var3.b(bytes.length).b; seaVar != null; seaVar = seaVar.a) {
                        linkedList3.addFirst(seaVar);
                    }
                    tm0 tm0Var2 = new tm0();
                    Iterator it = linkedList3.iterator();
                    while (it.hasNext()) {
                        ((sea) it.next()).a(tm0Var2, bytes);
                    }
                    int i50 = tm0Var2.b;
                    int iB = v10.b(i50, i43, 100, 11);
                    int i51 = i50 + iB;
                    if (i44 == 0) {
                        tm0 tm0Var3 = null;
                        int i52 = 0;
                        int i53 = 0;
                        while (true) {
                            if (i53 <= 32) {
                                boolean z3 = i53 <= 3;
                                int i54 = z3 ? i53 + 1 : i53;
                                int i55 = ((z3 ? 88 : 112) + (i54 << 4)) * i54;
                                if (i51 <= i55) {
                                    if (tm0Var3 == null || i52 != iArr2[i54]) {
                                        i2 = iArr2[i54];
                                        tm0VarF0 = tv.f0(tm0Var2, i2);
                                    } else {
                                        i2 = i52;
                                        tm0VarF0 = tm0Var3;
                                    }
                                    int i56 = i55 - (i55 % i2);
                                    if ((!z3 || tm0VarF0.b <= (i2 << 6)) && tm0VarF0.b + iB <= i56) {
                                        i3 = i2;
                                        tm0VarF1 = tm0VarF0;
                                        z = z3;
                                        iAbs = i54;
                                        i4 = i55;
                                        break;
                                    }
                                    tm0Var3 = tm0VarF0;
                                    i52 = i2;
                                }
                                i53++;
                            } else {
                                zg0.p("Data too large for an Aztec code");
                            }
                        }
                        tm0VarQ = tv.q(tm0VarF1, i4, i3);
                        i5 = tm0VarF1.b / i3;
                        tm0Var = new tm0();
                        if (z) {
                            tm0Var.b(iAbs - 1, 2);
                            tm0Var.b(i5 - 1, 6);
                            tm0VarQ2 = tv.q(tm0Var, 28, 4);
                        } else {
                            tm0Var.b(iAbs - 1, 5);
                            tm0Var.b(i5 - 1, 11);
                            tm0VarQ2 = tv.q(tm0Var, 40, 4);
                        }
                        i6 = (z ? 11 : 14) + (iAbs << 2);
                        iArr = new int[i6];
                        if (z) {
                            for (i34 = 0; i34 < i6; i34++) {
                                iArr[i34] = i34;
                            }
                            i8 = i6;
                        } else {
                            i7 = i6 / 2;
                            i8 = (((i7 - 1) / 15) * 2) + i6 + 1;
                            i9 = i8 / 2;
                            for (i10 = 0; i10 < i7; i10++) {
                                int i57 = (i10 / 15) + i10;
                                iArr[(i7 - i10) - 1] = (i9 - i57) - 1;
                                iArr[i7 + i10] = i57 + i9 + 1;
                            }
                        }
                        um0Var = new um0(i8, i8);
                        i11 = 0;
                        for (i12 = 0; i12 < iAbs; i12++) {
                            i28 = 2;
                            int i58 = (iAbs - i12) << 2;
                            if (z) {
                                i29 = 9;
                            } else {
                                i29 = 12;
                            }
                            i30 = i58 + i29;
                            i31 = 0;
                            while (i31 < i30) {
                                i32 = i31 << 1;
                                i33 = 0;
                                while (i33 < i28) {
                                    if (tm0VarQ.d(i11 + i32 + i33)) {
                                        int i59 = i12 << 1;
                                        um0Var.b(iArr[i59 + i33], iArr[i59 + i31]);
                                    }
                                    if (tm0VarQ.d((i30 << 1) + i11 + i32 + i33)) {
                                        int i60 = i12 << 1;
                                        um0Var.b(iArr[i60 + i31], iArr[((i6 - 1) - i60) - i33]);
                                    }
                                    if (tm0VarQ.d((i30 << 2) + i11 + i32 + i33)) {
                                        int i61 = (i6 - 1) - (i12 << 1);
                                        um0Var.b(iArr[i61 - i33], iArr[i61 - i31]);
                                    }
                                    if (tm0VarQ.d((i30 * 6) + i11 + i32 + i33)) {
                                        int i62 = i12 << 1;
                                        um0Var.b(iArr[((i6 - 1) - i62) - i31], iArr[i62 + i33]);
                                    }
                                    i33++;
                                    i28 = 2;
                                }
                                i31++;
                                i28 = 2;
                            }
                            i11 += i30 << 3;
                        }
                        i13 = i8 / 2;
                        if (z) {
                            for (i26 = 0; i26 < 7; i26++) {
                                i27 = (i13 - 3) + i26;
                                if (tm0VarQ2.d(i26)) {
                                    um0Var.b(i27, i13 - 5);
                                }
                                if (tm0VarQ2.d(i26 + 7)) {
                                    um0Var.b(i13 + 5, i27);
                                }
                                if (tm0VarQ2.d(20 - i26)) {
                                    um0Var.b(i27, i13 + 5);
                                }
                                if (tm0VarQ2.d(27 - i26)) {
                                    um0Var.b(i13 - 5, i27);
                                }
                            }
                        } else {
                            for (i14 = 0; i14 < 10; i14++) {
                                i15 = (i14 / 5) + (i13 - 5) + i14;
                                if (tm0VarQ2.d(i14)) {
                                    um0Var.b(i15, i13 - 7);
                                }
                                if (tm0VarQ2.d(i14 + 10)) {
                                    um0Var.b(i13 + 7, i15);
                                }
                                if (tm0VarQ2.d(29 - i14)) {
                                    um0Var.b(i15, i13 + 7);
                                }
                                if (tm0VarQ2.d(39 - i14)) {
                                    um0Var.b(i13 - 7, i15);
                                }
                            }
                        }
                        if (z) {
                            tv.j(um0Var, i13, 5);
                        } else {
                            tv.j(um0Var, i13, 7);
                            i16 = 0;
                            i17 = 0;
                            while (i17 < (i6 / 2) - 1) {
                                for (i18 = i13 & 1; i18 < i8; i18 += 2) {
                                    int i63 = i13 - i16;
                                    um0Var.b(i63, i18);
                                    int i64 = i13 + i16;
                                    um0Var.b(i64, i18);
                                    um0Var.b(i18, i63);
                                    um0Var.b(i18, i64);
                                }
                                i17 += 15;
                                i16 += 16;
                            }
                        }
                        i19 = um0Var.a;
                        int iMax = Math.max(200, i19);
                        i20 = um0Var.b;
                        int iMax2 = Math.max(200, i20);
                        iMin = Math.min(iMax / i19, iMax2 / i20);
                        i21 = (iMax - (i19 * iMin)) / 2;
                        i22 = (iMax2 - (i20 * iMin)) / 2;
                        um0Var2 = new um0(iMax, iMax2);
                        i23 = 0;
                        while (i23 < i20) {
                            i24 = i21;
                            i25 = 0;
                            while (i25 < i19) {
                                if (um0Var.a(i25, i23)) {
                                    um0Var2.c(i24, i22, iMin, iMin);
                                }
                                i25++;
                                i24 += iMin;
                            }
                            i23++;
                            i22 += iMin;
                        }
                        return um0Var2;
                    }
                    z = i44 < 0;
                    iAbs = Math.abs(i44);
                    if (iAbs <= (z ? 4 : 32)) {
                        i4 = ((z ? 88 : 112) + (iAbs << 4)) * iAbs;
                        i3 = iArr2[iAbs];
                        int i65 = i4 - (i4 % i3);
                        tm0VarF1 = tv.f0(tm0Var2, i3);
                        int i66 = tm0VarF1.b;
                        if (iB + i66 <= i65) {
                            if (z && i66 > (i3 << 6)) {
                                zg0.p("Data to large for user specified layer");
                            }
                            tm0VarQ = tv.q(tm0VarF1, i4, i3);
                            i5 = tm0VarF1.b / i3;
                            tm0Var = new tm0();
                            if (z) {
                                tm0Var.b(iAbs - 1, 2);
                                tm0Var.b(i5 - 1, 6);
                                tm0VarQ2 = tv.q(tm0Var, 28, 4);
                            } else {
                                tm0Var.b(iAbs - 1, 5);
                                tm0Var.b(i5 - 1, 11);
                                tm0VarQ2 = tv.q(tm0Var, 40, 4);
                            }
                            i6 = (z ? 11 : 14) + (iAbs << 2);
                            iArr = new int[i6];
                            if (z) {
                                while (i34 < i6) {
                                    iArr[i34] = i34;
                                }
                                i8 = i6;
                            } else {
                                i7 = i6 / 2;
                                i8 = (((i7 - 1) / 15) * 2) + i6 + 1;
                                i9 = i8 / 2;
                                while (i10 < i7) {
                                    int i510 = (i10 / 15) + i10;
                                    iArr[(i7 - i10) - 1] = (i9 - i510) - 1;
                                    iArr[i7 + i10] = i510 + i9 + 1;
                                }
                            }
                            um0Var = new um0(i8, i8);
                            i11 = 0;
                            while (i12 < iAbs) {
                                i28 = 2;
                                int i511 = (iAbs - i12) << 2;
                                if (z) {
                                    i29 = 9;
                                } else {
                                    i29 = 12;
                                }
                                i30 = i511 + i29;
                                i31 = 0;
                                while (i31 < i30) {
                                    i32 = i31 << 1;
                                    i33 = 0;
                                    while (i33 < i28) {
                                        if (tm0VarQ.d(i11 + i32 + i33)) {
                                            int i512 = i12 << 1;
                                            um0Var.b(iArr[i512 + i33], iArr[i512 + i31]);
                                        }
                                        if (tm0VarQ.d((i30 << 1) + i11 + i32 + i33)) {
                                            int i67 = i12 << 1;
                                            um0Var.b(iArr[i67 + i31], iArr[((i6 - 1) - i67) - i33]);
                                        }
                                        if (tm0VarQ.d((i30 << 2) + i11 + i32 + i33)) {
                                            int i68 = (i6 - 1) - (i12 << 1);
                                            um0Var.b(iArr[i68 - i33], iArr[i68 - i31]);
                                        }
                                        if (tm0VarQ.d((i30 * 6) + i11 + i32 + i33)) {
                                            int i69 = i12 << 1;
                                            um0Var.b(iArr[((i6 - 1) - i69) - i31], iArr[i69 + i33]);
                                        }
                                        i33++;
                                        i28 = 2;
                                    }
                                    i31++;
                                    i28 = 2;
                                }
                                i11 += i30 << 3;
                            }
                            i13 = i8 / 2;
                            if (z) {
                                while (i26 < 7) {
                                    i27 = (i13 - 3) + i26;
                                    if (tm0VarQ2.d(i26)) {
                                        um0Var.b(i27, i13 - 5);
                                    }
                                    if (tm0VarQ2.d(i26 + 7)) {
                                        um0Var.b(i13 + 5, i27);
                                    }
                                    if (tm0VarQ2.d(20 - i26)) {
                                        um0Var.b(i27, i13 + 5);
                                    }
                                    if (tm0VarQ2.d(27 - i26)) {
                                        um0Var.b(i13 - 5, i27);
                                    }
                                }
                            } else {
                                while (i14 < 10) {
                                    i15 = (i14 / 5) + (i13 - 5) + i14;
                                    if (tm0VarQ2.d(i14)) {
                                        um0Var.b(i15, i13 - 7);
                                    }
                                    if (tm0VarQ2.d(i14 + 10)) {
                                        um0Var.b(i13 + 7, i15);
                                    }
                                    if (tm0VarQ2.d(29 - i14)) {
                                        um0Var.b(i15, i13 + 7);
                                    }
                                    if (tm0VarQ2.d(39 - i14)) {
                                        um0Var.b(i13 - 7, i15);
                                    }
                                }
                            }
                            if (z) {
                                tv.j(um0Var, i13, 5);
                            } else {
                                tv.j(um0Var, i13, 7);
                                i16 = 0;
                                i17 = 0;
                                while (i17 < (i6 / 2) - 1) {
                                    while (i18 < i8) {
                                        int i610 = i13 - i16;
                                        um0Var.b(i610, i18);
                                        int i611 = i13 + i16;
                                        um0Var.b(i611, i18);
                                        um0Var.b(i18, i610);
                                        um0Var.b(i18, i611);
                                    }
                                    i17 += 15;
                                    i16 += 16;
                                }
                            }
                            i19 = um0Var.a;
                            int iMax3 = Math.max(200, i19);
                            i20 = um0Var.b;
                            int iMax4 = Math.max(200, i20);
                            iMin = Math.min(iMax3 / i19, iMax4 / i20);
                            i21 = (iMax3 - (i19 * iMin)) / 2;
                            i22 = (iMax4 - (i20 * iMin)) / 2;
                            um0Var2 = new um0(iMax3, iMax4);
                            i23 = 0;
                            while (i23 < i20) {
                                i24 = i21;
                                i25 = 0;
                                while (i25 < i19) {
                                    if (um0Var.a(i25, i23)) {
                                        um0Var2.c(i24, i22, iMin, iMin);
                                    }
                                    i25++;
                                    i24 += iMin;
                                }
                                i23++;
                                i22 += iMin;
                            }
                            return um0Var2;
                        }
                        zg0.p("Data to large for user specified layer");
                    } else {
                        zg0.p(ij6.k(i44, "Illegal value ", " for layers"));
                    }
                } else {
                    zg0.p("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
                }
                return null;
            default:
                if (str.isEmpty()) {
                    um0Var3 = null;
                    zg0.p("Found empty contents");
                } else if (barcodeFormat == BarcodeFormat.DATA_MATRIX) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) enumMap.get(EncodeHintType.DATA_MATRIX_SHAPE);
                    if (symbolShapeHint2 != null) {
                        symbolShapeHint = symbolShapeHint2;
                    }
                    if (enumMap.get(EncodeHintType.MIN_SIZE) == null && enumMap.get(EncodeHintType.MAX_SIZE) == null) {
                        um0Var3 = null;
                        int i70 = 7;
                        t83[] t83VarArr = {new k05(i39), new ql4(i42), new v9a(i41), new v9a(i40), new kl4(i38), new gc1(i42)};
                        w83 w83Var = new w83();
                        byte[] bytes2 = str.getBytes(StandardCharsets.ISO_8859_1);
                        StringBuilder sb = new StringBuilder(bytes2.length);
                        int length = bytes2.length;
                        int i71 = 0;
                        while (true) {
                            if (i71 >= length) {
                                w83Var.d = sb.toString();
                                w83Var.e = SymbolShapeHint.FORCE_NONE;
                                w83Var.f = new StringBuilder(str.length());
                                w83Var.b = -1;
                                StringBuilder sb2 = (StringBuilder) w83Var.f;
                                w83Var.e = symbolShapeHint;
                                if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
                                    w83Var.e((char) 236);
                                    w83Var.c = 2;
                                    w83Var.a += 7;
                                } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
                                    w83Var.e((char) 237);
                                    w83Var.c = 2;
                                    w83Var.a += 7;
                                }
                                int i72 = 0;
                                while (w83Var.b()) {
                                    t83VarArr[i72].k(w83Var);
                                    int i73 = w83Var.b;
                                    if (i73 >= 0) {
                                        w83Var.b = -1;
                                        i72 = i73;
                                    }
                                }
                                int length2 = sb2.length();
                                w83Var.d(sb2.length());
                                int i74 = ((v3a) w83Var.g).b;
                                if (length2 < i74 && i72 != 0 && i72 != 5 && i72 != 4) {
                                    w83Var.e((char) 254);
                                }
                                if (sb2.length() < i74) {
                                    sb2.append((char) 129);
                                }
                                while (sb2.length() < i74) {
                                    int length3 = ((sb2.length() + 1) * 149) % 253;
                                    int i75 = length3 + 130;
                                    if (i75 > 254) {
                                        i75 = length3 - 124;
                                    }
                                    sb2.append((char) i75);
                                }
                                String string = sb2.toString();
                                v3a v3aVarE = v3a.e(string.length(), symbolShapeHint);
                                int i76 = v3aVarE.e;
                                int i77 = v3aVarE.d;
                                int[] iArr4 = gb3.a;
                                int length4 = string.length();
                                int i78 = v3aVarE.b;
                                int i79 = v3aVarE.c;
                                if (length4 != i78) {
                                    zg0.p("The number of codewords does not match the selected symbol");
                                    break;
                                }
                                StringBuilder sb3 = new StringBuilder(i78 + i79);
                                sb3.append(string);
                                int iC = v3aVarE.c();
                                if (iC == 1) {
                                    sb3.append(gb3.a(i79, string));
                                } else {
                                    sb3.setLength(sb3.capacity());
                                    int[] iArr5 = new int[iC];
                                    int[] iArr6 = new int[iC];
                                    int[] iArr7 = new int[iC];
                                    int i80 = 0;
                                    while (i80 < iC) {
                                        int i81 = i80 + 1;
                                        iArr5[i80] = v3aVarE.a(i81);
                                        iArr6[i80] = v3aVarE.f4347h;
                                        iArr7[i80] = 0;
                                        if (i80 > 0) {
                                            iArr7[i80] = iArr7[i80 - 1] + iArr5[i80];
                                        }
                                        i80 = i81;
                                    }
                                    for (int i82 = 0; i82 < iC; i82++) {
                                        StringBuilder sb4 = new StringBuilder(iArr5[i82]);
                                        for (int i83 = i82; i83 < i78; i83 += iC) {
                                            sb4.append(string.charAt(i83));
                                        }
                                        String strA = gb3.a(iArr6[i82], sb4.toString());
                                        int i84 = i82;
                                        int i85 = 0;
                                        while (i84 < iArr6[i82] * iC) {
                                            sb3.setCharAt(i78 + i84, strA.charAt(i85));
                                            i84 += iC;
                                            i85++;
                                        }
                                    }
                                }
                                String string2 = sb3.toString();
                                int iB2 = v3aVarE.b() * i77;
                                int iD = v3aVarE.d() * i76;
                                yu0 yu0Var = new yu0();
                                yu0Var.c = string2;
                                yu0Var.b = iB2;
                                yu0Var.a = iD;
                                byte[] bArr = new byte[iB2 * iD];
                                yu0Var.d = bArr;
                                Arrays.fill(bArr, (byte) -1);
                                int i86 = yu0Var.b;
                                byte[] bArr2 = (byte[]) yu0Var.d;
                                int i87 = 0;
                                int i88 = 0;
                                int i89 = 4;
                                while (true) {
                                    if (i89 == iD && i87 == 0) {
                                        int i90 = iD - 1;
                                        yu0Var.f(i90, i41, i88, 1);
                                        yu0Var.f(i90, 1, i88, 2);
                                        yu0Var.f(i90, 2, i88, 3);
                                        yu0Var.f(i41, iB2 - 2, i88, 4);
                                        int i91 = iB2 - 1;
                                        yu0Var.f(i41, i91, i88, 5);
                                        yu0Var.f(1, i91, i88, 6);
                                        yu0Var.f(2, i91, i88, i70);
                                        yu0Var.f(3, i91, i88, 8);
                                        i88++;
                                    }
                                    i36 = iD - 2;
                                    if (i89 == i36 && i87 == 0 && iB2 % 4 != 0) {
                                        yu0Var.f(iD - 3, 0, i88, 1);
                                        yu0Var.f(i36, 0, i88, 2);
                                        yu0Var.f(iD - 1, 0, i88, 3);
                                        yu0Var.f(0, iB2 - 4, i88, 4);
                                        yu0Var.f(0, iB2 - 3, i88, 5);
                                        yu0Var.f(0, iB2 - 2, i88, 6);
                                        int i92 = iB2 - 1;
                                        yu0Var.f(0, i92, i88, 7);
                                        yu0Var.f(1, i92, i88, 8);
                                        i88++;
                                    }
                                    if (i89 == i36 && i87 == 0 && iB2 % 8 == 4) {
                                        yu0Var.f(iD - 3, 0, i88, 1);
                                        yu0Var.f(i36, 0, i88, 2);
                                        yu0Var.f(iD - 1, 0, i88, 3);
                                        yu0Var.f(0, iB2 - 2, i88, 4);
                                        int i93 = iB2 - 1;
                                        yu0Var.f(0, i93, i88, 5);
                                        yu0Var.f(1, i93, i88, 6);
                                        yu0Var.f(2, i93, i88, 7);
                                        yu0Var.f(3, i93, i88, 8);
                                        i88++;
                                    }
                                    if (i89 == iD + 4 && i87 == 2 && iB2 % 8 == 0) {
                                        int i94 = iD - 1;
                                        yu0Var.f(i94, 0, i88, 1);
                                        int i95 = iB2 - 1;
                                        yu0Var.f(i94, i95, i88, 2);
                                        int i96 = iB2 - 3;
                                        yu0Var.f(0, i96, i88, 3);
                                        int i97 = iB2 - 2;
                                        yu0Var.f(0, i97, i88, 4);
                                        yu0Var.f(0, i95, i88, 5);
                                        yu0Var.f(1, i96, i88, 6);
                                        yu0Var.f(1, i97, i88, 7);
                                        yu0Var.f(1, i95, i88, 8);
                                        i88++;
                                    }
                                    while (true) {
                                        if (i89 < iD && i87 >= 0 && bArr2[(i89 * i86) + i87] < 0) {
                                            yu0Var.k(i89, i87, i88);
                                            i88++;
                                        }
                                        int i98 = i89 - 2;
                                        int i99 = i87 + 2;
                                        if (i98 < 0 || i99 >= iB2) {
                                            break;
                                        }
                                        i89 = i98;
                                        i87 = i99;
                                    }
                                    int i100 = i89 - 1;
                                    int i101 = i87 + 5;
                                    while (true) {
                                        if (i100 >= 0 && i101 < iB2 && bArr2[(i100 * i86) + i101] < 0) {
                                            yu0Var.k(i100, i101, i88);
                                            i88++;
                                        }
                                        int i102 = i100 + 2;
                                        int i103 = i101 - 2;
                                        if (i102 >= iD || i103 < 0) {
                                            break;
                                        }
                                        i100 = i102;
                                        i101 = i103;
                                    }
                                    i89 = i100 + 5;
                                    i87 = i101 - 1;
                                    if (i89 >= iD && i87 >= iB2) {
                                        break;
                                    }
                                    i86 = i86;
                                    v3aVarE = v3aVarE;
                                    i41 = 0;
                                    i70 = 7;
                                }
                                int i104 = iB2 - 1;
                                boolean z4 = true;
                                int i105 = iD - 1;
                                if (bArr2[(i105 * i86) + i104] < 0) {
                                    bArr2[(i105 * i86) + i104] = 1;
                                    bArr2[(i36 * i86) + (iB2 - 2)] = 1;
                                }
                                int iB3 = v3aVarE.b() * i77;
                                int iD2 = v3aVarE.d() * i76;
                                ad7 ad7Var = new ad7((v3aVarE.b() * i77) + (v3aVarE.b() << 1), (v3aVarE.d() * i76) + (v3aVarE.d() << 1));
                                int i106 = 0;
                                int i107 = 0;
                                while (i107 < iD2) {
                                    int i108 = i107 % i76;
                                    if (i108 == 0) {
                                        int i109 = 0;
                                        int i110 = 0;
                                        while (i109 < (v3aVarE.b() * i77) + (v3aVarE.b() << 1)) {
                                            ad7Var.d(i110, i106, i109 % 2 == 0 ? z4 : false);
                                            i110++;
                                            i109++;
                                            z4 = true;
                                        }
                                        i106++;
                                    }
                                    int i111 = 0;
                                    for (int i112 = 0; i112 < iB3; i112++) {
                                        int i113 = i112 % i77;
                                        if (i113 == 0) {
                                            ad7Var.d(i111, i106, true);
                                            i111++;
                                        }
                                        ad7Var.d(i111, i106, bArr2[(i107 * i86) + i112] == 1);
                                        int i114 = i111 + 1;
                                        if (i113 == i77 - 1) {
                                            ad7Var.d(i114, i106, i107 % 2 == 0);
                                            i111 += 2;
                                        } else {
                                            i111 = i114;
                                        }
                                    }
                                    int i115 = i106 + 1;
                                    if (i108 == i76 - 1) {
                                        int i116 = 0;
                                        for (int i117 = 0; i117 < (v3aVarE.b() * i77) + (v3aVarE.b() << 1); i117++) {
                                            ad7Var.d(i116, i115, true);
                                            i116++;
                                        }
                                        i106 += 2;
                                    } else {
                                        i106 = i115;
                                    }
                                    i107++;
                                    z4 = true;
                                }
                                int i118 = ad7Var.b;
                                int i119 = ad7Var.c;
                                int iMax5 = Math.max(200, i118);
                                int iMax6 = Math.max(200, i119);
                                int iMin2 = Math.min(iMax5 / i118, iMax6 / i119);
                                int i120 = (iMax5 - (i118 * iMin2)) / 2;
                                int i121 = (iMax6 - (i119 * iMin2)) / 2;
                                if (200 < i119 || 200 < i118) {
                                    um0Var4 = new um0(i118, i119);
                                    i37 = 0;
                                    i121 = 0;
                                } else {
                                    i37 = i120;
                                    um0Var4 = new um0(200, 200);
                                }
                                int[] iArr8 = um0Var4.d;
                                int length5 = iArr8.length;
                                for (int i122 = 0; i122 < length5; i122++) {
                                    iArr8[i122] = 0;
                                }
                                int i123 = 0;
                                while (i123 < i119) {
                                    int i124 = i37;
                                    int i125 = 0;
                                    while (i125 < i118) {
                                        if (ad7Var.b(i125, i123) == 1) {
                                            um0Var4.c(i124, i121, iMin2, iMin2);
                                        }
                                        i125++;
                                        i124 += iMin2;
                                    }
                                    i123++;
                                    i121 += iMin2;
                                }
                                return um0Var4;
                            }
                            char c3 = (char) (bytes2[i71] & 255);
                            if (c3 == '?' && str.charAt(i71) != '?') {
                                zg0.p("Message contains characters outside ISO-8859-1 encoding.");
                                throw null;
                            }
                            sb.append(c3);
                            i71++;
                        }
                    } else {
                        um0Var3 = null;
                        j2b.c();
                    }
                } else {
                    um0Var3 = null;
                    zg0.p("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
                }
                return um0Var3;
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return zznu.zzbg();
            case 20:
                return Long.valueOf(zznu.zzav());
            case 21:
                return zznu.zzbh();
            default:
                return Boolean.valueOf(zzpr.zza());
        }
    }

    public /* synthetic */ v57(int i2) {
        this.a = i2;
    }

    @Override // defpackage.x49
    public void maybeThrowError() {
    }

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
    }

    @Override // defpackage.fh6
    public void v(hh6 hh6Var) {
    }
}
