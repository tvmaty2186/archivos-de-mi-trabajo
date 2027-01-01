package io.adjoe.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0004`\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/adjoe/utils/LifecycleCompletableStep;", "", "<init>", "()V", "Lio/adjoe/utils/TaskCompletionResult;", "result", "", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "(Lio/adjoe/utils/TaskCompletionResult;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "wait", "(Lkotlin/jvm/functions/Function1;)V", "", "clearListeners", "reset", "(Z)V", "isCompleted", "()Z", "getResult", "()Lio/adjoe/utils/TaskCompletionResult;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LifecycleCompletableStep {
    public final ArrayList a = new ArrayList();
    public TaskCompletionResult b;

    public static /* synthetic */ void reset$default(LifecycleCompletableStep lifecycleCompletableStep, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        lifecycleCompletableStep.reset(z);
    }

    public final void complete(@NotNull TaskCompletionResult result) {
        result.getClass();
        if (isCompleted()) {
            return;
        }
        this.b = result;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Function1) obj).invoke(result);
        }
        this.a.clear();
    }

    @Nullable
    /* JADX INFO: renamed from: getResult, reason: from getter */
    public final TaskCompletionResult getB() {
        return this.b;
    }

    public final boolean isCompleted() {
        return this.b != null;
    }

    public final void reset(boolean clearListeners) {
        this.b = null;
        if (clearListeners) {
            this.a.clear();
        }
    }

    public final void wait(@NotNull Function1<? super TaskCompletionResult, Unit> listener) {
        listener.getClass();
        TaskCompletionResult taskCompletionResult = this.b;
        if (taskCompletionResult != null) {
            listener.invoke(taskCompletionResult);
        } else {
            this.a.add(listener);
        }
    }
}
