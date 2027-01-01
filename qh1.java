package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import android.util.JsonReader;
import android.view.View;
import com.crazymaple.eventtracking.CommonPropertiesProvider;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonIOException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Executable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qh1 implements ud7, CommonPropertiesProvider, ju0, q44, aja, jv5, kv5 {
    public final /* synthetic */ int a;

    public /* synthetic */ qh1(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ Class a() {
        return Executable.class;
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new JsonIOException(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void d(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void e(String str, int i2, int i3, Object obj) {
        throw new IllegalArgumentException((str + i2 + obj + i3 + ')').toString());
    }

    public static /* synthetic */ void f(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return MethodHandle.class;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x0314  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // defpackage.q44
    public Object apply(Object obj) {
        ?? r17;
        Bitmap bitmapDecodeByteArray;
        float f;
        int i2;
        float f2;
        int i3;
        int i4;
        boolean z;
        int i5 = 3;
        int i6 = 2;
        int i7 = 1;
        switch (this.a) {
            case 23:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(ax1.r);
                if (charSequence != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(ax1.s);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        int size = parcelableArrayList.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj2 = parcelableArrayList.get(i8);
                            i8++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i9 = bundle2.getInt(ly1.a);
                            int i10 = bundle2.getInt(ly1.b);
                            int i11 = bundle2.getInt(ly1.c);
                            int i12 = bundle2.getInt(ly1.d, -1);
                            Bundle bundle3 = bundle2.getBundle(ly1.e);
                            if (i12 == i7) {
                                bundle3.getClass();
                                String string = bundle3.getString(b29.c);
                                string.getClass();
                                charSequence.setSpan(new b29(string, bundle3.getInt(b29.d)), i9, i10, i11);
                            } else if (i12 == i6) {
                                bundle3.getClass();
                                charSequence.setSpan(new t9a(bundle3.getInt(t9a.d), bundle3.getInt(t9a.e), bundle3.getInt(t9a.f)), i9, i10, i11);
                            } else if (i12 == i5) {
                                charSequence.setSpan(new xk4(), i9, i10, i11);
                            } else if (i12 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(sib.b);
                                string2.getClass();
                                charSequence.setSpan(new sib(string2), i9, i10, i11);
                            }
                            i5 = 3;
                            i6 = 2;
                            i7 = 1;
                        }
                    }
                    r17 = charSequence;
                } else {
                    r17 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(ax1.t);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(ax1.u);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(ax1.v);
                if (bitmap != null) {
                    bitmapDecodeByteArray = bitmap;
                } else {
                    byte[] byteArray = bundle.getByteArray(ax1.w);
                    bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
                }
                String str = ax1.x;
                if (bundle.containsKey(str)) {
                    String str2 = ax1.y;
                    if (bundle.containsKey(str2)) {
                        f = bundle.getFloat(str);
                        i2 = bundle.getInt(str2);
                    } else {
                        f = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                String str3 = ax1.z;
                int i13 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
                String str4 = ax1.A;
                float f3 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
                String str5 = ax1.B;
                int i14 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = ax1.D;
                if (bundle.containsKey(str6)) {
                    String str7 = ax1.C;
                    if (bundle.containsKey(str7)) {
                        f2 = bundle.getFloat(str6);
                        i3 = bundle.getInt(str7);
                    } else {
                        f2 = -3.4028235E38f;
                        i3 = Integer.MIN_VALUE;
                    }
                } else {
                    f2 = -3.4028235E38f;
                    i3 = Integer.MIN_VALUE;
                }
                String str8 = ax1.E;
                float f4 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
                String str9 = ax1.F;
                float f5 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                String str10 = ax1.G;
                if (bundle.containsKey(str10)) {
                    i4 = bundle.getInt(str10);
                    z = true;
                } else {
                    i4 = -16777216;
                    z = false;
                }
                int i15 = i4;
                boolean z2 = !bundle.getBoolean(ax1.H, false) ? false : z;
                String str11 = ax1.I;
                int i16 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                String str12 = ax1.J;
                return new ax1(r17, alignment2, alignment4, bitmapDecodeByteArray, f, i2, i13, f3, i14, i3, f2, f4, f5, z2, i15, i16, bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f);
            case 24:
                ax1 ax1Var = (ax1) obj;
                Bitmap bitmap2 = ax1Var.d;
                Bundle bundle4 = new Bundle();
                CharSequence charSequence2 = ax1Var.a;
                if (charSequence2 != null) {
                    bundle4.putCharSequence(ax1.r, charSequence2);
                    if (charSequence2 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence2;
                        String str13 = ly1.a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (b29 b29Var : (b29[]) spanned.getSpans(0, spanned.length(), b29.class)) {
                            b29Var.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(b29.c, b29Var.a);
                            bundle5.putInt(b29.d, b29Var.b);
                            arrayList.add(ly1.a(spanned, b29Var, 1, bundle5));
                        }
                        for (t9a t9aVar : (t9a[]) spanned.getSpans(0, spanned.length(), t9a.class)) {
                            t9aVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(t9a.d, t9aVar.a);
                            bundle6.putInt(t9a.e, t9aVar.b);
                            bundle6.putInt(t9a.f, t9aVar.c);
                            arrayList.add(ly1.a(spanned, t9aVar, 2, bundle6));
                        }
                        for (xk4 xk4Var : (xk4[]) spanned.getSpans(0, spanned.length(), xk4.class)) {
                            arrayList.add(ly1.a(spanned, xk4Var, 3, null));
                        }
                        for (sib sibVar : (sib[]) spanned.getSpans(0, spanned.length(), sib.class)) {
                            sibVar.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(sib.b, sibVar.a);
                            arrayList.add(ly1.a(spanned, sibVar, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(ax1.s, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(ax1.t, ax1Var.b);
                bundle4.putSerializable(ax1.u, ax1Var.c);
                bundle4.putFloat(ax1.x, ax1Var.e);
                bundle4.putInt(ax1.y, ax1Var.f);
                bundle4.putInt(ax1.z, ax1Var.g);
                bundle4.putFloat(ax1.A, ax1Var.f303h);
                bundle4.putInt(ax1.B, ax1Var.f304i);
                bundle4.putInt(ax1.C, ax1Var.n);
                bundle4.putFloat(ax1.D, ax1Var.o);
                bundle4.putFloat(ax1.E, ax1Var.j);
                bundle4.putFloat(ax1.F, ax1Var.k);
                bundle4.putBoolean(ax1.H, ax1Var.l);
                bundle4.putInt(ax1.G, ax1Var.m);
                bundle4.putInt(ax1.I, ax1Var.p);
                bundle4.putFloat(ax1.J, ax1Var.q);
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bxb.m(bitmap2.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(ax1.w, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
            case 25:
                long j = ((gx1) obj).b;
                if (j == C.TIME_UNSET) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 26:
                return ImmutableList.of(Integer.valueOf(((y61) obj).a));
            default:
                l22.b.getClass();
                return fv1.a.c((dv1) obj).getBytes(Charset.forName(C.UTF8_NAME));
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        float f;
        int i2;
        float f2;
        int i3;
        int i4;
        boolean z;
        CharSequence charSequence = bundle.getCharSequence(Integer.toString(0, 36));
        CharSequence charSequence2 = charSequence != null ? charSequence : null;
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Integer.toString(1, 36));
        Layout.Alignment alignment2 = alignment != null ? alignment : null;
        Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(Integer.toString(2, 36));
        Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
        Bitmap bitmap = (Bitmap) bundle.getParcelable(Integer.toString(3, 36));
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        if (bundle.containsKey(Integer.toString(4, 36)) && bundle.containsKey(Integer.toString(5, 36))) {
            f = bundle.getFloat(Integer.toString(4, 36));
            i2 = bundle.getInt(Integer.toString(5, 36));
        } else {
            f = -3.4028235E38f;
            i2 = Integer.MIN_VALUE;
        }
        int i5 = bundle.containsKey(Integer.toString(6, 36)) ? bundle.getInt(Integer.toString(6, 36)) : Integer.MIN_VALUE;
        float f3 = bundle.containsKey(Integer.toString(7, 36)) ? bundle.getFloat(Integer.toString(7, 36)) : -3.4028235E38f;
        int i6 = bundle.containsKey(Integer.toString(8, 36)) ? bundle.getInt(Integer.toString(8, 36)) : Integer.MIN_VALUE;
        if (bundle.containsKey(Integer.toString(10, 36)) && bundle.containsKey(Integer.toString(9, 36))) {
            f2 = bundle.getFloat(Integer.toString(10, 36));
            i3 = bundle.getInt(Integer.toString(9, 36));
        } else {
            f2 = -3.4028235E38f;
            i3 = Integer.MIN_VALUE;
        }
        float f4 = bundle.containsKey(Integer.toString(11, 36)) ? bundle.getFloat(Integer.toString(11, 36)) : -3.4028235E38f;
        float f5 = bundle.containsKey(Integer.toString(12, 36)) ? bundle.getFloat(Integer.toString(12, 36)) : -3.4028235E38f;
        if (bundle.containsKey(Integer.toString(13, 36))) {
            i4 = bundle.getInt(Integer.toString(13, 36));
            z = true;
        } else {
            i4 = -16777216;
            z = false;
        }
        return new bx1(charSequence2, alignment2, alignment4, bitmap2, f, i2, i5, f3, i6, i3, f2, f4, f5, !bundle.getBoolean(Integer.toString(14, 36), false) ? false : z, i4, bundle.containsKey(Integer.toString(15, 36)) ? bundle.getInt(Integer.toString(15, 36)) : Integer.MIN_VALUE, bundle.containsKey(Integer.toString(16, 36)) ? bundle.getFloat(Integer.toString(16, 36)) : 0.0f);
    }

    @Override // com.crazymaple.eventtracking.CommonPropertiesProvider
    public Map getProperties() {
        return b.d();
    }

    public Object h(JsonReader jsonReader) throws IOException {
        switch (this.a) {
            case 9:
                mna mnaVar = new mna(7);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "libraryName":
                            mnaVar.K(jsonReader.nextString());
                            break;
                        case "arch":
                            mnaVar.I(jsonReader.nextString());
                            break;
                        case "buildId":
                            mnaVar.J(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return mnaVar.k();
            case 10:
                jsonReader.beginObject();
                String strNextString = null;
                byte[] bArrDecode = null;
                while (true) {
                    if (!jsonReader.hasNext()) {
                        jsonReader.endObject();
                        if (strNextString != null && bArrDecode != null) {
                            return new i70(strNextString, bArrDecode);
                        }
                        StringBuilder sb = new StringBuilder();
                        if (strNextString == null) {
                            sb.append(" filename");
                        }
                        if (bArrDecode == null) {
                            sb.append(" contents");
                        }
                        j2b.h(v10.h(sb, "Missing required properties:"));
                        return null;
                    }
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("filename")) {
                        strNextString = jsonReader.nextString();
                        if (strNextString == null) {
                            j2b.o("Null filename");
                            return null;
                        }
                    } else if (strNextName2.equals(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS)) {
                        bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            j2b.o("Null contents");
                            return null;
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                break;
            case 11:
                j80 j80Var = new j80();
                jsonReader.beginObject();
                while (true) {
                    if (!jsonReader.hasNext()) {
                        jsonReader.endObject();
                        return j80Var.a();
                    }
                    String strNextName3 = jsonReader.nextName();
                    strNextName3.getClass();
                    switch (strNextName3) {
                        case "parameterKey":
                            j80Var.b(jsonReader.nextString());
                            break;
                        case "templateVersion":
                            j80Var.c(jsonReader.nextLong());
                            break;
                        case "rolloutVariant":
                            jsonReader.beginObject();
                            String strNextString2 = null;
                            String strNextString3 = null;
                            while (true) {
                                if (!jsonReader.hasNext()) {
                                    jsonReader.endObject();
                                    if (strNextString2 != null && strNextString3 != null) {
                                        j80Var.a = new l80(strNextString2, strNextString3);
                                        break;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    if (strNextString2 == null) {
                                        sb2.append(" rolloutId");
                                    }
                                    if (strNextString3 == null) {
                                        sb2.append(" variantId");
                                    }
                                    j2b.h(v10.h(sb2, "Missing required properties:"));
                                    return null;
                                }
                                String strNextName4 = jsonReader.nextName();
                                strNextName4.getClass();
                                if (strNextName4.equals("variantId")) {
                                    strNextString3 = jsonReader.nextString();
                                    if (strNextString3 == null) {
                                        j2b.o("Null variantId");
                                        return null;
                                    }
                                } else if (strNextName4.equals("rolloutId")) {
                                    strNextString2 = jsonReader.nextString();
                                    if (strNextString2 == null) {
                                        j2b.o("Null rolloutId");
                                        return null;
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            break;
                        case "parameterValue":
                            String strNextString4 = jsonReader.nextString();
                            if (strNextString4 == null) {
                                j2b.o("Null parameterValue");
                                break;
                            } else {
                                j80Var.c = strNextString4;
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                break;
            case 12:
                a80 a80Var = new a80();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName5 = jsonReader.nextName();
                    strNextName5.getClass();
                    switch (strNextName5) {
                        case "frames":
                            a80Var.b(fv1.d(jsonReader, new qh1(14)));
                            break;
                        case "name":
                            a80Var.d(jsonReader.nextString());
                            break;
                        case "importance":
                            a80Var.c(jsonReader.nextInt());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return a80Var.a();
            case 13:
                u70 u70Var = new u70();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName6 = jsonReader.nextName();
                    strNextName6.getClass();
                    switch (strNextName6) {
                        case "name":
                            u70Var.c(jsonReader.nextString());
                            break;
                        case "size":
                            u70Var.d(jsonReader.nextLong());
                            break;
                        case "uuid":
                            u70Var.d = new String(Base64.decode(jsonReader.nextString(), 2), dv1.a);
                            break;
                        case "baseAddress":
                            u70Var.b(jsonReader.nextLong());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return u70Var.a();
            case 14:
                return fv1.a(jsonReader);
            default:
                return fv1.a(jsonReader);
        }
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 28:
                ((ck) obj).getClass();
                break;
            default:
                ((dk) obj).getClass();
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = CommonActivity.z;
        view.getClass();
        wy4 wy4VarF = ktbVar.a.f(7);
        wy4VarF.getClass();
        z69.q(wy4VarF);
        view.setPadding(wy4VarF.a, 0, wy4VarF.c, wy4VarF.d);
        return ktbVar;
    }
}
