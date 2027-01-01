package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpf;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import defpackage.qc;
import defpackage.rv;
import defpackage.v10;
import io.adjoe.sdk.PlaytimeCatalogListener;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ck6 implements b91, gp9, PlaytimeCatalogListener, ll0, x35, w35, ic6, p88, jw6, p03, ycc {
    public static final ck6 b = new ck6(0);
    public static final ck6 c = new ck6(1);
    public static final ck6 d = new ck6(2);
    public static final ck6 e = new ck6(3);
    public final /* synthetic */ int a;

    public /* synthetic */ ck6(int i2) {
        this.a = i2;
    }

    public static float j(Random random, float f, float f2) {
        double d2;
        double dSin = Math.sin(Math.abs(((random.nextLong() % 100000) + 1) / 100000.0d) * 6.283185307179586d) * Math.sqrt(Math.log(Math.abs(((random.nextLong() % 100000) + 1) / 100000.0d)) * (-2.0d));
        if (0.4f > f2 || f2 > 0.6f) {
            double d3 = f2;
            d2 = f2 < 0.4f ? (((double) f) / (dSin * dSin)) + d3 : d3 - (((double) f) / (dSin * dSin));
        } else {
            d2 = (dSin * ((double) f)) + ((double) f2);
        }
        return (float) jg8.b(d2, 0.0d, 1.0d);
    }

    public static final ArrayList l(View view) {
        if (st1.a.contains(ck6.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(m9b.h(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            int i2 = 0;
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    resourceName.getClass();
                    String[] strArr = (String[]) new Regex("/").split(resourceName, 0).toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    lowerCase.getClass();
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            st1.a(ck6.class, th);
            return null;
        }
    }

    public static final boolean o(ArrayList arrayList, ArrayList arrayList2) {
        if (!st1.a.contains(ck6.class)) {
            try {
                arrayList.getClass();
                arrayList2.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    String str = (String) obj;
                    ck6 ck6Var = b;
                    if (!st1.a.contains(ck6Var)) {
                        try {
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                if (StringsKt.M(str, (String) obj2, false)) {
                                    return true;
                                }
                            }
                        } catch (Throwable th) {
                            st1.a(ck6Var, th);
                        }
                    }
                }
            } catch (Throwable th2) {
                st1.a(ck6.class, th2);
                return false;
            }
        }
        return false;
    }

    public static SeriesBookFragment p(String str, int i2, int i3, int i4, String str2, String str3, String str4, int i5, String str5, int i6, int i7, int i8) {
        if ((i8 & 16) != 0) {
            str2 = "";
        }
        if ((i8 & 32) != 0) {
            str3 = "";
        }
        if ((i8 & 256) != 0) {
            str5 = "";
        }
        if ((i8 & 512) != 0) {
            i6 = -1;
        }
        if ((i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            i7 = z69.a(16.0f);
        }
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        SeriesBookFragment seriesBookFragment = new SeriesBookFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("shelf_id", i2);
        bundle.putInt("shelf_id_position", i3);
        bundle.putInt("channel_id", i4);
        bundle.putString("second_channel_id", str2);
        bundle.putString("book_id", str3);
        bundle.putString("series_id", str4);
        bundle.putString("_pre_page_name", str);
        bundle.putInt("series_book_scene", i5);
        bundle.putString("series_book_current_chapter_id", str5);
        bundle.putInt("series_book_current_chapter_order_id", i6);
        bundle.putBoolean("series_book_enable_cache", true);
        bundle.putInt("series_book_list_padding_top", i7);
        seriesBookFragment.setArguments(bundle);
        return seriesBookFragment;
    }

    @Override // defpackage.ic6
    public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.ic6
    public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.p03
    public Drawable d(za1 za1Var) {
        Drawable drawable;
        Drawable.ConstantState constantState;
        w62 w62Var = za1Var instanceof w62 ? (w62) za1Var : null;
        if (w62Var == null || (drawable = w62Var.d) == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    @Override // defpackage.b91
    public PointF e(Random random, y81 y81Var) {
        y81Var.getClass();
        PointF pointF = y81Var.b;
        float f = pointF.x;
        PointF pointF2 = y81Var.a;
        return new PointF(j(random, f, pointF2.x), j(random, pointF.y, pointF2.y));
    }

    @Override // defpackage.jw6
    public boolean f(String str) {
        System.loadLibrary(str);
        return true;
    }

    @Override // defpackage.ic6
    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.ic6
    public MediaCodecInfo getCodecInfoAt(int i2) {
        return MediaCodecList.getCodecInfoAt(i2);
    }

    @Override // defpackage.gp9
    public boolean h(Object obj, Object obj2) {
        return Intrinsics.b(obj, obj2);
    }

    @Override // defpackage.p03
    public boolean i(za1 za1Var) {
        return za1Var instanceof w62;
    }

    public ofa k(b bVar) {
        String str = bVar.n;
        if (str != null) {
            int i2 = 1;
            int i3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new hw(i3);
                case "application/x-icy":
                    return new jr4();
                case "application/id3":
                    return new pr4(null);
                case "application/x-emsg":
                    return new hw(i2);
                case "application/x-scte35":
                    return new js9();
            }
        }
        zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public Signature[] m(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public ArrayList n(View view) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                ArrayList arrayListB = m9b.b(view);
                int size = arrayListB.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListB.get(i2);
                    i2++;
                    arrayList.addAll(n((View) obj));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Override // io.adjoe.sdk.PlaytimeCatalogListener
    public void onCatalogClosed(final String str) {
        LinkedHashSet linkedHashSet = f.a;
        f.k(new Function0() { // from class: com.newleaf.app.android.victor.ad.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LinkedHashSet linkedHashSet2 = f.a;
                qc qcVarH = f.h("onCatalogClosed");
                if (qcVarH != null) {
                    int i2 = qcVarH.b;
                    long j = qcVarH.a;
                    StringBuilder sbL = v10.l(i2, "AdJoe onCatalogClosed, type=", str, ", activityHash=", ", requestId=");
                    sbL.append(j);
                    rv.S("AdJoeOfferWallManager", sbL.toString());
                    f.c(qcVarH, AdJoeOfferWallManager$ShowResult.CATALOG_CLOSED, "onCatalogClosed");
                }
                return Unit.a;
            }
        });
    }

    @Override // io.adjoe.sdk.PlaytimeCatalogListener
    public void onCatalogOpened(String str) {
        LinkedHashSet linkedHashSet = f.a;
        f.k(new sc(str, 0));
    }

    public boolean q(b bVar) {
        String str = bVar.n;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.ic6
    public boolean secureDecodersExplicit() {
        return false;
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "StructuralEqualityPolicy";
            case 6:
                return "Empty";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzk());
            case 20:
                return Long.valueOf(zznu.zzac());
            case 21:
                return Boolean.valueOf(zzot.zzf());
            case 22:
                return Boolean.valueOf(zzoy.zzg());
            default:
                return Boolean.valueOf(zzpf.zzb());
        }
    }

    @Override // defpackage.ll0
    public long b(long j) {
        return j;
    }

    @Override // defpackage.p88
    public void g(int i2, Object obj) {
    }
}
