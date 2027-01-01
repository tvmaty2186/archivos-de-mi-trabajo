package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.util.c;
import defpackage.fc9;
import defpackage.goa;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.nw7;
import defpackage.odb;
import defpackage.pq1;
import defpackage.r34;
import defpackage.r87;
import defpackage.rv;
import defpackage.rz7;
import defpackage.x94;
import defpackage.xxa;
import defpackage.y87;
import defpackage.yz0;
import defpackage.z69;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR6\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/SerialBeforeCompleteView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lodb;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getBinding", "()Lodb;", "binding", "Lkotlin/Function2;", "", "", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function2;", "getOnReminderDialogStateChanged", "()Lkotlin/jvm/functions/Function2;", "setOnReminderDialogStateChanged", "(Lkotlin/jvm/functions/Function2;)V", "onReminderDialogStateChanged", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SerialBeforeCompleteView extends FrameLayout {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy binding;
    public PlayletEntity b;
    public BaseEpisodeEntity c;
    public boolean d;
    public boolean e;
    public final boolean f;
    public fc9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f2251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2252i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Function2 onReminderDialogStateChanged;
    public boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialBeforeCompleteView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        boolean z;
        ArrayList<UserTestGroupInfo> test_group;
        String group;
        Integer intOrNull;
        super(context, attributeSet, i2);
        context.getClass();
        this.binding = kotlin.a.b(new nw7(this, 11));
        UserInfo userInfoB = xxa.a.B();
        final int i3 = 1;
        final int i4 = 0;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null && !test_group.isEmpty()) {
            int size = test_group.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                UserTestGroupInfo userTestGroupInfo = test_group.get(i5);
                i5++;
                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                if (Intrinsics.b(userTestGroupInfo2.getName(), "serialBookABTest") && (group = userTestGroupInfo2.getGroup()) != null && (intOrNull = StringsKt.toIntOrNull(group)) != null && intOrNull.intValue() == 2) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.f = z;
        this.f2251h = new LinkedHashSet();
        this.l = z69.c;
        setClickable(true);
        setImportantForAccessibility(2);
        if (z) {
            r34.I(getBinding().z, 0);
            getBinding().z.setTextAppearance(R.style.rs_headline_semibold);
        }
        goa.n(new Function0(this) { // from class: vb9
            public final /* synthetic */ SerialBeforeCompleteView b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BaseEpisodeEntity baseEpisodeEntity;
                qr5 lifecycle;
                PlayletEntity playletEntity;
                BaseEpisodeEntity baseEpisodeEntity2;
                fc9 fc9Var;
                Function2 function2;
                switch (i4) {
                    case 0:
                        int i6 = SerialBeforeCompleteView.m;
                        this.b.setVisibility(8);
                        break;
                    default:
                        final SerialBeforeCompleteView serialBeforeCompleteView = this.b;
                        if (serialBeforeCompleteView.f) {
                            Context context2 = serialBeforeCompleteView.getContext();
                            AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                            if (appCompatActivity != null && (playletEntity = serialBeforeCompleteView.b) != null && (baseEpisodeEntity2 = serialBeforeCompleteView.c) != null) {
                                serialBeforeCompleteView.e("remind");
                                final int i7 = serialBeforeCompleteView.f2252i;
                                String book_id = playletEntity.getBook_id();
                                if (book_id == null) {
                                    book_id = "";
                                }
                                serialBeforeCompleteView.j = false;
                                if (!serialBeforeCompleteView.d && serialBeforeCompleteView.f2251h.add(book_id)) {
                                    rh1 rh1Var = new rh1();
                                    rh1Var.a = true;
                                    rh1Var.b = book_id;
                                    rh1Var.c = baseEpisodeEntity2.getChapter_id();
                                    rh1Var.d = Integer.valueOf(baseEpisodeEntity2.getSerial_number());
                                    rh1Var.e = "chap_play_scene";
                                    rh1Var.f = "player";
                                    rh1Var.g = playletEntity.getT_book_id();
                                    rh1Var.f4050h = baseEpisodeEntity2.getVideo_type();
                                    rh1Var.f4051i = "ongoing_book_end_popup";
                                    rh1Var.l = new lr7(serialBeforeCompleteView, book_id, i7, playletEntity, 3);
                                    Lazy lazy = c.a;
                                    yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                                    qr5 lifecycle2 = appCompatActivity.getLifecycle();
                                    if (lifecycle2 != null) {
                                        lifecycle2.a(new m2b(yt9VarC, 1));
                                    }
                                }
                                if (!serialBeforeCompleteView.c() && ((fc9Var = serialBeforeCompleteView.g) == null || !fc9Var.isShowing())) {
                                    final fc9 fc9Var2 = new fc9(appCompatActivity, new lp0(i7, serialBeforeCompleteView, 9));
                                    serialBeforeCompleteView.g = fc9Var2;
                                    fc9Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wb9
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            SerialBeforeCompleteView serialBeforeCompleteView2 = serialBeforeCompleteView;
                                            if (serialBeforeCompleteView2.g == fc9Var2) {
                                                serialBeforeCompleteView2.g = null;
                                                serialBeforeCompleteView2.h();
                                                Function2 function3 = serialBeforeCompleteView2.onReminderDialogStateChanged;
                                                if (function3 != null) {
                                                    function3.invoke(Boolean.FALSE, Boolean.valueOf(i7 == serialBeforeCompleteView2.f2252i && serialBeforeCompleteView2.isShown()));
                                                }
                                            }
                                        }
                                    });
                                    fc9Var2.show();
                                    if (fc9Var2.isShowing() && (function2 = serialBeforeCompleteView.onReminderDialogStateChanged) != null) {
                                        function2.invoke(Boolean.TRUE, Boolean.FALSE);
                                    }
                                }
                                serialBeforeCompleteView.h();
                            }
                        } else {
                            PlayletEntity playletEntity2 = serialBeforeCompleteView.b;
                            if (playletEntity2 != 0 && (baseEpisodeEntity = serialBeforeCompleteView.c) != null) {
                                ?? r5 = playletEntity2.is_collect() == 0 ? 1 : 0;
                                Context context3 = serialBeforeCompleteView.getContext();
                                AppCompatActivity appCompatActivity2 = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                                rh1 rh1Var2 = new rh1();
                                rh1Var2.a = r5;
                                rh1Var2.b = playletEntity2.getBook_id();
                                rh1Var2.c = baseEpisodeEntity.getChapter_id();
                                rh1Var2.d = Integer.valueOf(baseEpisodeEntity.getSerial_number());
                                rh1Var2.e = "chap_play_scene";
                                rh1Var2.f = "player";
                                rh1Var2.g = playletEntity2.getT_book_id();
                                rh1Var2.f4050h = baseEpisodeEntity.getVideo_type();
                                rh1Var2.f4051i = "ongoing_book_end_popup";
                                rh1Var2.l = new yr1(r5, 4);
                                Lazy lazy2 = c.a;
                                yt9 yt9VarC2 = c.c(null, rh1Var2.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var2, null), new VictorApiUtils$addCollectBook$job$4(rh1Var2, null));
                                if (appCompatActivity2 != null && (lifecycle = appCompatActivity2.getLifecycle()) != null) {
                                    lifecycle.a(new m2b(yt9VarC2, 1));
                                }
                                playletEntity2.set_collect(r5);
                                int collect_count = playletEntity2.getCollect_count() + (r5 != 0 ? 1 : -1);
                                if (collect_count < 0) {
                                    collect_count = 0;
                                }
                                playletEntity2.setCollect_count(collect_count);
                                if (serialBeforeCompleteView.d != r5) {
                                    serialBeforeCompleteView.d = r5;
                                    serialBeforeCompleteView.g(true);
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, getBinding().s);
        goa.n(new Function0(this) { // from class: vb9
            public final /* synthetic */ SerialBeforeCompleteView b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BaseEpisodeEntity baseEpisodeEntity;
                qr5 lifecycle;
                PlayletEntity playletEntity;
                BaseEpisodeEntity baseEpisodeEntity2;
                fc9 fc9Var;
                Function2 function2;
                switch (i3) {
                    case 0:
                        int i6 = SerialBeforeCompleteView.m;
                        this.b.setVisibility(8);
                        break;
                    default:
                        final SerialBeforeCompleteView serialBeforeCompleteView = this.b;
                        if (serialBeforeCompleteView.f) {
                            Context context2 = serialBeforeCompleteView.getContext();
                            AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                            if (appCompatActivity != null && (playletEntity = serialBeforeCompleteView.b) != null && (baseEpisodeEntity2 = serialBeforeCompleteView.c) != null) {
                                serialBeforeCompleteView.e("remind");
                                final int i7 = serialBeforeCompleteView.f2252i;
                                String book_id = playletEntity.getBook_id();
                                if (book_id == null) {
                                    book_id = "";
                                }
                                serialBeforeCompleteView.j = false;
                                if (!serialBeforeCompleteView.d && serialBeforeCompleteView.f2251h.add(book_id)) {
                                    rh1 rh1Var = new rh1();
                                    rh1Var.a = true;
                                    rh1Var.b = book_id;
                                    rh1Var.c = baseEpisodeEntity2.getChapter_id();
                                    rh1Var.d = Integer.valueOf(baseEpisodeEntity2.getSerial_number());
                                    rh1Var.e = "chap_play_scene";
                                    rh1Var.f = "player";
                                    rh1Var.g = playletEntity.getT_book_id();
                                    rh1Var.f4050h = baseEpisodeEntity2.getVideo_type();
                                    rh1Var.f4051i = "ongoing_book_end_popup";
                                    rh1Var.l = new lr7(serialBeforeCompleteView, book_id, i7, playletEntity, 3);
                                    Lazy lazy = c.a;
                                    yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                                    qr5 lifecycle2 = appCompatActivity.getLifecycle();
                                    if (lifecycle2 != null) {
                                        lifecycle2.a(new m2b(yt9VarC, 1));
                                    }
                                }
                                if (!serialBeforeCompleteView.c() && ((fc9Var = serialBeforeCompleteView.g) == null || !fc9Var.isShowing())) {
                                    final fc9 fc9Var2 = new fc9(appCompatActivity, new lp0(i7, serialBeforeCompleteView, 9));
                                    serialBeforeCompleteView.g = fc9Var2;
                                    fc9Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wb9
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            SerialBeforeCompleteView serialBeforeCompleteView2 = serialBeforeCompleteView;
                                            if (serialBeforeCompleteView2.g == fc9Var2) {
                                                serialBeforeCompleteView2.g = null;
                                                serialBeforeCompleteView2.h();
                                                Function2 function3 = serialBeforeCompleteView2.onReminderDialogStateChanged;
                                                if (function3 != null) {
                                                    function3.invoke(Boolean.FALSE, Boolean.valueOf(i7 == serialBeforeCompleteView2.f2252i && serialBeforeCompleteView2.isShown()));
                                                }
                                            }
                                        }
                                    });
                                    fc9Var2.show();
                                    if (fc9Var2.isShowing() && (function2 = serialBeforeCompleteView.onReminderDialogStateChanged) != null) {
                                        function2.invoke(Boolean.TRUE, Boolean.FALSE);
                                    }
                                }
                                serialBeforeCompleteView.h();
                            }
                        } else {
                            PlayletEntity playletEntity2 = serialBeforeCompleteView.b;
                            if (playletEntity2 != 0 && (baseEpisodeEntity = serialBeforeCompleteView.c) != null) {
                                ?? r5 = playletEntity2.is_collect() == 0 ? 1 : 0;
                                Context context3 = serialBeforeCompleteView.getContext();
                                AppCompatActivity appCompatActivity2 = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                                rh1 rh1Var2 = new rh1();
                                rh1Var2.a = r5;
                                rh1Var2.b = playletEntity2.getBook_id();
                                rh1Var2.c = baseEpisodeEntity.getChapter_id();
                                rh1Var2.d = Integer.valueOf(baseEpisodeEntity.getSerial_number());
                                rh1Var2.e = "chap_play_scene";
                                rh1Var2.f = "player";
                                rh1Var2.g = playletEntity2.getT_book_id();
                                rh1Var2.f4050h = baseEpisodeEntity.getVideo_type();
                                rh1Var2.f4051i = "ongoing_book_end_popup";
                                rh1Var2.l = new yr1(r5, 4);
                                Lazy lazy2 = c.a;
                                yt9 yt9VarC2 = c.c(null, rh1Var2.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var2, null), new VictorApiUtils$addCollectBook$job$4(rh1Var2, null));
                                if (appCompatActivity2 != null && (lifecycle = appCompatActivity2.getLifecycle()) != null) {
                                    lifecycle.a(new m2b(yt9VarC2, 1));
                                }
                                playletEntity2.set_collect(r5);
                                int collect_count = playletEntity2.getCollect_count() + (r5 != 0 ? 1 : -1);
                                if (collect_count < 0) {
                                    collect_count = 0;
                                }
                                playletEntity2.setCollect_count(collect_count);
                                if (serialBeforeCompleteView.d != r5) {
                                    serialBeforeCompleteView.d = r5;
                                    serialBeforeCompleteView.g(true);
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, getBinding().q);
        rv.X(this, new rz7(this, 22));
    }

    private final odb getBinding() {
        return (odb) this.binding.getValue();
    }

    public final void a() {
        fc9 fc9Var = this.g;
        if (fc9Var == null) {
            return;
        }
        this.g = null;
        fc9Var.setOnDismissListener(null);
        fc9Var.dismiss();
        Function2 function2 = this.onReminderDialogStateChanged;
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
    }

    public final void b(boolean z) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        int iE = goa.e(z ? 155.0f : 111.0f);
        int iE2 = goa.e(z ? 207.0f : 148.0f);
        Set set = x94.a;
        PlayletEntity playletEntity = this.b;
        String book_pic = playletEntity != null ? playletEntity.getBook_pic() : null;
        ImageView imageView = getBinding().u;
        imageView.getClass();
        x94.g(book_pic, imageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(iE), Integer.valueOf(iE2)), false, false, false, new ImageProcessOptions(Integer.valueOf(iE), null, null, 6, null), 4048);
    }

    public final boolean c() {
        return r87.a(new y87(getContext()).b);
    }

    public final void d(PlayletEntity playletEntity) {
        playletEntity.getClass();
        PlayletEntity playletEntity2 = this.b;
        if (Intrinsics.b(playletEntity2 != null ? playletEntity2.getBook_id() : null, playletEntity.getBook_id())) {
            AppCompatTextView appCompatTextView = getBinding().x;
            String string = "";
            if (!playletEntity.getIsInstanceEntity()) {
                String schedule_text = playletEntity.getSchedule_text();
                string = StringsKt.x0(schedule_text != null ? schedule_text : "").toString();
            }
            appCompatTextView.setText(string);
            CharSequence text = appCompatTextView.getText();
            text.getClass();
            appCompatTextView.setVisibility(text.length() > 0 ? 0 : 8);
        }
    }

    public final void e(String str) {
        BaseEpisodeEntity baseEpisodeEntity;
        PlayletEntity playletEntity = this.b;
        if (playletEntity == null || (baseEpisodeEntity = this.c) == null) {
            return;
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String book_id = playletEntity.getBook_id();
        String chapter_id = baseEpisodeEntity.getChapter_id();
        int serial_number = baseEpisodeEntity.getSerial_number();
        Boolean boolValueOf = str.equals("remind") ? Boolean.valueOf(this.d) : null;
        Boolean boolValueOf2 = str.equals("remind") ? Boolean.valueOf(c()) : null;
        cVar.getClass();
        book_id.getClass();
        chapter_id.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_story_id", book_id);
        yz0.t(linkedHashMap, "_chap_id", chapter_id, serial_number, "_chap_order_id");
        if (str.equals("remind")) {
            if (boolValueOf != null) {
                linkedHashMap.put("is_collected", Integer.valueOf(boolValueOf.booleanValue() ? 1 : 0));
            }
            if (boolValueOf2 != null) {
                linkedHashMap.put("push_auth_status", Integer.valueOf(boolValueOf2.booleanValue() ? 1 : 0));
            }
        }
        cVar.I("m_custom_event", "ongoing_book_end_popup", linkedHashMap);
    }

    public final void f(PlayletEntity playletEntity, EpisodeEntity episodeEntity) {
        playletEntity.getClass();
        episodeEntity.getClass();
        a();
        this.f2252i++;
        this.b = playletEntity;
        this.c = episodeEntity;
        this.d = playletEntity.is_collect() == 1;
        d(playletEntity);
        getBinding().u.setImageResource(R.drawable.icon_poster_default);
        b(this.l);
        g(false);
        setVisibility(0);
        if (this.e) {
            return;
        }
        this.e = true;
        e("show");
    }

    public final void g(boolean z) {
        if (this.f) {
            h();
            return;
        }
        getBinding().q.setBackgroundResource(this.d ? R.drawable.bg_button_secondary_normal_r4 : R.drawable.bg_button_white_fixed_normal_r4);
        ImageView imageView = getBinding().t;
        imageView.setContentDescription(imageView.getContext().getString(this.d ? R.string.description_un_collect : R.string.description_collect));
        boolean z2 = this.d;
        int i2 = R.drawable.icon_collect_none_16;
        if (!z) {
            if (z2) {
                i2 = R.drawable.icon_collect_16;
            }
            imageView.setImageResource(i2);
        } else if (z2) {
            lb0.q(imageView, R.drawable.icon_collect_16);
        } else {
            lb0.s(imageView, R.drawable.icon_collect_none_16);
        }
        AppCompatTextView appCompatTextView = getBinding().v;
        appCompatTextView.setText(this.d ? R.string.catalog_followed : R.string.catalog_add_to_follow);
        appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), this.d ? R.color.texticon_tertiary : R.color.texticon_black_normal));
        getBinding().q.setContentDescription(getBinding().t.getContentDescription());
    }

    @Nullable
    public final Function2<Boolean, Boolean, Unit> getOnReminderDialogStateChanged() {
        return this.onReminderDialogStateChanged;
    }

    public final void h() {
        boolean z = this.d && c();
        LinearLayout linearLayout = getBinding().q;
        linearLayout.getClass();
        int i2 = 8;
        linearLayout.setVisibility(!z ? 0 : 8);
        AppCompatTextView appCompatTextView = getBinding().y;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(!z ? 0 : 8);
        AppCompatTextView appCompatTextView2 = getBinding().w;
        appCompatTextView2.getClass();
        if (z) {
            CharSequence text = getBinding().w.getText();
            text.getClass();
            if (text.length() > 0) {
                i2 = 0;
            }
        }
        appCompatTextView2.setVisibility(i2);
        getBinding().z.setTextColor(pq1.getColor(getContext(), R.color.rs_texticon_default_primary));
        getBinding().y.setTextColor(pq1.getColor(getContext(), R.color.rs_texticon_default_tertiary));
        getBinding().x.setTextColor(pq1.getColor(getContext(), R.color.rs_texticon_default_primary));
        getBinding().x.setMaxLines(z ? 2 : 1);
        getBinding().q.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_emphasis_corner16);
        getBinding().t.setImageResource(R.drawable.ic_serial_reminder_16);
        getBinding().t.setContentDescription(null);
        getBinding().v.setText(R.string.serial_reminder_reserve_button);
        getBinding().v.setTextColor(pq1.getColor(getContext(), R.color.rs_texticon_inverse_default));
        getBinding().q.setContentDescription(getContext().getString(R.string.serial_reminder_reserve_button));
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.f(getBinding().r);
        dVar.e(R.id.tv_subtitle, 4);
        dVar.e(R.id.tv_schedule, 3);
        dVar.e(R.id.tv_schedule, 4);
        boolean z2 = !z;
        dVar.k(R.id.tv_subtitle).e.n0 = z2;
        dVar.k(R.id.tv_schedule).e.n0 = z2;
        if (z) {
            dVar.k(R.id.tv_subtitle).e.X = 0;
            dVar.h(R.id.tv_schedule, 3, R.id.tv_title, 4, goa.e(2.0f));
        } else {
            dVar.h(R.id.tv_subtitle, 3, R.id.tv_title, 4, goa.e(2.0f));
            dVar.h(R.id.tv_schedule, 4, R.id.btn_follow, 3, goa.e(8.0f));
            dVar.k(R.id.tv_subtitle).e.X = 0;
        }
        dVar.b(getBinding().r);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f2252i++;
        a();
        if (this.e) {
            this.e = false;
            e("close");
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        Window window;
        view.getClass();
        super.onVisibilityChanged(view, i2);
        Context context = getContext();
        View decorView = null;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && (window = appCompatActivity.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        if ((view == decorView && getVisibility() == 0) || i2 == 0) {
            return;
        }
        this.f2252i++;
        a();
        if (this.e) {
            this.e = false;
            e("close");
        }
    }

    public final void setOnReminderDialogStateChanged(@Nullable Function2<? super Boolean, ? super Boolean, Unit> function2) {
        this.onReminderDialogStateChanged = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SerialBeforeCompleteView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SerialBeforeCompleteView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SerialBeforeCompleteView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
