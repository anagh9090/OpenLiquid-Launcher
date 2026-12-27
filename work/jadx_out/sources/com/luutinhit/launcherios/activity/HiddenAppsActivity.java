package com.luutinhit.launcherios.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import h4.C1794a;
import j4.InterfaceC1844b;
import java.util.ArrayList;
import java.util.HashSet;
import m4.C1964a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import r0.C2084s;
import t4.AbstractC2142f;
import w3.j0;
import w3.k0;

/* loaded from: classes.dex */
public class HiddenAppsActivity extends BaseActivity implements E3.i, E3.l, F3.d {

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f19756d0 = 0;

    /* renamed from: M, reason: collision with root package name */
    public Context f19759M;

    /* renamed from: N, reason: collision with root package name */
    public k0 f19760N;

    /* renamed from: O, reason: collision with root package name */
    public C2084s f19761O;

    /* renamed from: Q, reason: collision with root package name */
    public RecyclerView f19763Q;

    /* renamed from: R, reason: collision with root package name */
    public RecyclerView f19764R;

    /* renamed from: S, reason: collision with root package name */
    public LinearLayout f19765S;

    /* renamed from: T, reason: collision with root package name */
    public AppCompatImageView f19766T;

    /* renamed from: U, reason: collision with root package name */
    public Animation f19767U;

    /* renamed from: X, reason: collision with root package name */
    public E3.k f19770X;

    /* renamed from: Y, reason: collision with root package name */
    public E3.n f19771Y;

    /* renamed from: b0, reason: collision with root package name */
    public final RunnableC1687j f19774b0;

    /* renamed from: c0, reason: collision with root package name */
    public final RunnableC1687j f19775c0;

    /* renamed from: K, reason: collision with root package name */
    public final Handler f19757K = new Handler(Looper.getMainLooper());

    /* renamed from: L, reason: collision with root package name */
    public final C1794a f19758L = new C1794a(0);

    /* renamed from: P, reason: collision with root package name */
    public int f19762P = 0;

    /* renamed from: V, reason: collision with root package name */
    public ArrayList f19768V = new ArrayList();

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f19769W = new ArrayList();

