package B3;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1648s1;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.leftpage.widgets.B;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1618v;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.l0;
import com.luutinhit.launcher6.leftpage.widgets.m0;
import com.luutinhit.launcher6.leftpage.widgets.p0;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.util.ArrayList;
import o3.ViewOnClickListenerC1988d;
import p3.C2013h;
import p3.C2015j;
import r3.C2094b;
import r3.C2095c;
import s3.C2117f;
import s3.C2119h;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import w3.d0;

/* loaded from: classes.dex */
public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f637k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f638l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f639m;

    public /* synthetic */ w(int i6, Object obj, Object obj2) {
        this.f637k = i6;
        this.f638l = obj;
        this.f639m = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:?, code lost:
    
        return;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ArrayList arrayList;
        WidgetsContainerView widgetsContainerView;
        C2117f c2117f;
        boolean z5;
        String str;
        int h6;
        SlidingUpWidgetsCellAppStyle slidingUpWidgetsCellAppStyle = null;
        int i6 = 1;
        int i7 = 0;
        Object obj = this.f638l;
        Object obj2 = this.f639m;
        switch (this.f637k) {
            case 0:
                y yVar = (y) obj2;
                x xVar = (x) obj;
                xVar.getClass();
                try {
                    int h7 = yVar.h();
                    if (h7 != -1) {
                        C2119h c2119h = xVar.f642p;
                        if (c2119h != null) {
                            ArrayList arrayList2 = c2119h.f24065b;
                            if (h7 < arrayList2.size() && h7 >= 0 && (c2117f = (C2117f) arrayList2.get(h7)) != null) {
                                arrayList = (ArrayList) c2119h.f24067d.get(c2117f);
                                widgetsContainerView = xVar.f646t;
                                if (widgetsContainerView == null && arrayList != null) {
                                    Launcher launcher = widgetsContainerView.f19405V;
                                    if (launcher != null && (slidingUpWidgetsCellAppStyle = launcher.ensureWidgetsAppStyle()) != null && !widgetsContainerView.f19423r0) {
                                        widgetsContainerView.f19423r0 = true;
                                        slidingUpWidgetsCellAppStyle.setOnAddWidgetButtonClickListener(new o(widgetsContainerView, i7));
                                        slidingUpWidgetsCellAppStyle.a(new r(widgetsContainerView, i7));
                                        break;
                                    }
                                    slidingUpWidgetsCellAppStyle.w(arrayList, widgetsContainerView, widgetsContainerView);
                                    slidingUpWidgetsCellAppStyle.post(new l(i7, slidingUpWidgetsCellAppStyle));
                                    return;
                                }
                                return;
                            }
                        }
                        arrayList = null;
                        widgetsContainerView = xVar.f646t;
                        if (widgetsContainerView == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 1:
                com.bumptech.glide.d.y((AppCompatEditText) obj);
                com.bumptech.glide.d.N((androidx.appcompat.app.h) obj2);
                return;
            case 2:
                ((androidx.appcompat.app.h) obj).dismiss();
                ((RunnableC1648s1) obj2).run();
                return;
            case 3:
                ((androidx.appcompat.app.h) obj).dismiss();
                ((D3.n) obj2).run();
                return;
            case 4:
                ((androidx.appcompat.app.h) obj).dismiss();
                RunnableC1648s1 runnableC1648s1 = (RunnableC1648s1) obj2;
                if (runnableC1648s1 != null) {
                    runnableC1648s1.run();
                    return;
                }
                return;
            case 5:
                ((androidx.appcompat.app.h) obj).dismiss();
                Runnable runnable = (Runnable) obj2;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                com.bumptech.glide.d.J((Context) obj);
                com.bumptech.glide.d.N((androidx.appcompat.app.h) obj2);
                return;
            case 7:
                ThemeStudioActivity themeStudioActivity = ((O3.b) obj).f2323r.f20483l;
                P3.l lVar = (P3.l) obj2;
                themeStudioActivity.f20416K.a(lVar);
                themeStudioActivity.O();
                themeStudioActivity.f20455x0.u(lVar.f2536a);
                return;
            case 8:
                o oVar = ((O3.e) obj).f2357s;
                oVar.getClass();
                int i8 = PopularThemesActivity.f20371k0;
                PopularThemesActivity popularThemesActivity = (PopularThemesActivity) oVar.f582l;
                Intent intent = new Intent();
                intent.putExtra("extra_selected_theme_id", ((P3.l) obj2).f2536a);
                popularThemesActivity.setResult(-1, intent);
                popularThemesActivity.finish();
                popularThemesActivity.overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
                return;
            case 9:
                Q3.n nVar = (Q3.n) obj;
                P3.n nVar2 = nVar.f2804b;
                String str2 = (String) obj2;
                if (TextUtils.equals(nVar2.f2566c, str2) && nVar2.f2567d == null) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                nVar2.f2566c = str2;
                nVar2.f2567d = null;
                if (z5) {
                    nVar2.e = true;
                    P3.l c6 = P3.g.c(str2);
                    if (c6 != null) {
                        i7 = c6.f2552s;
                    }
                    nVar2.f2576o = i7;
                    nVar2.d();
                }
                if (z5) {
                    nVar2.f(7);
                }
                nVar.b(nVar2);
                return;
            case 10:
                ((boolean[]) obj)[0] = !r3[0];
                ((RunnableC1618v) obj2).run();
                return;
            case 11:
                com.luutinhit.launcher6.appslibrary.m mVar = ((l0) obj).f18908q;
                ((Dialog) mVar.f17716k).dismiss();
                p0 p0Var = (p0) mVar.f17717l;
                int i9 = WorldClockWidget_4x2.f18801t1;
                WorldClockWidget_4x2 worldClockWidget_4x2 = (WorldClockWidget_4x2) p0Var.f18943m;
                Context context = worldClockWidget_4x2.getContext();
                String[] strArr = m0.f18916a;
                String str3 = ((D3.q) obj2).f947c;
                int i10 = p0Var.f18942l;
                if (i10 >= 0 && i10 < 4) {
                    int i11 = p0Var.f18941k;
                    String[] c7 = m0.c(context, i11);
                    if (TextUtils.isEmpty(str3)) {
                        str = "LOCAL";
                    } else {
                        str = str3;
                    }
                    c7[i10] = str;
                    if (i11 > 0) {
                        String[] strArr2 = (String[]) c7.clone();
                        m0.f18917b.put(Integer.valueOf(i11), (String[]) strArr2.clone());
                        f3.f18262o.execute(new B(strArr2, context.getApplicationContext(), i11, 2));
                    }
                }
                worldClockWidget_4x2.f18814q1[i10] = str3;
                worldClockWidget_4x2.J0();
                return;
            case 12:
                int i12 = ProtectAppsActivity.f19895e0;
                ((ProtectAppsActivity) obj).O((TextViewCustomFont) obj2);
                return;
            case 13:
                PopularThemesActivity popularThemesActivity2 = (PopularThemesActivity) obj;
                P3.f fVar = (P3.f) obj2;
                if (!popularThemesActivity2.f0.equals(fVar.f2517a)) {
                    popularThemesActivity2.f0 = fVar.f2517a;
                    popularThemesActivity2.H();
                    popularThemesActivity2.F();
                    return;
                }
                return;
            case 14:
                C2015j c2015j = (C2015j) obj;
                if (c2015j.f23462s != null && (h6 = ((C2013h) obj2).h()) != -1) {
                    SlidingUpWidgetsList slidingUpWidgetsList = (SlidingUpWidgetsList) c2015j.f23462s;
                    if (slidingUpWidgetsList.f0 != null && h6 >= 0) {
                        ArrayList arrayList3 = slidingUpWidgetsList.f18457b0;
                        if (h6 < arrayList3.size()) {
                            o3.f fVar2 = slidingUpWidgetsList.f0;
                            ArrayList<C2095c> arrayList4 = ((C2094b) arrayList3.get(h6)).f23906c;
                            ViewOnClickListenerC1988d viewOnClickListenerC1988d = (ViewOnClickListenerC1988d) fVar2;
                            if (viewOnClickListenerC1988d.f23334s == null) {
                                ViewStub viewStub = (ViewStub) viewOnClickListenerC1988d.findViewById(R.id.stub_left_page_sliding_up_widgets_app_style);
                                if (viewStub != null) {
                                    View inflate = viewStub.inflate();
                                    if (inflate instanceof SlidingUpWidgetsAppStyle) {
                                        viewOnClickListenerC1988d.f23334s = (SlidingUpWidgetsAppStyle) inflate;
                                    }
                                } else {
                                    viewOnClickListenerC1988d.f23334s = (SlidingUpWidgetsAppStyle) viewOnClickListenerC1988d.findViewById(R.id.left_page_sliding_up_widgets_app_style);
                                }
                                SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = viewOnClickListenerC1988d.f23334s;
                                if (slidingUpWidgetsAppStyle != null) {
                                    slidingUpWidgetsAppStyle.setVisibility(8);
                                    Launcher launcher2 = viewOnClickListenerC1988d.f23326k;
                                    if (launcher2 != null && launcher2.screenHeight > 0) {
                                        androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) viewOnClickListenerC1988d.f23334s.getLayoutParams();
                                        if (dVar != null) {
                                            int i13 = ((ViewGroup.MarginLayoutParams) dVar).height;
                                            int i14 = viewOnClickListenerC1988d.f23326k.screenHeight;
                                            if (i13 != i14) {
                                                ((ViewGroup.MarginLayoutParams) dVar).height = i14;
                                                viewOnClickListenerC1988d.f23334s.setLayoutParams(dVar);
                                            }
                                        }
                                        viewOnClickListenerC1988d.f23334s.setDarkMode(viewOnClickListenerC1988d.f23326k.isDarkMode);
                                    }
                                }
                            }
                            SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle2 = viewOnClickListenerC1988d.f23334s;
                            if (slidingUpWidgetsAppStyle2 != null && !viewOnClickListenerC1988d.f23336u) {
                                viewOnClickListenerC1988d.f23336u = true;
                                slidingUpWidgetsAppStyle2.a(new r(viewOnClickListenerC1988d, i6));
                                viewOnClickListenerC1988d.f23334s.setOnAddWidgetButtonClickListener(new o(viewOnClickListenerC1988d, 6));
                            }
                            SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle3 = viewOnClickListenerC1988d.f23334s;
                            if (slidingUpWidgetsAppStyle3 != null) {
                                slidingUpWidgetsAppStyle3.setWidgetsAppStyleList(arrayList4);
                                slidingUpWidgetsAppStyle3.post(new l(26, slidingUpWidgetsAppStyle3));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) obj;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getClass();
                C1553a2 c1553a2 = (C1553a2) obj2;
                c1553a2.getLabel();
                c1553a2.getAppWidgetId();
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0.showPopupToChangeLabel(c1553a2);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.m0();
                return;
            case 16:
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj2;
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e2 = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) obj;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.getClass();
                try {
                    if (f3.e) {
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24164b1.startShortcut(shortcutInfo, null, null);
                        l lVar2 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24181v1;
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.removeCallbacks(lVar2);
                        sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.postDelayed(lVar2, 689L);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    Toast.makeText(sharedPreferencesOnSharedPreferenceChangeListenerC2135e2.f24154Q0, R.string.activity_not_found, 0).show();
                    return;
                }
            default:
                Intent intent2 = (Intent) obj2;
                d0 d0Var = (d0) obj;
                Context context2 = d0Var.f24752a;
                try {
                    d0Var.a();
                    intent2.setFlags(276856832);
                    context2.startActivity(intent2);
                    return;
                } catch (Exception unused2) {
                    d0.d(context2);
                    return;
                }
        }
    }
}
