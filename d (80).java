package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a53;
import defpackage.bxb;
import defpackage.ck9;
import defpackage.co1;
import defpackage.cp;
import defpackage.do1;
import defpackage.eo1;
import defpackage.fo1;
import defpackage.go1;
import defpackage.he8;
import defpackage.my5;
import defpackage.vn1;
import defpackage.we8;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import net.premiumads.sdk.PremiumAdConstants;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final int[] g = {0, 4, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseIntArray f202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f203i;
    public String a;
    public String b = "";
    public int c = 0;
    public final HashMap d = new HashMap();
    public boolean e = true;
    public final HashMap f = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f202h = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f203i = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 84);
        sparseIntArray.append(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 85);
        sparseIntArray.append(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static c d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, we8.f);
        r(cVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }

    public static int[] i(Barrier barrier, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            Object obj = null;
            try {
                iIntValue = he8.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.m;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.m.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static c j(Context context, AttributeSet attributeSet, boolean z) {
        do1 do1Var;
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? we8.f : we8.b);
        if (z) {
            r(cVar, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i2 = 0;
            while (true) {
                do1Var = cVar.e;
                if (i2 >= indexCount) {
                    break;
                }
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                fo1 fo1Var = cVar.c;
                go1 go1Var = cVar.f;
                eo1 eo1Var = cVar.d;
                if (index != 1 && 23 != index && 24 != index) {
                    eo1Var.a = true;
                    do1Var.b = true;
                    fo1Var.a = true;
                    go1Var.a = true;
                }
                SparseIntArray sparseIntArray = f202h;
                switch (sparseIntArray.get(index)) {
                    case 1:
                        do1Var.q = o(typedArrayObtainStyledAttributes, index, do1Var.q);
                        break;
                    case 2:
                        do1Var.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.J);
                        break;
                    case 3:
                        do1Var.p = o(typedArrayObtainStyledAttributes, index, do1Var.p);
                        break;
                    case 4:
                        do1Var.o = o(typedArrayObtainStyledAttributes, index, do1Var.o);
                        break;
                    case 5:
                        do1Var.z = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        do1Var.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, do1Var.D);
                        break;
                    case 7:
                        do1Var.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, do1Var.E);
                        break;
                    case 8:
                        do1Var.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.K);
                        break;
                    case 9:
                        do1Var.w = o(typedArrayObtainStyledAttributes, index, do1Var.w);
                        break;
                    case 10:
                        do1Var.v = o(typedArrayObtainStyledAttributes, index, do1Var.v);
                        break;
                    case 11:
                        do1Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.Q);
                        break;
                    case 12:
                        do1Var.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.R);
                        break;
                    case 13:
                        do1Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.N);
                        break;
                    case 14:
                        do1Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.P);
                        break;
                    case 15:
                        do1Var.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.S);
                        break;
                    case 16:
                        do1Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.O);
                        break;
                    case 17:
                        do1Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, do1Var.e);
                        break;
                    case 18:
                        do1Var.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, do1Var.f);
                        break;
                    case 19:
                        do1Var.g = typedArrayObtainStyledAttributes.getFloat(index, do1Var.g);
                        break;
                    case 20:
                        do1Var.x = typedArrayObtainStyledAttributes.getFloat(index, do1Var.x);
                        break;
                    case 21:
                        do1Var.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, do1Var.d);
                        break;
                    case 22:
                        int i3 = typedArrayObtainStyledAttributes.getInt(index, fo1Var.b);
                        fo1Var.b = i3;
                        fo1Var.b = g[i3];
                        break;
                    case 23:
                        do1Var.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, do1Var.c);
                        break;
                    case 24:
                        do1Var.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.G);
                        break;
                    case 25:
                        do1Var.f2637i = o(typedArrayObtainStyledAttributes, index, do1Var.f2637i);
                        break;
                    case 26:
                        do1Var.j = o(typedArrayObtainStyledAttributes, index, do1Var.j);
                        break;
                    case 27:
                        do1Var.F = typedArrayObtainStyledAttributes.getInt(index, do1Var.F);
                        break;
                    case 28:
                        do1Var.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.H);
                        break;
                    case 29:
                        do1Var.k = o(typedArrayObtainStyledAttributes, index, do1Var.k);
                        break;
                    case 30:
                        do1Var.l = o(typedArrayObtainStyledAttributes, index, do1Var.l);
                        break;
                    case 31:
                        do1Var.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.L);
                        break;
                    case 32:
                        do1Var.t = o(typedArrayObtainStyledAttributes, index, do1Var.t);
                        break;
                    case 33:
                        do1Var.u = o(typedArrayObtainStyledAttributes, index, do1Var.u);
                        break;
                    case 34:
                        do1Var.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.I);
                        break;
                    case 35:
                        do1Var.n = o(typedArrayObtainStyledAttributes, index, do1Var.n);
                        break;
                    case 36:
                        do1Var.m = o(typedArrayObtainStyledAttributes, index, do1Var.m);
                        break;
                    case 37:
                        do1Var.y = typedArrayObtainStyledAttributes.getFloat(index, do1Var.y);
                        break;
                    case 38:
                        cVar.a = typedArrayObtainStyledAttributes.getResourceId(index, cVar.a);
                        break;
                    case 39:
                        do1Var.V = typedArrayObtainStyledAttributes.getFloat(index, do1Var.V);
                        break;
                    case 40:
                        do1Var.U = typedArrayObtainStyledAttributes.getFloat(index, do1Var.U);
                        break;
                    case 41:
                        do1Var.W = typedArrayObtainStyledAttributes.getInt(index, do1Var.W);
                        break;
                    case 42:
                        do1Var.X = typedArrayObtainStyledAttributes.getInt(index, do1Var.X);
                        break;
                    case 43:
                        fo1Var.d = typedArrayObtainStyledAttributes.getFloat(index, fo1Var.d);
                        break;
                    case 44:
                        go1Var.m = true;
                        go1Var.n = typedArrayObtainStyledAttributes.getDimension(index, go1Var.n);
                        break;
                    case 45:
                        go1Var.c = typedArrayObtainStyledAttributes.getFloat(index, go1Var.c);
                        break;
                    case 46:
                        go1Var.d = typedArrayObtainStyledAttributes.getFloat(index, go1Var.d);
                        break;
                    case 47:
                        go1Var.e = typedArrayObtainStyledAttributes.getFloat(index, go1Var.e);
                        break;
                    case 48:
                        go1Var.f = typedArrayObtainStyledAttributes.getFloat(index, go1Var.f);
                        break;
                    case 49:
                        go1Var.g = typedArrayObtainStyledAttributes.getDimension(index, go1Var.g);
                        break;
                    case 50:
                        go1Var.f2873h = typedArrayObtainStyledAttributes.getDimension(index, go1Var.f2873h);
                        break;
                    case 51:
                        go1Var.j = typedArrayObtainStyledAttributes.getDimension(index, go1Var.j);
                        break;
                    case 52:
                        go1Var.k = typedArrayObtainStyledAttributes.getDimension(index, go1Var.k);
                        break;
                    case 53:
                        go1Var.l = typedArrayObtainStyledAttributes.getDimension(index, go1Var.l);
                        break;
                    case 54:
                        do1Var.Y = typedArrayObtainStyledAttributes.getInt(index, do1Var.Y);
                        break;
                    case 55:
                        do1Var.Z = typedArrayObtainStyledAttributes.getInt(index, do1Var.Z);
                        break;
                    case 56:
                        do1Var.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.a0);
                        break;
                    case 57:
                        do1Var.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.b0);
                        break;
                    case 58:
                        do1Var.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.c0);
                        break;
                    case 59:
                        do1Var.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.d0);
                        break;
                    case 60:
                        go1Var.b = typedArrayObtainStyledAttributes.getFloat(index, go1Var.b);
                        break;
                    case 61:
                        do1Var.A = o(typedArrayObtainStyledAttributes, index, do1Var.A);
                        break;
                    case 62:
                        do1Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.B);
                        break;
                    case 63:
                        do1Var.C = typedArrayObtainStyledAttributes.getFloat(index, do1Var.C);
                        break;
                    case 64:
                        eo1Var.b = o(typedArrayObtainStyledAttributes, index, eo1Var.b);
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                            eo1Var.d = a53.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        } else {
                            eo1Var.d = typedArrayObtainStyledAttributes.getString(index);
                        }
                        break;
                    case 66:
                        eo1Var.f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 67:
                        eo1Var.f2701h = typedArrayObtainStyledAttributes.getFloat(index, eo1Var.f2701h);
                        break;
                    case 68:
                        fo1Var.e = typedArrayObtainStyledAttributes.getFloat(index, fo1Var.e);
                        break;
                    case 69:
                        do1Var.e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                        break;
                    case 70:
                        do1Var.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        do1Var.g0 = typedArrayObtainStyledAttributes.getInt(index, do1Var.g0);
                        break;
                    case 73:
                        do1Var.h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.h0);
                        break;
                    case 74:
                        do1Var.k0 = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case BANNER_SIZE_NEGOTIATED_VALUE:
                        do1Var.o0 = typedArrayObtainStyledAttributes.getBoolean(index, do1Var.o0);
                        break;
                    case DNS_OVER_HTTP_FLOW_VALUE:
                        eo1Var.e = typedArrayObtainStyledAttributes.getInt(index, eo1Var.e);
                        break;
                    case 77:
                        do1Var.l0 = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 78:
                        fo1Var.c = typedArrayObtainStyledAttributes.getInt(index, fo1Var.c);
                        break;
                    case 79:
                        eo1Var.g = typedArrayObtainStyledAttributes.getFloat(index, eo1Var.g);
                        break;
                    case 80:
                        do1Var.m0 = typedArrayObtainStyledAttributes.getBoolean(index, do1Var.m0);
                        break;
                    case 81:
                        do1Var.n0 = typedArrayObtainStyledAttributes.getBoolean(index, do1Var.n0);
                        break;
                    case 82:
                        eo1Var.c = typedArrayObtainStyledAttributes.getInteger(index, eo1Var.c);
                        break;
                    case 83:
                        go1Var.f2874i = o(typedArrayObtainStyledAttributes, index, go1Var.f2874i);
                        break;
                    case 84:
                        eo1Var.j = typedArrayObtainStyledAttributes.getInteger(index, eo1Var.j);
                        break;
                    case 85:
                        eo1Var.f2702i = typedArrayObtainStyledAttributes.getFloat(index, eo1Var.f2702i);
                        break;
                    case 86:
                        int i4 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i4 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            eo1Var.m = resourceId;
                            if (resourceId != -1) {
                                eo1Var.l = -2;
                            }
                        } else if (i4 != 3) {
                            eo1Var.l = typedArrayObtainStyledAttributes.getInteger(index, eo1Var.m);
                        } else {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            eo1Var.k = string;
                            if (string.indexOf("/") <= 0) {
                                eo1Var.l = -1;
                            } else {
                                eo1Var.m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                eo1Var.l = -2;
                            }
                        }
                        break;
                    case 87:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        break;
                    case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                    case 90:
                    default:
                        Integer.toHexString(index);
                        sparseIntArray.get(index);
                        break;
                    case 91:
                        do1Var.r = o(typedArrayObtainStyledAttributes, index, do1Var.r);
                        break;
                    case 92:
                        do1Var.s = o(typedArrayObtainStyledAttributes, index, do1Var.s);
                        break;
                    case 93:
                        do1Var.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.M);
                        break;
                    case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                        do1Var.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, do1Var.T);
                        break;
                    case 95:
                        p(do1Var, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        p(do1Var, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        do1Var.p0 = typedArrayObtainStyledAttributes.getInt(index, do1Var.p0);
                        break;
                }
                i2++;
            }
            if (do1Var.k0 != null) {
                do1Var.j0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }

    public static int o(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    public static void p(Object obj, TypedArray typedArray, int i2, int i3) {
        int dimensionPixelSize;
        co1 co1Var;
        do1 do1Var;
        ConstraintLayout.LayoutParams layoutParams;
        if (obj == null) {
            return;
        }
        int i4 = typedArray.peekValue(i2).type;
        boolean z = true;
        int i5 = 0;
        if (i4 != 3) {
            if (i4 != 5) {
                dimensionPixelSize = typedArray.getInt(i2, 0);
                if (dimensionPixelSize == -4) {
                    i5 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = i5;
                        layoutParams.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = i5;
                        layoutParams.X = z;
                        return;
                    }
                }
                if (obj instanceof do1) {
                    do1Var = (do1) obj;
                    if (i3 == 0) {
                        do1Var.c = i5;
                        do1Var.m0 = z;
                        return;
                    } else {
                        do1Var.d = i5;
                        do1Var.n0 = z;
                        return;
                    }
                }
                if (obj instanceof co1) {
                    co1Var = (co1) obj;
                    if (i3 == 0) {
                        co1Var.b(23, i5);
                        co1Var.d(80, z);
                        return;
                    } else {
                        co1Var.b(21, i5);
                        co1Var.d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i2, 0);
            z = false;
            i5 = dimensionPixelSize;
            if (obj instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) obj;
                if (i3 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i5;
                    layoutParams.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = i5;
                    layoutParams.X = z;
                    return;
                }
            }
            if (obj instanceof do1) {
                do1Var = (do1) obj;
                if (i3 == 0) {
                    do1Var.c = i5;
                    do1Var.m0 = z;
                    return;
                } else {
                    do1Var.d = i5;
                    do1Var.n0 = z;
                    return;
                }
            }
            if (obj instanceof co1) {
                co1Var = (co1) obj;
                if (i3 == 0) {
                    co1Var.b(23, i5);
                    co1Var.d(80, z);
                    return;
                } else {
                    co1Var.b(21, i5);
                    co1Var.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i2);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                    }
                    q(layoutParams2, strTrim2);
                    return;
                }
                if (obj instanceof do1) {
                    ((do1) obj).z = strTrim2;
                    return;
                } else {
                    if (obj instanceof co1) {
                        ((co1) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if (TJAdUnitConstants.String.WEIGHT.equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.H = f;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.I = f;
                            return;
                        }
                    }
                    if (obj instanceof do1) {
                        do1 do1Var2 = (do1) obj;
                        if (i3 == 0) {
                            do1Var2.c = 0;
                            do1Var2.V = f;
                            return;
                        } else {
                            do1Var2.d = 0;
                            do1Var2.U = f;
                            return;
                        }
                    }
                    if (obj instanceof co1) {
                        co1 co1Var2 = (co1) obj;
                        if (i3 == 0) {
                            co1Var2.b(23, 0);
                            co1Var2.a(f, 39);
                            return;
                        } else {
                            co1Var2.b(21, 0);
                            co1Var2.a(f, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).width = 0;
                            layoutParams4.R = fMax;
                            layoutParams4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).height = 0;
                            layoutParams4.S = fMax;
                            layoutParams4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof do1) {
                        do1 do1Var3 = (do1) obj;
                        if (i3 == 0) {
                            do1Var3.c = 0;
                            do1Var3.e0 = fMax;
                            do1Var3.Y = 2;
                            return;
                        } else {
                            do1Var3.d = 0;
                            do1Var3.f0 = fMax;
                            do1Var3.Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof co1) {
                        co1 co1Var3 = (co1) obj;
                        if (i3 == 0) {
                            co1Var3.b(23, 0);
                            co1Var3.b(54, 2);
                        } else {
                            co1Var3.b(21, 0);
                            co1Var3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void q(ConstraintLayout.LayoutParams layoutParams, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            int i3 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i3 = i2;
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            if (i3 == 1) {
                                Math.abs(f2 / f);
                            } else {
                                Math.abs(f / f2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.G = str;
    }

    public static void r(c cVar, TypedArray typedArray) {
        char c;
        int indexCount = typedArray.getIndexCount();
        co1 co1Var = new co1();
        co1Var.a = new int[10];
        co1Var.b = new int[10];
        int i2 = 0;
        co1Var.c = 0;
        co1Var.d = new int[10];
        co1Var.e = new float[10];
        co1Var.f = 0;
        co1Var.g = new int[5];
        co1Var.f465h = new String[5];
        co1Var.f466i = 0;
        co1Var.j = new int[4];
        co1Var.k = new boolean[4];
        co1Var.l = 0;
        cVar.f201h = co1Var;
        eo1 eo1Var = cVar.d;
        eo1Var.a = false;
        do1 do1Var = cVar.e;
        do1Var.b = false;
        fo1 fo1Var = cVar.c;
        fo1Var.a = false;
        go1 go1Var = cVar.f;
        go1Var.a = false;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            int i4 = f203i.get(index);
            SparseIntArray sparseIntArray = f202h;
            switch (i4) {
                case 2:
                    c = 5;
                    co1Var.b(2, typedArray.getDimensionPixelSize(index, do1Var.J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    c = 5;
                    break;
                case 5:
                    c = 5;
                    co1Var.c(5, typedArray.getString(index));
                    break;
                case 6:
                    co1Var.b(6, typedArray.getDimensionPixelOffset(index, do1Var.D));
                    c = 5;
                    break;
                case 7:
                    co1Var.b(7, typedArray.getDimensionPixelOffset(index, do1Var.E));
                    c = 5;
                    break;
                case 8:
                    co1Var.b(8, typedArray.getDimensionPixelSize(index, do1Var.K));
                    c = 5;
                    break;
                case 11:
                    co1Var.b(11, typedArray.getDimensionPixelSize(index, do1Var.Q));
                    c = 5;
                    break;
                case 12:
                    co1Var.b(12, typedArray.getDimensionPixelSize(index, do1Var.R));
                    c = 5;
                    break;
                case 13:
                    co1Var.b(13, typedArray.getDimensionPixelSize(index, do1Var.N));
                    c = 5;
                    break;
                case 14:
                    co1Var.b(14, typedArray.getDimensionPixelSize(index, do1Var.P));
                    c = 5;
                    break;
                case 15:
                    co1Var.b(15, typedArray.getDimensionPixelSize(index, do1Var.S));
                    c = 5;
                    break;
                case 16:
                    co1Var.b(16, typedArray.getDimensionPixelSize(index, do1Var.O));
                    c = 5;
                    break;
                case 17:
                    co1Var.b(17, typedArray.getDimensionPixelOffset(index, do1Var.e));
                    c = 5;
                    break;
                case 18:
                    co1Var.b(18, typedArray.getDimensionPixelOffset(index, do1Var.f));
                    c = 5;
                    break;
                case 19:
                    co1Var.a(typedArray.getFloat(index, do1Var.g), 19);
                    c = 5;
                    break;
                case 20:
                    co1Var.a(typedArray.getFloat(index, do1Var.x), 20);
                    c = 5;
                    break;
                case 21:
                    co1Var.b(21, typedArray.getLayoutDimension(index, do1Var.d));
                    c = 5;
                    break;
                case 22:
                    co1Var.b(22, g[typedArray.getInt(index, fo1Var.b)]);
                    c = 5;
                    break;
                case 23:
                    co1Var.b(23, typedArray.getLayoutDimension(index, do1Var.c));
                    c = 5;
                    break;
                case 24:
                    co1Var.b(24, typedArray.getDimensionPixelSize(index, do1Var.G));
                    c = 5;
                    break;
                case 27:
                    co1Var.b(27, typedArray.getInt(index, do1Var.F));
                    c = 5;
                    break;
                case 28:
                    co1Var.b(28, typedArray.getDimensionPixelSize(index, do1Var.H));
                    c = 5;
                    break;
                case 31:
                    co1Var.b(31, typedArray.getDimensionPixelSize(index, do1Var.L));
                    c = 5;
                    break;
                case 34:
                    co1Var.b(34, typedArray.getDimensionPixelSize(index, do1Var.I));
                    c = 5;
                    break;
                case 37:
                    co1Var.a(typedArray.getFloat(index, do1Var.y), 37);
                    c = 5;
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, cVar.a);
                    cVar.a = resourceId;
                    co1Var.b(38, resourceId);
                    c = 5;
                    break;
                case 39:
                    co1Var.a(typedArray.getFloat(index, do1Var.V), 39);
                    c = 5;
                    break;
                case 40:
                    co1Var.a(typedArray.getFloat(index, do1Var.U), 40);
                    c = 5;
                    break;
                case 41:
                    co1Var.b(41, typedArray.getInt(index, do1Var.W));
                    c = 5;
                    break;
                case 42:
                    co1Var.b(42, typedArray.getInt(index, do1Var.X));
                    c = 5;
                    break;
                case 43:
                    co1Var.a(typedArray.getFloat(index, fo1Var.d), 43);
                    c = 5;
                    break;
                case 44:
                    co1Var.d(44, true);
                    co1Var.a(typedArray.getDimension(index, go1Var.n), 44);
                    c = 5;
                    break;
                case 45:
                    co1Var.a(typedArray.getFloat(index, go1Var.c), 45);
                    c = 5;
                    break;
                case 46:
                    co1Var.a(typedArray.getFloat(index, go1Var.d), 46);
                    c = 5;
                    break;
                case 47:
                    co1Var.a(typedArray.getFloat(index, go1Var.e), 47);
                    c = 5;
                    break;
                case 48:
                    co1Var.a(typedArray.getFloat(index, go1Var.f), 48);
                    c = 5;
                    break;
                case 49:
                    co1Var.a(typedArray.getDimension(index, go1Var.g), 49);
                    c = 5;
                    break;
                case 50:
                    co1Var.a(typedArray.getDimension(index, go1Var.f2873h), 50);
                    c = 5;
                    break;
                case 51:
                    co1Var.a(typedArray.getDimension(index, go1Var.j), 51);
                    c = 5;
                    break;
                case 52:
                    co1Var.a(typedArray.getDimension(index, go1Var.k), 52);
                    c = 5;
                    break;
                case 53:
                    co1Var.a(typedArray.getDimension(index, go1Var.l), 53);
                    c = 5;
                    break;
                case 54:
                    co1Var.b(54, typedArray.getInt(index, do1Var.Y));
                    c = 5;
                    break;
                case 55:
                    co1Var.b(55, typedArray.getInt(index, do1Var.Z));
                    c = 5;
                    break;
                case 56:
                    co1Var.b(56, typedArray.getDimensionPixelSize(index, do1Var.a0));
                    c = 5;
                    break;
                case 57:
                    co1Var.b(57, typedArray.getDimensionPixelSize(index, do1Var.b0));
                    c = 5;
                    break;
                case 58:
                    co1Var.b(58, typedArray.getDimensionPixelSize(index, do1Var.c0));
                    c = 5;
                    break;
                case 59:
                    co1Var.b(59, typedArray.getDimensionPixelSize(index, do1Var.d0));
                    c = 5;
                    break;
                case 60:
                    co1Var.a(typedArray.getFloat(index, go1Var.b), 60);
                    c = 5;
                    break;
                case 62:
                    co1Var.b(62, typedArray.getDimensionPixelSize(index, do1Var.B));
                    c = 5;
                    break;
                case 63:
                    co1Var.a(typedArray.getFloat(index, do1Var.C), 63);
                    c = 5;
                    break;
                case 64:
                    co1Var.b(64, o(typedArray, index, eo1Var.b));
                    c = 5;
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        co1Var.c(65, typedArray.getString(index));
                    } else {
                        co1Var.c(65, a53.d[typedArray.getInteger(index, i2)]);
                    }
                    c = 5;
                    break;
                case 66:
                    i2 = 0;
                    co1Var.b(66, typedArray.getInt(index, 0));
                    c = 5;
                    break;
                case 67:
                    co1Var.a(typedArray.getFloat(index, eo1Var.f2701h), 67);
                    i2 = 0;
                    c = 5;
                    break;
                case 68:
                    co1Var.a(typedArray.getFloat(index, fo1Var.e), 68);
                    i2 = 0;
                    c = 5;
                    break;
                case 69:
                    co1Var.a(typedArray.getFloat(index, 1.0f), 69);
                    i2 = 0;
                    c = 5;
                    break;
                case 70:
                    co1Var.a(typedArray.getFloat(index, 1.0f), 70);
                    i2 = 0;
                    c = 5;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    i2 = 0;
                    c = 5;
                    break;
                case 72:
                    co1Var.b(72, typedArray.getInt(index, do1Var.g0));
                    i2 = 0;
                    c = 5;
                    break;
                case 73:
                    co1Var.b(73, typedArray.getDimensionPixelSize(index, do1Var.h0));
                    i2 = 0;
                    c = 5;
                    break;
                case 74:
                    co1Var.c(74, typedArray.getString(index));
                    i2 = 0;
                    c = 5;
                    break;
                case BANNER_SIZE_NEGOTIATED_VALUE:
                    co1Var.d(75, typedArray.getBoolean(index, do1Var.o0));
                    i2 = 0;
                    c = 5;
                    break;
                case DNS_OVER_HTTP_FLOW_VALUE:
                    co1Var.b(76, typedArray.getInt(index, eo1Var.e));
                    i2 = 0;
                    c = 5;
                    break;
                case 77:
                    co1Var.c(77, typedArray.getString(index));
                    i2 = 0;
                    c = 5;
                    break;
                case 78:
                    co1Var.b(78, typedArray.getInt(index, fo1Var.c));
                    i2 = 0;
                    c = 5;
                    break;
                case 79:
                    co1Var.a(typedArray.getFloat(index, eo1Var.g), 79);
                    i2 = 0;
                    c = 5;
                    break;
                case 80:
                    co1Var.d(80, typedArray.getBoolean(index, do1Var.m0));
                    i2 = 0;
                    c = 5;
                    break;
                case 81:
                    co1Var.d(81, typedArray.getBoolean(index, do1Var.n0));
                    i2 = 0;
                    c = 5;
                    break;
                case 82:
                    co1Var.b(82, typedArray.getInteger(index, eo1Var.c));
                    i2 = 0;
                    c = 5;
                    break;
                case 83:
                    co1Var.b(83, o(typedArray, index, go1Var.f2874i));
                    i2 = 0;
                    c = 5;
                    break;
                case 84:
                    co1Var.b(84, typedArray.getInteger(index, eo1Var.j));
                    i2 = 0;
                    c = 5;
                    break;
                case 85:
                    co1Var.a(typedArray.getFloat(index, eo1Var.f2702i), 85);
                    i2 = 0;
                    c = 5;
                    break;
                case 86:
                    int i5 = typedArray.peekValue(index).type;
                    if (i5 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        eo1Var.m = resourceId2;
                        co1Var.b(89, resourceId2);
                        if (eo1Var.m != -1) {
                            eo1Var.l = -2;
                            co1Var.b(88, -2);
                        }
                    } else if (i5 == 3) {
                        String string = typedArray.getString(index);
                        eo1Var.k = string;
                        co1Var.c(90, string);
                        if (eo1Var.k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            eo1Var.m = resourceId3;
                            co1Var.b(89, resourceId3);
                            eo1Var.l = -2;
                            co1Var.b(88, -2);
                        } else {
                            eo1Var.l = -1;
                            co1Var.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, eo1Var.m);
                        eo1Var.l = integer;
                        co1Var.b(88, integer);
                    }
                    i2 = 0;
                    c = 5;
                    break;
                case 87:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    c = 5;
                    break;
                case 93:
                    co1Var.b(93, typedArray.getDimensionPixelSize(index, do1Var.M));
                    c = 5;
                    break;
                case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                    co1Var.b(94, typedArray.getDimensionPixelSize(index, do1Var.T));
                    c = 5;
                    break;
                case 95:
                    p(co1Var, typedArray, index, i2);
                    c = 5;
                    break;
                case 96:
                    p(co1Var, typedArray, index, 1);
                    c = 5;
                    break;
                case 97:
                    co1Var.b(97, typedArray.getInt(index, do1Var.p0));
                    c = 5;
                    break;
                case 98:
                    if (MotionLayout.H0) {
                        int resourceId4 = typedArray.getResourceId(index, cVar.a);
                        cVar.a = resourceId4;
                        if (resourceId4 == -1) {
                            cVar.b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        cVar.b = typedArray.getString(index);
                    } else {
                        cVar.a = typedArray.getResourceId(index, cVar.a);
                    }
                    c = 5;
                    break;
                case 99:
                    co1Var.d(99, typedArray.getBoolean(index, do1Var.f2636h));
                    c = 5;
                    break;
            }
        }
    }

    public static String t(int i2) {
        switch (i2) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return TtmlNode.END;
            default:
                return AdError.UNDEFINED_DOMAIN;
        }
    }

    public final void a(MotionLayout motionLayout) {
        c cVar;
        int childCount = motionLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = motionLayout.getChildAt(i2);
            int id = childAt.getId();
            Integer numValueOf = Integer.valueOf(id);
            HashMap map = this.f;
            if (!map.containsKey(numValueOf)) {
                bxb.C(childAt);
            } else if (this.e && id == -1) {
                my5.h("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            } else if (map.containsKey(Integer.valueOf(id)) && (cVar = (c) map.get(Integer.valueOf(id))) != null) {
                vn1.e(childAt, cVar.g);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                bxb.C(childAt);
            } else {
                if (this.e && id == -1) {
                    my5.h("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    c cVar = (c) map.get(Integer.valueOf(id));
                    if (cVar != null) {
                        fo1 fo1Var = cVar.c;
                        do1 do1Var = cVar.e;
                        go1 go1Var = cVar.f;
                        if (childAt instanceof Barrier) {
                            do1Var.i0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(do1Var.g0);
                            barrier.setMargin(do1Var.h0);
                            barrier.setAllowsGoneWidget(do1Var.o0);
                            int[] iArr = do1Var.j0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = do1Var.k0;
                                if (str != null) {
                                    int[] iArrI = i(barrier, str);
                                    do1Var.j0 = iArrI;
                                    barrier.setReferencedIds(iArrI);
                                }
                            }
                        }
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        layoutParams.a();
                        cVar.a(layoutParams);
                        vn1.e(childAt, cVar.g);
                        childAt.setLayoutParams(layoutParams);
                        if (fo1Var.c == 0) {
                            childAt.setVisibility(fo1Var.b);
                        }
                        childAt.setAlpha(fo1Var.d);
                        childAt.setRotation(go1Var.b);
                        childAt.setRotationX(go1Var.c);
                        childAt.setRotationY(go1Var.d);
                        childAt.setScaleX(go1Var.e);
                        childAt.setScaleY(go1Var.f);
                        if (go1Var.f2874i != -1) {
                            View viewFindViewById = ((View) childAt.getParent()).findViewById(go1Var.f2874i);
                            if (viewFindViewById != null) {
                                float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    float left = right - childAt.getLeft();
                                    float top = bottom - childAt.getTop();
                                    childAt.setPivotX(left);
                                    childAt.setPivotY(top);
                                }
                            }
                        } else {
                            if (!Float.isNaN(go1Var.g)) {
                                childAt.setPivotX(go1Var.g);
                            }
                            if (!Float.isNaN(go1Var.f2873h)) {
                                childAt.setPivotY(go1Var.f2873h);
                            }
                        }
                        childAt.setTranslationX(go1Var.j);
                        childAt.setTranslationY(go1Var.k);
                        childAt.setTranslationZ(go1Var.l);
                        if (go1Var.m) {
                            childAt.setElevation(go1Var.n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            c cVar2 = (c) map.get(num);
            if (cVar2 != null) {
                do1 do1Var2 = cVar2.e;
                if (do1Var2.i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = do1Var2.j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = do1Var2.k0;
                        if (str2 != null) {
                            int[] iArrI2 = i(barrier2, str2);
                            do1Var2.j0 = iArrI2;
                            barrier2.setReferencedIds(iArrI2);
                        }
                    }
                    barrier2.setType(do1Var2.g0);
                    barrier2.setMargin(do1Var2.h0);
                    ck9 ck9Var = ConstraintLayout.r;
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                    barrier2.r();
                    cVar2.a(layoutParams2);
                    constraintLayout.addView(barrier2, layoutParams2);
                }
                if (do1Var2.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ck9 ck9Var2 = ConstraintLayout.r;
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
                    cVar2.a(layoutParams3);
                    constraintLayout.addView(guideline, layoutParams3);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).g(constraintLayout);
            }
        }
    }

    public final void e(int i2, int i3) {
        c cVar;
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f;
        if (!map.containsKey(numValueOf) || (cVar = (c) map.get(Integer.valueOf(i2))) == null) {
            return;
        }
        do1 do1Var = cVar.e;
        switch (i3) {
            case 1:
                do1Var.j = -1;
                do1Var.f2637i = -1;
                do1Var.G = -1;
                do1Var.N = Integer.MIN_VALUE;
                break;
            case 2:
                do1Var.l = -1;
                do1Var.k = -1;
                do1Var.H = -1;
                do1Var.P = Integer.MIN_VALUE;
                break;
            case 3:
                do1Var.n = -1;
                do1Var.m = -1;
                do1Var.I = 0;
                do1Var.O = Integer.MIN_VALUE;
                break;
            case 4:
                do1Var.o = -1;
                do1Var.p = -1;
                do1Var.J = 0;
                do1Var.Q = Integer.MIN_VALUE;
                break;
            case 5:
                do1Var.q = -1;
                do1Var.r = -1;
                do1Var.s = -1;
                do1Var.M = 0;
                do1Var.T = Integer.MIN_VALUE;
                break;
            case 6:
                do1Var.t = -1;
                do1Var.u = -1;
                do1Var.L = 0;
                do1Var.S = Integer.MIN_VALUE;
                break;
            case 7:
                do1Var.v = -1;
                do1Var.w = -1;
                do1Var.K = 0;
                do1Var.R = Integer.MIN_VALUE;
                break;
            case 8:
                do1Var.C = -1.0f;
                do1Var.B = -1;
                do1Var.A = -1;
                break;
            default:
                zg0.p("unknown constraint");
                break;
        }
    }

    public final void f(ConstraintLayout constraintLayout) {
        int i2;
        HashMap map;
        HashMap map2;
        d dVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map3 = dVar.f;
        map3.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (dVar.e && id == -1) {
                my5.h("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map3.containsKey(Integer.valueOf(id))) {
                map3.put(Integer.valueOf(id), new c());
            }
            c cVar = (c) map3.get(Integer.valueOf(id));
            if (cVar == null) {
                i2 = childCount;
                map = map3;
            } else {
                fo1 fo1Var = cVar.c;
                do1 do1Var = cVar.e;
                go1 go1Var = cVar.f;
                HashMap map4 = new HashMap();
                Class<?> cls = childAt.getClass();
                HashMap map5 = dVar.d;
                for (String str : map5.keySet()) {
                    vn1 vn1Var = (vn1) map5.get(str);
                    int i4 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2 = map3;
                            try {
                                map4.put(str, new vn1(vn1Var, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e) {
                                e = e;
                                e.printStackTrace();
                            } catch (NoSuchMethodException e2) {
                                e = e2;
                                e.printStackTrace();
                            } catch (InvocationTargetException e3) {
                                e = e3;
                                e.printStackTrace();
                            }
                        } else {
                            map2 = map3;
                            map4.put(str, new vn1(vn1Var, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        map2 = map3;
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                        map2 = map3;
                    } catch (InvocationTargetException e6) {
                        e = e6;
                        map2 = map3;
                    }
                    childCount = i4;
                    map3 = map2;
                }
                i2 = childCount;
                map = map3;
                cVar.g = map4;
                cVar.c(id, layoutParams);
                fo1Var.b = childAt.getVisibility();
                fo1Var.d = childAt.getAlpha();
                go1Var.b = childAt.getRotation();
                go1Var.c = childAt.getRotationX();
                go1Var.d = childAt.getRotationY();
                go1Var.e = childAt.getScaleX();
                go1Var.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    go1Var.g = pivotX;
                    go1Var.f2873h = pivotY;
                }
                go1Var.j = childAt.getTranslationX();
                go1Var.k = childAt.getTranslationY();
                go1Var.l = childAt.getTranslationZ();
                if (go1Var.m) {
                    go1Var.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    do1Var.o0 = barrier.getAllowsGoneWidget();
                    do1Var.j0 = barrier.getReferencedIds();
                    do1Var.g0 = barrier.getType();
                    do1Var.h0 = barrier.getMargin();
                }
            }
            i3++;
            dVar = this;
            childCount = i2;
            map3 = map;
        }
    }

    public final void g(int i2, int i3, int i4, int i5) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new c());
        }
        c cVar = (c) map.get(Integer.valueOf(i2));
        if (cVar == null) {
            return;
        }
        do1 do1Var = cVar.e;
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    do1Var.f2637i = i4;
                    do1Var.j = -1;
                    return;
                } else if (i5 != 2) {
                    cp.k("left to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.j = i4;
                    do1Var.f2637i = -1;
                    return;
                }
            case 2:
                if (i5 == 1) {
                    do1Var.k = i4;
                    do1Var.l = -1;
                    return;
                } else if (i5 != 2) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.l = i4;
                    do1Var.k = -1;
                    return;
                }
            case 3:
                if (i5 == 3) {
                    do1Var.m = i4;
                    do1Var.n = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                    return;
                }
                if (i5 != 4) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                }
                do1Var.n = i4;
                do1Var.m = -1;
                do1Var.q = -1;
                do1Var.r = -1;
                do1Var.s = -1;
                return;
            case 4:
                if (i5 == 4) {
                    do1Var.p = i4;
                    do1Var.o = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                    return;
                }
                if (i5 != 3) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                }
                do1Var.o = i4;
                do1Var.p = -1;
                do1Var.q = -1;
                do1Var.r = -1;
                do1Var.s = -1;
                return;
            case 5:
                if (i5 == 5) {
                    do1Var.q = i4;
                    do1Var.p = -1;
                    do1Var.o = -1;
                    do1Var.m = -1;
                    do1Var.n = -1;
                    return;
                }
                if (i5 == 3) {
                    do1Var.r = i4;
                    do1Var.p = -1;
                    do1Var.o = -1;
                    do1Var.m = -1;
                    do1Var.n = -1;
                    return;
                }
                if (i5 != 4) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                }
                do1Var.s = i4;
                do1Var.p = -1;
                do1Var.o = -1;
                do1Var.m = -1;
                do1Var.n = -1;
                return;
            case 6:
                if (i5 == 6) {
                    do1Var.u = i4;
                    do1Var.t = -1;
                    return;
                } else if (i5 != 7) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.t = i4;
                    do1Var.u = -1;
                    return;
                }
            case 7:
                if (i5 == 7) {
                    do1Var.w = i4;
                    do1Var.v = -1;
                    return;
                } else if (i5 != 6) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.v = i4;
                    do1Var.w = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(t(i3) + " to " + t(i5) + " unknown");
        }
    }

    public final void h(int i2, int i3, int i4, int i5, int i6) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new c());
        }
        c cVar = (c) map.get(Integer.valueOf(i2));
        if (cVar == null) {
            return;
        }
        do1 do1Var = cVar.e;
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    do1Var.f2637i = i4;
                    do1Var.j = -1;
                } else if (i5 != 2) {
                    cp.k("Left to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.j = i4;
                    do1Var.f2637i = -1;
                }
                do1Var.G = i6;
                return;
            case 2:
                if (i5 == 1) {
                    do1Var.k = i4;
                    do1Var.l = -1;
                } else if (i5 != 2) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.l = i4;
                    do1Var.k = -1;
                }
                do1Var.H = i6;
                return;
            case 3:
                if (i5 == 3) {
                    do1Var.m = i4;
                    do1Var.n = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                } else {
                    if (i5 != 4) {
                        cp.k("right to ", t(i5), " undefined");
                        return;
                    }
                    do1Var.n = i4;
                    do1Var.m = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                }
                do1Var.I = i6;
                return;
            case 4:
                if (i5 == 4) {
                    do1Var.p = i4;
                    do1Var.o = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                } else {
                    if (i5 != 3) {
                        cp.k("right to ", t(i5), " undefined");
                        return;
                    }
                    do1Var.o = i4;
                    do1Var.p = -1;
                    do1Var.q = -1;
                    do1Var.r = -1;
                    do1Var.s = -1;
                }
                do1Var.J = i6;
                return;
            case 5:
                if (i5 == 5) {
                    do1Var.q = i4;
                    do1Var.p = -1;
                    do1Var.o = -1;
                    do1Var.m = -1;
                    do1Var.n = -1;
                    return;
                }
                if (i5 == 3) {
                    do1Var.r = i4;
                    do1Var.p = -1;
                    do1Var.o = -1;
                    do1Var.m = -1;
                    do1Var.n = -1;
                    return;
                }
                if (i5 != 4) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                }
                do1Var.s = i4;
                do1Var.p = -1;
                do1Var.o = -1;
                do1Var.m = -1;
                do1Var.n = -1;
                return;
            case 6:
                if (i5 == 6) {
                    do1Var.u = i4;
                    do1Var.t = -1;
                } else if (i5 != 7) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.t = i4;
                    do1Var.u = -1;
                }
                do1Var.L = i6;
                return;
            case 7:
                if (i5 == 7) {
                    do1Var.w = i4;
                    do1Var.v = -1;
                } else if (i5 != 6) {
                    cp.k("right to ", t(i5), " undefined");
                    return;
                } else {
                    do1Var.v = i4;
                    do1Var.w = -1;
                }
                do1Var.K = i6;
                return;
            default:
                throw new IllegalArgumentException(t(i3) + " to " + t(i5) + " unknown");
        }
    }

    public final c k(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new c());
        }
        return (c) map.get(Integer.valueOf(i2));
    }

    public final c l(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f;
        if (map.containsKey(numValueOf)) {
            return (c) map.get(Integer.valueOf(i2));
        }
        return null;
    }

    public final void m(int i2, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    c cVarJ = j(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        cVarJ.e.a = true;
                    }
                    this.f.put(Integer.valueOf(cVarJ.a), cVarJ);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void n(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            c cVarJ = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (cVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                cVarJ.e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (cVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                cVarJ.d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                cVarJ = j(context, Xml.asAttributeSet(xmlResourceParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (cVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                cVarJ.c.a(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (cVarJ == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                cVarJ.f.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                cVarJ = j(context, Xml.asAttributeSet(xmlResourceParser), false);
                                do1 do1Var = cVarJ.e;
                                do1Var.a = true;
                                do1Var.b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                cVarJ = j(context, Xml.asAttributeSet(xmlResourceParser), false);
                                cVarJ.e.i0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                cVarJ = j(context, Xml.asAttributeSet(xmlResourceParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (cVarJ == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                    }
                    vn1.d(context, xmlResourceParser, cVarJ.g);
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f.put(Integer.valueOf(cVarJ.a), cVarJ);
                    cVarJ = null;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public final void s(int i2, int i3, int i4) {
        c cVarK = k(i2);
        switch (i3) {
            case 1:
                cVarK.e.G = i4;
                break;
            case 2:
                cVarK.e.H = i4;
                break;
            case 3:
                cVarK.e.I = i4;
                break;
            case 4:
                cVarK.e.J = i4;
                break;
            case 5:
                cVarK.e.M = i4;
                break;
            case 6:
                cVarK.e.L = i4;
                break;
            case 7:
                cVarK.e.K = i4;
                break;
            default:
                zg0.p("unknown constraint");
                break;
        }
    }
}
