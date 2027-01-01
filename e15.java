package defpackage;

import android.content.Context;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.crazymaple.reelshort.novel.unlock.NovelWatchAdDialog;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.internal.CheckableImageButton;
import com.mbridge.msdk.config.component.style.StyleCpt;
import com.mbridge.msdk.config.dynamic.baseview.cusview.MoreOfferContainerView;
import com.mbridge.msdk.config.dynamic.baseview.cusview.SoundImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.profile.message.MessageCenterActivity;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.vungle.ads.NativeAd;
import io.bidmachine.media3.ui.PlayerControlView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e15 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e15(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CheckBox checkBox;
        CheckBox checkBox2;
        CheckBox checkBox3;
        CheckBox checkBox4;
        CheckBox checkBox5;
        CheckBox checkBox6;
        ImageView imageView;
        CheckBox checkBox7;
        CheckBox checkBox8;
        CheckBox checkBox9;
        CheckBox checkBox10;
        CheckBox checkBox11;
        CheckBox checkBox12;
        ImageView imageView2;
        CheckBox checkBox13;
        CheckBox checkBox14;
        CheckBox checkBox15;
        CheckBox checkBox16;
        CheckBox checkBox17;
        CheckBox checkBox18;
        ImageView imageView3;
        CheckBox checkBox19;
        CheckBox checkBox20;
        CheckBox checkBox21;
        CheckBox checkBox22;
        CheckBox checkBox23;
        CheckBox checkBox24;
        ImageView imageView4;
        CheckBox checkBox25;
        CheckBox checkBox26;
        CheckBox checkBox27;
        CheckBox checkBox28;
        CheckBox checkBox29;
        CheckBox checkBox30;
        ImageView imageView5;
        int i2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i4 = InteractNewPlayerPanelView.k;
                Context context = ((InteractNewPlayerPanelView) obj).getContext();
                InteractPlayerActivity interactPlayerActivity = context instanceof InteractPlayerActivity ? (InteractPlayerActivity) context : null;
                if (interactPlayerActivity != null) {
                    interactPlayerActivity.M();
                }
                break;
            case 1:
                InteractNewWatchAdDialog interactNewWatchAdDialog = (InteractNewWatchAdDialog) obj;
                interactNewWatchAdDialog.H("close");
                interactNewWatchAdDialog.dismiss();
                break;
            case 2:
                Function0 function0 = ((LoadFailView) obj).onclickAction;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 3:
                LotteryFloatingView lotteryFloatingView = (LotteryFloatingView) obj;
                if (!lotteryFloatingView.M) {
                    lotteryFloatingView.E.invoke();
                    lotteryFloatingView.r("native_close");
                }
                break;
            case 4:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) obj;
                materialDatePicker.A.setEnabled(materialDatePicker.j().isSelectionComplete());
                materialDatePicker.y.toggle();
                i3 = materialDatePicker.n != 1 ? 1 : 0;
                materialDatePicker.n = i3;
                CheckableImageButton checkableImageButton = materialDatePicker.y;
                materialDatePicker.y.setContentDescription(i3 == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
                materialDatePicker.m();
                break;
            case 5:
                ((MaxNativeAd) obj).performClick();
                break;
            case 6:
                int i5 = MessageCenterActivity.F;
                ((MessageCenterActivity) obj).finish();
                break;
            case 7:
                ((MoreOfferContainerView) obj).b(view);
                break;
            case 8:
                FragmentActivity activity = ((MyListFragment) obj).getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            case 9:
                int i6 = MyPropsManageActivity.E;
                ((MyPropsManageActivity) obj).finish();
                break;
            case 10:
                NativeAd.a((NativeAd) obj, view);
                break;
            case 11:
                FragmentActivity activity2 = ((NewMyListFragment) obj).getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                break;
            case 12:
                int i7 = NewPlayerPanelView.z;
                Context context2 = ((NewPlayerPanelView) obj).getContext();
                EpisodePlayerActivity episodePlayerActivity = context2 instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) context2 : null;
                if (episodePlayerActivity != null) {
                    episodePlayerActivity.M();
                }
                break;
            case 13:
                NewWatchAdDialog newWatchAdDialog = (NewWatchAdDialog) obj;
                newWatchAdDialog.H("close");
                newWatchAdDialog.dismiss();
                break;
            case 14:
                NovelWatchAdDialog novelWatchAdDialog = (NovelWatchAdDialog) obj;
                novelWatchAdDialog.H("close");
                novelWatchAdDialog.dismiss();
                break;
            case 15:
                tl7 tl7Var = (tl7) obj;
                EditText editText = tl7Var.f;
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    EditText editText2 = tl7Var.f;
                    if (editText2 != null && (editText2.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        i3 = 1;
                    }
                    EditText editText3 = tl7Var.f;
                    if (i3 != 0) {
                        editText3.setTransformationMethod(null);
                    } else {
                        editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        tl7Var.f.setSelection(selectionEnd);
                    }
                    tl7Var.p();
                    break;
                }
                break;
            case 16:
                ((PlayerAudioDialog) obj).y("off");
                break;
            case 17:
                PlayerControlView playerControlView = (PlayerControlView) obj;
                playerControlView.k(!playerControlView.k0);
                break;
            case 18:
                PlayerControlView playerControlView2 = ((rw7) obj).m;
                uu7 uu7Var = playerControlView2.j0;
                if (uu7Var != null && ((rf3) uu7Var).s(29)) {
                    pb2 pb2VarR = ((rf3) playerControlView2.j0).r();
                    uu7 uu7Var2 = playerControlView2.j0;
                    pb2VarR.getClass();
                    nb2 nb2Var = new nb2(pb2VarR);
                    nb2Var.a(1);
                    nb2Var.d(1);
                    ((rf3) uu7Var2).L(new pb2(nb2Var));
                    playerControlView2.f.j[1] = playerControlView2.getResources().getString(R.string.exo_track_selection_auto);
                    playerControlView2.k.dismiss();
                    break;
                }
                break;
            case 19:
                zw7 zw7Var = (zw7) obj;
                PlayerControlView playerControlView3 = zw7Var.f;
                int bindingAdapterPosition = zw7Var.getBindingAdapterPosition();
                View view2 = playerControlView3.z;
                if (bindingAdapterPosition == 0) {
                    ww7 ww7Var = playerControlView3.g;
                    view2.getClass();
                    playerControlView3.d(ww7Var, view2);
                } else if (bindingAdapterPosition != 1) {
                    playerControlView3.k.dismiss();
                } else {
                    rw7 rw7Var = playerControlView3.f3217i;
                    view2.getClass();
                    playerControlView3.d(rw7Var, view2);
                }
                break;
            case 20:
                PlayerControlView playerControlView4 = ((rw7) obj).m;
                uu7 uu7Var3 = playerControlView4.j0;
                if (uu7Var3 != null && ((rf3) uu7Var3).s(29)) {
                    pb2 pb2VarR2 = ((rf3) playerControlView4.j0).r();
                    uu7 uu7Var4 = playerControlView4.j0;
                    pb2VarR2.getClass();
                    nb2 nb2Var2 = new nb2(pb2VarR2);
                    nb2Var2.a(3);
                    nb2Var2.r = -3;
                    nb2Var2.c(new String[0]);
                    nb2Var2.q = false;
                    ((rf3) uu7Var4).L(new pb2(nb2Var2));
                    playerControlView4.k.dismiss();
                    break;
                }
                break;
            case 21:
                nx7 nx7Var = (nx7) obj;
                nx7Var.i();
                if (view.getId() == R.id.exo_overflow_show) {
                    nx7Var.q.start();
                } else if (view.getId() == R.id.exo_overflow_hide) {
                    nx7Var.r.start();
                }
                break;
            case 22:
                t4b t4bVar = ((ej) obj).x;
                if (t4bVar != null) {
                    t4bVar.onClick();
                }
                break;
            case 23:
                ((PlayerSubtitleDialog) obj).z("off");
                break;
            case 24:
                ((s88) obj).g.invoke();
                break;
            case 25:
                ((e98) obj).f2667i.invoke();
                break;
            case 26:
                ReactViewManager.setFocusable$lambda$2((ReactViewGroup) obj, view);
                break;
            case 27:
                ScoringDialog scoringDialog = (ScoringDialog) obj;
                int id = view.getId();
                km2 km2Var = (km2) scoringDialog.c;
                if (km2Var != null && (checkBox25 = km2Var.x) != null && id == checkBox25.getId()) {
                    km2 km2Var2 = (km2) scoringDialog.c;
                    if (km2Var2 != null && (imageView5 = km2Var2.v) != null) {
                        imageView5.setImageResource(R.drawable.scoring_dialog_emoji_cry);
                    }
                    km2 km2Var3 = (km2) scoringDialog.c;
                    if (km2Var3 != null && (checkBox30 = km2Var3.x) != null) {
                        checkBox30.setChecked(true);
                    }
                    km2 km2Var4 = (km2) scoringDialog.c;
                    if (km2Var4 != null && (checkBox29 = km2Var4.y) != null) {
                        checkBox29.setChecked(false);
                    }
                    km2 km2Var5 = (km2) scoringDialog.c;
                    if (km2Var5 != null && (checkBox28 = km2Var5.z) != null) {
                        checkBox28.setChecked(false);
                    }
                    km2 km2Var6 = (km2) scoringDialog.c;
                    if (km2Var6 != null && (checkBox27 = km2Var6.A) != null) {
                        checkBox27.setChecked(false);
                    }
                    km2 km2Var7 = (km2) scoringDialog.c;
                    if (km2Var7 != null && (checkBox26 = km2Var7.B) != null) {
                        checkBox26.setChecked(false);
                    }
                    scoringDialog.C();
                    break;
                } else {
                    km2 km2Var8 = (km2) scoringDialog.c;
                    if (km2Var8 != null && (checkBox19 = km2Var8.y) != null && id == checkBox19.getId()) {
                        km2 km2Var9 = (km2) scoringDialog.c;
                        if (km2Var9 != null && (imageView4 = km2Var9.v) != null) {
                            imageView4.setImageResource(R.drawable.scoring_dialog_emoji_cry);
                        }
                        km2 km2Var10 = (km2) scoringDialog.c;
                        if (km2Var10 != null && (checkBox24 = km2Var10.x) != null) {
                            checkBox24.setChecked(true);
                        }
                        km2 km2Var11 = (km2) scoringDialog.c;
                        if (km2Var11 != null && (checkBox23 = km2Var11.y) != null) {
                            checkBox23.setChecked(true);
                        }
                        km2 km2Var12 = (km2) scoringDialog.c;
                        if (km2Var12 != null && (checkBox22 = km2Var12.z) != null) {
                            checkBox22.setChecked(false);
                        }
                        km2 km2Var13 = (km2) scoringDialog.c;
                        if (km2Var13 != null && (checkBox21 = km2Var13.A) != null) {
                            checkBox21.setChecked(false);
                        }
                        km2 km2Var14 = (km2) scoringDialog.c;
                        if (km2Var14 != null && (checkBox20 = km2Var14.B) != null) {
                            checkBox20.setChecked(false);
                        }
                        scoringDialog.C();
                        break;
                    } else {
                        km2 km2Var15 = (km2) scoringDialog.c;
                        if (km2Var15 != null && (checkBox13 = km2Var15.z) != null && id == checkBox13.getId()) {
                            km2 km2Var16 = (km2) scoringDialog.c;
                            if (km2Var16 != null && (imageView3 = km2Var16.v) != null) {
                                imageView3.setImageResource(R.drawable.scoring_dialog_emoji_cry);
                            }
                            km2 km2Var17 = (km2) scoringDialog.c;
                            if (km2Var17 != null && (checkBox18 = km2Var17.x) != null) {
                                checkBox18.setChecked(true);
                            }
                            km2 km2Var18 = (km2) scoringDialog.c;
                            if (km2Var18 != null && (checkBox17 = km2Var18.y) != null) {
                                checkBox17.setChecked(true);
                            }
                            km2 km2Var19 = (km2) scoringDialog.c;
                            if (km2Var19 != null && (checkBox16 = km2Var19.z) != null) {
                                checkBox16.setChecked(true);
                            }
                            km2 km2Var20 = (km2) scoringDialog.c;
                            if (km2Var20 != null && (checkBox15 = km2Var20.A) != null) {
                                checkBox15.setChecked(false);
                            }
                            km2 km2Var21 = (km2) scoringDialog.c;
                            if (km2Var21 != null && (checkBox14 = km2Var21.B) != null) {
                                checkBox14.setChecked(false);
                            }
                            scoringDialog.C();
                            break;
                        } else {
                            km2 km2Var22 = (km2) scoringDialog.c;
                            if (km2Var22 != null && (checkBox7 = km2Var22.A) != null && id == checkBox7.getId()) {
                                km2 km2Var23 = (km2) scoringDialog.c;
                                if (km2Var23 != null && (imageView2 = km2Var23.v) != null) {
                                    imageView2.setImageResource(R.drawable.scoring_dialog_emoji_thank);
                                }
                                km2 km2Var24 = (km2) scoringDialog.c;
                                if (km2Var24 != null && (checkBox12 = km2Var24.x) != null) {
                                    checkBox12.setChecked(true);
                                }
                                km2 km2Var25 = (km2) scoringDialog.c;
                                if (km2Var25 != null && (checkBox11 = km2Var25.y) != null) {
                                    checkBox11.setChecked(true);
                                }
                                km2 km2Var26 = (km2) scoringDialog.c;
                                if (km2Var26 != null && (checkBox10 = km2Var26.z) != null) {
                                    checkBox10.setChecked(true);
                                }
                                km2 km2Var27 = (km2) scoringDialog.c;
                                if (km2Var27 != null && (checkBox9 = km2Var27.A) != null) {
                                    checkBox9.setChecked(true);
                                }
                                km2 km2Var28 = (km2) scoringDialog.c;
                                if (km2Var28 != null && (checkBox8 = km2Var28.B) != null) {
                                    checkBox8.setChecked(false);
                                }
                                scoringDialog.C();
                                break;
                            } else {
                                km2 km2Var29 = (km2) scoringDialog.c;
                                if (km2Var29 != null && (checkBox = km2Var29.B) != null && id == checkBox.getId()) {
                                    km2 km2Var30 = (km2) scoringDialog.c;
                                    if (km2Var30 != null && (imageView = km2Var30.v) != null) {
                                        imageView.setImageResource(R.drawable.scoring_dialog_emoji_like);
                                    }
                                    km2 km2Var31 = (km2) scoringDialog.c;
                                    if (km2Var31 != null && (checkBox6 = km2Var31.x) != null) {
                                        checkBox6.setChecked(true);
                                    }
                                    km2 km2Var32 = (km2) scoringDialog.c;
                                    if (km2Var32 != null && (checkBox5 = km2Var32.y) != null) {
                                        checkBox5.setChecked(true);
                                    }
                                    km2 km2Var33 = (km2) scoringDialog.c;
                                    if (km2Var33 != null && (checkBox4 = km2Var33.z) != null) {
                                        checkBox4.setChecked(true);
                                    }
                                    km2 km2Var34 = (km2) scoringDialog.c;
                                    if (km2Var34 != null && (checkBox3 = km2Var34.A) != null) {
                                        checkBox3.setChecked(true);
                                    }
                                    km2 km2Var35 = (km2) scoringDialog.c;
                                    if (km2Var35 != null && (checkBox2 = km2Var35.B) != null) {
                                        checkBox2.setChecked(true);
                                    }
                                    scoringDialog.C();
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 28:
                ((SoundImageView) obj).a(view);
                break;
            default:
                ((StyleCpt) obj).d(view);
                break;
        }
    }
}
