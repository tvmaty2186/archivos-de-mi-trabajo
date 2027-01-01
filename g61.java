package defpackage;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.google.android.material.chip.Chip;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g61 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g61(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        MyListEditView myListEditView;
        d viewModel;
        RecyclerView recyclerView;
        q adapter;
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
        ImageView imageView4;
        CheckBox checkBox20;
        CheckBox checkBox21;
        CheckBox checkBox22;
        CheckBox checkBox23;
        CheckBox checkBox24;
        CheckBox checkBox25;
        CheckBox checkBox26;
        CheckBox checkBox27;
        CheckBox checkBox28;
        CheckBox checkBox29;
        CheckBox checkBox30;
        ImageView imageView5;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Chip chip = (Chip) obj;
                a96 a96Var = chip.j;
                if (a96Var != null) {
                    a61 a61Var = (a61) ((ab6) a96Var).b;
                    if (!z ? a61Var.e(chip, a61Var.e) : a61Var.a(chip)) {
                        a61Var.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f1022i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
                break;
            case 1:
                compoundButton.getClass();
                c cVar = ((eh1) obj).e;
                if (!z) {
                    cVar.c0.setValue(new Pair(Boolean.TRUE, 0));
                } else {
                    cVar.c0.setValue(new Pair(Boolean.TRUE, 1));
                }
                break;
            case 2:
                int i3 = DeleteHistoryView.v;
                compoundButton.getClass();
                le2 le2Var = ((DeleteHistoryView) obj).t;
                if (le2Var != null) {
                    HistoryNewFragment historyNewFragment = (HistoryNewFragment) ((ab6) le2Var).b;
                    ((a) historyNewFragment.l()).f2117i.clear();
                    ObservableArrayList observableArrayList = ((a) historyNewFragment.l()).g;
                    int size = observableArrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        T t = observableArrayList.get(i4);
                        i4++;
                        if (t instanceof LibraryBookBean) {
                            ((LibraryBookBean) t).setCheck(z);
                            if (z) {
                                ((a) historyNewFragment.l()).f2117i.add(t);
                            }
                        }
                    }
                    DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                    if (deleteHistoryView != null) {
                        deleteHistoryView.setDeleteCount(((a) historyNewFragment.l()).f2117i.size());
                    }
                    q adapter2 = ((e04) historyNewFragment.k()).r.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemRangeChanged(0, ((a) historyNewFragment.l()).g.size());
                    }
                }
                break;
            case 3:
                int i5 = DeleteLibraryView2.v;
                compoundButton.getClass();
                pe2 pe2Var = ((DeleteLibraryView2) obj).t;
                if (pe2Var != null && (viewModel = (myListEditView = (MyListEditView) ((du4) pe2Var).a).getViewModel()) != null) {
                    ObservableArrayList observableArrayList2 = viewModel.p;
                    ArrayList arrayList = viewModel.f2122h;
                    arrayList.clear();
                    int size2 = observableArrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        T t2 = observableArrayList2.get(i6);
                        i6++;
                        LibraryBookBean libraryBookBean = (LibraryBookBean) t2;
                        if (libraryBookBean != null) {
                            libraryBookBean.setCheck(z);
                            if (z) {
                                arrayList.add(libraryBookBean);
                            }
                        }
                    }
                    myListEditView.setDeleteCount(arrayList.size());
                    ibb ibbVar = myListEditView.s;
                    if (ibbVar != null && (recyclerView = ibbVar.q) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemRangeChanged(0, observableArrayList2.size());
                        break;
                    }
                }
                break;
            case 4:
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) obj;
                int i7 = InteractNewPlayerPanelView.k;
                compoundButton.getClass();
                if (!z) {
                    aVar.m.setValue(0);
                } else {
                    aVar.m.setValue(1);
                }
                break;
            case 5:
                h hVar = (h) obj;
                int i8 = NewPlayerPanelView.z;
                compoundButton.getClass();
                if (!z) {
                    hVar.x.setValue(0);
                } else {
                    hVar.x.setValue(1);
                }
                break;
            case 6:
                compoundButton.getClass();
                com.crazymaple.reelshort.novel.read.activity.c cVar2 = ((ra7) obj).e;
                if (!z) {
                    cVar2.e0.setValue(new Pair(Boolean.TRUE, 0));
                } else {
                    cVar2.e0.setValue(new Pair(Boolean.TRUE, 1));
                }
                break;
            case 7:
                ScoringDialog scoringDialog = (ScoringDialog) obj;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    int id = compoundButton.getId();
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
                            if (km2Var9 != null && (checkBox24 = km2Var9.x) != null) {
                                checkBox24.setChecked(true);
                            }
                            km2 km2Var10 = (km2) scoringDialog.c;
                            if (km2Var10 != null && (checkBox23 = km2Var10.y) != null) {
                                checkBox23.setChecked(true);
                            }
                            km2 km2Var11 = (km2) scoringDialog.c;
                            if (km2Var11 != null && (checkBox22 = km2Var11.z) != null) {
                                checkBox22.setChecked(false);
                            }
                            km2 km2Var12 = (km2) scoringDialog.c;
                            if (km2Var12 != null && (checkBox21 = km2Var12.A) != null) {
                                checkBox21.setChecked(false);
                            }
                            km2 km2Var13 = (km2) scoringDialog.c;
                            if (km2Var13 != null && (checkBox20 = km2Var13.B) != null) {
                                checkBox20.setChecked(false);
                            }
                            km2 km2Var14 = (km2) scoringDialog.c;
                            if (km2Var14 != null && (imageView4 = km2Var14.v) != null) {
                                imageView4.setImageResource(R.drawable.scoring_dialog_emoji_cry);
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
                }
                break;
            default:
                compoundButton.getClass();
                ((Function1) obj).invoke(Boolean.valueOf(z));
                break;
        }
    }
}
