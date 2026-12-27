package com.luutinhit.launcherios.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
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
public class ProtectAppsActivity extends BaseActivity implements E3.i, E3.l, F3.d {

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f19895e0 = 0;

    /* renamed from: M, reason: collision with root package name */
    public Context f19898M;

    /* renamed from: N, reason: collision with root package name */
    public k0 f19899N;

    /* renamed from: O, reason: collision with root package name */
    public C2084s f19900O;

    /* renamed from: Q, reason: collision with root package name */
    public RecyclerView f19902Q;

    /* renamed from: R, reason: collision with root package name */
    public RecyclerView f19903R;

    /* renamed from: S, reason: collision with root package name */
    public LinearLayout f19904S;

    /* renamed from: T, reason: collision with root package name */
    public AppCompatImageView f19905T;

    /* renamed from: U, reason: collision with root package name */
    public Animation f19906U;

    /* renamed from: V, reason: collision with root package name */
    public Boolean f19907V;

    /* renamed from: Y, reason: collision with root package name */
    public E3.k f19910Y;

    /* renamed from: Z, reason: collision with root package name */
    public E3.n f19911Z;

    /* renamed from: c0, reason: collision with root package name */
    public final B f19914c0;

    /* renamed from: d0, reason: collision with root package name */
    public final B f19915d0;

    /* renamed from: K, reason: collision with root package name */
    public final Handler f19896K = new Handler(Looper.getMainLooper());

    /* renamed from: L, reason: collision with root package name */
    public final C1794a f19897L = new C1794a(0);

    /* renamed from: P, reason: collision with root package name */
    public int f19901P = 0;

    /* renamed from: W, reason: collision with root package name */
    public ArrayList f19908W = new ArrayList();

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f19909X = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f19912a0 = new ArrayList();

