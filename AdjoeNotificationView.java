package io.adjoe.utils.widget.notification;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import io.adjoe.R;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.imageloader.AdjoeImageLoader;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParser;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b \u0010\u001bJ\r\u0010!\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010%J\u0015\u0010$\u001a\u00020\n2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b$\u0010(J\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lio/adjoe/utils/widget/notification/AdjoeNotificationView;", "Landroid/widget/FrameLayout;", "Landroid/app/Activity;", "activity", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/app/Activity;Landroid/util/AttributeSet;I)V", "", "setMarginTop", "(Landroid/app/Activity;)V", "", "text", "setTitle", "(Ljava/lang/String;)V", "primaryColor", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "Lio/adjoe/executor/JoExecutorScope;", "exec", "setMessage", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/Integer;Lio/adjoe/internal/imageloader/AdjoeImageLoader;Lio/adjoe/executor/JoExecutorScope;)V", "", "isPanning", "setIsPanning", "(Z)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getIsPanning", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isExpired", "setIsExpired", "getIsExpired", "()Z", "fallbackRes", "setImage", "(Ljava/lang/Integer;)V", "Landroid/graphics/Bitmap;", "bitmap", "(Landroid/graphics/Bitmap;)V", "p", "setProgress", "(I)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCloseOnClickListener", "(Landroid/view/View$OnClickListener;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeNotificationView extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final CircularProgressIndicator d;
    public final ImageView e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjoeNotificationView(@NotNull Activity activity, @Nullable AttributeSet attributeSet, int i2) {
        super(activity, attributeSet, i2);
        activity.getClass();
        LayoutInflater.from(getContext()).inflate(R.layout.adjoe_notification_layout, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.notification_title);
        viewFindViewById.getClass();
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.notification_message);
        viewFindViewById2.getClass();
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.notification_close_container);
        viewFindViewById3.getClass();
        this.c = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.notification_image);
        viewFindViewById4.getClass();
        this.e = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.notification_close_progress);
        viewFindViewById5.getClass();
        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) viewFindViewById5;
        this.d = circularProgressIndicator;
        circularProgressIndicator.setIndeterminate(false);
        circularProgressIndicator.setProgress(100);
        circularProgressIndicator.setMax(100);
        setClickable(true);
        setFocusable(true);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        setMarginTop(activity);
    }

    public final boolean getIsExpired() {
        return this.g.get();
    }

    @NotNull
    /* JADX INFO: renamed from: getIsPanning, reason: from getter */
    public final AtomicBoolean getF() {
        return this.f;
    }

    public final void setCloseOnClickListener(@Nullable View.OnClickListener listener) {
        this.c.setOnClickListener(listener);
    }

    public final void setImage(@NotNull Bitmap bitmap) {
        bitmap.getClass();
        this.e.setImageBitmap(bitmap);
    }

    public final void setIsExpired(boolean isExpired) {
        this.g.set(isExpired);
    }

    public final void setIsPanning(boolean isPanning) {
        this.f.set(isPanning);
    }

    public final void setMessage(@NotNull Activity activity, @Nullable String text, @Nullable Integer primaryColor, @NotNull AdjoeImageLoader imageLoader, @NotNull final JoExecutorScope exec) {
        activity.getClass();
        imageLoader.getClass();
        exec.getClass();
        AdjoeHtmlParser adjoeHtmlParser = AdjoeHtmlParser.INSTANCE;
        AdjoeHtmlParserParams.Builder builder = new AdjoeHtmlParserParams.Builder();
        if (text == null) {
            text = "";
        }
        builder.setHtml(text);
        builder.b = primaryColor;
        builder.c = imageLoader;
        adjoeHtmlParser.parseHtml(activity, exec, builder.build(), new Function1<SpannableString, Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotificationView.setMessage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull final SpannableString spannableString) {
                spannableString.getClass();
                JoExecutorScope joExecutorScope = exec;
                final AdjoeNotificationView adjoeNotificationView = this;
                joExecutorScope.ui(new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotificationView.setMessage.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m701invoke() {
                        WidgetExtensionsKt.setTextOrHide(adjoeNotificationView.b, spannableString);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m701invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SpannableString) obj);
                return Unit.a;
            }
        });
    }

    public final void setProgress(int p) {
        this.d.b(p, true);
    }

    public final void setTitle(@Nullable String text) {
        WidgetExtensionsKt.setTextOrHide(this.a, text);
    }

    public final void setImage(@Nullable Integer fallbackRes) {
        WidgetExtensionsKt.loadImageOrHide(this.e, null, fallbackRes);
    }

    private final void setMarginTop(Activity activity) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjoeNotificationView(@NotNull Activity activity, @Nullable AttributeSet attributeSet) {
        this(activity, attributeSet, 0, 4, null);
        activity.getClass();
    }

    public /* synthetic */ AdjoeNotificationView(Activity activity, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjoeNotificationView(@NotNull Activity activity) {
        this(activity, null, 0, 6, null);
        activity.getClass();
    }
}
