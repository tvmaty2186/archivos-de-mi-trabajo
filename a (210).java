package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import defpackage.abc;
import defpackage.d82;
import defpackage.dna;
import defpackage.ena;
import defpackage.f74;
import defpackage.fna;
import defpackage.gc1;
import defpackage.gna;
import defpackage.iy4;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.js7;
import defpackage.l2c;
import defpackage.ns7;
import defpackage.pv3;
import defpackage.q57;
import defpackage.rl;
import defpackage.sl;
import defpackage.tu3;
import defpackage.uu3;
import defpackage.vu3;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.y73;
import defpackage.yu3;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements tu3 {
    public final rl a;
    public final js7 b;
    public final ena c;
    public final yu3 d;
    public final iy4 e;
    public final Function1 f;

    public a(rl rlVar, sl slVar) {
        ena enaVar = vu3.a;
        q57 q57Var = vu3.b;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        q57Var.getClass();
        emptyCoroutineContext.getClass();
        yu3 yu3Var = new yu3();
        abc.b(yu3.a.plus(emptyCoroutineContext).plus(new j2a((xh5) emptyCoroutineContext.get(xj6.f4567h))));
        iy4 iy4Var = new iy4(14);
        enaVar.getClass();
        this.a = rlVar;
        this.b = slVar;
        this.c = enaVar;
        this.d = yu3Var;
        this.e = iy4Var;
        this.f = new Function1<dna, Object>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Object invoke(@NotNull dna dnaVar) {
                dnaVar.getClass();
                a aVar = this.this$0;
                pv3 pv3Var = dnaVar.b;
                int i2 = dnaVar.c;
                int i3 = dnaVar.d;
                Object obj = dnaVar.e;
                pv3Var.getClass();
                return ((fna) aVar.a(new dna(null, pv3Var, i2, i3, obj))).a;
            }
        };
    }

    public final gna a(final dna dnaVar) {
        final ena enaVar = this.c;
        Function1<Function1<? super gna, ? extends Unit>, gna> function1 = new Function1<Function1<? super gna, ? extends Unit>, gna>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0057 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:16:0x0058  */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final gna invoke(@NotNull Function1<? super gna, Unit> function2) {
                fna fnaVar;
                Typeface typefaceE;
                function2.getClass();
                a aVar = this.this$0;
                yu3 yu3Var = aVar.d;
                dna dnaVar2 = dnaVar;
                rl rlVar = aVar.a;
                Function1 function3 = aVar.f;
                yu3Var.getClass();
                dnaVar2.getClass();
                rlVar.getClass();
                function3.getClass();
                a aVar2 = this.this$0;
                iy4 iy4Var = aVar2.e;
                dna dnaVar3 = dnaVar;
                rl rlVar2 = aVar2.a;
                Function1 function4 = aVar2.f;
                ns7 ns7Var = (ns7) iy4Var.a;
                dnaVar3.getClass();
                rlVar2.getClass();
                function4.getClass();
                uu3 uu3Var = dnaVar3.a;
                int i2 = dnaVar3.c;
                pv3 pv3Var = dnaVar3.b;
                if (!(uu3Var == null ? true : uu3Var instanceof d82)) {
                    if (uu3Var instanceof f74) {
                        typefaceE = ns7Var.e((f74) uu3Var, pv3Var, i2);
                    } else {
                        fnaVar = null;
                    }
                    if (fnaVar != null) {
                        return fnaVar;
                    }
                    j2b.h("Could not load font");
                    return null;
                }
                typefaceE = ns7Var.a(pv3Var, i2);
                fnaVar = new fna(typefaceE);
                if (fnaVar != null) {
                    return fnaVar;
                }
                j2b.h("Could not load font");
                return null;
            }
        };
        enaVar.getClass();
        synchronized (enaVar.a) {
            gna gnaVar = (gna) enaVar.b.a(dnaVar);
            if (gnaVar != null) {
                if (((fna) gnaVar).b) {
                    return gnaVar;
                }
            }
            try {
                gna gnaVar2 = (gna) function1.invoke(new Function1<gna, Unit>() { // from class: androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull gna gnaVar3) {
                        gnaVar3.getClass();
                        ena enaVar2 = enaVar;
                        gc1 gc1Var = enaVar2.a;
                        dna dnaVar2 = dnaVar;
                        synchronized (gc1Var) {
                            try {
                                boolean z = ((fna) gnaVar3).b;
                                y73 y73Var = enaVar2.b;
                                if (z) {
                                    y73Var.c(dnaVar2, gnaVar3);
                                } else {
                                    y73Var.d(dnaVar2);
                                }
                                Unit unit = Unit.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((gna) obj);
                        return Unit.a;
                    }
                });
                synchronized (enaVar.a) {
                    try {
                        if (enaVar.b.a(dnaVar) == null && ((fna) gnaVar2).b) {
                            enaVar.b.c(dnaVar, gnaVar2);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return gnaVar2;
            } catch (Exception e) {
                l2c.q("Could not load font", e);
                return null;
            }
        }
    }
}
