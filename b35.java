package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.b35;
import defpackage.i2b;
import defpackage.y25;
import defpackage.yn4;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b35 extends yt5 {
    public final Context j;
    public final a k;
    public final int l;
    public final jv7 m;
    public final jv7 n;
    public final jv7 o;
    public final jv7 p;
    public final jv7 q;
    public final kv7 r;
    public final jv7 s;
    public final GestureDetector t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(Context context, a aVar, int i2, jv7 jv7Var, jv7 jv7Var2, jv7 jv7Var3, jv7 jv7Var4, jv7 jv7Var5, kv7 kv7Var, jv7 jv7Var6) {
        super(new tf1(2));
        aVar.getClass();
        this.j = context;
        this.k = aVar;
        this.l = i2;
        this.m = jv7Var;
        this.n = jv7Var2;
        this.o = jv7Var3;
        this.p = jv7Var4;
        this.q = jv7Var5;
        this.r = kv7Var;
        this.s = jv7Var6;
        this.t = new GestureDetector(context, new z25(this, 0));
    }

    public final void c(y25 y25Var, boolean z, BaseEpisodeEntity baseEpisodeEntity) {
        if (z) {
            TextView textView = y25Var.c.r.C;
            textView.getClass();
            w34.r(textView);
            TextView textView2 = y25Var.c.r.C;
            InteractPlayletEntity interactPlayletEntity = this.k.r;
            textView2.setText(String.valueOf(mq5.r(interactPlayletEntity != null ? interactPlayletEntity.getCollect_count() : 0L)));
        } else {
            TextView textView3 = y25Var.c.r.G;
            textView3.getClass();
            w34.r(textView3);
            y25Var.c.r.G.setText(String.valueOf(mq5.r(baseEpisodeEntity.getLike_count())));
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(y25Var.c.d.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new v25(y25Var, z, this, baseEpisodeEntity), 2));
        dz7 dz7Var = y25Var.c;
        if (z) {
            dz7Var.r.r.startAnimation(animationLoadAnimation);
        } else {
            dz7Var.r.t.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final y25 y25Var, int i2) {
        y25Var.getClass();
        dz7 dz7Var = y25Var.c;
        StringBuilder sb = new StringBuilder("changeLayout onBindViewHolder viewStrategy = ");
        int i3 = this.l;
        sb.append(i3);
        sb.append(",position = ");
        sb.append(i2);
        rv.S("PlayCommon", sb.toString());
        final int i4 = 1;
        if (i3 == 1) {
            ImageView.ScaleType scaleType = dz7Var.w.getScaleType();
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
            if (scaleType != scaleType2) {
                dz7Var.w.setScaleType(scaleType2);
            }
        }
        BaseEpisodeEntity baseEpisodeEntity = (BaseEpisodeEntity) a(i2);
        dz7Var.d.setTag(Integer.valueOf(i2));
        y25Var.e(baseEpisodeEntity.getVideo_pic());
        if (baseEpisodeEntity.getStartPlayDuration() > 0) {
            dz7Var.w.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = dz7Var.v;
        LoadFailView loadFailView = dz7Var.C;
        qw4 qw4Var = dz7Var.r;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        a aVar = this.k;
        y25Var.c(aVar);
        y25Var.a(aVar, baseEpisodeEntity, null);
        y25Var.d(baseEpisodeEntity);
        y25Var.b(aVar);
        ImageView imageView = qw4Var.u;
        jv7 jv7Var = this.q;
        goa.n(jv7Var, imageView);
        goa.n(jv7Var, qw4Var.H);
        final int i5 = 0;
        goa.n(new u25(this, i5), qw4Var.K);
        goa.n(new u25(this, i4), qw4Var.D);
        goa.n(this.s, dz7Var.y);
        Function0 function0 = new Function0() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.adapter.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BaseEpisodeEntity baseEpisodeEntity2;
                b35 b35Var = this.a;
                ((InteractPlayerControlView) ((yn4) b35Var.p.invoke())).d();
                y25 y25Var2 = y25Var;
                try {
                    baseEpisodeEntity2 = (BaseEpisodeEntity) b35Var.a(y25Var2.getBindingAdapterPosition());
                } catch (Exception unused) {
                    baseEpisodeEntity2 = null;
                }
                if (baseEpisodeEntity2 != null) {
                    boolean z = baseEpisodeEntity2.getIs_like() == 0;
                    if (z) {
                        baseEpisodeEntity2.set_like(1);
                        baseEpisodeEntity2.setLike_count(baseEpisodeEntity2.getLike_count() + 1);
                        i2b.b();
                    } else {
                        baseEpisodeEntity2.set_like(0);
                        baseEpisodeEntity2.setLike_count(baseEpisodeEntity2.getLike_count() - 1);
                    }
                    b35Var.c(y25Var2, false, baseEpisodeEntity2);
                    Lazy lazy = c.a;
                    c.c(null, z ? "api/video/chapter/like" : "api/video/chapter/unlike", new InteractVideoAdapter$clickLike$1(z, baseEpisodeEntity2, y25Var2, null), new InteractVideoAdapter$clickLike$2(z, baseEpisodeEntity2, b35Var, null));
                }
                return Unit.a;
            }
        };
        goa.n(function0, qw4Var.t);
        goa.n(function0, qw4Var.G);
        Function0 function1 = new Function0(this) { // from class: w25
            public final /* synthetic */ b35 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v0 */
            /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r9v2 */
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
                BaseEpisodeEntity baseEpisodeEntity2;
                int i6 = i5;
                y25 y25Var2 = y25Var;
                b35 b35Var = this.b;
                switch (i6) {
                    case 0:
                        ((InteractPlayerControlView) ((yn4) b35Var.p.invoke())).d();
                        int bindingAdapterPosition = y25Var2.getBindingAdapterPosition();
                        a aVar2 = b35Var.k;
                        try {
                            baseEpisodeEntity2 = (BaseEpisodeEntity) b35Var.a(bindingAdapterPosition);
                        } catch (Exception unused) {
                            baseEpisodeEntity2 = 0;
                        }
                        if (baseEpisodeEntity2 != 0) {
                            InteractPlayletEntity interactPlayletEntity = aVar2.r;
                            ?? r9 = (interactPlayletEntity == null || interactPlayletEntity.is_collect() != 0) ? 0 : 1;
                            if (baseEpisodeEntity2.getIs_collect() != r9) {
                                baseEpisodeEntity2.set_collect(r9);
                                int collect_count = baseEpisodeEntity2.getCollect_count() + (r9 != 0 ? 1 : -1);
                                if (collect_count < 0) {
                                    collect_count = 0;
                                }
                                baseEpisodeEntity2.setCollect_count(collect_count);
                            }
                            InteractPlayletEntity interactPlayletEntity2 = aVar2.r;
                            if (interactPlayletEntity2 != 0 && interactPlayletEntity2.is_collect() != r9) {
                                interactPlayletEntity2.set_collect(r9);
                                int collect_count2 = interactPlayletEntity2.getCollect_count() + (r9 != 0 ? 1 : -1);
                                if (collect_count2 < 0) {
                                    collect_count2 = 0;
                                }
                                interactPlayletEntity2.setCollect_count(collect_count2);
                            }
                            if (r9 != 0) {
                                i2b.b();
                            }
                            b35Var.c(y25Var2, true, baseEpisodeEntity2);
                            CollectBookEntity collectBookEntity = new CollectBookEntity();
                            CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                            String book_id = baseEpisodeEntity2.getBook_id();
                            Lazy lazy = qy9.a;
                            if (book_id == null) {
                                book_id = "";
                            }
                            collectBookEntity.setKey(companion.getKey(book_id));
                            collectBookEntity.setBookId(baseEpisodeEntity2.getBook_id());
                            collectBookEntity.setBookType(baseEpisodeEntity2.getBook_type());
                            collectBookEntity.setTBookId(baseEpisodeEntity2.getT_book_id());
                            collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                            InteractPlayletEntity interactPlayletEntity3 = aVar2.r;
                            collectBookEntity.setBookTitle(interactPlayletEntity3 != null ? interactPlayletEntity3.getBook_title() : null);
                            InteractPlayletEntity interactPlayletEntity4 = aVar2.r;
                            collectBookEntity.setBookPic(interactPlayletEntity4 != null ? interactPlayletEntity4.getBook_pic() : null);
                            collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                            collectBookEntity.setIsSyncNetwork(false);
                            String chapter_id = baseEpisodeEntity2.getChapter_id();
                            int serial_number = baseEpisodeEntity2.getSerial_number();
                            Context context = y25Var2.c.d.getContext();
                            context.getClass();
                            net.a.b(collectBookEntity, r9, chapter_id, serial_number, "chap_play_scene", "player", (AppCompatActivity) context, 0, baseEpisodeEntity2.getVideo_type(), "player_tool", aVar2.w, aVar2.W, 640);
                        }
                        break;
                    default:
                        b35Var.k.H(y25Var2.getBindingAdapterPosition(), true);
                        break;
                }
                return Unit.a;
            }
        };
        goa.n(function1, qw4Var.r);
        goa.n(function1, qw4Var.C);
        dz7Var.K.setOnSeekBarChangeListener(new a35(i5, this, y25Var));
        loadFailView.setDark(true);
        loadFailView.f();
        loadFailView.setOnClickRefresh(new Function0(this) { // from class: w25
            public final /* synthetic */ b35 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v0 */
            /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r9v2 */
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
                BaseEpisodeEntity baseEpisodeEntity2;
                int i6 = i4;
                y25 y25Var2 = y25Var;
                b35 b35Var = this.b;
                switch (i6) {
                    case 0:
                        ((InteractPlayerControlView) ((yn4) b35Var.p.invoke())).d();
                        int bindingAdapterPosition = y25Var2.getBindingAdapterPosition();
                        a aVar2 = b35Var.k;
                        try {
                            baseEpisodeEntity2 = (BaseEpisodeEntity) b35Var.a(bindingAdapterPosition);
                        } catch (Exception unused) {
                            baseEpisodeEntity2 = 0;
                        }
                        if (baseEpisodeEntity2 != 0) {
                            InteractPlayletEntity interactPlayletEntity = aVar2.r;
                            ?? r9 = (interactPlayletEntity == null || interactPlayletEntity.is_collect() != 0) ? 0 : 1;
                            if (baseEpisodeEntity2.getIs_collect() != r9) {
                                baseEpisodeEntity2.set_collect(r9);
                                int collect_count = baseEpisodeEntity2.getCollect_count() + (r9 != 0 ? 1 : -1);
                                if (collect_count < 0) {
                                    collect_count = 0;
                                }
                                baseEpisodeEntity2.setCollect_count(collect_count);
                            }
                            InteractPlayletEntity interactPlayletEntity2 = aVar2.r;
                            if (interactPlayletEntity2 != 0 && interactPlayletEntity2.is_collect() != r9) {
                                interactPlayletEntity2.set_collect(r9);
                                int collect_count2 = interactPlayletEntity2.getCollect_count() + (r9 != 0 ? 1 : -1);
                                if (collect_count2 < 0) {
                                    collect_count2 = 0;
                                }
                                interactPlayletEntity2.setCollect_count(collect_count2);
                            }
                            if (r9 != 0) {
                                i2b.b();
                            }
                            b35Var.c(y25Var2, true, baseEpisodeEntity2);
                            CollectBookEntity collectBookEntity = new CollectBookEntity();
                            CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                            String book_id = baseEpisodeEntity2.getBook_id();
                            Lazy lazy = qy9.a;
                            if (book_id == null) {
                                book_id = "";
                            }
                            collectBookEntity.setKey(companion.getKey(book_id));
                            collectBookEntity.setBookId(baseEpisodeEntity2.getBook_id());
                            collectBookEntity.setBookType(baseEpisodeEntity2.getBook_type());
                            collectBookEntity.setTBookId(baseEpisodeEntity2.getT_book_id());
                            collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                            InteractPlayletEntity interactPlayletEntity3 = aVar2.r;
                            collectBookEntity.setBookTitle(interactPlayletEntity3 != null ? interactPlayletEntity3.getBook_title() : null);
                            InteractPlayletEntity interactPlayletEntity4 = aVar2.r;
                            collectBookEntity.setBookPic(interactPlayletEntity4 != null ? interactPlayletEntity4.getBook_pic() : null);
                            collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                            collectBookEntity.setIsSyncNetwork(false);
                            String chapter_id = baseEpisodeEntity2.getChapter_id();
                            int serial_number = baseEpisodeEntity2.getSerial_number();
                            Context context = y25Var2.c.d.getContext();
                            context.getClass();
                            net.a.b(collectBookEntity, r9, chapter_id, serial_number, "chap_play_scene", "player", (AppCompatActivity) context, 0, baseEpisodeEntity2.getVideo_type(), "player_tool", aVar2.w, aVar2.W, 640);
                        }
                        break;
                    default:
                        b35Var.k.H(y25Var2.getBindingAdapterPosition(), true);
                        break;
                }
                return Unit.a;
            }
        });
        ImageView imageView2 = dz7Var.w;
        imageView2.getClass();
        jr0.L(new u25(this, 2), imageView2);
        loadFailView.setOnclickAction(new u25(this, 3));
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2, List list) {
        y25 y25Var = (y25) c0Var;
        y25Var.getClass();
        list.getClass();
        if (ji1.s(list)) {
            onBindViewHolder(y25Var, i2);
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        dz7 dz7Var = (dz7) z02.c(LayoutInflater.from(this.j), R.layout.player_video_item2, viewGroup, false);
        int i3 = 4;
        dz7Var.d.setOnTouchListener(new tm(this, i3));
        View view = dz7Var.D.d;
        view.getClass();
        view.setVisibility(8);
        y25 y25Var = new y25(dz7Var);
        dz7 dz7Var2 = y25Var.c;
        TextView textView = dz7Var2.r.M;
        textView.getClass();
        textView.setVisibility(8);
        goa.n(new u25(this, i3), dz7Var2.r.v);
        if (this.l == 1) {
            ImageView.ScaleType scaleType = dz7Var2.w.getScaleType();
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
            if (scaleType != scaleType2) {
                dz7Var2.w.setScaleType(scaleType2);
            }
        }
        return y25Var;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        y25 y25Var = (y25) c0Var;
        y25Var.getClass();
        super.onViewRecycled(y25Var);
        dz7 dz7Var = y25Var.c;
        dz7Var.v.d();
        qw4 qw4Var = dz7Var.r;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = qw4Var.t.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = qw4Var.r.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
    }
}
