package io.bidmachine.analytics.internal.A;

import android.util.Base64;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.y02;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.I.g;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.Flushable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final C0414a e = new C0414a(null);
    private final io.bidmachine.analytics.internal.A.c a;
    private final String b;
    private final f c;
    private final io.bidmachine.analytics.internal.p003b.a d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends ContinuationImpl {
        /* synthetic */ Object a;
        int c;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a(this);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends SuspendLambda implements Function2 {
        int a;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.A.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0415a extends SuspendLambda implements Function2 {
            int a;
            final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0415a(a aVar, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((C0415a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C0415a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                a aVar = this.b;
                return aVar.a(aVar.d, this.b.b());
            }
        }

        public c(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objH;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            try {
                try {
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        if (a.this.d == null) {
                            px8 px8Var = Result.Companion;
                            return Result.m805boximpl(Result.m806constructorimpl(a.this.a()));
                        }
                        ns1 ns1VarB = a.this.c.b();
                        C0415a c0415a = new C0415a(a.this, null);
                        this.a = 1;
                        obj = ki1.S(ns1VarB, c0415a, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.b.b(obj);
                    }
                    byte[] bArr = (byte[]) obj;
                    a aVar = a.this;
                    aVar.a(aVar.b, bArr);
                    px8 px8Var2 = Result.Companion;
                    objH = Result.m806constructorimpl(a.this.a());
                } catch (Throwable unused) {
                    px8 px8Var3 = Result.Companion;
                    return Result.m805boximpl(Result.m806constructorimpl(a.this.a()));
                }
            } catch (Throwable th) {
                px8 px8Var4 = Result.Companion;
                objH = y02.h(th);
            }
            return Result.m805boximpl(objH);
        }
    }

    public /* synthetic */ a(io.bidmachine.analytics.internal.A.c cVar, String str, f fVar, io.bidmachine.analytics.internal.p003b.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str, fVar, (i2 & 8) != 0 ? BidMachineAnalytics.INSTANCE.getEncryptionManager$bidmachine_android_sdk_j_3_8_0() : aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:4:0x0011, B:6:0x0027, B:10:0x0040, B:13:0x0044, B:16:0x0054, B:21:0x0061, B:23:0x006a, B:24:0x0071, B:25:0x0072, B:35:0x008a, B:44:0x00a3, B:45:0x00b8, B:37:0x008e, B:39:0x0096, B:41:0x009c), top: B:51:0x0011 }] */
    public final void a(String str, byte[] bArr) throws Throwable {
        String headerField;
        URLConnection uRLConnection = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                this.a.a(httpURLConnection);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(40000);
                httpURLConnection.setReadTimeout(40000);
                io.bidmachine.analytics.internal.p003b.a aVar = this.d;
                if (aVar != null) {
                    httpURLConnection.setRequestProperty("bm-data", Base64.encodeToString(aVar.a().b(), 2));
                }
                if (bArr != null && bArr.length != 0) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            bufferedOutputStream2.write(bArr);
                            g.a((Flushable) bufferedOutputStream2);
                            g.a((Closeable) bufferedOutputStream2);
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                Result.m805boximpl(g.a((Flushable) bufferedOutputStream));
                            }
                            if (bufferedOutputStream != null) {
                                Result.m805boximpl(g.a((Closeable) bufferedOutputStream));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                int iB = b(httpURLConnection);
                if (iB == 200 || iB == 204) {
                    a(httpURLConnection);
                    return;
                }
                if (iB != 305 && iB != 307 && iB != 308) {
                    switch (iB) {
                        case MRAID_ERROR_VALUE:
                        case INVALID_IFA_STATUS_VALUE:
                        case 303:
                            headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                            if (headerField != null) {
                                a(headerField, bArr);
                                a(httpURLConnection);
                                return;
                            }
                            break;
                    }
                } else {
                    headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                    if (headerField != null && headerField.length() > 0) {
                        a(headerField, bArr);
                        a(httpURLConnection);
                        return;
                    }
                }
                throw new IllegalStateException(("Invalid response code: " + iB).toString());
            } catch (Throwable th3) {
                th = th3;
                uRLConnection = httpURLConnection;
                a(uRLConnection);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final int b(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return -1;
    }

    public abstract a a();

    public abstract byte[] b();

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.A.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0414a {
        public /* synthetic */ C0414a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0414a() {
        }
    }

    public a(io.bidmachine.analytics.internal.A.c cVar, String str, f fVar, io.bidmachine.analytics.internal.p003b.a aVar) {
        this.a = cVar;
        this.b = str;
        this.c = fVar;
        this.d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) throws Throwable {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objS = bVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarC = this.c.c();
            c cVar = new c(null);
            bVar.c = 1;
            objS = ki1.S(ns1VarC, cVar, bVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] a(io.bidmachine.analytics.internal.p003b.a aVar, byte[] bArr) {
        if (bArr != null) {
            return io.bidmachine.analytics.internal.p003b.b.a(bArr, aVar);
        }
        return null;
    }

    private final Object a(URLConnection uRLConnection) {
        try {
            px8 px8Var = Result.Companion;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }
}
