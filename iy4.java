package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imageformat.b;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.realPlayer.c;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.rendering.view.a;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class iy4 implements q44, np6, y17, cq4, xp4, hi5, OnPaidEventListener, af7, k02, bfa, hwa {
    public static iy4 b;
    public Object a;

    public iy4(int i2) {
        switch (i2) {
            case 14:
                this.a = Build.VERSION.SDK_INT >= 28 ? new os7() : new q57(14);
                break;
            case 16:
                this.a = new b72(12);
                break;
            case 25:
                this.a = new d8a();
                break;
            default:
                this.a = new ml6(500L);
                break;
        }
    }

    public static boolean b0(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static void j0(String str) {
        if (str.startsWith("gcm.n.")) {
            str.substring(6);
        }
    }

    @Override // defpackage.k02
    public hg8 A(long j) {
        return (hg8) this.a;
    }

    @Override // defpackage.np6
    public void D(MraidView mraidView, yq4 yq4Var) {
        ((ve) ((rra) this.a)).y();
    }

    @Override // defpackage.xp4
    public void E(int i2, String str, String str2) {
        str2.getClass();
        lo8 lo8Var = (lo8) this.a;
        VttSubtitleView vttSubtitleView = lo8Var.f3582h;
        if (vttSubtitleView != null) {
            vttSubtitleView.setVttHeader(str);
        }
        c cVar = lo8Var.g;
        if (cVar != null) {
            cVar.a(str2);
        }
    }

    @Override // defpackage.cq4
    public void H(int i2, String str, String str2, oq8 oq8Var) {
        str.getClass();
        str2.getClass();
        oq8Var.getClass();
        PlayerRecommendVideoCardView playerRecommendVideoCardView = (PlayerRecommendVideoCardView) this.a;
        playerRecommendVideoCardView.l();
        Function0<Unit> onError = playerRecommendVideoCardView.getOnError();
        if (onError != null) {
            onError.invoke();
        }
    }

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
    @Override // defpackage.hi5
    public void I(o83 o83Var, int i2) {
        bw8 bw8Var = (bw8) this.a;
        jd0 jd0Var = bw8Var.b;
        if (o83Var == null) {
            jd0Var.g(i2, null);
            return;
        }
        gu4 gu4Var = bw8Var.d;
        o83Var.s();
        fu4 fu4VarCreateImageTranscoder = gu4Var.createImageTranscoder(o83Var.b, bw8Var.c);
        fu4VarCreateImageTranscoder.getClass();
        og0 og0Var = bw8Var.e;
        d88 d88Var = og0Var.c;
        d88Var.a(og0Var, "ResizeAndRotateProducer");
        ut4 ut4Var = og0Var.a;
        ah6 ah6Var = bw8Var.f385h.b;
        ah6Var.getClass();
        vg6 vg6Var = (vg6) ah6Var.b;
        bh6 bh6Var = new bh6(vg6Var, vg6Var.j[0]);
        try {
            try {
                l09 l09Var = ut4Var.f4323i;
                dw8 dw8Var = ut4Var.f4322h;
                o83Var.s();
                a0b a0bVarB = fu4VarCreateImageTranscoder.b(o83Var, bh6Var, l09Var, dw8Var, o83Var.j);
                int i3 = a0bVarB.b;
                if (i3 == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                ImmutableMap immutableMapM = bw8Var.m(o83Var, ut4Var.f4322h, a0bVarB, fu4VarCreateImageTranscoder.getIdentifier());
                u62 u62VarY = u62.Y(bh6Var.h());
                try {
                    o83 o83Var2 = new o83(u62VarY);
                    o83Var2.b = b.a;
                    try {
                        o83Var2.r();
                        d88Var.c(og0Var, "ResizeAndRotateProducer", immutableMapM);
                        if (i3 != 1) {
                            i2 |= 16;
                        }
                        jd0Var.g(i2, o83Var2);
                        o83Var2.close();
                        u62VarY.close();
                        bh6Var.close();
                    } catch (Throwable th) {
                        o83Var2.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    u62.p(u62VarY);
                    throw th2;
                }
            } catch (Exception e) {
                d88Var.b(og0Var, "ResizeAndRotateProducer", e, null);
                if (jd0.a(i2)) {
                    jd0Var.e(e);
                }
                bh6Var.close();
            }
        } catch (Throwable th3) {
            bh6Var.close();
            throw th3;
        }
    }

    @Override // defpackage.cq4
    public void K(String str) {
        str.getClass();
        nq8.f(((PlayerRecommendVideoCardView) this.a).getPlayerManager(), 0, null, 6);
    }

    @Override // defpackage.k02
    public boolean M() {
        return true;
    }

    @Override // defpackage.k02
    public long O(long j, long j2) {
        return 1L;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    public void P(int i2, int i3, ei3 ei3Var) throws ParserException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        u96 u96Var = (u96) this.a;
        oza ozaVar = u96Var.b;
        SparseArray sparseArray = u96Var.c;
        hl7 hl7Var = u96Var.f4272i;
        hl7 hl7Var2 = u96Var.g;
        int i15 = 1;
        int i16 = 0;
        if (i2 != 161 && i2 != 163) {
            if (i2 == 165) {
                if (u96Var.G != 2) {
                    return;
                }
                s96 s96Var = (s96) sparseArray.get(u96Var.M);
                int i17 = u96Var.P;
                hl7 hl7Var3 = u96Var.n;
                if (i17 != 4 || !"V_VP9".equals(s96Var.b)) {
                    ei3Var.skipFully(i3);
                    return;
                } else {
                    hl7Var3.x(i3);
                    ei3Var.readFully(hl7Var3.a, 0, i3);
                    return;
                }
            }
            if (i2 == 16877) {
                u96Var.e(i2);
                s96 s96Var2 = u96Var.u;
                int i18 = s96Var2.g;
                if (i18 != 1685485123 && i18 != 1685480259) {
                    ei3Var.skipFully(i3);
                    return;
                }
                byte[] bArr = new byte[i3];
                s96Var2.N = bArr;
                ei3Var.readFully(bArr, 0, i3);
                return;
            }
            if (i2 == 16981) {
                u96Var.e(i2);
                byte[] bArr2 = new byte[i3];
                u96Var.u.f4104i = bArr2;
                ei3Var.readFully(bArr2, 0, i3);
                return;
            }
            if (i2 == 18402) {
                byte[] bArr3 = new byte[i3];
                ei3Var.readFully(bArr3, 0, i3);
                u96Var.e(i2);
                u96Var.u.j = new bha(1, bArr3, 0, 0);
                return;
            }
            if (i2 == 21419) {
                Arrays.fill(hl7Var.a, (byte) 0);
                ei3Var.readFully(hl7Var.a, 4 - i3, i3);
                hl7Var.A(0);
                u96Var.w = (int) hl7Var.r();
                return;
            }
            if (i2 == 25506) {
                u96Var.e(i2);
                byte[] bArr4 = new byte[i3];
                u96Var.u.k = bArr4;
                ei3Var.readFully(bArr4, 0, i3);
                return;
            }
            if (i2 != 30322) {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i2, null);
            }
            u96Var.e(i2);
            byte[] bArr5 = new byte[i3];
            u96Var.u.v = bArr5;
            ei3Var.readFully(bArr5, 0, i3);
            return;
        }
        int i19 = 8;
        if (u96Var.G == 0) {
            u96Var.M = (int) ozaVar.d(ei3Var, false, true, 8);
            u96Var.N = ozaVar.c;
            u96Var.I = C.TIME_UNSET;
            u96Var.G = 1;
            hl7Var2.x(0);
        }
        s96 s96Var3 = (s96) sparseArray.get(u96Var.M);
        if (s96Var3 == null) {
            ei3Var.skipFully(i3 - u96Var.N);
            u96Var.G = 0;
            return;
        }
        s96Var3.X.getClass();
        if (u96Var.G == 1) {
            u96Var.h(ei3Var, 3);
            int i20 = (hl7Var2.a[2] & 6) >> 1;
            if (i20 == 0) {
                u96Var.K = 1;
                int[] iArr2 = u96Var.L;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length * 2, 1)];
                }
                u96Var.L = iArr2;
                iArr2[0] = (i3 - u96Var.N) - 3;
            } else {
                u96Var.h(ei3Var, 4);
                int i21 = (hl7Var2.a[3] & 255) + 1;
                u96Var.K = i21;
                int[] iArr3 = u96Var.L;
                if (iArr3 == null) {
                    iArr3 = new int[i21];
                    i5 = 4;
                } else {
                    i5 = 4;
                    if (iArr3.length < i21) {
                        iArr3 = new int[Math.max(iArr3.length * 2, i21)];
                    }
                }
                u96Var.L = iArr3;
                if (i20 == 2) {
                    int i22 = (i3 - u96Var.N) - 4;
                    int i23 = u96Var.K;
                    Arrays.fill(iArr3, 0, i23, i22 / i23);
                } else {
                    if (i20 == 1) {
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = i5;
                        while (true) {
                            i11 = u96Var.K - 1;
                            iArr = u96Var.L;
                            if (i24 >= i11) {
                                break;
                            }
                            iArr[i24] = 0;
                            while (true) {
                                i12 = i26 + 1;
                                u96Var.h(ei3Var, i12);
                                int i27 = hl7Var2.a[i26] & 255;
                                int[] iArr4 = u96Var.L;
                                i13 = iArr4[i24] + i27;
                                iArr4[i24] = i13;
                                if (i27 != 255) {
                                    break;
                                } else {
                                    i26 = i12;
                                }
                            }
                            i25 += i13;
                            i24++;
                            i26 = i12;
                        }
                        iArr[i11] = ((i3 - u96Var.N) - i26) - i25;
                    } else {
                        if (i20 != 3) {
                            throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i20, null);
                        }
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = i5;
                        while (true) {
                            int i31 = u96Var.K - i15;
                            int[] iArr5 = u96Var.L;
                            if (i28 >= i31) {
                                i4 = i15;
                                i6 = i16;
                                iArr5[i31] = ((i3 - u96Var.N) - i30) - i29;
                                break;
                            }
                            iArr5[i28] = i16;
                            int i32 = i30 + 1;
                            u96Var.h(ei3Var, i32);
                            if (hl7Var2.a[i30] == 0) {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i33 = i16;
                            while (true) {
                                if (i33 >= i19) {
                                    i7 = i19;
                                    i8 = i15;
                                    i9 = i16;
                                    j = 0;
                                    i10 = i32;
                                    break;
                                }
                                i7 = i19;
                                int i34 = i15 << (7 - i33);
                                i8 = i15;
                                if ((hl7Var2.a[i30] & i34) != 0) {
                                    i10 = i32 + i33;
                                    u96Var.h(ei3Var, i10);
                                    i9 = i16;
                                    j = (~i34) & hl7Var2.a[i30] & 255;
                                    while (i32 < i10) {
                                        j = (j << i7) | ((long) (hl7Var2.a[i32] & 255));
                                        i32++;
                                    }
                                    if (i28 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i33 * 7) + 6)) - 1;
                                    break;
                                }
                                i33++;
                                i15 = i8;
                                i19 = i7;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i35 = (int) j;
                            int[] iArr6 = u96Var.L;
                            if (i28 != 0) {
                                i35 += iArr6[i28 - 1];
                            }
                            iArr6[i28] = i35;
                            i29 += i35;
                            i28++;
                            i30 = i10;
                            i15 = i8;
                            i19 = i7;
                            i16 = i9;
                        }
                    }
                    byte[] bArr6 = hl7Var2.a;
                    u96Var.H = u96Var.j((bArr6[i4] & 255) | (bArr6[i6] << 8)) + u96Var.B;
                    if (s96Var3.d != 2 || (i2 == 163 && (hl7Var2.a[2] & 128) == 128)) {
                        i14 = i4;
                    } else {
                        i14 = i6;
                    }
                    u96Var.O = i14;
                    u96Var.G = 2;
                    u96Var.J = i6;
                }
            }
            i4 = 1;
            i6 = 0;
            byte[] bArr7 = hl7Var2.a;
            u96Var.H = u96Var.j((bArr7[i4] & 255) | (bArr7[i6] << 8)) + u96Var.B;
            if (s96Var3.d != 2) {
                i14 = i4;
            } else {
                i14 = i4;
            }
            u96Var.O = i14;
            u96Var.G = 2;
            u96Var.J = i6;
        } else {
            i4 = 1;
        }
        if (i2 == 163) {
            while (true) {
                int i36 = u96Var.J;
                if (i36 >= u96Var.K) {
                    u96Var.G = 0;
                    return;
                }
                u96Var.f(s96Var3, ((long) ((u96Var.J * s96Var3.e) / 1000)) + u96Var.H, u96Var.O, u96Var.k(ei3Var, s96Var3, u96Var.L[i36], false), 0);
                u96Var.J++;
            }
        } else {
            while (true) {
                int i37 = u96Var.J;
                if (i37 >= u96Var.K) {
                    return;
                }
                int[] iArr7 = u96Var.L;
                boolean z = i4;
                iArr7[i37] = u96Var.k(ei3Var, s96Var3, iArr7[i37], z);
                u96Var.J += z ? 1 : 0;
            }
        }
    }

    public pj6 Q() {
        return new pj6((oj6) this.a);
    }

    public boolean R(String str) {
        String strY = Y(str);
        return "1".equals(strY) || Boolean.parseBoolean(strY);
    }

    public Integer S(String str) {
        String strY = Y(str);
        if (TextUtils.isEmpty(strY)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strY));
        } catch (NumberFormatException unused) {
            j0(str);
            return null;
        }
    }

    public JSONArray T(String str) {
        String strY = Y(str);
        if (TextUtils.isEmpty(strY)) {
            return null;
        }
        try {
            return new JSONArray(strY);
        } catch (JSONException unused) {
            j0(str);
            return null;
        }
    }

    public int[] U() {
        JSONArray jSONArrayT = T("gcm.n.light_settings");
        if (jSONArrayT == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayT.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayT.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayT.optInt(1);
            iArr[2] = jSONArrayT.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            jSONArrayT.toString();
            e.getMessage();
            return null;
        } catch (JSONException unused) {
            jSONArrayT.toString();
            return null;
        }
    }

    public Object[] V(String str) {
        JSONArray jSONArrayT = T(str.concat("_loc_args"));
        if (jSONArrayT == null) {
            return null;
        }
        int length = jSONArrayT.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = jSONArrayT.optString(i2);
        }
        return strArr;
    }

    public String W(String str) {
        return Y(str.concat("_loc_key"));
    }

    public String X(Resources resources, String str, String str2) {
        String strY = Y(str2);
        if (!TextUtils.isEmpty(strY)) {
            return strY;
        }
        String strW = W(str2);
        if (TextUtils.isEmpty(strW)) {
            return null;
        }
        int identifier = resources.getIdentifier(strW, "string", str);
        if (identifier == 0) {
            j0(str2.concat("_loc_key"));
            return null;
        }
        Object[] objArrV = V(str2);
        if (objArrV == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrV);
        } catch (MissingFormatArgumentException unused) {
            j0(str2);
            Arrays.toString(objArrV);
            return null;
        }
    }

    public String Y(String str) {
        Bundle bundle = (Bundle) this.a;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    public long[] Z() {
        JSONArray jSONArrayT = T("gcm.n.vibrate_timings");
        if (jSONArrayT == null) {
            return null;
        }
        try {
            if (jSONArrayT.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayT.length();
            long[] jArr = new long[length];
            for (int i2 = 0; i2 < length; i2++) {
                jArr[i2] = jSONArrayT.optLong(i2);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            jSONArrayT.toString();
            return null;
        }
    }

    public void a0(int i2, long j) throws ParserException {
        u96 u96Var = (u96) this.a;
        if (i2 == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i2 == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        int i3 = 3;
        switch (i2) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                u96Var.e(i2);
                u96Var.u.d = (int) j;
                return;
            case 136:
                u96Var.e(i2);
                u96Var.u.V = j == 1;
                return;
            case 155:
                u96Var.I = u96Var.j(j);
                return;
            case 159:
                u96Var.e(i2);
                u96Var.u.O = (int) j;
                return;
            case 176:
                u96Var.e(i2);
                u96Var.u.m = (int) j;
                return;
            case 179:
                u96Var.a(i2);
                u96Var.C.a(u96Var.j(j));
                return;
            case 186:
                u96Var.e(i2);
                u96Var.u.n = (int) j;
                return;
            case 215:
                u96Var.e(i2);
                u96Var.u.c = (int) j;
                return;
            case 231:
                u96Var.B = u96Var.j(j);
                return;
            case 238:
                u96Var.P = (int) j;
                return;
            case 241:
                if (u96Var.E) {
                    return;
                }
                u96Var.a(i2);
                u96Var.D.a(j);
                u96Var.E = true;
                return;
            case 251:
                u96Var.Q = true;
                return;
            case 16871:
                u96Var.e(i2);
                u96Var.u.g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                u96Var.x = j + u96Var.q;
                return;
            case 21432:
                int i4 = (int) j;
                u96Var.e(i2);
                if (i4 == 0) {
                    u96Var.u.w = 0;
                    return;
                }
                if (i4 == 1) {
                    u96Var.u.w = 2;
                    return;
                } else if (i4 == 3) {
                    u96Var.u.w = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    u96Var.u.w = 3;
                    return;
                }
            case 21680:
                u96Var.e(i2);
                u96Var.u.o = (int) j;
                return;
            case 21682:
                u96Var.e(i2);
                u96Var.u.q = (int) j;
                return;
            case 21690:
                u96Var.e(i2);
                u96Var.u.p = (int) j;
                return;
            case 21930:
                u96Var.e(i2);
                u96Var.u.U = j == 1;
                return;
            case 21998:
                u96Var.e(i2);
                u96Var.u.f = (int) j;
                return;
            case 22186:
                u96Var.e(i2);
                u96Var.u.R = j;
                return;
            case 22203:
                u96Var.e(i2);
                u96Var.u.S = j;
                return;
            case 25188:
                u96Var.e(i2);
                u96Var.u.P = (int) j;
                return;
            case 30114:
                u96Var.R = j;
                return;
            case 30321:
                u96Var.e(i2);
                int i5 = (int) j;
                if (i5 == 0) {
                    u96Var.u.r = 0;
                    return;
                }
                if (i5 == 1) {
                    u96Var.u.r = 1;
                    return;
                } else if (i5 == 2) {
                    u96Var.u.r = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    u96Var.u.r = 3;
                    return;
                }
            case 2352003:
                u96Var.e(i2);
                u96Var.u.e = (int) j;
                return;
            case 2807729:
                u96Var.r = j;
                return;
            default:
                switch (i2) {
                    case 21945:
                        u96Var.e(i2);
                        int i6 = (int) j;
                        if (i6 == 1) {
                            u96Var.u.A = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            u96Var.u.A = 1;
                            return;
                        }
                    case 21946:
                        u96Var.e(i2);
                        int i7 = (int) j;
                        if (i7 != 1) {
                            if (i7 == 16) {
                                i3 = 6;
                            } else if (i7 == 18) {
                                i3 = 7;
                            } else if (i7 != 6 && i7 != 7) {
                                i3 = -1;
                            }
                        }
                        if (i3 != -1) {
                            u96Var.u.z = i3;
                            return;
                        }
                        return;
                    case 21947:
                        u96Var.e(i2);
                        u96Var.u.x = true;
                        int iA = qd1.a((int) j);
                        if (iA != -1) {
                            u96Var.u.y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        u96Var.e(i2);
                        u96Var.u.B = (int) j;
                        return;
                    case 21949:
                        u96Var.e(i2);
                        u96Var.u.C = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        gz6 gz6Var = (gz6) this.a;
        gz6Var.getClass();
        entry.getClass();
        return new i76(entry, gz6Var);
    }

    @Override // defpackage.np6
    public void b(MraidView mraidView, String str, uq4 uq4Var) {
        str.getClass();
        ((rra) this.a).onAdClicked();
        Context context = mraidView.getContext();
        context.getClass();
        ph6 ph6Var = new ph6(uq4Var, 2);
        d2c d2cVar = uwa.c;
        d2cVar.getClass();
        d2cVar.a(context, f94.E(str), ph6Var);
    }

    public Bundle c0() {
        Bundle bundle = (Bundle) this.a;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    @Override // defpackage.np6
    public void d(MraidView mraidView, String str, uq4 uq4Var) {
        str.getClass();
        Context context = mraidView.getContext();
        context.getClass();
        uwa.b(context, str, new d91((rra) this.a, uq4Var));
    }

    public so7 d0(List list) {
        list.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i2 = Build.VERSION.SDK_INT;
        FragmentActivity fragmentActivity = (FragmentActivity) this.a;
        fragmentActivity.getClass();
        int i3 = fragmentActivity.getApplicationInfo().targetSdkVersion;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (to7.a.contains(str)) {
                linkedHashSet2.add(str);
            } else {
                linkedHashSet.add(str);
            }
        }
        if (linkedHashSet2.contains("android.permission.ACCESS_BACKGROUND_LOCATION") && (i2 == 29 || (i2 == 30 && i3 < 30))) {
            linkedHashSet2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            linkedHashSet.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        if (linkedHashSet2.contains("android.permission.POST_NOTIFICATIONS") && i2 >= 33 && i3 >= 33) {
            linkedHashSet2.remove("android.permission.POST_NOTIFICATIONS");
            linkedHashSet.add("android.permission.POST_NOTIFICATIONS");
        }
        so7 so7Var = new so7();
        so7Var.b = -1;
        so7Var.g = new LinkedHashSet();
        so7Var.f4137h = new LinkedHashSet();
        so7Var.f4138i = new LinkedHashSet();
        so7Var.j = new LinkedHashSet();
        so7Var.k = new LinkedHashSet();
        so7Var.l = new LinkedHashSet();
        so7Var.m = new LinkedHashSet();
        so7Var.a = fragmentActivity;
        so7Var.d = linkedHashSet;
        so7Var.e = linkedHashSet2;
        return so7Var;
    }

    @Override // defpackage.k02
    public long e(long j, long j2) {
        return 0L;
    }

    public so7 e0(String... strArr) {
        return d0(cd1.i(Arrays.copyOf(strArr, strArr.length)));
    }

    public void f0() {
        u51 u51Var = (u51) this.a;
        u51Var.getClass();
        xu0 xu0Var = xu0.c;
        byte[] bArrArray = u51Var.c.array();
        bArrArray.getClass();
        xu0Var.getClass();
        synchronized (xu0Var) {
            try {
                int i2 = xu0Var.b;
                if (bArrArray.length + i2 < vy.a) {
                    xu0Var.b = i2 + (bArrArray.length / 2);
                    xu0Var.a.addLast(bArrArray);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.k02
    public long g(long j, long j2) {
        return C.TIME_UNSET;
    }

    public void g0(int i2) {
        RecyclerView recyclerView = (RecyclerView) this.a;
        View childAt = recyclerView.getChildAt(i2);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i2);
    }

    @Override // defpackage.hwa
    public FileChannel getChannel() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.a;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        ho3.g(parcelFileDescriptor, "Not a file: ");
        return null;
    }

    @Override // defpackage.k02
    public long getTimeUs(long j) {
        return 0L;
    }

    @Override // defpackage.np6
    public void h(MraidView mraidView, yq4 yq4Var) {
        Object obj = (rra) this.a;
        eb0 eb0VarJ = jx6.J(yq4Var);
        ve veVar = (ve) obj;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0VarJ);
    }

    public void h0(Exception exc) {
        d8a d8aVar = (d8a) this.a;
        synchronized (d8aVar.a) {
            try {
                if (d8aVar.b) {
                    j2b.h("Cannot set the error on a completed task.");
                    return;
                }
                d8aVar.b = true;
                d8aVar.e = exc;
                d8aVar.a.notifyAll();
                d8aVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.np6
    public void i(MraidView mraidView) {
        ((AdProcessCallback) ((ve) ((rra) this.a)).b).processShown();
    }

    public void i0(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override // defpackage.np6
    public void j(MraidView mraidView, String str) {
        str.getClass();
    }

    @Override // defpackage.k02
    public long k(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.np6
    public void m(MraidView mraidView, yq4 yq4Var) {
        Object obj = (rra) this.a;
        eb0 eb0VarJ = jx6.J(yq4Var);
        ve veVar = (ve) obj;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
    }

    @Override // defpackage.xp4
    public void n(long j) {
        VttSubtitleView vttSubtitleView = ((lo8) this.a).f3582h;
        if (vttSubtitleView != null) {
            vttSubtitleView.dismiss(j);
        }
    }

    @Override // defpackage.k02
    public long o(long j) {
        return 1L;
    }

    @Override // com.cms.ad.sdk.api.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        adValue.getClass();
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        com.newleaf.app.android.victor.ad.cmsAd.c.a((RewardAd) this.a, adValue.getValueMicros());
    }

    @Override // defpackage.xp4
    public void onSubtitleShow(int i2, long j, String str) {
        VttSubtitleView vttSubtitleView = ((lo8) this.a).f3582h;
        if (vttSubtitleView != null) {
            vttSubtitleView.show(Long.valueOf(j), str);
        }
    }

    @Override // defpackage.af7
    public void q(int i2) {
        SeriesSecondaryListActivity seriesSecondaryListActivity = (SeriesSecondaryListActivity) this.a;
        int i3 = SeriesSecondaryListActivity.F;
        ((na) seriesSecondaryListActivity.C()).q.post(new s20(seriesSecondaryListActivity, i2, 23));
    }

    @Override // defpackage.np6
    public void r(MraidView mraidView, h78 h78Var) {
        WeakReference weakReference = a.c;
        Context contextQ = mraidView.q();
        if (contextQ == null) {
            contextQ = mraidView.getContext();
        }
        Context contextC = rya.c(contextQ, mraidView);
        contextC.getClass();
        yzb.K(contextC, h78Var);
    }

    @Override // defpackage.k02
    public long v() {
        return 0L;
    }

    @Override // defpackage.np6
    public void w(MraidView mraidView, String str, uq4 uq4Var) {
        str.getClass();
        ((rra) this.a).onAdClicked();
        Context context = mraidView.getContext();
        context.getClass();
        du4 du4Var = new du4(uq4Var);
        yyb yybVar = uwa.b;
        yybVar.getClass();
        yybVar.a(context, f94.E(str), du4Var);
    }

    @Override // defpackage.np6
    public void z(MraidView mraidView) {
        ((u5b) ((rra) this.a)).J(mraidView);
    }

    @Override // defpackage.np6
    public void J(MraidView mraidView) {
    }

    @Override // defpackage.np6
    public void f(MraidView mraidView) {
    }

    @Override // defpackage.k02
    public long c(long j, long j2) {
        return j2;
    }

    public /* synthetic */ iy4(Object obj) {
        this.a = obj;
    }

    public iy4(Bundle bundle) {
        if (bundle != null) {
            this.a = new Bundle(bundle);
        } else {
            j2b.o("data");
            throw null;
        }
    }
}
