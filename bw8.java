package defpackage;

import com.facebook.common.internal.ImmutableList;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.util.TriState;
import com.facebook.imageformat.b;
import com.facebook.imagepipeline.producers.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bw8 extends yc2 {
    public final boolean c;
    public final gu4 d;
    public final og0 e;
    public boolean f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cw8 f385h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw8(cw8 cw8Var, jd0 jd0Var, og0 og0Var, boolean z, gu4 gu4Var) {
        super(jd0Var);
        this.f385h = cw8Var;
        this.f = false;
        this.e = og0Var;
        og0Var.a.getClass();
        this.c = z;
        this.d = gu4Var;
        this.g = new c(cw8Var.a, new iy4(this));
        og0Var.a(new wm4(this, 3, jd0Var, false));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        TriState triStateValueOf;
        boolean zContains;
        o83 o83VarA = (o83) obj;
        if (this.f) {
            return;
        }
        boolean zA = jd0.a(i2);
        boolean z = true;
        jd0 jd0Var = this.b;
        if (o83VarA == null) {
            if (zA) {
                jd0Var.g(1, null);
                return;
            }
            return;
        }
        o83VarA.s();
        com.facebook.imageformat.c cVar = o83VarA.b;
        og0 og0Var = this.e;
        ut4 ut4Var = og0Var.a;
        fu4 fu4VarCreateImageTranscoder = this.d.createImageTranscoder(cVar, this.c);
        fu4VarCreateImageTranscoder.getClass();
        o83VarA.s();
        if (o83VarA.b == com.facebook.imageformat.c.c) {
            triStateValueOf = TriState.UNSET;
        } else {
            o83VarA.s();
            if (fu4VarCreateImageTranscoder.c(o83VarA.b)) {
                l09 l09Var = ut4Var.f4323i;
                if (l09Var.b) {
                    if (!fu4VarCreateImageTranscoder.a(o83VarA, ut4Var.f4323i, ut4Var.f4322h)) {
                        z = false;
                    }
                } else if (wi5.b(l09Var, o83VarA) == 0) {
                    if (l09Var.a == -2 || l09Var.b) {
                        o83VarA.d = 0;
                        zContains = false;
                    } else {
                        ImmutableList immutableList = wi5.a;
                        o83VarA.s();
                        zContains = immutableList.contains(Integer.valueOf(o83VarA.d));
                    }
                    if (!zContains) {
                        if (!fu4VarCreateImageTranscoder.a(o83VarA, ut4Var.f4323i, ut4Var.f4322h)) {
                            z = false;
                        }
                    }
                }
                triStateValueOf = TriState.valueOf(z);
            } else {
                triStateValueOf = TriState.NO;
            }
        }
        if (zA || triStateValueOf != TriState.UNSET) {
            if (triStateValueOf == TriState.YES) {
                c cVar2 = this.g;
                if (cVar2.e(o83VarA, i2)) {
                    if (zA || og0Var.f()) {
                        cVar2.c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (cVar != b.a && cVar != b.k) {
                int i3 = ut4Var.f4323i.a;
                if (i3 != -1 && i3 != -2) {
                    if (i3 == -1) {
                        j2b.h("Rotation is set to use EXIF");
                        return;
                    } else {
                        o83VarA = o83.a(o83VarA);
                        if (o83VarA != null) {
                            o83VarA.c = i3;
                        }
                    }
                }
            } else if (!ut4Var.f4323i.b) {
                o83VarA.s();
                if (o83VarA.c != 0) {
                    o83VarA.s();
                    if (o83VarA.c != -1 && (o83VarA = o83.a(o83VarA)) != null) {
                        o83VarA.c = 0;
                    }
                }
            }
            jd0Var.g(i2, o83VarA);
        }
    }

    public final ImmutableMap m(o83 o83Var, dw8 dw8Var, a0b a0bVar, String str) {
        String str2;
        long j;
        og0 og0Var = this.e;
        if (!og0Var.c.i(og0Var, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        o83Var.s();
        sb.append(o83Var.e);
        sb.append("x");
        o83Var.s();
        sb.append(o83Var.f);
        String string = sb.toString();
        if (dw8Var != null) {
            str2 = dw8Var.a + "x" + dw8Var.b;
        } else {
            str2 = "Unspecified";
        }
        HashMap map = new HashMap();
        o83Var.s();
        map.put("Image format", String.valueOf(o83Var.b));
        map.put("Original size", string);
        map.put("Requested size", str2);
        c cVar = this.g;
        synchronized (cVar) {
            j = cVar.f910i - cVar.f909h;
        }
        map.put("queueTime", String.valueOf(j));
        map.put("Transcoder id", str);
        map.put("Transcoding result", String.valueOf(a0bVar));
        return ImmutableMap.copyOf((Map) map);
    }
}
