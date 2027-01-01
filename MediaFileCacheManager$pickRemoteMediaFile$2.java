package io.bidmachine.util.cache;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import defpackage.c33;
import defpackage.cd1;
import defpackage.cd6;
import defpackage.d33;
import defpackage.dd1;
import defpackage.gha;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.sy2;
import defpackage.ws1;
import defpackage.wya;
import defpackage.yc6;
import defpackage.zc6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcd6;", "<anonymous>", "(Lws1;)Lcd6;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2", f = "MediaFileCacheManager.kt", i = {0, 0}, l = {303}, m = "invokeSuspend", n = {"downloadPolicy", "startTime"}, s = {"L$0", "J$0"})
final class MediaFileCacheManager$pickRemoteMediaFile$2 extends SuspendLambda implements Function2<ws1, Continuation<? super cd6>, Object> {
    final /* synthetic */ yc6 $configuration;
    final /* synthetic */ List<String> $mediaUrlList;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$pickRemoteMediaFile$2(a aVar, yc6 yc6Var, List<String> list, Continuation<? super MediaFileCacheManager$pickRemoteMediaFile$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$configuration = yc6Var;
        this.$mediaUrlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediaFileCacheManager$pickRemoteMediaFile$2 mediaFileCacheManager$pickRemoteMediaFile$2 = new MediaFileCacheManager$pickRemoteMediaFile$2(this.this$0, this.$configuration, this.$mediaUrlList, continuation);
        mediaFileCacheManager$pickRemoteMediaFile$2.L$0 = obj;
        return mediaFileCacheManager$pickRemoteMediaFile$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super cd6> continuation) {
        return ((MediaFileCacheManager$pickRemoteMediaFile$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        long j;
        Object objL;
        zc6 zc6Var;
        cd6 cd6Var;
        String str2;
        Long lW0;
        String str3;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        String str4 = "MediaFileCacheManager";
        if (i2 == 0) {
            kotlin.b.b(obj);
            ws1 ws1Var = (ws1) this.L$0;
            wya wyaVar = this.this$0.e;
            final List<String> list = this.$mediaUrlList;
            wyaVar.a("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Start picking best file from:\n".concat(CollectionsKt.U(list, "\n", null, null, null, 62));
                }
            });
            yc6 yc6Var = this.$configuration;
            zc6 zc6Var2 = (zc6) yc6Var.c.b;
            long j2 = yc6Var.b.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List<String> list2 = this.$mediaUrlList;
            long j3 = jElapsedRealtime;
            a aVar = this.this$0;
            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(ki1.g(ws1Var, null, null, new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(aVar, (String) it.next(), j2, null), 3));
                arrayList = arrayList2;
                j3 = j3;
                str4 = str4;
            }
            str = str4;
            j = j3;
            this.L$0 = zc6Var2;
            this.J$0 = j;
            this.label = 1;
            objL = hya.l(arrayList, this);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
            zc6Var = zc6Var2;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = this.J$0;
            zc6Var = (zc6) this.L$0;
            kotlin.b.b(obj);
            str = "MediaFileCacheManager";
            j = j4;
            objL = obj;
        }
        List<String> list3 = this.$mediaUrlList;
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        for (Object obj2 : (Iterable) objL) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                cd1.n();
                throw null;
            }
            Object value = ((Result) obj2).getValue();
            if (Result.m812isFailureimpl(value)) {
                value = null;
            }
            sy2 sy2Var = (sy2) value;
            if (sy2Var != null) {
                Map map = sy2Var.b;
                String str5 = list3.get(i4);
                long j5 = sy2Var.a;
                List list4 = (List) map.get("Content-Type");
                if (list4 == null || (str2 = (String) CollectionsKt.firstOrNull(list4)) == null) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                String str6 = str2;
                List list5 = (List) map.get(HttpHeaders.CONTENT_LENGTH);
                if (list5 == null || (str3 = (String) CollectionsKt.firstOrNull(list5)) == null || (lW0 = StringsKt.w0(str3)) == null) {
                    lW0 = null;
                }
                cd6Var = new cd6(16, j5, lW0 != null ? lW0.longValue() : Long.MAX_VALUE, str5, str6);
            } else {
                cd6Var = null;
            }
            if (cd6Var != null) {
                arrayList3.add(cd6Var);
            }
            i4 = i5;
        }
        final ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
        int size = arrayList3.size();
        while (i3 < size) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            cd6 cd6Var2 = (cd6) obj3;
            double dA = zc6Var.b.a(cd6Var2.d) + zc6Var.a.a(d33.f(cd6Var2.b));
            String str7 = cd6Var2.a;
            long j6 = cd6Var2.b;
            String str8 = cd6Var2.c;
            long j7 = cd6Var2.d;
            str7.getClass();
            str8.getClass();
            arrayList4.add(new cd6(str7, j6, str8, j7, dA));
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
        if (arrayList4.isEmpty()) {
            String str9 = (String) CollectionsKt.P(this.$mediaUrlList);
            c33 c33Var = d33.b;
            return new cd6(28, rv.q0(jElapsedRealtime2, DurationUnit.MILLISECONDS), 0L, str9, (String) null);
        }
        Iterator it2 = arrayList4.iterator();
        if (!it2.hasNext()) {
            gha.e();
            return null;
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            double d = ((cd6) next).e;
            do {
                Object next2 = it2.next();
                double d2 = ((cd6) next2).e;
                if (Double.compare(d, d2) < 0) {
                    next = next2;
                    d = d2;
                }
            } while (it2.hasNext());
        }
        cd6 cd6Var3 = (cd6) next;
        this.this$0.e.a(str, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Download and score stat:\n".concat(CollectionsKt.U(arrayList4, "\n", null, null, null, 62));
            }
        });
        if (cd6Var3.e > 1.0E-4d) {
            return cd6Var3;
        }
        Iterator it3 = arrayList4.iterator();
        if (!it3.hasNext()) {
            gha.e();
            return null;
        }
        Object next3 = it3.next();
        if (it3.hasNext()) {
            long j8 = ((cd6) next3).d;
            do {
                Object next4 = it3.next();
                long j9 = ((cd6) next4).d;
                if (j8 > j9) {
                    next3 = next4;
                    j8 = j9;
                }
            } while (it3.hasNext());
        }
        return (cd6) next3;
    }
}
