package com.newleaf.app.android.victor.base.multitype;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.gms.ads.RequestConfiguration;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.jl5;
import defpackage.l2c;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0010*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0010B/\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ClassLinkerBridge;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/newleaf/app/android/victor/base/multitype/Linker;", "javaClassLinker", "Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;", "delegates", "", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "<init>", "(Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;[Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)V", "[Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", RequestParameters.POSITION, "item", "(ILjava/lang/Object;)I", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClassLinkerBridge<T> implements Linker<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ItemViewDelegate<T, ?>[] delegates;

    @NotNull
    private final JavaClassLinker<T> javaClassLinker;

    private ClassLinkerBridge(JavaClassLinker<T> javaClassLinker, ItemViewDelegate<T, ?>[] itemViewDelegateArr) {
        this.javaClassLinker = javaClassLinker;
        this.delegates = itemViewDelegateArr;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.Linker
    public int index(int position, T item) {
        Class<? extends ItemViewDelegate<T, ?>> clsIndex = this.javaClassLinker.index(position, item);
        ItemViewDelegate<T, ?>[] itemViewDelegateArr = this.delegates;
        int length = itemViewDelegateArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (itemViewDelegateArr[i2].getClass().equals(clsIndex)) {
                break;
            }
            i2++;
        }
        if (i2 != -1) {
            return i2;
        }
        String string = Arrays.toString(this.delegates);
        string.getClass();
        l2c.i(jl5.i("The delegates'(", string, ") you registered do not contain this ", clsIndex.getName(), "."));
        return 0;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\b2\u0016\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u0006\u0012\u0002\b\u00030\u000b0\n¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ClassLinkerBridge$Companion;", "", "<init>", "()V", "toLinker", "Lcom/newleaf/app/android/victor/base/multitype/Linker;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "javaClassLinker", "Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;", "delegates", "", "Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;", "(Lcom/newleaf/app/android/victor/base/multitype/JavaClassLinker;[Lcom/newleaf/app/android/victor/base/multitype/ItemViewDelegate;)Lcom/newleaf/app/android/victor/base/multitype/Linker;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> Linker<T> toLinker(@NotNull JavaClassLinker<T> javaClassLinker, @NotNull ItemViewDelegate<T, ?>[] delegates) {
            javaClassLinker.getClass();
            delegates.getClass();
            return new ClassLinkerBridge(javaClassLinker, delegates, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ClassLinkerBridge(JavaClassLinker javaClassLinker, ItemViewDelegate[] itemViewDelegateArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(javaClassLinker, itemViewDelegateArr);
    }
}
