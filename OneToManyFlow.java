package com.newleaf.app.android.victor.base.multitype;

import androidx.annotation.CheckResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J;\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042&\u0010\u0005\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00070\u0006\"\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0007H'¢\u0006\u0002\u0010\bJ;\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042&\u0010\u0005\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\t0\u0006\"\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\tH'¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/OneToManyFlow;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO, "Lcom/newleaf/app/android/victor/base/multitype/OneToManyEndpoint;", "delegates", "", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "([Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyEndpoint;", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;", "([Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyEndpoint;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OneToManyFlow<T> {
    @CheckResult
    @NotNull
    OneToManyEndpoint<T> to(@NotNull ItemViewBinder<T, ?>... delegates);

    @CheckResult
    @NotNull
    OneToManyEndpoint<T> to(@NotNull ItemViewDelegate<T, ?>... delegates);
}