    /* renamed from: b0, reason: collision with root package name */
    public ArrayList f19913b0 = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v7, types: [com.luutinhit.launcherios.activity.B] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.luutinhit.launcherios.activity.B] */
    public ProtectAppsActivity() {
        final int i6 = 0;
        this.f19914c0 = new Runnable(this) { // from class: com.luutinhit.launcherios.activity.B

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ProtectAppsActivity f19690l;

            {
                this.f19690l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ProtectAppsActivity protectAppsActivity = this.f19690l;
                switch (i6) {
                    case 0:
                        int i7 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.N();
                        return;
                    default:
                        int i8 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.M();
                        return;
                }
            }
        };
        final int i7 = 1;
        this.f19915d0 = new Runnable(this) { // from class: com.luutinhit.launcherios.activity.B

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ProtectAppsActivity f19690l;

            {
                this.f19690l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ProtectAppsActivity protectAppsActivity = this.f19690l;
                switch (i7) {
                    case 0:
                        int i72 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.N();
                        return;
                    default:
                        int i8 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.M();
                        return;
                }
            }
        };
    }

    public final void L() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean F4 = com.bumptech.glide.d.F(this);
        Boolean bool = this.f19907V;
        if (bool == null || bool.booleanValue() != F4) {
            this.f19907V = Boolean.valueOf(F4);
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
            View findViewById = findViewById(R.id.blur_source);
            if (findViewById != null) {
                findViewById.setBackgroundColor(l2);
            }
            View findViewById2 = findViewById(R.id.item_set_password);
            if (findViewById2 != null) {
                if (F4) {
                    i12 = R.drawable.item_press_state_dark;
                } else {
                    i12 = R.drawable.item_press_state;
                }
                findViewById2.setBackgroundResource(i12);
            }
            TextView textView = (TextView) findViewById(R.id.tv_password_title);
            if (textView != null) {
                textView.setText(R.string.protect_apps_password_title);
                textView.setTextColor(l5);
            }
            TextView textView2 = (TextView) findViewById(R.id.tv_password_action);
            if (textView2 != null) {
                textView2.setTextColor(l9);
                com.bumptech.glide.d.P(textView2, ColorStateList.valueOf(l6));
            }
            int[] iArr = {R.id.divider_password_top, R.id.divider_password_bottom, R.id.divider_hidden_apps, R.id.divider_all_apps};
            for (int i13 = 0; i13 < 4; i13++) {
                View findViewById3 = findViewById(iArr[i13]);
                if (findViewById3 != null) {
                    findViewById3.setBackgroundColor(l8);
                }
            }
            TextView textView3 = (TextView) findViewById(R.id.tv_hidden_apps_header);
            if (textView3 != null) {
                textView3.setText(R.string.protect_apps);
                textView3.setTextColor(l7);
            }
            TextView textView4 = (TextView) findViewById(R.id.tv_all_apps_header);
            if (textView4 != null) {
                textView4.setTextColor(l7);
            }
            E3.n nVar = this.f19911Z;
            if (nVar != null) {
                nVar.u(F4);
            }
            E3.k kVar = this.f19910Y;
            if (kVar != null) {
                kVar.v(F4);
            }
        }
    }

    public final void M() {
        this.f19896K.removeCallbacks(this.f19915d0);
        this.f19904S.setVisibility(8);
        this.f19905T.clearAnimation();
    }

    public final void N() {
        if (this.f19911Z != null) {
            ArrayList arrayList = this.f19912a0;
            if (arrayList == null) {
                this.f19912a0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.f19911Z.f1151p;
            if (arrayList2 != null) {
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    E3.h hVar = (E3.h) arrayList2.get(i6);
                    if (hVar != null) {
                        this.f19912a0.add(hVar.f1125c);
                    }
                }
            }
            this.f19899N.j("list_protected_apps", this.f19912a0);
        }
    }

    public final void O(final TextViewCustomFont textViewCustomFont) {
        int i6;
        int i7;
        int i8;
        AppCompatEditText appCompatEditText;
        if (!isFinishing() && !isDestroyed()) {
            final String f6 = this.f19899N.f("protected_apps_password");
            boolean isEmpty = TextUtils.isEmpty(f6);
            final boolean z5 = !isEmpty;
            View inflate = getLayoutInflater().inflate(R.layout.dialog_setup_hidden_password, (ViewGroup) null);
            LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
            TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
            LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.current_password_container);
            LinearLayoutRound linearLayoutRound3 = (LinearLayoutRound) inflate.findViewById(R.id.new_password_container);
            LinearLayoutRound linearLayoutRound4 = (LinearLayoutRound) inflate.findViewById(R.id.confirm_password_container);
            final AppCompatEditText appCompatEditText2 = (AppCompatEditText) inflate.findViewById(R.id.et_current_password);
            final AppCompatEditText appCompatEditText3 = (AppCompatEditText) inflate.findViewById(R.id.et_new_password);
            final AppCompatEditText appCompatEditText4 = (AppCompatEditText) inflate.findViewById(R.id.et_confirm_password);
            SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
            SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
            boolean F4 = com.bumptech.glide.d.F(this);
            com.bumptech.glide.d.a0(linearLayoutRound, F4);
            com.bumptech.glide.d.f0(textView, F4);
            com.bumptech.glide.d.b0(linearLayoutRound2, appCompatEditText2, F4);
            com.bumptech.glide.d.b0(linearLayoutRound3, appCompatEditText3, F4);
            com.bumptech.glide.d.b0(linearLayoutRound4, appCompatEditText4, F4);
            com.bumptech.glide.d.X(smoothButton, F4);
            com.bumptech.glide.d.d0(smoothButton2, F4);
            if (!isEmpty) {
                i6 = R.string.protect_apps_change_password;
            } else {
                i6 = R.string.protect_apps_set_password;
            }
            textView.setText(i6);
            if (!isEmpty) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            linearLayoutRound2.setVisibility(i7);
            if (!isEmpty) {
                i8 = R.string.protect_apps_new_password;
            } else {
                i8 = R.string.protect_apps_enter_password;
            }
            appCompatEditText3.setHint(i8);
            E1.h hVar = new E1.h(this);
            androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
            dVar.f4885k = inflate;
            dVar.f4881f = true;
            final androidx.appcompat.app.h f7 = hVar.f();
            com.bumptech.glide.d.M(f7);
            smoothButton.setOnClickListener(new I3.q(appCompatEditText2, appCompatEditText3, f7, 6));
            smoothButton2.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcherios.activity.D
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str;
                    int i9;
                    String str2;
                    int i10 = ProtectAppsActivity.f19895e0;
                    ProtectAppsActivity protectAppsActivity = ProtectAppsActivity.this;
                    protectAppsActivity.getClass();
                    String str3 = "";
                    if (z5) {
                        AppCompatEditText appCompatEditText5 = appCompatEditText2;
                        if (appCompatEditText5.getText() == null) {
                            str2 = "";
                        } else {
                            str2 = appCompatEditText5.getText().toString();
                        }
                        if (!f6.equals(str2)) {
                            Toast.makeText(protectAppsActivity, R.string.protect_apps_wrong_password, 0).show();
                            return;
                        }
                    }
                    AppCompatEditText appCompatEditText6 = appCompatEditText3;
                    if (appCompatEditText6.getText() == null) {
                        str = "";
                    } else {
                        str = appCompatEditText6.getText().toString();
                    }
                    AppCompatEditText appCompatEditText7 = appCompatEditText4;
                    if (appCompatEditText7.getText() != null) {
                        str3 = appCompatEditText7.getText().toString();
                    }
                    if (TextUtils.isEmpty(str)) {
                        Toast.makeText(protectAppsActivity, R.string.protect_apps_password_empty, 0).show();
                        return;
                    }
                    if (!str.equals(str3)) {
                        Toast.makeText(protectAppsActivity, R.string.protect_apps_password_mismatch, 0).show();
                        return;
                    }
                    protectAppsActivity.f19899N.i("protected_apps_password", str);
                    protectAppsActivity.f19899N.g("protected_apps_password_enabled", true);
                    TextViewCustomFont textViewCustomFont2 = textViewCustomFont;
                    if (textViewCustomFont2 != null) {
                        if (!TextUtils.isEmpty(protectAppsActivity.f19899N.f("protected_apps_password"))) {
                            i9 = R.string.protect_apps_change_password;
                        } else {
                            i9 = R.string.protect_apps_set_password;
                        }
                        textViewCustomFont2.setText(i9);
                    }
                    Toast.makeText(protectAppsActivity, R.string.protect_apps_password_saved, 0).show();
                    com.bumptech.glide.d.y(appCompatEditText6);
                    f7.dismiss();
                }
            });
            f7.setOnDismissListener(new I3.o(f7, inflate, 1));
            f7.show();
            com.bumptech.glide.d.b(f7, this, true);
            if (!isEmpty) {
                appCompatEditText = appCompatEditText2;
            } else {
                appCompatEditText = appCompatEditText3;
            }
            if (appCompatEditText != null) {
                appCompatEditText.postDelayed(new I3.m(0, appCompatEditText), 80L);
            }
        }
    }

    @Override // E3.l
    public final void e() {
        F();
        Handler handler = this.f19896K;
        B b2 = this.f19914c0;
        handler.removeCallbacks(b2);
        handler.postDelayed(b2, 500L);
    }

    @Override // F3.d
    public final void f() {
    }

    @Override // E3.l
    public final void j(int i6, String str, String str2, Bitmap bitmap) {
        if (TextUtils.isEmpty(this.f19899N.f("protected_apps_password"))) {
            Toast.makeText(this, R.string.protect_apps_setup_password_prompt, 1).show();
            O((TextViewCustomFont) findViewById(R.id.tv_password_action));
        } else {
            com.luutinhit.launcher6.appslibrary.y.f(this, new C(this, i6, str, str2, bitmap, 0));
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        int i6;
        super.onCreate(bundle);
        setContentView(R.layout.activity_hidden_apps);
        K(R.string.protect_apps);
        Context applicationContext = getApplicationContext();
        this.f19898M = applicationContext;
        this.f19899N = new k0(applicationContext);
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.blurring_view);
        this.f19903R = (RecyclerView) findViewById(R.id.list_choose);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        this.f19902Q = recyclerView;
        final int i7 = 0;
        recyclerView.setNestedScrollingEnabled(false);
        this.f19903R.setNestedScrollingEnabled(false);
        this.f19905T = (AppCompatImageView) findViewById(R.id.progress);
        this.f19904S = (LinearLayout) findViewById(R.id.progress_layout);
        this.f19906U = AnimationUtils.loadAnimation(this, R.anim.ios_spinner_rotate);
        final int i8 = 1;
        J(realTimeBlurView, findViewById(R.id.blur_source), (NestedScrollView) findViewById(R.id.scroll_view));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(1);
        linearLayoutManager2.e1(1);
        this.f19903R.setLayoutManager(linearLayoutManager);
        this.f19902Q.setLayoutManager(linearLayoutManager2);
        TextView textView = (TextView) findViewById(R.id.tv_hidden_apps_header);
        if (textView != null) {
            textView.setText(R.string.protect_apps);
        }
        this.f19912a0 = this.f19899N.e("list_protected_apps");
        View findViewById = findViewById(R.id.item_set_password);
        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) findViewById(R.id.tv_password_action);
        if (textViewCustomFont != null) {
            if (!TextUtils.isEmpty(this.f19899N.f("protected_apps_password"))) {
                i6 = R.string.protect_apps_change_password;
            } else {
                i6 = R.string.protect_apps_set_password;
            }
            textViewCustomFont.setText(i6);
        }
        if (findViewById != null) {
            findViewById.setOnClickListener(new B3.w(12, this, textViewCustomFont));
        }
        L();
        this.f19904S.setVisibility(0);
        this.f19905T.startAnimation(this.f19906U);
        Handler handler = this.f19896K;
        B b2 = this.f19915d0;
        handler.removeCallbacks(b2);
        handler.postDelayed(b2, 6000L);
        int dimensionPixelSize = this.f19898M.getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
        if (this.f19912a0 != null) {
            arrayList = new ArrayList(this.f19912a0);
        } else {
            arrayList = new ArrayList();
        }
        C2019b P5 = new C2018a(new CallableC1688k(this, dimensionPixelSize, arrayList, i8)).P(AbstractC2142f.f24195b);
        g4.e a6 = g4.b.a();
        C1964a c1964a = new C1964a(new InterfaceC1844b(this) { // from class: com.luutinhit.launcherios.activity.A

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ProtectAppsActivity f19666l;

            {
                this.f19666l = this;
            }

            @Override // j4.InterfaceC1844b
            public final void f(Object obj) {
                ProtectAppsActivity protectAppsActivity = this.f19666l;
                switch (i7) {
                    case 0:
                        E e = (E) obj;
                        int i9 = ProtectAppsActivity.f19895e0;
                        if (!protectAppsActivity.isFinishing() && !protectAppsActivity.isDestroyed()) {
                            protectAppsActivity.f19908W = e.f19728a;
                            ArrayList arrayList2 = protectAppsActivity.f19909X;
                            arrayList2.clear();
                            arrayList2.addAll(e.f19729b);
                            protectAppsActivity.f19901P = arrayList2.size();
                            if (protectAppsActivity.f19908W.isEmpty() && arrayList2.isEmpty()) {
                                Toast.makeText(protectAppsActivity.f19898M, R.string.application_not_found, 1).show();
                            }
                            boolean F4 = com.bumptech.glide.d.F(protectAppsActivity);
                            E3.n nVar = new E3.n(protectAppsActivity, arrayList2, false);
                            protectAppsActivity.f19911Z = nVar;
                            nVar.f1153r = false;
                            nVar.u(F4);
                            protectAppsActivity.f19903R.setAdapter(protectAppsActivity.f19911Z);
                            protectAppsActivity.f19911Z.f1154s = protectAppsActivity;
                            E3.k kVar = new E3.k(protectAppsActivity.f19908W);
                            protectAppsActivity.f19910Y = kVar;
                            kVar.f1135p = false;
                            kVar.v(F4);
                            protectAppsActivity.f19902Q.setAdapter(protectAppsActivity.f19910Y);
                            protectAppsActivity.f19910Y.f1136q = protectAppsActivity;
                            C2084s c2084s = new C2084s(new F3.a(protectAppsActivity.f19911Z, protectAppsActivity, 1));
                            protectAppsActivity.f19900O = c2084s;
                            c2084s.i(protectAppsActivity.f19903R);
                            new C2084s(new F3.a(protectAppsActivity.f19910Y, protectAppsActivity, 0)).i(protectAppsActivity.f19902Q);
                            protectAppsActivity.M();
                            protectAppsActivity.F();
                            return;
                        }
                        return;
                    default:
                        int i10 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.getClass();
                        ((Throwable) obj).getMessage();
                        if (!protectAppsActivity.isFinishing() && !protectAppsActivity.isDestroyed()) {
                            protectAppsActivity.M();
                            Toast.makeText(protectAppsActivity.f19898M, R.string.application_not_found, 1).show();
                            j0.A(protectAppsActivity.f19898M);
                            return;
                        }
                        return;
                }
            }
        }, new InterfaceC1844b(this) { // from class: com.luutinhit.launcherios.activity.A

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ProtectAppsActivity f19666l;

            {
                this.f19666l = this;
            }

            @Override // j4.InterfaceC1844b
            public final void f(Object obj) {
                ProtectAppsActivity protectAppsActivity = this.f19666l;
                switch (i8) {
                    case 0:
                        E e = (E) obj;
                        int i9 = ProtectAppsActivity.f19895e0;
                        if (!protectAppsActivity.isFinishing() && !protectAppsActivity.isDestroyed()) {
                            protectAppsActivity.f19908W = e.f19728a;
                            ArrayList arrayList2 = protectAppsActivity.f19909X;
                            arrayList2.clear();
                            arrayList2.addAll(e.f19729b);
                            protectAppsActivity.f19901P = arrayList2.size();
                            if (protectAppsActivity.f19908W.isEmpty() && arrayList2.isEmpty()) {
                                Toast.makeText(protectAppsActivity.f19898M, R.string.application_not_found, 1).show();
                            }
                            boolean F4 = com.bumptech.glide.d.F(protectAppsActivity);
                            E3.n nVar = new E3.n(protectAppsActivity, arrayList2, false);
                            protectAppsActivity.f19911Z = nVar;
                            nVar.f1153r = false;
                            nVar.u(F4);
                            protectAppsActivity.f19903R.setAdapter(protectAppsActivity.f19911Z);
                            protectAppsActivity.f19911Z.f1154s = protectAppsActivity;
                            E3.k kVar = new E3.k(protectAppsActivity.f19908W);
                            protectAppsActivity.f19910Y = kVar;
                            kVar.f1135p = false;
                            kVar.v(F4);
                            protectAppsActivity.f19902Q.setAdapter(protectAppsActivity.f19910Y);
                            protectAppsActivity.f19910Y.f1136q = protectAppsActivity;
                            C2084s c2084s = new C2084s(new F3.a(protectAppsActivity.f19911Z, protectAppsActivity, 1));
                            protectAppsActivity.f19900O = c2084s;
                            c2084s.i(protectAppsActivity.f19903R);
                            new C2084s(new F3.a(protectAppsActivity.f19910Y, protectAppsActivity, 0)).i(protectAppsActivity.f19902Q);
                            protectAppsActivity.M();
                            protectAppsActivity.F();
                            return;
                        }
                        return;
                    default:
                        int i10 = ProtectAppsActivity.f19895e0;
                        protectAppsActivity.getClass();
                        ((Throwable) obj).getMessage();
                        if (!protectAppsActivity.isFinishing() && !protectAppsActivity.isDestroyed()) {
                            protectAppsActivity.M();
                            Toast.makeText(protectAppsActivity.f19898M, R.string.application_not_found, 1).show();
                            j0.A(protectAppsActivity.f19898M);
                            return;
                        }
                        return;
                }
            }
        }, i8);
        try {
            P5.N(new RunnableC1991b(c1964a, a6, 1));
            this.f19897L.a(c1964a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19897L.d();
        this.f19896K.removeCallbacksAndMessages(null);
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
        N();
        ArrayList arrayList2 = this.f19913b0;
        if (arrayList2 != null && (arrayList = this.f19912a0) != null && !arrayList2.equals(arrayList)) {
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
            ArrayList arrayList3 = new ArrayList();
            HashSet hashSet = new HashSet(this.f19912a0);
            ArrayList arrayList4 = this.f19913b0;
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
            HashSet hashSet2 = new HashSet(this.f19913b0);
            ArrayList arrayList6 = this.f19912a0;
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
        this.f19913b0 = this.f19899N.e("list_protected_apps");
        L();
        super.onResume();
    }

    @Override // F3.d
    public final void r(E3.m mVar) {
        C2084s c2084s = this.f19900O;
        if (c2084s != null) {
            c2084s.t(mVar);
        }
    }

    @Override // E3.i
    public final void v(int i6, String str, String str2, Bitmap bitmap) {
        if (TextUtils.isEmpty(this.f19899N.f("protected_apps_password"))) {
            Toast.makeText(this, R.string.protect_apps_setup_password_prompt, 1).show();
            O((TextViewCustomFont) findViewById(R.id.tv_password_action));
        } else {
            com.luutinhit.launcher6.appslibrary.y.f(this, new C(this, i6, str, str2, bitmap, 1));
        }
    }
}
