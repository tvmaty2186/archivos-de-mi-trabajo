package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.imageformat.b;
import com.facebook.imageformat.c;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.internal.h;
import com.facebook.v;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z32 implements hi5, mp4, jv5, kv5, z3a, y9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z32(int i2, Object obj, Object obj2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.hi5
    public void I(o83 o83Var, int i2) {
        String str;
        long j;
        long j2;
        za1 za1Var;
        za1 za1VarP;
        u62 u62Var;
        b42 b42Var = (b42) this.c;
        c42 c42Var = (c42) this.d;
        int i3 = this.b;
        if (o83Var == null) {
            return;
        }
        og0 og0Var = b42Var.c;
        ut4 ut4Var = og0Var.a;
        o83Var.s();
        og0Var.h(o83Var.b.a, "image_format");
        Uri uri = ut4Var.b;
        o83Var.k = uri != null ? uri.toString() : null;
        DownsampleMode downsampleMode = ut4Var.q;
        if (downsampleMode == null) {
            downsampleMode = c42Var.e;
        }
        boolean zL = jd0.l(i2, 16);
        if ((downsampleMode == DownsampleMode.ALWAYS || (downsampleMode == DownsampleMode.AUTO && !zL)) && (c42Var.f || !qwa.c(ut4Var.b))) {
            l09 l09Var = ut4Var.f4323i;
            l09Var.getClass();
            o83Var.g = bh7.o(l09Var, ut4Var.f4322h, o83Var, i3);
        }
        jt4 jt4Var = og0Var.l;
        ut4 ut4Var2 = og0Var.a;
        jt4Var.t.getClass();
        int i4 = b42Var.f313i;
        String str2 = "unknown";
        es4 es4Var = b42Var.f;
        String str3 = "DecodeProducer";
        d88 d88Var = b42Var.e;
        o83Var.s();
        if ((o83Var.b != b.a && jd0.b(i2)) || b42Var.g || !o83.p(o83Var)) {
            return;
        }
        o83Var.s();
        if (Intrinsics.b(o83Var.b, b.c)) {
            o83Var.s();
            long j3 = o83Var.e;
            o83Var.s();
            if (j3 * ((long) o83Var.f) * ((long) BitmapUtil.getPixelSizeForBitmapConfig(es4Var.a)) > 104857600) {
                o83Var.s();
                int i5 = o83Var.e;
                o83Var.s();
                int i6 = o83Var.f;
                Bitmap.Config config = es4Var.a;
                StringBuilder sbM = jl5.m(i5, i6, "Image is too big to attempt decoding: w = ", ", h = ", ", pixel config = ");
                sbM.append(config);
                sbM.append(", max bitmap size = 104857600");
                IllegalStateException illegalStateException = new IllegalStateException(sbM.toString());
                d88Var.b(og0Var, "DecodeProducer", illegalStateException, null);
                b42Var.p(true);
                b42Var.b.e(illegalStateException);
                return;
            }
        }
        o83Var.s();
        c cVar = o83Var.b;
        cVar.getClass();
        String str4 = cVar.a;
        o83Var.s();
        int i7 = o83Var.e;
        o83Var.s();
        String str5 = i7 + "x" + o83Var.f;
        String strValueOf = String.valueOf(o83Var.g);
        boolean zA = jd0.a(i2);
        boolean z = zA && !jd0.l(i2, 8);
        boolean zL2 = jd0.l(i2, 4);
        dw8 dw8Var = ut4Var2.f4322h;
        if (dw8Var != null) {
            str2 = dw8Var.a + "x" + dw8Var.b;
        }
        try {
            com.facebook.imagepipeline.producers.c cVar2 = b42Var.f312h;
            synchronized (cVar2) {
                str = str2;
                j = cVar2.f910i - cVar2.f909h;
            }
            String string = ut4Var2.b.toString();
            string.getClass();
            int iK = (z || zL2) ? o83Var.k() : b42Var.n(o83Var);
            qv4 qv4VarO = (z || zL2) ? qv4.d : b42Var.o();
            d88Var.a(og0Var, "DecodeProducer");
            try {
                try {
                    qv4VarO.getClass();
                    try {
                        j2 = j;
                        try {
                            za1VarP = b42Var.j.c.p(o83Var, iK, qv4VarO, b42Var.f);
                            try {
                                int i8 = o83Var.g != 1 ? i2 | 16 : i2;
                                d88Var.c(og0Var, "DecodeProducer", b42Var.m(za1VarP, j2, qv4VarO, zA, str4, str5, str, strValueOf));
                                b42Var.q(o83Var, za1VarP, i4);
                                wt9 wt9Var = (wt9) b42Var.j.f405i.b;
                                if (za1VarP == null) {
                                    u62Var = null;
                                } else {
                                    k05 k05Var = u62.e;
                                    wt9Var.y();
                                    u62Var = new u62(za1VarP, k05Var, wt9Var, null, true);
                                }
                                try {
                                    b42Var.p(jd0.a(i8));
                                    b42Var.b.g(i8, u62Var);
                                    u62.p(u62Var);
                                    o83Var.close();
                                } catch (Throwable th) {
                                    u62.p(u62Var);
                                    throw th;
                                }
                            } catch (Exception e) {
                                e = e;
                                str3 = "DecodeProducer";
                                d88Var = d88Var;
                                qv4VarO = qv4VarO;
                                zA = zA;
                                str = str;
                                qv4VarO.getClass();
                                d88Var.b(og0Var, str3, e, b42Var.m(za1VarP, j2, qv4VarO, zA, str4, str5, str, strValueOf));
                                b42Var.p(true);
                                b42Var.b.e(e);
                                o83Var.close();
                            }
                        } catch (DecodeException e2) {
                            e = e2;
                            za1Var = null;
                            try {
                                o83 encodedImage = e.getEncodedImage();
                                DecodeException decodeException = e;
                                xi3.p(b42Var.d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", decodeException.getMessage(), string, encodedImage.d(), Integer.valueOf(encodedImage.k()));
                                throw decodeException;
                            } catch (Exception e3) {
                                e = e3;
                                za1VarP = za1Var;
                                qv4VarO.getClass();
                                d88Var.b(og0Var, str3, e, b42Var.m(za1VarP, j2, qv4VarO, zA, str4, str5, str, strValueOf));
                                b42Var.p(true);
                                b42Var.b.e(e);
                                o83Var.close();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            za1Var = null;
                            za1VarP = za1Var;
                            qv4VarO.getClass();
                            d88Var.b(og0Var, str3, e, b42Var.m(za1VarP, j2, qv4VarO, zA, str4, str5, str, strValueOf));
                            b42Var.p(true);
                            b42Var.b.e(e);
                            o83Var.close();
                        }
                    } catch (Exception e5) {
                        e = e5;
                        j2 = j;
                    }
                } catch (Exception e6) {
                    e = e6;
                    j2 = j;
                }
            } catch (DecodeException e7) {
                e = e7;
                j2 = j;
            }
        } catch (Throwable th2) {
            o83Var.close();
            throw th2;
        }
    }

    @Override // defpackage.z3a
    public Object execute() {
        lwa lwaVar = (lwa) this.c;
        lwaVar.d.s((y90) this.d, this.b + 1, false);
        return null;
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        int i3 = this.b;
        switch (i2) {
            case 2:
                ou7 ou7Var = (ou7) obj;
                ou7Var.getClass();
                ou7Var.s((ru7) obj3, (ru7) obj2, i3);
                break;
            default:
                pu7 pu7Var = (pu7) obj;
                pu7Var.getClass();
                pu7Var.x((qu7) obj3, (qu7) obj2, i3);
                break;
        }
    }

    @Override // defpackage.mp4
    public void k(uk4 uk4Var, int i2, int i3) {
        le0 le0Var = (le0) this.c;
        yu2 yu2Var = (yu2) this.d;
        if (ji1.x()) {
            if (i2 != 1 || i3 != 3) {
                return;
            }
        } else if (i2 != 2 || i3 != 3) {
            return;
        }
        int i4 = SeeAllActivity.M;
        Context context = ((RecyclerView) uk4Var.b.b).getContext();
        context.getClass();
        HallBookShelf hallBookShelf = le0Var.b;
        int bs_id = hallBookShelf.getBs_id();
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        Lazy lazy = qy9.a;
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        int i5 = le0Var.c;
        ArrayList<HallBookBean> books = hallBookShelf.getBooks();
        h36.o(context, bs_id, bookshelf_name, i5, 3, books != null ? CollectionsKt.U(books, ",", null, null, new ls1(19), 30) : "", this.b, yu2Var.c.l, hallBookShelf.getBatchId(), yu2Var.d, 2);
        com.newleaf.app.android.victor.report.kissreport.c.S(lt8.a, "main_scene", "check_more_flip", null, null, null, hallBookShelf.getBs_id(), 92);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        Object hVar = (v) this.c;
        int i2 = this.b;
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.d;
        Pair pair = (Pair) obj;
        if (hVar == null) {
            hVar = new h();
        }
        Object obj2 = pair.first;
        obj2.getClass();
        ((h) hVar).a(i2, ((Number) obj2).intValue(), (Intent) pair.second);
        ca caVar = (ca) ref$ObjectRef.element;
        if (caVar != null) {
            synchronized (caVar) {
                caVar.c();
                ref$ObjectRef.element = null;
                Unit unit = Unit.a;
            }
        }
    }

    public /* synthetic */ z32(Object obj, int i2, Object obj2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
        this.d = obj2;
    }

    public /* synthetic */ z32(Object obj, Object obj2, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
    }
}
