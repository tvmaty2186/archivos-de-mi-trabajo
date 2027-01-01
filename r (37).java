package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.z;
import defpackage.abc;
import defpackage.ez9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.y02;
import j$.util.DesugarTimeZone;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.service_locator.i(13));

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.G g;
        if (continuationImpl instanceof k.G) {
            g = (k.G) continuationImpl;
            int i2 = g.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g.c = i2 - Integer.MIN_VALUE;
            } else {
                g = new k.G(continuationImpl);
            }
        } else {
            g = new k.G(continuationImpl);
        }
        Object obj = g.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = g.c;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = (List) g.a;
            kotlin.b.b(obj);
            return list;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        k.F f = new k.F(xmlPullParser, null, arrayList);
        g.a = arrayList;
        g.c = 1;
        return abc.v(f, g) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object B(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.I i2;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        if (continuationImpl instanceof k.I) {
            i2 = (k.I) continuationImpl;
            int i3 = i2.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                i2.d = i3 - Integer.MIN_VALUE;
            } else {
                i2 = new k.I(continuationImpl);
            }
        } else {
            i2 = new k.I(continuationImpl);
        }
        Object obj = i2.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = i2.d;
        if (i4 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.H h2 = new k.H(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef3);
            i2.a = ref$ObjectRefO;
            i2.b = ref$ObjectRef3;
            i2.d = 1;
            if (abc.v(h2, i2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) i2.b;
            ref$ObjectRef = (Ref$ObjectRef) i2.a;
            kotlin.b.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t == 0 && ref$ObjectRef2.element == 0) {
            return null;
        }
        return new b0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object C(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.K k;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        T t;
        if (continuationImpl instanceof k.K) {
            k = (k.K) continuationImpl;
            int i2 = k.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k.d = i2 - Integer.MIN_VALUE;
            } else {
                k = new k.K(continuationImpl);
            }
        } else {
            k = new k.K(continuationImpl);
        }
        Object obj = k.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = k.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.J j = new k.J(xmlPullParser, null, ref$ObjectRef3, ref$ObjectRefO);
            k.a = ref$ObjectRefO;
            k.b = ref$ObjectRef3;
            k.d = 1;
            if (abc.v(j, k) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) k.b;
            ref$ObjectRef = (Ref$ObjectRef) k.a;
            kotlin.b.b(obj);
        }
        T t2 = ref$ObjectRef.element;
        if (t2 == 0 || (t = ref$ObjectRef2.element) == 0) {
            return null;
        }
        return new c0((String) t2, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i) t);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object D(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.O o;
        if (continuationImpl instanceof k.O) {
            o = (k.O) continuationImpl;
            int i2 = o.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o.c = i2 - Integer.MIN_VALUE;
            } else {
                o = new k.O(continuationImpl);
            }
        } else {
            o = new k.O(continuationImpl);
        }
        Object obj = o.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = o.c;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = (List) o.a;
            kotlin.b.b(obj);
            return list;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        k.N n = new k.N(xmlPullParser, null, arrayList);
        o.a = arrayList;
        o.c = 1;
        return abc.v(n, o) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object E(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.Q q;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        T t;
        if (continuationImpl instanceof k.Q) {
            q = (k.Q) continuationImpl;
            int i2 = q.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q.e = i2 - Integer.MIN_VALUE;
            } else {
                q = new k.Q(continuationImpl);
            }
        } else {
            q = new k.Q(continuationImpl);
        }
        Object obj = q.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = q.e;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
            k.P p = new k.P(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef5, ref$ObjectRef4);
            q.a = ref$ObjectRefO;
            q.b = ref$ObjectRef4;
            q.c = ref$ObjectRef5;
            q.e = 1;
            if (abc.v(p, q) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef5;
            ref$ObjectRef3 = ref$ObjectRef4;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) q.c;
            ref$ObjectRef3 = (Ref$ObjectRef) q.b;
            ref$ObjectRef = (Ref$ObjectRef) q.a;
            kotlin.b.b(obj);
        }
        T t2 = ref$ObjectRef.element;
        if (t2 == 0 || (t = ref$ObjectRef3.element) == 0 || (t2 == v.Progress && ref$ObjectRef2.element == 0)) {
            return null;
        }
        return new d0((v) t2, (String) t, (a0) ref$ObjectRef2.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object F(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.T t;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        List list;
        if (continuationImpl instanceof k.T) {
            t = (k.T) continuationImpl;
            int i2 = t.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t.e = i2 - Integer.MIN_VALUE;
            } else {
                t = new k.T(continuationImpl);
            }
        } else {
            t = new k.T(continuationImpl);
        }
        Object obj = t.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = t.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            ArrayList arrayList = new ArrayList();
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            k.S s = new k.S(xmlPullParser, null, ref$ObjectRef3, ref$ObjectRef4, arrayList);
            t.a = arrayList;
            t.b = ref$ObjectRef3;
            t.c = ref$ObjectRef4;
            t.e = 1;
            if (abc.v(s, t) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRef3;
            ref$ObjectRef2 = ref$ObjectRef4;
            list = arrayList;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) t.c;
            ref$ObjectRef = (Ref$ObjectRef) t.b;
            list = (List) t.a;
            kotlin.b.b(obj);
        }
        if (list.isEmpty() && ref$ObjectRef2.element == 0) {
            return null;
        }
        String str = (String) ref$ObjectRef2.element;
        return new e0(list, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object G(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.V v;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        if (continuationImpl instanceof k.V) {
            v = (k.V) continuationImpl;
            int i2 = v.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v.d = i2 - Integer.MIN_VALUE;
            } else {
                v = new k.V(continuationImpl);
            }
        } else {
            v = new k.V(continuationImpl);
        }
        Object obj = v.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = v.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.U u = new k.U(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef3);
            v.a = ref$ObjectRefO;
            v.b = ref$ObjectRef3;
            v.d = 1;
            if (abc.v(u, v) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) v.b;
            ref$ObjectRef = (Ref$ObjectRef) v.a;
            kotlin.b.b(obj);
        }
        String str = (String) ref$ObjectRef2.element;
        if (str == null) {
            return null;
        }
        return new j0(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object H(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.Z z;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        List list;
        List list2;
        List list3;
        if (continuationImpl instanceof k.Z) {
            z = (k.Z) continuationImpl;
            int i2 = z.f1803h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z.f1803h = i2 - Integer.MIN_VALUE;
            } else {
                z = new k.Z(continuationImpl);
            }
        } else {
            z = new k.Z(continuationImpl);
        }
        Object obj = z.g;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = z.f1803h;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            k.Y y = new k.Y(xmlPullParser, null, ref$ObjectRef4, ref$ObjectRefO, ref$ObjectRef5, arrayList, arrayList2, arrayList3);
            z.a = ref$ObjectRefO;
            z.b = ref$ObjectRef4;
            z.c = ref$ObjectRef5;
            z.d = arrayList;
            z.e = arrayList2;
            z.f = arrayList3;
            z.f1803h = 1;
            if (abc.v(y, z) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRef4;
            ref$ObjectRef2 = ref$ObjectRefO;
            ref$ObjectRef3 = ref$ObjectRef5;
            list = arrayList;
            list2 = arrayList2;
            list3 = arrayList3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list4 = (List) z.f;
            List list5 = (List) z.e;
            List list6 = (List) z.d;
            ref$ObjectRef3 = (Ref$ObjectRef) z.c;
            ref$ObjectRef = (Ref$ObjectRef) z.b;
            ref$ObjectRef2 = (Ref$ObjectRef) z.a;
            kotlin.b.b(obj);
            list3 = list4;
            list2 = list5;
            list = list6;
        }
        String str = (String) ref$ObjectRef2.element;
        if (str == null) {
            return null;
        }
        Boolean bool = (Boolean) ref$ObjectRef.element;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b(str, bool, list, list2, list3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(XmlPullParser xmlPullParser, Continuation continuation) {
        k.M m;
        Ref$ObjectRef ref$ObjectRef;
        if (continuation instanceof k.M) {
            m = (k.M) continuation;
            int i2 = m.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m.c = i2 - Integer.MIN_VALUE;
            } else {
                m = new k.M(continuation);
            }
        } else {
            m = new k.M(continuation);
        }
        Object obj = m.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = m.c;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            k.L l = new k.L(xmlPullParser, null, ref$ObjectRefO);
            m.a = ref$ObjectRefO;
            m.c = 1;
            if (abc.v(l, m) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) m.a;
            kotlin.b.b(obj);
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2850c c2850c;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        if (continuationImpl instanceof k.C2850c) {
            c2850c = (k.C2850c) continuationImpl;
            int i2 = c2850c.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2850c.d = i2 - Integer.MIN_VALUE;
            } else {
                c2850c = new k.C2850c(continuationImpl);
            }
        } else {
            c2850c = new k.C2850c(continuationImpl);
        }
        Object obj = c2850c.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2850c.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.C2849b c2849b = new k.C2849b(xmlPullParser, null, ref$ObjectRef3, ref$ObjectRefO);
            c2850c.a = ref$ObjectRefO;
            c2850c.b = ref$ObjectRef3;
            c2850c.d = 1;
            if (abc.v(c2849b, c2850c) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) c2850c.b;
            ref$ObjectRef = (Ref$ObjectRef) c2850c.a;
            kotlin.b.b(obj);
        }
        if (((String) ref$ObjectRef.element) == null) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(XmlPullParser xmlPullParser, boolean z, ContinuationImpl continuationImpl) {
        k.C2859m c2859m;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        if (continuationImpl instanceof k.C2859m) {
            c2859m = (k.C2859m) continuationImpl;
            int i2 = c2859m.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2859m.g = i2 - Integer.MIN_VALUE;
            } else {
                c2859m = new k.C2859m(continuationImpl);
            }
        } else {
            c2859m = new k.C2859m(continuationImpl);
        }
        Object obj = c2859m.f;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2859m.g;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
            k.C2858l c2858l = new k.C2858l(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef6, ref$ObjectRef7, ref$ObjectRef8, ref$ObjectRef9, z);
            c2859m.a = ref$ObjectRefO;
            c2859m.b = ref$ObjectRef6;
            c2859m.c = ref$ObjectRef7;
            c2859m.d = ref$ObjectRef8;
            c2859m.e = ref$ObjectRef9;
            c2859m.g = 1;
            if (abc.v(c2858l, c2859m) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef6;
            ref$ObjectRef3 = ref$ObjectRef7;
            ref$ObjectRef4 = ref$ObjectRef8;
            ref$ObjectRef5 = ref$ObjectRef9;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef5 = (Ref$ObjectRef) c2859m.e;
            ref$ObjectRef4 = (Ref$ObjectRef) c2859m.d;
            ref$ObjectRef3 = (Ref$ObjectRef) c2859m.c;
            ref$ObjectRef2 = (Ref$ObjectRef) c2859m.b;
            ref$ObjectRef = (Ref$ObjectRef) c2859m.a;
            kotlin.b.b(obj);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n nVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.n) ref$ObjectRef5.element;
        if (nVar != null) {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.k((String) ref$ObjectRef.element, (Integer) ref$ObjectRef2.element, (String) ref$ObjectRef3.element, (String) ref$ObjectRef4.element, nVar);
        }
        return null;
    }

    public static final boolean d(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object e(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2852e c2852e;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        if (continuationImpl instanceof k.C2852e) {
            c2852e = (k.C2852e) continuationImpl;
            int i2 = c2852e.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2852e.d = i2 - Integer.MIN_VALUE;
            } else {
                c2852e = new k.C2852e(continuationImpl);
            }
        } else {
            c2852e = new k.C2852e(continuationImpl);
        }
        Object obj = c2852e.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2852e.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.C2851d c2851d = new k.C2851d(xmlPullParser, null, ref$ObjectRef3, ref$ObjectRefO);
            c2852e.a = ref$ObjectRefO;
            c2852e.b = ref$ObjectRef3;
            c2852e.d = 1;
            if (abc.v(c2851d, c2852e) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) c2852e.b;
            ref$ObjectRef = (Ref$ObjectRef) c2852e.a;
            kotlin.b.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t == 0 && ref$ObjectRef2.element == 0) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(XmlPullParser xmlPullParser, boolean z, ContinuationImpl continuationImpl) {
        k.C2861o c2861o;
        if (continuationImpl instanceof k.C2861o) {
            c2861o = (k.C2861o) continuationImpl;
            int i2 = c2861o.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2861o.c = i2 - Integer.MIN_VALUE;
            } else {
                c2861o = new k.C2861o(continuationImpl);
            }
        } else {
            c2861o = new k.C2861o(continuationImpl);
        }
        Object obj = c2861o.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2861o.c;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = (List) c2861o.a;
            kotlin.b.b(obj);
            return list;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        k.C2860n c2860n = new k.C2860n(xmlPullParser, null, z, arrayList);
        c2861o.a = arrayList;
        c2861o.c = 1;
        return abc.v(c2860n, c2861o) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    public static final String g(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null || StringsKt.V(attributeValue)) {
            return null;
        }
        return attributeValue;
    }

    public static final boolean h(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2854g c2854g;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        if (continuationImpl instanceof k.C2854g) {
            c2854g = (k.C2854g) continuationImpl;
            int i2 = c2854g.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2854g.e = i2 - Integer.MIN_VALUE;
            } else {
                c2854g = new k.C2854g(continuationImpl);
            }
        } else {
            c2854g = new k.C2854g(continuationImpl);
        }
        Object obj = c2854g.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2854g.e;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
            k.C2853f c2853f = new k.C2853f(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef4, ref$ObjectRef5);
            c2854g.a = ref$ObjectRefO;
            c2854g.b = ref$ObjectRef4;
            c2854g.c = ref$ObjectRef5;
            c2854g.e = 1;
            if (abc.v(c2853f, c2854g) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef4;
            ref$ObjectRef3 = ref$ObjectRef5;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef3 = (Ref$ObjectRef) c2854g.c;
            ref$ObjectRef2 = (Ref$ObjectRef) c2854g.b;
            ref$ObjectRef = (Ref$ObjectRef) c2854g.a;
            kotlin.b.b(obj);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f) ref$ObjectRef3.element;
        if (fVar == null) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c((Integer) ref$ObjectRef2.element, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object j(XmlPullParser xmlPullParser, boolean z, ContinuationImpl continuationImpl) {
        k.C c;
        Ref$ObjectRef ref$ObjectRef;
        boolean z2;
        List list;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        List list2;
        List list3;
        Ref$ObjectRef ref$ObjectRef4;
        if (continuationImpl instanceof k.C) {
            c = (k.C) continuationImpl;
            int i2 = c.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c.j = i2 - Integer.MIN_VALUE;
            } else {
                c = new k.C(continuationImpl);
            }
        } else {
            c = new k.C(continuationImpl);
        }
        Object obj = c.f1796i;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c.j;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
            ArrayList arrayList3 = new ArrayList();
            z2 = z;
            k.B b = new k.B(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef, ref$ObjectRef5, arrayList, arrayList2, ref$ObjectRef6, z2, arrayList3);
            list = arrayList3;
            c.b = ref$ObjectRefO;
            c.c = ref$ObjectRef;
            c.d = ref$ObjectRef5;
            c.e = arrayList;
            c.f = arrayList2;
            c.g = ref$ObjectRef6;
            c.f1795h = list;
            c.a = z2;
            c.j = 1;
            if (abc.v(b, c) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef2 = ref$ObjectRefO;
            ref$ObjectRef3 = ref$ObjectRef5;
            list2 = arrayList;
            list3 = arrayList2;
            ref$ObjectRef4 = ref$ObjectRef6;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = c.a;
            list = (List) c.f1795h;
            ref$ObjectRef4 = (Ref$ObjectRef) c.g;
            List list4 = (List) c.f;
            List list5 = (List) c.e;
            Ref$ObjectRef ref$ObjectRef7 = (Ref$ObjectRef) c.d;
            Ref$ObjectRef ref$ObjectRef8 = (Ref$ObjectRef) c.c;
            ref$ObjectRef2 = (Ref$ObjectRef) c.b;
            kotlin.b.b(obj);
            z2 = z3;
            ref$ObjectRef3 = ref$ObjectRef7;
            ref$ObjectRef = ref$ObjectRef8;
            list3 = list4;
            list2 = list5;
        }
        List list6 = list;
        if (z2 && list2.isEmpty()) {
            return null;
        }
        a0 a0Var = (a0) ref$ObjectRef2.element;
        return new u(a0Var, (Long) ref$ObjectRef3.element, list2, list3, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a) ref$ObjectRef4.element, list6);
    }

    public static final boolean k(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2856i c2856i;
        if (continuationImpl instanceof k.C2856i) {
            c2856i = (k.C2856i) continuationImpl;
            int i2 = c2856i.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2856i.c = i2 - Integer.MIN_VALUE;
            } else {
                c2856i = new k.C2856i(continuationImpl);
            }
        } else {
            c2856i = new k.C2856i(continuationImpl);
        }
        Object obj = c2856i.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2856i.c;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = (List) c2856i.a;
            kotlin.b.b(obj);
            return list;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        k.C2855h c2855h = new k.C2855h(xmlPullParser, null, arrayList);
        c2856i.a = arrayList;
        c2856i.c = 1;
        return abc.v(c2855h, c2856i) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object m(XmlPullParser xmlPullParser, boolean z, ContinuationImpl continuationImpl) {
        k.X x;
        Ref$ObjectRef ref$ObjectRef;
        List list;
        List list2;
        if (continuationImpl instanceof k.X) {
            x = (k.X) continuationImpl;
            int i2 = x.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x.f = i2 - Integer.MIN_VALUE;
            } else {
                x = new k.X(continuationImpl);
            }
        } else {
            x = new k.X(continuationImpl);
        }
        Object obj = x.e;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = x.f;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k.W w = new k.W(xmlPullParser, null, ref$ObjectRefO, arrayList, arrayList2);
            x.b = ref$ObjectRefO;
            x.c = arrayList;
            x.d = arrayList2;
            x.a = z;
            x.f = 1;
            if (abc.v(w, x) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            list = arrayList;
            list2 = arrayList2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = x.a;
            list2 = (List) x.d;
            list = (List) x.c;
            ref$ObjectRef = (Ref$ObjectRef) x.b;
            kotlin.b.b(obj);
        }
        if (z && ref$ObjectRef.element == 0) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a((j0) ref$ObjectRef.element, list, list2);
    }

    public static final boolean n(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object o(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C0353k c0353k;
        Ref$ObjectRef ref$ObjectRef;
        List list;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        Ref$ObjectRef ref$ObjectRef7;
        List list2;
        List list3;
        if (continuationImpl instanceof k.C0353k) {
            c0353k = (k.C0353k) continuationImpl;
            int i2 = c0353k.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0353k.l = i2 - Integer.MIN_VALUE;
            } else {
                c0353k = new k.C0353k(continuationImpl);
            }
        } else {
            c0353k = new k.C0353k(continuationImpl);
        }
        Object obj = c0353k.k;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c0353k.l;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef10 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef11 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef12 = new Ref$ObjectRef();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Ref$ObjectRef ref$ObjectRef13 = new Ref$ObjectRef();
            ArrayList arrayList3 = new ArrayList();
            k.C2857j c2857j = new k.C2857j(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef8, ref$ObjectRef9, ref$ObjectRef11, ref$ObjectRef10, ref$ObjectRef12, arrayList, ref$ObjectRef13, arrayList2, arrayList3);
            ref$ObjectRef = ref$ObjectRef13;
            c0353k.a = ref$ObjectRefO;
            c0353k.b = ref$ObjectRef8;
            c0353k.c = ref$ObjectRef9;
            c0353k.d = ref$ObjectRef10;
            c0353k.e = ref$ObjectRef11;
            c0353k.f = ref$ObjectRef12;
            c0353k.g = arrayList;
            c0353k.f1806h = arrayList2;
            c0353k.f1807i = ref$ObjectRef;
            c0353k.j = arrayList3;
            c0353k.l = 1;
            if (abc.v(c2857j, c0353k) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList3;
            ref$ObjectRef2 = ref$ObjectRefO;
            ref$ObjectRef3 = ref$ObjectRef8;
            ref$ObjectRef4 = ref$ObjectRef9;
            ref$ObjectRef5 = ref$ObjectRef11;
            ref$ObjectRef6 = ref$ObjectRef10;
            ref$ObjectRef7 = ref$ObjectRef12;
            list2 = arrayList;
            list3 = arrayList2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) c0353k.j;
            ref$ObjectRef = (Ref$ObjectRef) c0353k.f1807i;
            List list4 = (List) c0353k.f1806h;
            List list5 = (List) c0353k.g;
            ref$ObjectRef7 = (Ref$ObjectRef) c0353k.f;
            ref$ObjectRef5 = (Ref$ObjectRef) c0353k.e;
            ref$ObjectRef6 = (Ref$ObjectRef) c0353k.d;
            Ref$ObjectRef ref$ObjectRef14 = (Ref$ObjectRef) c0353k.c;
            Ref$ObjectRef ref$ObjectRef15 = (Ref$ObjectRef) c0353k.b;
            ref$ObjectRef2 = (Ref$ObjectRef) c0353k.a;
            kotlin.b.b(obj);
            list3 = list4;
            ref$ObjectRef3 = ref$ObjectRef15;
            ref$ObjectRef4 = ref$ObjectRef14;
            list2 = list5;
        }
        String str = (String) ref$ObjectRef.element;
        com.facebook.soloader.r rVar = str != null ? new com.facebook.soloader.r(str, list, 2) : null;
        if (list3.isEmpty()) {
            return null;
        }
        Integer num = (Integer) ref$ObjectRef3.element;
        Integer num2 = (Integer) ref$ObjectRef4.element;
        String str2 = (String) ref$ObjectRef5.element;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j(num, num2, str2, rVar, list2, list3);
    }

    public static final boolean p(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2862p c2862p;
        if (continuationImpl instanceof k.C2862p) {
            c2862p = (k.C2862p) continuationImpl;
            int i2 = c2862p.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2862p.b = i2 - Integer.MIN_VALUE;
            } else {
                c2862p = new k.C2862p(continuationImpl);
            }
        } else {
            c2862p = new k.C2862p(continuationImpl);
        }
        Object objA = c2862p.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2862p.b;
        if (i3 == 0) {
            kotlin.b.b(objA);
            c2862p.b = 1;
            objA = a(xmlPullParser, c2862p);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objA);
        }
        String str = (String) objA;
        if (str != null) {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.o(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.CharSequence] */
    public static final Long r(String str) {
        Object objH;
        Object objH2;
        Long lW0;
        long jLongValue;
        Object sb;
        Long lW1;
        Date date;
        Date date2;
        Long lValueOf = null;
        try {
            px8 px8Var = Result.Companion;
            SimpleDateFormat simpleDateFormatB = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0.b("HH:mm:ss.SSS", DesugarTimeZone.getTimeZone("UTC"));
            objH = Result.m806constructorimpl((simpleDateFormatB == null || (date2 = simpleDateFormatB.parse(str)) == null) ? null : Long.valueOf(date2.getTime()));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Long l = (Long) objH;
        if (l != null) {
            return l;
        }
        try {
            SimpleDateFormat simpleDateFormatB2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0.b("HH:mm:ss", DesugarTimeZone.getTimeZone("UTC"));
            objH2 = Result.m806constructorimpl((simpleDateFormatB2 == null || (date = simpleDateFormatB2.parse(str)) == null) ? null : Long.valueOf(date.getTime()));
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
        if (Result.m812isFailureimpl(objH2)) {
            objH2 = null;
        }
        Long l2 = (Long) objH2;
        if (l2 != null) {
            return l2;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null);
        int i2 = 1;
        Pair pair = new Pair(listSplit$default.get(0), CollectionsKt.R(1, listSplit$default));
        String str2 = (String) pair.component1();
        String str3 = (String) pair.component2();
        List listSplit$default2 = StringsKt__StringsKt.split$default(str2, new String[]{":"}, false, 0, 6, null);
        if (listSplit$default2.size() == 3 && (lW0 = StringsKt.w0((String) listSplit$default2.get(0))) != null) {
            long jLongValue2 = lW0.longValue();
            Long lW2 = StringsKt.w0((String) listSplit$default2.get(1));
            if (lW2 != null) {
                long jLongValue3 = lW2.longValue();
                Long lW3 = StringsKt.w0((String) listSplit$default2.get(2));
                if (lW3 != null) {
                    long jLongValue4 = lW3.longValue();
                    if (str3 == null) {
                        jLongValue = 0;
                    } else {
                        if (3 > str3.length()) {
                            sb = new StringBuilder(3);
                            sb.append(str3);
                            int length = 3 - str3.length();
                            if (1 <= length) {
                                while (true) {
                                    sb.append('0');
                                    if (i2 == length) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            sb = str3.subSequence(0, str3.length());
                        }
                        String string = sb.toString();
                        if (string == null || (lW1 = StringsKt.w0(ez9.K(3, string))) == null) {
                            jLongValue = 0;
                        } else {
                            jLongValue = lW1.longValue();
                        }
                    }
                    lValueOf = Long.valueOf((((jLongValue3 * 60) + (jLongValue2 * 3600) + jLongValue4) * 1000) + jLongValue);
                }
            }
        }
        return lValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object s(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2863q c2863q;
        if (continuationImpl instanceof k.C2863q) {
            c2863q = (k.C2863q) continuationImpl;
            int i2 = c2863q.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2863q.b = i2 - Integer.MIN_VALUE;
            } else {
                c2863q = new k.C2863q(continuationImpl);
            }
        } else {
            c2863q = new k.C2863q(continuationImpl);
        }
        Object objA = c2863q.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2863q.b;
        if (i3 == 0) {
            kotlin.b.b(objA);
            c2863q.b = 1;
            objA = a(xmlPullParser, c2863q);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objA);
        }
        String str = (String) objA;
        if (str != null) {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.p(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    public static final a0 t(String str) {
        Object objH;
        Float fI;
        Object objM806constructorimpl;
        Integer numValueOf;
        Number number;
        Long lR = r(str);
        if (lR != null) {
            return new z(lR.longValue());
        }
        try {
            px8 px8Var = Result.Companion;
            try {
                objM806constructorimpl = Result.m806constructorimpl(NumberFormat.getPercentInstance());
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            if (Result.m812isFailureimpl(objM806constructorimpl)) {
                objM806constructorimpl = null;
            }
            NumberFormat numberFormat = (NumberFormat) objM806constructorimpl;
            if (numberFormat == null || (number = numberFormat.parse(str)) == null) {
                numValueOf = null;
            } else {
                int iFloatValue = (int) (number.floatValue() * 100.0f);
                numValueOf = Integer.valueOf(iFloatValue);
                if (iFloatValue < 0 || iFloatValue >= 101) {
                    numValueOf = null;
                }
            }
            objH = Result.m806constructorimpl(numValueOf);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH = y02.h(th2);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Integer numValueOf2 = (Integer) objH;
        if (numValueOf2 == null) {
            if (kotlin.text.d.o(str, "%", false) && (fI = kotlin.text.c.i(StringsKt.x0(ez9.H(1, str)).toString())) != null) {
                int iFloatValue2 = (int) fI.floatValue();
                numValueOf2 = Integer.valueOf(iFloatValue2);
                if (iFloatValue2 < 0 || iFloatValue2 >= 101) {
                    numValueOf2 = null;
                }
            } else {
                numValueOf2 = null;
            }
        }
        if (numValueOf2 != null) {
            return new y(numValueOf2.intValue());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object u(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2865s c2865s;
        Ref$ObjectRef ref$ObjectRef;
        List list;
        if (continuationImpl instanceof k.C2865s) {
            c2865s = (k.C2865s) continuationImpl;
            int i2 = c2865s.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2865s.d = i2 - Integer.MIN_VALUE;
            } else {
                c2865s = new k.C2865s(continuationImpl);
            }
        } else {
            c2865s = new k.C2865s(continuationImpl);
        }
        Object obj = c2865s.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2865s.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ArrayList arrayList = new ArrayList();
            k.C2864r c2864r = new k.C2864r(xmlPullParser, null, ref$ObjectRefO, arrayList);
            c2865s.a = ref$ObjectRefO;
            c2865s.b = arrayList;
            c2865s.d = 1;
            if (abc.v(c2864r, c2865s) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            list = arrayList;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) c2865s.b;
            ref$ObjectRef = (Ref$ObjectRef) c2865s.a;
            kotlin.b.b(obj);
        }
        String str = (String) ref$ObjectRef.element;
        if (str != null) {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.r(str, list);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object v(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2867u c2867u;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        Ref$ObjectRef ref$ObjectRef7;
        Ref$ObjectRef ref$ObjectRef8;
        List list;
        if (continuationImpl instanceof k.C2867u) {
            c2867u = (k.C2867u) continuationImpl;
            int i2 = c2867u.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2867u.k = i2 - Integer.MIN_VALUE;
            } else {
                c2867u = new k.C2867u(continuationImpl);
            }
        } else {
            c2867u = new k.C2867u(continuationImpl);
        }
        Object obj = c2867u.j;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2867u.k;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef10 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef11 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef12 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef13 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef14 = new Ref$ObjectRef();
            ArrayList arrayList = new ArrayList();
            k.C2866t c2866t = new k.C2866t(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef, ref$ObjectRef9, ref$ObjectRef10, ref$ObjectRef11, ref$ObjectRef12, ref$ObjectRef14, ref$ObjectRef13, arrayList);
            c2867u.a = ref$ObjectRefO;
            c2867u.b = ref$ObjectRef;
            c2867u.c = ref$ObjectRef9;
            c2867u.d = ref$ObjectRef10;
            c2867u.e = ref$ObjectRef11;
            c2867u.f = ref$ObjectRef12;
            c2867u.g = ref$ObjectRef13;
            c2867u.f1812h = ref$ObjectRef14;
            c2867u.f1813i = arrayList;
            c2867u.k = 1;
            if (abc.v(c2866t, c2867u) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef2 = ref$ObjectRef13;
            ref$ObjectRef3 = ref$ObjectRefO;
            ref$ObjectRef4 = ref$ObjectRef9;
            ref$ObjectRef5 = ref$ObjectRef10;
            ref$ObjectRef6 = ref$ObjectRef11;
            ref$ObjectRef7 = ref$ObjectRef12;
            ref$ObjectRef8 = ref$ObjectRef14;
            list = arrayList;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list2 = (List) c2867u.f1813i;
            ref$ObjectRef8 = (Ref$ObjectRef) c2867u.f1812h;
            ref$ObjectRef2 = (Ref$ObjectRef) c2867u.g;
            ref$ObjectRef7 = (Ref$ObjectRef) c2867u.f;
            ref$ObjectRef6 = (Ref$ObjectRef) c2867u.e;
            ref$ObjectRef5 = (Ref$ObjectRef) c2867u.d;
            ref$ObjectRef4 = (Ref$ObjectRef) c2867u.c;
            ref$ObjectRef = (Ref$ObjectRef) c2867u.b;
            ref$ObjectRef3 = (Ref$ObjectRef) c2867u.a;
            kotlin.b.b(obj);
            list = list2;
        }
        i0 i0Var = (i0) ref$ObjectRef8.element;
        if (i0Var == null) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q((Integer) ref$ObjectRef.element, (Integer) ref$ObjectRef4.element, (String) ref$ObjectRef5.element, (a0) ref$ObjectRef6.element, (Long) ref$ObjectRef7.element, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.r) ref$ObjectRef2.element, list, i0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2869w c2869w;
        if (continuationImpl instanceof k.C2869w) {
            c2869w = (k.C2869w) continuationImpl;
            int i2 = c2869w.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2869w.c = i2 - Integer.MIN_VALUE;
            } else {
                c2869w = new k.C2869w(continuationImpl);
            }
        } else {
            c2869w = new k.C2869w(continuationImpl);
        }
        Object obj = c2869w.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2869w.c;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = (List) c2869w.a;
            kotlin.b.b(obj);
            return list;
        }
        kotlin.b.b(obj);
        ArrayList arrayList = new ArrayList();
        k.C2868v c2868v = new k.C2868v(xmlPullParser, null, arrayList);
        c2869w.a = arrayList;
        c2869w.c = 1;
        return abc.v(c2868v, c2869w) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object x(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.C2871y c2871y;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        if (continuationImpl instanceof k.C2871y) {
            c2871y = (k.C2871y) continuationImpl;
            int i2 = c2871y.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2871y.d = i2 - Integer.MIN_VALUE;
            } else {
                c2871y = new k.C2871y(continuationImpl);
            }
        } else {
            c2871y = new k.C2871y(continuationImpl);
        }
        Object obj = c2871y.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c2871y.d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            k.C2870x c2870x = new k.C2870x(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef3);
            c2871y.a = ref$ObjectRefO;
            c2871y.b = ref$ObjectRef3;
            c2871y.d = 1;
            if (abc.v(c2870x, c2871y) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef2 = (Ref$ObjectRef) c2871y.b;
            ref$ObjectRef = (Ref$ObjectRef) c2871y.a;
            kotlin.b.b(obj);
        }
        String str = (String) ref$ObjectRef2.element;
        if (str == null) {
            return null;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object y(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.A a2;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        List list;
        List list2;
        List list3;
        if (continuationImpl instanceof k.A) {
            a2 = (k.A) continuationImpl;
            int i2 = a2.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a2.j = i2 - Integer.MIN_VALUE;
            } else {
                a2 = new k.A(continuationImpl);
            }
        } else {
            a2 = new k.A(continuationImpl);
        }
        Object obj = a2.f1792i;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = a2.j;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            k.C2872z c2872z = new k.C2872z(xmlPullParser, null, ref$ObjectRefO, ref$ObjectRef6, ref$ObjectRef7, ref$ObjectRef8, ref$ObjectRef9, arrayList, arrayList2, arrayList3);
            a2.a = ref$ObjectRefO;
            a2.b = ref$ObjectRef6;
            a2.c = ref$ObjectRef7;
            a2.d = ref$ObjectRef8;
            a2.e = ref$ObjectRef9;
            a2.f = arrayList;
            a2.g = arrayList2;
            a2.f1791h = arrayList3;
            a2.j = 1;
            if (abc.v(c2872z, a2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            ref$ObjectRef2 = ref$ObjectRef6;
            ref$ObjectRef3 = ref$ObjectRef7;
            ref$ObjectRef4 = ref$ObjectRef8;
            ref$ObjectRef5 = ref$ObjectRef9;
            list = arrayList;
            list2 = arrayList2;
            list3 = arrayList3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = (List) a2.f1791h;
            list2 = (List) a2.g;
            list = (List) a2.f;
            ref$ObjectRef5 = (Ref$ObjectRef) a2.e;
            ref$ObjectRef4 = (Ref$ObjectRef) a2.d;
            ref$ObjectRef3 = (Ref$ObjectRef) a2.c;
            ref$ObjectRef2 = (Ref$ObjectRef) a2.b;
            ref$ObjectRef = (Ref$ObjectRef) a2.a;
            kotlin.b.b(obj);
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t(list, list2, list3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object z(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) {
        k.E e;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        Ref$ObjectRef ref$ObjectRef7;
        Ref$ObjectRef ref$ObjectRef8;
        Ref$ObjectRef ref$ObjectRef9;
        Ref$ObjectRef ref$ObjectRef10;
        Ref$ObjectRef ref$ObjectRef11;
        Ref$ObjectRef ref$ObjectRef12;
        T t;
        if (continuationImpl instanceof k.E) {
            e = (k.E) continuationImpl;
            int i2 = e.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e.n = i2 - Integer.MIN_VALUE;
            } else {
                e = new k.E(continuationImpl);
            }
        } else {
            e = new k.E(continuationImpl);
        }
        Object obj = e.m;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = e.n;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Ref$ObjectRef ref$ObjectRef13 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef14 = new Ref$ObjectRef();
            ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef15 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef16 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef17 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef18 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef19 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef20 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef21 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef22 = new Ref$ObjectRef();
            k.D d = new k.D(xmlPullParser, null, ref$ObjectRef13, ref$ObjectRef14, ref$ObjectRef, ref$ObjectRef15, ref$ObjectRef16, ref$ObjectRef17, ref$ObjectRef18, ref$ObjectRef19, ref$ObjectRef20, ref$ObjectRef21, ref$ObjectRef22, ref$ObjectRefO);
            e.a = ref$ObjectRefO;
            e.b = ref$ObjectRef13;
            e.c = ref$ObjectRef14;
            e.d = ref$ObjectRef;
            e.e = ref$ObjectRef15;
            e.f = ref$ObjectRef16;
            e.g = ref$ObjectRef17;
            e.f1799h = ref$ObjectRef18;
            e.f1800i = ref$ObjectRef19;
            e.j = ref$ObjectRef20;
            e.k = ref$ObjectRef21;
            e.l = ref$ObjectRef22;
            e.n = 1;
            if (abc.v(d, e) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef2 = ref$ObjectRef13;
            ref$ObjectRef3 = ref$ObjectRef16;
            ref$ObjectRef4 = ref$ObjectRef14;
            ref$ObjectRef5 = ref$ObjectRef15;
            ref$ObjectRef6 = ref$ObjectRefO;
            ref$ObjectRef7 = ref$ObjectRef22;
            ref$ObjectRef8 = ref$ObjectRef21;
            ref$ObjectRef9 = ref$ObjectRef20;
            ref$ObjectRef10 = ref$ObjectRef19;
            ref$ObjectRef11 = ref$ObjectRef17;
            ref$ObjectRef12 = ref$ObjectRef18;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef7 = (Ref$ObjectRef) e.l;
            ref$ObjectRef8 = (Ref$ObjectRef) e.k;
            ref$ObjectRef9 = (Ref$ObjectRef) e.j;
            ref$ObjectRef10 = (Ref$ObjectRef) e.f1800i;
            ref$ObjectRef12 = (Ref$ObjectRef) e.f1799h;
            ref$ObjectRef11 = (Ref$ObjectRef) e.g;
            ref$ObjectRef3 = (Ref$ObjectRef) e.f;
            ref$ObjectRef5 = (Ref$ObjectRef) e.e;
            ref$ObjectRef = (Ref$ObjectRef) e.d;
            ref$ObjectRef4 = (Ref$ObjectRef) e.c;
            ref$ObjectRef2 = (Ref$ObjectRef) e.b;
            ref$ObjectRef6 = (Ref$ObjectRef) e.a;
            kotlin.b.b(obj);
        }
        T t2 = ref$ObjectRef6.element;
        if (t2 == 0 || ref$ObjectRef.element == 0 || (t = ref$ObjectRef4.element) == 0) {
            return 0;
        }
        String str = (String) t2;
        boolean zBooleanValue = ((Boolean) t).booleanValue();
        T t3 = ref$ObjectRef.element;
        t3.getClass();
        String str2 = (String) t3;
        Integer num = (Integer) ref$ObjectRef5.element;
        Integer num2 = (Integer) ref$ObjectRef3.element;
        Integer num3 = (Integer) ref$ObjectRef12.element;
        Integer num4 = (Integer) ref$ObjectRef10.element;
        Integer num5 = (Integer) ref$ObjectRef9.element;
        return new w(str, zBooleanValue, str2, num, num2, num3, num4, num5, (String) ref$ObjectRef7.element);
    }
}
