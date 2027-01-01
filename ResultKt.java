package io.adjoe.utils;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a=\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Result;", "Lkotlin/Function1;", "", "transform", "mapThrowable", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ResultKt {
    public static final <T> Object mapThrowable(Object obj, Function1<? super Throwable, ? extends Throwable> function1) {
        function1.getClass();
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        return thM809exceptionOrNullimpl == null ? obj : Result.m806constructorimpl(b.a((Throwable) function1.invoke(thM809exceptionOrNullimpl)));
    }
}
