package io.bidmachine.iab.mraid;

import android.graphics.Point;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class MraidAdView$handleOpenUrl$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ MraidAdView a;
    final /* synthetic */ Point b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdView$handleOpenUrl$1(MraidAdView mraidAdView, Point point) {
        super(1);
        this.a = mraidAdView;
        this.b = point;
    }

    public final void invoke(@NotNull String str) {
        str.getClass();
        MraidAdView mraidAdView = this.a;
        mraidAdView.f.E(mraidAdView, str, this.b);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.a;
    }
}
