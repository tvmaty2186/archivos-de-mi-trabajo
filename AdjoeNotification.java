package io.adjoe.utils.widget.notification;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import defpackage.kg;
import defpackage.lg;
import defpackage.oc;
import defpackage.z4;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.imageloader.AdjoeImageLoader;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lio/adjoe/utils/widget/notification/AdjoeNotification;", "", "Lio/adjoe/executor/JoExecutorScope;", "exec", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "<init>", "(Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/internal/imageloader/AdjoeImageLoader;)V", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/AdjoeNotificationParam;", "param", "", "show", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/AdjoeNotificationParam;)V", "Companion", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeNotification {
    public static AdjoeNotificationHost c;
    public final JoExecutorScope a;
    public final AdjoeImageLoader b;

    public AdjoeNotification(@NotNull JoExecutorScope joExecutorScope, @NotNull AdjoeImageLoader adjoeImageLoader) {
        joExecutorScope.getClass();
        adjoeImageLoader.getClass();
        this.a = joExecutorScope;
        this.b = adjoeImageLoader;
    }

    public static final float access$calculateSlideUpTranslationY(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView) {
        adjoeNotification.getClass();
        return (adjoeNotificationView.getTop() + adjoeNotificationView.getHeight()) * (-1);
    }

    public static final /* synthetic */ void access$dismiss(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView, boolean z) {
        adjoeNotification.getClass();
        a(adjoeNotificationView, z);
    }

    public static final void access$init(AdjoeNotification adjoeNotification, Activity activity) {
        adjoeNotification.getClass();
        if (c != null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        AdjoeNotificationHost adjoeNotificationHost = new AdjoeNotificationHost(activity);
        c = adjoeNotificationHost;
        viewGroup.addView(adjoeNotificationHost);
    }

    public final AdjoeNotificationView a(Activity activity, final AdjoeNotificationParam adjoeNotificationParam) {
        final AdjoeNotificationView adjoeNotificationView = new AdjoeNotificationView(activity, null, 0, 6, null);
        AdjoeNotificationHost adjoeNotificationHost = c;
        if (adjoeNotificationHost != null) {
            adjoeNotificationView.setZ(adjoeNotificationHost.getZIndexCounter());
        }
        adjoeNotificationView.setTranslationY(-1000.0f);
        adjoeNotificationView.setAlpha(0.0f);
        adjoeNotificationView.setTitle(adjoeNotificationParam.title);
        adjoeNotificationView.setMessage(activity, adjoeNotificationParam.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String, adjoeNotificationParam.primaryColor, this.b, this.a);
        String str = adjoeNotificationParam.imageURL;
        if (str == null || str.length() == 0) {
            adjoeNotificationView.setImage(adjoeNotificationParam.imageResource);
        } else {
            this.b.loadImage(adjoeNotificationParam.imageURL, null, null, new Function1<Bitmap, Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$view$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull final Bitmap bitmap) {
                    bitmap.getClass();
                    JoExecutorScope joExecutorScope = this.a.a;
                    final AdjoeNotificationView adjoeNotificationView2 = adjoeNotificationView;
                    joExecutorScope.ui(new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$view$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m699invoke() {
                            adjoeNotificationView2.setImage(bitmap);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m699invoke();
                            return Unit.a;
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Bitmap) obj);
                    return Unit.a;
                }
            }, new Function1<Exception, Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$view$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull Exception exc) {
                    exc.getClass();
                    adjoeNotificationView.setImage(adjoeNotificationParam.imageResource);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Exception) obj);
                    return Unit.a;
                }
            });
        }
        WidgetExtensionsKt.enableSwipeUpToDismiss$default(adjoeNotificationView, 0.0f, new Function1<View, Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull View view) {
                view.getClass();
                AdjoeNotification.access$dismiss(this.a, adjoeNotificationView, false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.a;
            }
        }, new Function1<View, Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$2
            {
                super(1);
            }

            public final void invoke(@NotNull View view) {
                view.getClass();
                adjoeNotificationView.setIsPanning(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.a;
            }
        }, new Function1<View, Unit>(this) { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$createNotificationView$3
            public final /* synthetic */ AdjoeNotification b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.b = this;
            }

            public final void invoke(@NotNull View view) {
                view.getClass();
                if (adjoeNotificationView.getF().compareAndSet(true, false) && adjoeNotificationView.getIsExpired()) {
                    AdjoeNotification.access$dismiss(this.b, adjoeNotificationView, false);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return Unit.a;
            }
        }, 1, null);
        adjoeNotificationView.setCloseOnClickListener(new kg(this, adjoeNotificationView));
        adjoeNotificationView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return adjoeNotificationView;
    }

    public final void show(@NotNull Activity activity, @NotNull AdjoeNotificationParam param) {
        activity.getClass();
        param.getClass();
        if (activity.isFinishing()) {
            return;
        }
        this.a.ui(new AnonymousClass1(activity, param));
    }

    /* JADX INFO: renamed from: io.adjoe.utils.widget.notification.AdjoeNotification$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public final /* synthetic */ Activity b;
        public final /* synthetic */ AdjoeNotificationParam c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, AdjoeNotificationParam adjoeNotificationParam) {
            super(0);
            this.b = activity;
            this.c = adjoeNotificationParam;
        }

        public static final void a(AdjoeNotificationView adjoeNotificationView, AdjoeNotification adjoeNotification, long j) {
            adjoeNotificationView.getClass();
            adjoeNotification.getClass();
            adjoeNotificationView.setTranslationY(AdjoeNotification.access$calculateSlideUpTranslationY(adjoeNotification, adjoeNotificationView));
            adjoeNotificationView.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
            adjoeNotification.a(adjoeNotificationView, j);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m700invoke() {
            if (AdjoeNotification.c == null) {
                AdjoeNotification.access$init(AdjoeNotification.this, this.b);
            }
            Long l = this.c.duration;
            final long jLongValue = l != null ? l.longValue() : 3000L;
            final AdjoeNotificationView adjoeNotificationViewA = AdjoeNotification.this.a(this.b, this.c);
            AdjoeNotificationHost adjoeNotificationHost = AdjoeNotification.c;
            if (adjoeNotificationHost != null) {
                adjoeNotificationHost.addNotification(adjoeNotificationViewA);
            }
            final AdjoeNotification adjoeNotification = AdjoeNotification.this;
            adjoeNotificationViewA.post(new Runnable() { // from class: io.adjoe.utils.widget.notification.a
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeNotification.AnonymousClass1.a(adjoeNotificationViewA, adjoeNotification, jLongValue);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m700invoke();
            return Unit.a;
        }
    }

    public final void a(AdjoeNotificationView adjoeNotificationView, long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new lg(adjoeNotificationView, 0));
        valueAnimatorOfInt.start();
        adjoeNotificationView.setTag(valueAnimatorOfInt);
        adjoeNotificationView.postDelayed(new z4(this, adjoeNotificationView), j);
    }

    public static final void a(AdjoeNotificationView adjoeNotificationView, ValueAnimator valueAnimator) {
        adjoeNotificationView.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        adjoeNotificationView.setProgress(((Integer) animatedValue).intValue());
    }

    public static final void a(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView, View view) {
        adjoeNotification.getClass();
        adjoeNotificationView.getClass();
        adjoeNotification.getClass();
        a(adjoeNotificationView, true);
    }

    public static final void a(AdjoeNotification adjoeNotification, AdjoeNotificationView adjoeNotificationView) {
        adjoeNotification.getClass();
        adjoeNotificationView.getClass();
        adjoeNotification.getClass();
        a(adjoeNotificationView, true);
    }

    public static void a(final AdjoeNotificationView adjoeNotificationView, boolean z) {
        adjoeNotificationView.setIsExpired(true);
        if (adjoeNotificationView.getF().get()) {
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.AdjoeNotification$dismiss$remove$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Unit invoke() {
                adjoeNotificationView.removeCallbacks(null);
                AdjoeNotificationHost adjoeNotificationHost = AdjoeNotification.c;
                if (adjoeNotificationHost == null) {
                    return null;
                }
                adjoeNotificationHost.removeNotification(adjoeNotificationView);
                return Unit.a;
            }
        };
        if (!z) {
            function0.invoke();
            return;
        }
        adjoeNotificationView.animate().translationY((adjoeNotificationView.getTop() + adjoeNotificationView.getHeight()) * (-1)).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withEndAction(new oc(2, function0)).start();
    }

    public static final void a(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }
}
