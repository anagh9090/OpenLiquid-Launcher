package D3;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.DialogInterfaceOnDismissListenerC1619w;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget;
import com.luutinhit.launcher6.leftpage.widgets.U;
import com.luutinhit.launcher6.leftpage.widgets.V;
import com.luutinhit.launcher6.leftpage.widgets.ViewOnClickListenerC1620x;
import com.luutinhit.launcher6.leftpage.widgets.W;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.i0;
import com.luutinhit.launcher6.leftpage.widgets.l0;
import com.luutinhit.launcher6.leftpage.widgets.m0;
import com.luutinhit.launcher6.leftpage.widgets.p0;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.LiquidTabPillBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.TimeZone;
import w3.j0;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f911k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f912l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f913m;

    public /* synthetic */ g(int i6, int i7, Object obj) {
        this.f911k = i7;
        this.f913m = obj;
        this.f912l = i6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z5;
        float f6;
        boolean z6;
        boolean z7;
        Activity activity;
        Dialog dialog;
        int i6 = 2;
        boolean z8 = true;
        int i7 = this.f912l;
        Object obj = this.f913m;
        switch (this.f911k) {
            case 0:
                s sVar = (s) obj;
                sVar.f963C = i7;
                for (int i8 = 0; i8 < sVar.f965E.length; i8++) {
                    ArrayList arrayList = sVar.f964D;
                    if (i8 < arrayList.size()) {
                        View view2 = (View) arrayList.get(i8);
                        if (sVar.f965E[i8] == sVar.f963C) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ViewPropertyAnimator animate = view2.animate();
                        float f7 = 1.0f;
                        if (z5) {
                            f6 = 1.2f;
                        } else {
                            f6 = 1.0f;
                        }
                        ViewPropertyAnimator scaleX = animate.scaleX(f6);
                        if (z5) {
                            f7 = 1.2f;
                        }
                        scaleX.scaleY(f7).setDuration(180L).start();
                    }
                }
                DigitalClockWidget_2x2 digitalClockWidget_2x2 = sVar.f1010x;
                if (digitalClockWidget_2x2 != null && digitalClockWidget_2x2.getClockView() != null) {
                    sVar.f1010x.getClockView().setCustomColor(sVar.f963C);
                }
                AnalogClockWidget_2x2 analogClockWidget_2x2 = sVar.f1011y;
                if (analogClockWidget_2x2 != null && analogClockWidget_2x2.getClockView() != null) {
                    sVar.f1011y.getClockView().setCustomColor(sVar.f963C);
                }
                sVar.p();
                return;
            case 1:
                Q3.n nVar = (Q3.n) obj;
                P3.n nVar2 = nVar.f2804b;
                if (nVar2.f2568f != i7) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i7 != 3 || nVar2.f2582u == 0) {
                    z8 = false;
                }
                if (z6 || z8) {
                    nVar2.f2568f = i7;
                    if (i7 == 3) {
                        nVar2.f2582u = 0;
                    }
                    nVar2.d();
                    nVar2.f(6);
                }
                nVar.b(nVar2);
                return;
            case 2:
                R3.c cVar = LiquidTabPillBar.f20578e1;
                LiquidTabPillBar liquidTabPillBar = (LiquidTabPillBar) obj;
                liquidTabPillBar.getClass();
                if (i7 >= 0 && i7 < 4) {
                    if (liquidTabPillBar.f20590b1 != i7) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    liquidTabPillBar.f20590b1 = i7;
                    if (z7) {
                        liquidTabPillBar.performHapticFeedback(4);
                    }
                    if (liquidTabPillBar.f20591c1 == null) {
                        liquidTabPillBar.f20591c1 = new X.e(liquidTabPillBar, LiquidTabPillBar.f20578e1);
                        X.f fVar = new X.f();
                        fVar.b(1500.0f);
                        fVar.a(0.8f);
                        X.e eVar = liquidTabPillBar.f20591c1;
                        eVar.f4023j = fVar;
                        eVar.g = 0.005f;
                    }
                    liquidTabPillBar.f20591c1.a(i7);
                    R3.d dVar = liquidTabPillBar.f20592d1;
                    if (dVar != null) {
                        int i9 = ThemeStudioActivity.f20401L0;
                        ((com.luutinhit.launcherios.themestudio.i) dVar).f20483l.M(i7);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int[] iArr = NotesWidget.f18737r1;
                NotesWidget notesWidget = (NotesWidget) obj;
                if (notesWidget.q0()) {
                    notesWidget.J0();
                    return;
                }
                Launcher l2 = j0.l(notesWidget.getContext());
                if (l2 == null || !l2.isShaking()) {
                    V v5 = notesWidget.f18750o1;
                    if (v5 != null && "checklist".equals(v5.f18794a) && i7 >= 0 && i7 < notesWidget.f18750o1.f18797d.size()) {
                        ((U) notesWidget.f18750o1.f18797d.get(i7)).f18793b = !r1.f18793b;
                        int widgetId = notesWidget.getWidgetId();
                        if (widgetId > 0) {
                            W.d(notesWidget.getContext(), widgetId, notesWidget.f18750o1);
                        }
                        notesWidget.I0(notesWidget.f18750o1);
                        return;
                    }
                    notesWidget.J0();
                    return;
                }
                return;
            case 4:
                int i10 = WorldClockWidget_4x2.f18801t1;
                WorldClockWidget_4x2 worldClockWidget_4x2 = (WorldClockWidget_4x2) obj;
                if (worldClockWidget_4x2.q0()) {
                    View.OnClickListener onClickListener = worldClockWidget_4x2.f18815r1;
                    if (onClickListener != null) {
                        onClickListener.onClick(worldClockWidget_4x2);
                        return;
                    }
                    return;
                }
                Launcher l5 = j0.l(worldClockWidget_4x2.getContext());
                if (l5 == null || !l5.isShaking()) {
                    int widgetId2 = worldClockWidget_4x2.getWidgetId();
                    String str = worldClockWidget_4x2.f18814q1[i7];
                    Context context = worldClockWidget_4x2.getContext();
                    p0 p0Var = new p0(worldClockWidget_4x2, widgetId2, i7);
                    Context context2 = context;
                    while (true) {
                        if (context2 instanceof ContextWrapper) {
                            ContextWrapper contextWrapper = (ContextWrapper) context2;
                            if (context2 instanceof Activity) {
                                activity = (Activity) context2;
                            } else {
                                context2 = contextWrapper.getBaseContext();
                            }
                        } else {
                            activity = null;
                        }
                    }
                    if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                        WeakReference weakReference = com.luutinhit.launcher6.leftpage.widgets.r.f18956k;
                        if (weakReference != null) {
                            dialog = (Dialog) weakReference.get();
                        } else {
                            dialog = null;
                        }
                        if (dialog != null && dialog.isShowing()) {
                            try {
                                dialog.dismiss();
                            } catch (Throwable unused) {
                            }
                        }
                        com.luutinhit.launcher6.leftpage.widgets.r.f18956k = null;
                        boolean F4 = com.bumptech.glide.d.F(context);
                        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_world_clock_city_picker, (ViewGroup) null, false);
                        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) inflate.findViewById(R.id.dialog_title);
                        LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.world_clock_search_box);
                        AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.world_clock_search_input);
                        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.world_clock_city_list);
                        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
                        com.bumptech.glide.d.a0(linearLayoutRound, F4);
                        com.bumptech.glide.d.f0(textViewCustomFont, F4);
                        com.bumptech.glide.d.b0(linearLayoutRound2, appCompatEditText, F4);
                        com.bumptech.glide.d.X(smoothButton, F4);
                        Dialog dialog2 = new Dialog(activity);
                        dialog2.requestWindowFeature(1);
                        dialog2.setContentView(inflate);
                        dialog2.setCancelable(true);
                        dialog2.setCanceledOnTouchOutside(true);
                        ArrayList arrayList2 = new ArrayList();
                        l0 l0Var = new l0(context, str, F4, new com.luutinhit.launcher6.appslibrary.m(dialog2, p0Var));
                        recyclerView.setLayoutManager(new LinearLayoutManager(1));
                        recyclerView.setItemAnimator(null);
                        recyclerView.setAdapter(l0Var);
                        q qVar = new q("LOC", context.getString(R.string.widget_world_clock_local) + " (" + m0.b(context, TimeZone.getDefault().getID()) + ")", "LOCAL", TimeZone.getDefault().getRawOffset());
                        arrayList2.add(qVar);
                        ArrayList arrayList3 = l0Var.f18909r;
                        arrayList3.clear();
                        arrayList3.addAll(arrayList2);
                        l0Var.f();
                        f3.f18262o.execute(new i0(new Handler(Looper.getMainLooper()), dialog2, arrayList2, qVar, appCompatEditText, l0Var));
                        appCompatEditText.addTextChangedListener(new com.luutinhit.launcher6.leftpage.widgets.j0(l0Var, arrayList2));
                        dialog2.setOnDismissListener(new DialogInterfaceOnDismissListenerC1619w(appCompatEditText, i6));
                        smoothButton.setOnClickListener(new ViewOnClickListenerC1620x(dialog2, 2));
                        com.bumptech.glide.d.b(dialog2, context, false);
                        com.luutinhit.launcher6.leftpage.widgets.r.f18956k = new WeakReference(dialog2);
                        dialog2.show();
                        return;
                    }
                    return;
                }
                return;
            default:
                WallpaperActivity wallpaperActivity = (WallpaperActivity) obj;
                if (i7 >= 0) {
                    ArrayList arrayList4 = wallpaperActivity.f19994c0;
                    if (i7 < arrayList4.size()) {
                        S3.g gVar = (S3.g) arrayList4.get(i7);
                        if (wallpaperActivity.f0) {
                            wallpaperActivity.R(false);
                        }
                        if (gVar.f3103a.equals(wallpaperActivity.f19979N.o()) && wallpaperActivity.f19979N.n().isEmpty()) {
                            wallpaperActivity.f19983R.s0(0);
                            return;
                        }
                        int incrementAndGet = wallpaperActivity.f20008r0.incrementAndGet();
                        wallpaperActivity.f20005o0.set(false);
                        ArrayList A5 = wallpaperActivity.f19979N.A(wallpaperActivity, gVar.f3103a);
                        wallpaperActivity.f0();
                        if (wallpaperActivity.f19991Z != null && i7 >= 0) {
                            ArrayList arrayList5 = wallpaperActivity.f19995d0;
                            if (i7 < arrayList5.size()) {
                                View view3 = (View) arrayList5.get(i7);
                                wallpaperActivity.f19991Z.smoothScrollTo(Math.max(0, view3.getLeft() - ((wallpaperActivity.f19991Z.getWidth() - view3.getWidth()) / 2)), 0);
                            }
                        }
                        wallpaperActivity.f19984S.t(A5);
                        wallpaperActivity.f19983R.p0(0);
                        wallpaperActivity.e0(false);
                        wallpaperActivity.F();
                        wallpaperActivity.U(incrementAndGet, false);
                        return;
                    }
                    return;
                }
                int i11 = WallpaperActivity.f19971E0;
                return;
        }
    }
}
