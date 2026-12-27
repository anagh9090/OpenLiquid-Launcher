package com.luutinhit.launcherios.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import r0.C2084s;
import w3.k0;

/* loaded from: classes.dex */
public class EditWidgetActivity extends BaseActivity implements E3.i, E3.l, F3.d {

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ int f19730c0 = 0;

    /* renamed from: L, reason: collision with root package name */
    public Context f19732L;

    /* renamed from: M, reason: collision with root package name */
    public k0 f19733M;

    /* renamed from: N, reason: collision with root package name */
    public C2084s f19734N;

    /* renamed from: P, reason: collision with root package name */
    public RecyclerView f19736P;

    /* renamed from: Q, reason: collision with root package name */
    public RecyclerView f19737Q;

    /* renamed from: R, reason: collision with root package name */
    public LinearLayout f19738R;

    /* renamed from: S, reason: collision with root package name */
    public AppCompatImageView f19739S;

    /* renamed from: T, reason: collision with root package name */
    public Animation f19740T;

    /* renamed from: W, reason: collision with root package name */
    public E3.k f19743W;

    /* renamed from: X, reason: collision with root package name */
    public E3.n f19744X;

    /* renamed from: Z, reason: collision with root package name */
    public OverScrollLayout f19746Z;

    /* renamed from: K, reason: collision with root package name */
    public final Handler f19731K = new Handler(Looper.getMainLooper());

    /* renamed from: O, reason: collision with root package name */
    public int f19735O = 0;

    /* renamed from: U, reason: collision with root package name */
    public ArrayList f19741U = new ArrayList();

    /* renamed from: V, reason: collision with root package name */
    public final ArrayList f19742V = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList f19745Y = new ArrayList();

    /* renamed from: a0, reason: collision with root package name */
    public ArrayList f19747a0 = new ArrayList();

    /* renamed from: b0, reason: collision with root package name */
    public final RunnableC1686i f19748b0 = new RunnableC1686i(this, 0);

    public final ArrayList L() {
        try {
            String string = this.f19733M.f24797a.getString("list_choose_widget", null);
            if (string != null) {
                return new ArrayList(Arrays.asList(TextUtils.split(string, "‚‗‚")));
            }
            return new ArrayList(Arrays.asList("widget_weather", "widget_favorite", "widget_suggestion"));
        } catch (Throwable unused) {
            return new ArrayList(Arrays.asList("widget_weather", "widget_favorite", "widget_suggestion"));
        }
    }

