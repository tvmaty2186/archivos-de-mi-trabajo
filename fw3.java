package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fw3 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fw3(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        tf5 tf5VarV;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                wt7 wt7Var = (wt7) obj;
                ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) obj2;
                if (wt7Var instanceof tt7) {
                    ObservableArrayList observableArrayList = ((d) forYouNewBookFragment.l()).k;
                    tt7 tt7Var = (tt7) wt7Var;
                    View view = tt7Var.b;
                    int i3 = tt7Var.a;
                    rf0 rf0Var = (rf0) CollectionsKt.R(i3, observableArrayList);
                    if (rf0Var != null && (rf0Var instanceof pf0)) {
                        if (((pf0) rf0Var).a.getScreen_mode() == 1) {
                            FragmentActivity activity = forYouNewBookFragment.getActivity();
                            if (activity != null) {
                                if (z69.m(activity)) {
                                    d dVar = (d) forYouNewBookFragment.l();
                                    ReelScaleMode reelScaleMode = ReelScaleMode.SCALE_ASPECT_FIT;
                                    reelScaleMode.getClass();
                                    ej ejVar = dVar.q;
                                    if (ejVar != null) {
                                        ejVar.i(reelScaleMode);
                                    }
                                } else {
                                    d dVar2 = (d) forYouNewBookFragment.l();
                                    ReelScaleMode reelScaleMode2 = ReelScaleMode.SCALE_ASPECT_FILL;
                                    reelScaleMode2.getClass();
                                    ej ejVar2 = dVar2.q;
                                    if (ejVar2 != null) {
                                        ejVar2.i(reelScaleMode2);
                                    }
                                }
                            }
                        } else {
                            d dVar3 = (d) forYouNewBookFragment.l();
                            ReelScaleMode reelScaleMode3 = ReelScaleMode.SCALE_ASPECT_FIT;
                            reelScaleMode3.getClass();
                            ej ejVar3 = dVar3.q;
                            if (ejVar3 != null) {
                                ejVar3.i(reelScaleMode3);
                            }
                        }
                    }
                    tf5 tf5VarV2 = ForYouNewBookFragment.v(forYouNewBookFragment, i3);
                    if (tf5VarV2 != null) {
                        LottieAnimationView lottieAnimationView = tf5VarV2.A;
                        ProgressBar progressBar = tf5VarV2.B;
                        rf0 rf0Var2 = (rf0) CollectionsKt.R(i3, ((d) forYouNewBookFragment.l()).k);
                        if (rf0Var2 != null && (rf0Var2 instanceof pf0)) {
                            progressBar.setMax(((int) ((pf0) rf0Var2).a.getDuration()) * 1000);
                            progressBar.setProgress(0);
                        }
                        lottieAnimationView.getClass();
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.i();
                        progressBar.getClass();
                        progressBar.setVisibility(8);
                        ImageView imageView = tf5VarV2.x;
                        imageView.getClass();
                        imageView.setVisibility(8);
                        ViewParent parent = view.getParent();
                        if (parent != null && (parent instanceof ViewGroup)) {
                            ((ViewGroup) parent).removeView(view);
                        }
                        tf5VarV2.u.addView(view, 0, new FrameLayout.LayoutParams(-1, -1, 17));
                    }
                } else if (wt7Var instanceof qt7) {
                    qt7 qt7Var = (qt7) wt7Var;
                    tf5 tf5VarV3 = ForYouNewBookFragment.v(forYouNewBookFragment, qt7Var.a);
                    if (tf5VarV3 != null) {
                        tf5VarV3.B.setProgress(qt7Var.b);
                    }
                    try {
                        ((d) forYouNewBookFragment.l()).x.d(wt7Var);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                } else if (wt7Var instanceof vt7) {
                    tf5 tf5VarV4 = ForYouNewBookFragment.v(forYouNewBookFragment, ((vt7) wt7Var).a);
                    if (tf5VarV4 != null) {
                        LottieAnimationView lottieAnimationView2 = tf5VarV4.A;
                        lottieAnimationView2.getClass();
                        lottieAnimationView2.setVisibility(8);
                        lottieAnimationView2.d();
                        ImageView imageView2 = tf5VarV4.v;
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                    }
                } else if (!(wt7Var instanceof mt7) && !(wt7Var instanceof pt7) && !(wt7Var instanceof nt7)) {
                    if (wt7Var instanceof ot7) {
                        tf5 tf5VarV5 = ForYouNewBookFragment.v(forYouNewBookFragment, ((ot7) wt7Var).a);
                        if (tf5VarV5 != null) {
                            ImageView imageView3 = tf5VarV5.x;
                            imageView3.getClass();
                            imageView3.setVisibility(0);
                            ProgressBar progressBar2 = tf5VarV5.B;
                            progressBar2.getClass();
                            progressBar2.setVisibility(0);
                        }
                    } else if (wt7Var instanceof rt7) {
                        tf5 tf5VarV6 = ForYouNewBookFragment.v(forYouNewBookFragment, ((rt7) wt7Var).a);
                        if (tf5VarV6 != null) {
                            ImageView imageView4 = tf5VarV6.x;
                            imageView4.getClass();
                            imageView4.setVisibility(8);
                            ProgressBar progressBar3 = tf5VarV6.B;
                            progressBar3.getClass();
                            progressBar3.setVisibility(8);
                        }
                    } else if (wt7Var instanceof ut7) {
                        ut7 ut7Var = (ut7) wt7Var;
                        if (ut7Var.b && (tf5VarV = ForYouNewBookFragment.v(forYouNewBookFragment, ut7Var.a)) != null) {
                            LottieAnimationView lottieAnimationView3 = tf5VarV.A;
                            lottieAnimationView3.getClass();
                            lottieAnimationView3.setVisibility(0);
                            lottieAnimationView3.i();
                            ProgressBar progressBar4 = tf5VarV.B;
                            progressBar4.getClass();
                            progressBar4.setVisibility(8);
                        }
                    } else if (wt7Var instanceof lt7) {
                        tf5 tf5VarV7 = ForYouNewBookFragment.v(forYouNewBookFragment, ((lt7) wt7Var).a);
                        if (tf5VarV7 != null) {
                            LottieAnimationView lottieAnimationView4 = tf5VarV7.A;
                            lottieAnimationView4.getClass();
                            lottieAnimationView4.setVisibility(8);
                            lottieAnimationView4.d();
                        }
                    } else {
                        if (!(wt7Var instanceof st7)) {
                            l2c.g();
                            return null;
                        }
                        st7 st7Var = (st7) wt7Var;
                        tf5 tf5VarV8 = ForYouNewBookFragment.v(forYouNewBookFragment, st7Var.a);
                        if (tf5VarV8 != null) {
                            LottieAnimationView lottieAnimationView5 = tf5VarV8.A;
                            if (st7Var.b == 3) {
                                lottieAnimationView5.getClass();
                                lottieAnimationView5.setVisibility(8);
                                lottieAnimationView5.d();
                            }
                        }
                    }
                }
                return Unit.a;
            default:
                ((de7) obj2).e((evb) this.c, (uo1) obj);
                return Unit.a;
        }
    }
}