    /* renamed from: Z, reason: collision with root package name */
    public ArrayList f19772Z = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f19773a0 = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v7, types: [com.luutinhit.launcherios.activity.j] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.luutinhit.launcherios.activity.j] */
    public HiddenAppsActivity() {
        final int i6 = 0;
        this.f19774b0 = new Runnable(this) { // from class: com.luutinhit.launcherios.activity.j

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ HiddenAppsActivity f20060l;

            {
                this.f20060l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HiddenAppsActivity hiddenAppsActivity = this.f20060l;
                switch (i6) {
                    case 0:
                        int i7 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.M();
                        return;
                    default:
                        int i8 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.L();
                        return;
                }
            }
        };
        final int i7 = 1;
        this.f19775c0 = new Runnable(this) { // from class: com.luutinhit.launcherios.activity.j

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ HiddenAppsActivity f20060l;

            {
                this.f20060l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HiddenAppsActivity hiddenAppsActivity = this.f20060l;
                switch (i7) {
                    case 0:
                        int i72 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.M();
                        return;
                    default:
                        int i8 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.L();
                        return;
                }
            }
        };
    }

    public final void L() {
        this.f19757K.removeCallbacks(this.f19775c0);
        this.f19765S.setVisibility(8);
        this.f19766T.clearAnimation();
    }

    public final void M() {
        if (this.f19771Y != null) {
            ArrayList arrayList = this.f19772Z;
            if (arrayList == null) {
                this.f19772Z = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.f19771Y.f1151p;
            if (arrayList2 != null) {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    E3.h hVar = (E3.h) arrayList2.get(i6);
                    if (hVar != null) {
                        this.f19772Z.add(hVar.f1125c);
                    }
                }
            }
            this.f19760N.j("list_hidden_apps", this.f19772Z);
        }
    }

    @Override // E3.l
    public final void e() {
        F();
        Handler handler = this.f19757K;
        RunnableC1687j runnableC1687j = this.f19774b0;
        handler.removeCallbacks(runnableC1687j);
        handler.postDelayed(runnableC1687j, 500L);
    }

    @Override // F3.d
    public final void f() {
    }

    @Override // E3.l
    public final void j(int i6, String str, String str2, Bitmap bitmap) {
        E3.h hVar = new E3.h(i6, str, str2, bitmap);
        this.f19762P = Math.max(0, this.f19762P - 1);
        E3.k kVar = this.f19770X;
        kVar.s(kVar.u(i6), hVar);
        F();
        Handler handler = this.f19757K;
        RunnableC1687j runnableC1687j = this.f19774b0;
        handler.removeCallbacks(runnableC1687j);
        handler.postDelayed(runnableC1687j, 500L);
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        int i12;
        super.onCreate(bundle);
        getWindow().clearFlags(512);
        setContentView(R.layout.activity_hidden_apps);
        K(R.string.hidden_apps);
        Context applicationContext = getApplicationContext();
        this.f19759M = applicationContext;
        this.f19760N = new k0(applicationContext);
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.blurring_view);
        this.f19764R = (RecyclerView) findViewById(R.id.list_choose);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        this.f19763Q = recyclerView;
        final int i13 = 0;
        recyclerView.setNestedScrollingEnabled(false);
        this.f19764R.setNestedScrollingEnabled(false);
        this.f19766T = (AppCompatImageView) findViewById(R.id.progress);
        this.f19765S = (LinearLayout) findViewById(R.id.progress_layout);
        this.f19767U = AnimationUtils.loadAnimation(this, R.anim.ios_spinner_rotate);
        final int i14 = 1;
        J(realTimeBlurView, findViewById(R.id.blur_source), (NestedScrollView) findViewById(R.id.scroll_view));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(1);
        linearLayoutManager2.e1(1);
        this.f19764R.setLayoutManager(linearLayoutManager);
        this.f19763Q.setLayoutManager(linearLayoutManager2);
        this.f19772Z = this.f19760N.e("list_hidden_apps");
        View findViewById = findViewById(R.id.item_set_password);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        boolean F4 = com.bumptech.glide.d.F(this);
        H(findViewById(R.id.root_layout), !F4);
        I(F4);
        if (F4) {
            i6 = R.color.activity_background_dark;
        } else {
            i6 = R.color.activity_background;
        }
        int l2 = android.support.v4.media.session.i.l(this, i6);
        if (F4) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i7);
        if (F4) {
            i8 = R.color.weather_config_text_secondary_dark;
        } else {
            i8 = R.color.weather_config_text_secondary_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i8);
        if (F4) {
            i9 = R.color.weather_config_section_text_dark;
        } else {
            i9 = R.color.weather_config_section_text_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i9);
        if (F4) {
            i10 = R.color.weather_config_divider_dark;
        } else {
            i10 = R.color.weather_config_divider_light;
        }
        int l8 = android.support.v4.media.session.i.l(this, i10);
        if (F4) {
            i11 = R.color.smooth_dialog_accent_dark;
        } else {
            i11 = R.color.smooth_dialog_accent_light;
        }
        int l9 = android.support.v4.media.session.i.l(this, i11);
        View findViewById2 = findViewById(R.id.blur_source);
        if (findViewById2 != null) {
            findViewById2.setBackgroundColor(l2);
        }
        View findViewById3 = findViewById(R.id.item_set_password);
        if (findViewById3 != null) {
            if (F4) {
                i12 = R.drawable.item_press_state_dark;
            } else {
                i12 = R.drawable.item_press_state;
            }
            findViewById3.setBackgroundResource(i12);
        }
        TextView textView = (TextView) findViewById(R.id.tv_password_title);
        if (textView != null) {
            textView.setTextColor(l5);
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_password_action);
        if (textView2 != null) {
            textView2.setTextColor(l9);
            com.bumptech.glide.d.P(textView2, ColorStateList.valueOf(l6));
        }
        int[] iArr = {R.id.divider_password_top, R.id.divider_password_bottom, R.id.divider_hidden_apps, R.id.divider_all_apps};
        for (int i15 = 0; i15 < 4; i15++) {
            View findViewById4 = findViewById(iArr[i15]);
            if (findViewById4 != null) {
                findViewById4.setBackgroundColor(l8);
            }
        }
        TextView textView3 = (TextView) findViewById(R.id.tv_hidden_apps_header);
        if (textView3 != null) {
            textView3.setTextColor(l7);
        }
        TextView textView4 = (TextView) findViewById(R.id.tv_all_apps_header);
        if (textView4 != null) {
            textView4.setTextColor(l7);
        }
        E3.n nVar = this.f19771Y;
        if (nVar != null) {
            nVar.u(F4);
        }
        E3.k kVar = this.f19770X;
        if (kVar != null) {
            kVar.v(F4);
        }
        this.f19765S.setVisibility(0);
        this.f19766T.startAnimation(this.f19767U);
        Handler handler = this.f19757K;
        RunnableC1687j runnableC1687j = this.f19775c0;
        handler.removeCallbacks(runnableC1687j);
        handler.postDelayed(runnableC1687j, 6000L);
        int dimensionPixelSize = this.f19759M.getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
        if (this.f19772Z != null) {
            arrayList = new ArrayList(this.f19772Z);
        } else {
            arrayList = new ArrayList();
        }
        C2019b P5 = new C2018a(new CallableC1688k(this, dimensionPixelSize, arrayList, i13)).P(AbstractC2142f.f24195b);
        g4.e a6 = g4.b.a();
        C1964a c1964a = new C1964a(new InterfaceC1844b(this) { // from class: com.luutinhit.launcherios.activity.l

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ HiddenAppsActivity f20066l;

            {
                this.f20066l = this;
            }

            @Override // j4.InterfaceC1844b
            public final void f(Object obj) {
                HiddenAppsActivity hiddenAppsActivity = this.f20066l;
                switch (i13) {
                    case 0:
                        C1690m c1690m = (C1690m) obj;
                        int i16 = HiddenAppsActivity.f19756d0;
                        if (!hiddenAppsActivity.isFinishing() && !hiddenAppsActivity.isDestroyed()) {
                            hiddenAppsActivity.f19768V = c1690m.f20067a;
                            ArrayList arrayList2 = hiddenAppsActivity.f19769W;
                            arrayList2.clear();
                            arrayList2.addAll(c1690m.f20068b);
                            hiddenAppsActivity.f19762P = arrayList2.size();
                            if (hiddenAppsActivity.f19768V.isEmpty() && arrayList2.isEmpty()) {
                                Toast.makeText(hiddenAppsActivity.f19759M, R.string.application_not_found, 1).show();
                            }
                            boolean F5 = com.bumptech.glide.d.F(hiddenAppsActivity);
                            E3.n nVar2 = new E3.n(hiddenAppsActivity, arrayList2, false);
                            hiddenAppsActivity.f19771Y = nVar2;
                            nVar2.u(F5);
                            hiddenAppsActivity.f19764R.setAdapter(hiddenAppsActivity.f19771Y);
                            hiddenAppsActivity.f19771Y.f1154s = hiddenAppsActivity;
                            E3.k kVar2 = new E3.k(hiddenAppsActivity.f19768V);
                            hiddenAppsActivity.f19770X = kVar2;
                            kVar2.v(F5);
                            hiddenAppsActivity.f19763Q.setAdapter(hiddenAppsActivity.f19770X);
                            hiddenAppsActivity.f19770X.f1136q = hiddenAppsActivity;
                            C2084s c2084s = new C2084s(new F3.a(hiddenAppsActivity.f19771Y, hiddenAppsActivity, 1));
                            hiddenAppsActivity.f19761O = c2084s;
                            c2084s.i(hiddenAppsActivity.f19764R);
                            new C2084s(new F3.a(hiddenAppsActivity.f19770X, hiddenAppsActivity, 0)).i(hiddenAppsActivity.f19763Q);
                            hiddenAppsActivity.L();
                            hiddenAppsActivity.F();
                            return;
                        }
                        return;
                    default:
                        int i17 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.getClass();
                        ((Throwable) obj).getMessage();
                        if (!hiddenAppsActivity.isFinishing() && !hiddenAppsActivity.isDestroyed()) {
                            hiddenAppsActivity.L();
                            Toast.makeText(hiddenAppsActivity.f19759M, R.string.application_not_found, 1).show();
                            j0.A(hiddenAppsActivity.f19759M);
                            return;
                        }
                        return;
                }
            }
        }, new InterfaceC1844b(this) { // from class: com.luutinhit.launcherios.activity.l

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ HiddenAppsActivity f20066l;

            {
                this.f20066l = this;
            }

            @Override // j4.InterfaceC1844b
            public final void f(Object obj) {
                HiddenAppsActivity hiddenAppsActivity = this.f20066l;
                switch (i14) {
                    case 0:
                        C1690m c1690m = (C1690m) obj;
                        int i16 = HiddenAppsActivity.f19756d0;
                        if (!hiddenAppsActivity.isFinishing() && !hiddenAppsActivity.isDestroyed()) {
                            hiddenAppsActivity.f19768V = c1690m.f20067a;
                            ArrayList arrayList2 = hiddenAppsActivity.f19769W;
                            arrayList2.clear();
                            arrayList2.addAll(c1690m.f20068b);
                            hiddenAppsActivity.f19762P = arrayList2.size();
                            if (hiddenAppsActivity.f19768V.isEmpty() && arrayList2.isEmpty()) {
                                Toast.makeText(hiddenAppsActivity.f19759M, R.string.application_not_found, 1).show();
                            }
                            boolean F5 = com.bumptech.glide.d.F(hiddenAppsActivity);
                            E3.n nVar2 = new E3.n(hiddenAppsActivity, arrayList2, false);
                            hiddenAppsActivity.f19771Y = nVar2;
                            nVar2.u(F5);
                            hiddenAppsActivity.f19764R.setAdapter(hiddenAppsActivity.f19771Y);
                            hiddenAppsActivity.f19771Y.f1154s = hiddenAppsActivity;
                            E3.k kVar2 = new E3.k(hiddenAppsActivity.f19768V);
                            hiddenAppsActivity.f19770X = kVar2;
                            kVar2.v(F5);
                            hiddenAppsActivity.f19763Q.setAdapter(hiddenAppsActivity.f19770X);
                            hiddenAppsActivity.f19770X.f1136q = hiddenAppsActivity;
                            C2084s c2084s = new C2084s(new F3.a(hiddenAppsActivity.f19771Y, hiddenAppsActivity, 1));
                            hiddenAppsActivity.f19761O = c2084s;
                            c2084s.i(hiddenAppsActivity.f19764R);
                            new C2084s(new F3.a(hiddenAppsActivity.f19770X, hiddenAppsActivity, 0)).i(hiddenAppsActivity.f19763Q);
                            hiddenAppsActivity.L();
                            hiddenAppsActivity.F();
                            return;
                        }
                        return;
                    default:
                        int i17 = HiddenAppsActivity.f19756d0;
                        hiddenAppsActivity.getClass();
                        ((Throwable) obj).getMessage();
                        if (!hiddenAppsActivity.isFinishing() && !hiddenAppsActivity.isDestroyed()) {
                            hiddenAppsActivity.L();
                            Toast.makeText(hiddenAppsActivity.f19759M, R.string.application_not_found, 1).show();
                            j0.A(hiddenAppsActivity.f19759M);
                            return;
                        }
                        return;
                }
            }
        }, i14);
        try {
            P5.N(new RunnableC1991b(c1964a, a6, 1));
            this.f19758L.a(c1964a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19758L.d();
        this.f19757K.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            c2.a.S(this);
            overridePendingTransition(R.anim.empty_anim, R.anim.left_to_right);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        ArrayList arrayList;
        M();
        ArrayList arrayList2 = this.f19773a0;
        if (arrayList2 != null && (arrayList = this.f19772Z) != null && !arrayList2.equals(arrayList)) {
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
            ArrayList arrayList3 = new ArrayList();
            HashSet hashSet = new HashSet(this.f19772Z);
            ArrayList arrayList4 = this.f19773a0;
            int size = arrayList4.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList4.get(i6);
                i6++;
                String str = (String) obj;
                if (!hashSet.contains(str)) {
                    arrayList3.add(str);
                }
            }
            intent.putExtra("HIDDEN_APPS_UPDATED", (String[]) arrayList3.toArray(new String[0]));
            ArrayList arrayList5 = new ArrayList();
            HashSet hashSet2 = new HashSet(this.f19773a0);
            ArrayList arrayList6 = this.f19772Z;
            int size2 = arrayList6.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList6.get(i7);
                i7++;
                String str2 = (String) obj2;
                if (!hashSet2.contains(str2)) {
                    arrayList5.add(str2);
                }
            }
            intent.putExtra("HIDDEN_APPS_REMOVED", (String[]) arrayList5.toArray(new String[0]));
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        this.f19773a0 = this.f19760N.e("list_hidden_apps");
        super.onResume();
    }

    @Override // F3.d
    public final void r(E3.m mVar) {
        C2084s c2084s = this.f19761O;
        if (c2084s != null) {
            c2084s.t(mVar);
        }
    }

    @Override // E3.i
    public final void v(int i6, String str, String str2, Bitmap bitmap) {
        E3.h hVar = new E3.h(i6, str, str2, bitmap);
        int i7 = this.f19762P;
        this.f19762P = i7 + 1;
        this.f19771Y.s(i7, hVar);
        F();
        Handler handler = this.f19757K;
        RunnableC1687j runnableC1687j = this.f19774b0;
        handler.removeCallbacks(runnableC1687j);
        handler.postDelayed(runnableC1687j, 500L);
    }
}
