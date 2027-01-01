package io.adjoe.utils;

import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/NNLifecycleStep;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "data", "", "onDataReady", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", HandleInvocationsFromAdViewer.KEY_ACTION, "wait", "(Lkotlin/jvm/functions/Function1;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NNLifecycleStep<T> {
    public final ArrayList a = new ArrayList();
    public Object b;

    public final void onDataReady(T data) {
        this.b = data;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Function1) obj).invoke(data);
        }
        this.a.clear();
    }

    public final void wait(@NotNull Function1<? super T, Unit> action) {
        action.getClass();
        Object obj = this.b;
        if (obj != null) {
            action.invoke(obj);
        } else {
            this.a.add(action);
        }
    }
}
