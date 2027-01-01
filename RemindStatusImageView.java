package com.newleaf.app.android.victor.common.vote.v2;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.vote.PreviewBook;
import defpackage.bh7;
import defpackage.bia;
import defpackage.xu2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/v2/RemindStatusImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "a", "Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "getPreviewBook", "()Lcom/newleaf/app/android/victor/common/vote/PreviewBook;", "setPreviewBook", "(Lcom/newleaf/app/android/victor/common/vote/PreviewBook;)V", "previewBook", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RemindStatusImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PreviewBook previewBook;
    public final xu2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemindStatusImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = new xu2(this, 1);
    }

    @Nullable
    public final PreviewBook getPreviewBook() {
        return this.previewBook;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lazy lazy = bia.b;
        bh7.u().a(this.b);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Lazy lazy = bia.b;
        bh7.u().e(this.b);
    }

    public final void setPreviewBook(@Nullable PreviewBook previewBook) {
        this.previewBook = previewBook;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindStatusImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindStatusImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RemindStatusImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
