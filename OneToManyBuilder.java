package com.newleaf.app.android.victor.base.multitype;

import androidx.annotation.CheckResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\tJ;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002&\u0010\n\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f0\u000b\"\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\fH\u0017¢\u0006\u0002\u0010\u000fJ;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002&\u0010\u0010\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00110\u000b\"\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0011H\u0017¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/OneToManyBuilder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/multitype/OneToManyFlow;", "Lcom/newleaf/app/android/victor/base/multitype/OneToManyEndpoint;", "adapter", "Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "clazz", "Ljava/lang/Class;", "<init>", "(Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;Ljava/lang/Class;)V", "delegates", "", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "[Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO, "([Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyBuilder;", "binders", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;", "([Lcom/newleaf/app/android/victor/base/multitype/ItemViewBinder;)Lcom/newleaf/app/android/victor/base/multitype/OneToManyBuilder;", "withLinker", "", "linker", "Lcom/newleaf/app/android/victor/base/multitype/Linker;", "withJavaClassLinker", "javaClassLinker", "Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;", "doRegister", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneToManyBuilder<T> implements OneToManyFlow<T>, OneToManyEndpoint<T> {

    @NotNull
    private final MultiTypeAdapter adapter;

    @NotNull
    private final Class<T> clazz;

    @Nullable
    private ItemViewDelegate<T, ?>[] delegates;

    public OneToManyBuilder(@NotNull MultiTypeAdapter multiTypeAdapter, @NotNull Class<T> cls) {
        multiTypeAdapter.getClass();
        cls.getClass();
        this.adapter = multiTypeAdapter;
        this.clazz = cls;
    }

    private final void doRegister(Linker<T> linker) {
        ItemViewDelegate<T, ?>[] itemViewDelegateArr = this.delegates;
        itemViewDelegateArr.getClass();
        for (ItemViewDelegate<T, ?> itemViewDelegate : itemViewDelegateArr) {
            this.adapter.register$common(new Type<>(this.clazz, itemViewDelegate, linker));
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyFlow
    @SafeVarargs
    @CheckResult(suggest = "#withLinker(Linker)")
    @NotNull
    public OneToManyBuilder<T> to(@NotNull ItemViewDelegate<T, ?>... delegates) {
        delegates.getClass();
        this.delegates = delegates;
        return this;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint
    public void withJavaClassLinker(@NotNull JavaClassLinker<T> javaClassLinker) {
        javaClassLinker.getClass();
        ClassLinkerBridge.Companion companion = ClassLinkerBridge.INSTANCE;
        ItemViewDelegate<T, ?>[] itemViewDelegateArr = this.delegates;
        itemViewDelegateArr.getClass();
        withLinker(companion.toLinker(javaClassLinker, itemViewDelegateArr));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint
    public /* bridge */ void withKotlinClassLinker(@NotNull KotlinClassLinker<T> kotlinClassLinker) {
        super.withKotlinClassLinker(kotlinClassLinker);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint
    public void withLinker(@NotNull Linker<T> linker) {
        linker.getClass();
        doRegister(linker);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint
    public /* bridge */ void withKotlinClassLinker(@NotNull Function2<? super Integer, ? super T, ? extends KClass<? extends ItemViewDelegate<T, ?>>> function2) {
        super.withKotlinClassLinker(function2);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint
    public /* bridge */ void withLinker(@NotNull Function2<? super Integer, ? super T, Integer> function2) {
        super.withLinker(function2);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.OneToManyFlow
    @SafeVarargs
    @CheckResult(suggest = "#withLinker(Linker)")
    @NotNull
    public OneToManyBuilder<T> to(@NotNull ItemViewBinder<T, ?>... binders) {
        binders.getClass();
        this.delegates = binders;
        return this;
    }
}