    public final void M() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.f19745Y;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i6 = 0;
            while (true) {
                arrayList = this.f19742V;
                if (i6 >= size) {
                    break;
                }
                Object obj = arrayList3.get(i6);
                i6++;
                String str = (String) obj;
                ArrayList arrayList4 = this.f19741U;
                if (arrayList4 != null) {
                    int size2 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList4.get(i7);
                        i7++;
                        E3.h hVar = (E3.h) obj2;
                        if (hVar != null && str != null && str.equals(hVar.f1125c)) {
                            arrayList.add(hVar);
                        }
                    }
                }
            }
            Objects.toString(arrayList);
            if (arrayList != null && (arrayList2 = this.f19741U) != null) {
                arrayList2.removeAll(arrayList);
            }
            this.f19735O = this.f19745Y.size();
        }
    }

    public final void N() {
        E3.h hVar;
        if (this.f19744X != null) {
            ArrayList arrayList = this.f19745Y;
            if (arrayList == null) {
                this.f19745Y = new ArrayList();
            } else {
                arrayList.clear();
            }
            for (int i6 = 0; i6 < this.f19744X.f1151p.size(); i6++) {
                ArrayList arrayList2 = this.f19744X.f1151p;
                if (arrayList2 != null && (hVar = (E3.h) arrayList2.get(i6)) != null) {
                    this.f19745Y.add(hVar.f1125c);
                }
            }
            this.f19733M.j("list_choose_widget", this.f19745Y);
        }
    }

    @Override // E3.l
    public final void e() {
        Handler handler = this.f19731K;
        RunnableC1686i runnableC1686i = this.f19748b0;
        handler.removeCallbacks(runnableC1686i);
        handler.postDelayed(runnableC1686i, 500L);
    }

    @Override // F3.d
    public final void f() {
        OverScrollLayout overScrollLayout = this.f19746Z;
        if (overScrollLayout != null) {
            overScrollLayout.setDisallowInterceptTouchEvent(false);
        }
    }

    @Override // E3.l
    public final void j(int i6, String str, String str2, Bitmap bitmap) {
        E3.h hVar = new E3.h(i6, str, str2, bitmap);
        this.f19735O--;
        E3.k kVar = this.f19743W;
        kVar.s(kVar.u(i6), hVar);
        Handler handler = this.f19731K;
        RunnableC1686i runnableC1686i = this.f19748b0;
        handler.removeCallbacks(runnableC1686i);
        handler.postDelayed(runnableC1686i, 500L);
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        super.onCreate(bundle);
        setContentView(R.layout.activity_edit_widget);
        K(R.string.edit);
        this.f19732L = getApplicationContext();
        this.f19733M = new k0(this);
        try {
            ((LinearLayout) findViewById(R.id.linear_layout)).getLayoutTransition().enableTransitionType(4);
        } catch (Throwable th) {
            th.getMessage();
        }
        this.f19737Q = (RecyclerView) findViewById(R.id.list_choose);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        this.f19736P = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        this.f19739S = (AppCompatImageView) findViewById(R.id.progress);
        this.f19738R = (LinearLayout) findViewById(R.id.progress_layout);
        this.f19740T = AnimationUtils.loadAnimation(this, R.anim.ios_spinner_rotate);
        this.f19746Z = (OverScrollLayout) findViewById(R.id.overscroll_layout);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(1);
        linearLayoutManager2.e1(1);
        this.f19737Q.setLayoutManager(linearLayoutManager);
        this.f19736P.setLayoutManager(linearLayoutManager2);
        this.f19737Q.setNestedScrollingEnabled(false);
        this.f19745Y = L();
        boolean F4 = com.bumptech.glide.d.F(this);
        View findViewById = findViewById(R.id.root_layout);
        H(findViewById, !F4);
        I(F4);
        if (F4) {
            i6 = R.color.activity_background_dark;
        } else {
            i6 = R.color.activity_background;
        }
        int l2 = android.support.v4.media.session.i.l(this, i6);
        if (F4) {
            i7 = R.color.weather_config_section_text_dark;
        } else {
            i7 = R.color.weather_config_section_text_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i7);
        if (F4) {
            i8 = R.color.weather_config_divider_dark;
        } else {
            i8 = R.color.weather_config_divider_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i8);
        if (findViewById != null) {
            findViewById.setBackgroundColor(l2);
        }
        TextView textView = (TextView) findViewById(R.id.tv_selected_widgets_header);
        if (textView != null) {
            textView.setTextColor(l5);
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_available_widgets_header);
        if (textView2 != null) {
            textView2.setTextColor(l5);
        }
        View findViewById2 = findViewById(R.id.divider_selected_widgets);
        if (findViewById2 != null) {
            findViewById2.setBackgroundColor(l6);
        }
        View findViewById3 = findViewById(R.id.divider_available_widgets);
        if (findViewById3 != null) {
            findViewById3.setBackgroundColor(l6);
        }
        E3.n nVar = this.f19744X;
        if (nVar != null) {
            nVar.u(F4);
        }
        E3.k kVar = this.f19743W;
        if (kVar != null) {
            kVar.v(F4);
        }
        new A1.o(2, this).execute(new Void[0]);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19731K.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        c2.a.S(this);
        overridePendingTransition(R.anim.empty_anim, R.anim.empty_anim);
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        ArrayList arrayList;
        N();
        ArrayList arrayList2 = this.f19747a0;
        if (arrayList2 != null && (arrayList = this.f19745Y) != null && !arrayList2.equals(arrayList)) {
            sendBroadcast(new Intent("com.luutinhit.launcherios.ACTION_RELOAD_WIDGET"));
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        this.f19747a0 = L();
        super.onResume();
    }

    @Override // F3.d
    public final void r(E3.m mVar) {
        OverScrollLayout overScrollLayout = this.f19746Z;
        if (overScrollLayout != null) {
            overScrollLayout.setDisallowInterceptTouchEvent(true);
        }
        C2084s c2084s = this.f19734N;
        if (c2084s != null) {
            c2084s.t(mVar);
        }
    }

    @Override // E3.i
    public final void v(int i6, String str, String str2, Bitmap bitmap) {
        E3.h hVar = new E3.h(i6, str, str2, bitmap);
        int i7 = this.f19735O;
        this.f19735O = i7 + 1;
        this.f19744X.s(i7, hVar);
        Handler handler = this.f19731K;
        RunnableC1686i runnableC1686i = this.f19748b0;
        handler.removeCallbacks(runnableC1686i);
        handler.postDelayed(runnableC1686i, 500L);
    }
}
