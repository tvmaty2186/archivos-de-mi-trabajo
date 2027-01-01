package io.adjoe.utils;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.kd4;
import defpackage.rv;
import defpackage.t76;
import java.lang.Enum;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u00002\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\t`\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lio/adjoe/utils/MultiStageLifecycleCompletableStep;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/reflect/KClass;", "clazz", "<init>", "(Lkotlin/reflect/KClass;)V", "stage", "Lio/adjoe/utils/TaskCompletionResult;", "result", "", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "(Ljava/lang/Enum;Lio/adjoe/utils/TaskCompletionResult;)V", "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "wait", "(Ljava/lang/Enum;Lkotlin/jvm/functions/Function1;)V", "", "clearStageListeners", "clearMergedListeners", "reset", "(ZZ)V", "clearListeners", "resetStage", "(Ljava/lang/Enum;Z)V", "isAllCompleted", "()Z", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MultiStageLifecycleCompletableStep<T extends Enum<T>> {
    public final LinkedHashMap a;
    public final LifecycleCompletableStep b;

    public MultiStageLifecycleCompletableStep(@NotNull KClass<T> kClass) {
        kClass.getClass();
        Object[] enumConstants = rv.H(kClass).getEnumConstants();
        if (enumConstants == null) {
            kd4.g(kClass.getQualifiedName(), "Enum has no constants: ");
            throw null;
        }
        int iB = t76.b(enumConstants.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (Object obj : enumConstants) {
            linkedHashMap.put(obj, new LifecycleCompletableStep());
        }
        this.a = linkedHashMap;
        this.b = new LifecycleCompletableStep();
    }

    public static /* synthetic */ void reset$default(MultiStageLifecycleCompletableStep multiStageLifecycleCompletableStep, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        multiStageLifecycleCompletableStep.reset(z, z2);
    }

    public static /* synthetic */ void resetStage$default(MultiStageLifecycleCompletableStep multiStageLifecycleCompletableStep, Enum r1, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        multiStageLifecycleCompletableStep.resetStage(r1, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void wait$default(MultiStageLifecycleCompletableStep multiStageLifecycleCompletableStep, Enum r1, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            r1 = null;
        }
        multiStageLifecycleCompletableStep.wait(r1, (Function1<? super TaskCompletionResult, Unit>) function1);
    }

    public final void complete(@NotNull T stage, @NotNull TaskCompletionResult result) {
        TaskCompletionResult taskCompletionResult;
        stage.getClass();
        result.getClass();
        LifecycleCompletableStep lifecycleCompletableStep = (LifecycleCompletableStep) this.a.get(stage);
        if (lifecycleCompletableStep != null) {
            lifecycleCompletableStep.complete(result);
        }
        if (!isAllCompleted() || this.b.isCompleted()) {
            return;
        }
        Iterator it = this.a.values().iterator();
        do {
            taskCompletionResult = null;
            if (!it.hasNext()) {
                break;
            }
            TaskCompletionResult taskCompletionResult2 = ((LifecycleCompletableStep) it.next()).b;
            if (taskCompletionResult2 instanceof TaskCompletionResult.Failure) {
                taskCompletionResult = (TaskCompletionResult.Failure) taskCompletionResult2;
            }
        } while (taskCompletionResult == null);
        if (taskCompletionResult == null) {
            taskCompletionResult = TaskCompletionResult.Success.INSTANCE;
        }
        this.b.complete(taskCompletionResult);
    }

    public final boolean isAllCompleted() {
        Collection collectionValues = this.a.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return true;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((LifecycleCompletableStep) it.next()).isCompleted()) {
                return false;
            }
        }
        return true;
    }

    public final void reset(boolean clearStageListeners, boolean clearMergedListeners) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCompletableStep) it.next()).reset(clearStageListeners);
        }
        this.b.reset(clearMergedListeners);
    }

    public final void resetStage(@NotNull T stage, boolean clearListeners) {
        stage.getClass();
        LifecycleCompletableStep lifecycleCompletableStep = (LifecycleCompletableStep) this.a.get(stage);
        if (lifecycleCompletableStep != null) {
            lifecycleCompletableStep.reset(clearListeners);
        }
    }

    public final void wait(@Nullable T stage, @NotNull Function1<? super TaskCompletionResult, Unit> listener) {
        listener.getClass();
        if (stage == null) {
            this.b.wait(listener);
            return;
        }
        LifecycleCompletableStep lifecycleCompletableStep = (LifecycleCompletableStep) this.a.get(stage);
        if (lifecycleCompletableStep != null) {
            lifecycleCompletableStep.wait(listener);
        }
    }
}
