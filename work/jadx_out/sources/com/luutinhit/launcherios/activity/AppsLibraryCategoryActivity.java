package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import h4.C1794a;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import r0.AbstractC2049D;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class AppsLibraryCategoryActivity extends BaseActivity {

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f19682Q = 0;

    /* renamed from: K, reason: collision with root package name */
    public RecyclerView f19683K;

    /* renamed from: L, reason: collision with root package name */
    public LinearLayout f19684L;

    /* renamed from: M, reason: collision with root package name */
    public int f19685M;

    /* renamed from: N, reason: collision with root package name */
    public final C1794a f19686N = new C1794a(0);

    /* renamed from: O, reason: collision with root package name */
    public final E3.b f19687O = new AbstractC2049D();

    /* renamed from: P, reason: collision with root package name */
    public SharedPreferences f19688P;

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        super.onCreate(bundle);
        setContentView(R.layout.activity_apps_library_category);
        this.f19688P = e5.b.x(this);
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.blurring_view);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        this.f19683K = recyclerView;
        int i7 = 0;
        recyclerView.setNestedScrollingEnabled(false);
        K(R.string.app_library);
        this.f19684L = (LinearLayout) findViewById(R.id.progress_layout);
        this.f19685M = getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
        J(realTimeBlurView, findViewById(R.id.blur_source), this.f19683K);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        this.f19683K.setHasFixedSize(true);
        this.f19683K.setItemViewCacheSize(20);
        this.f19683K.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.f19683K;
        E3.b bVar = this.f19687O;
        recyclerView2.setAdapter(bVar);
        bVar.f1092n = this;
        boolean F4 = com.bumptech.glide.d.F(this);
        H(findViewById(R.id.root_view), true ^ F4);
        I(F4);
        View findViewById = findViewById(R.id.blur_source);
        if (findViewById != null) {
            if (F4) {
                i6 = R.color.activity_background_dark;
            } else {
                i6 = R.color.activity_background;
            }
            findViewById.setBackgroundColor(android.support.v4.media.session.i.l(this, i6));
        }
        if (bVar.f1094p != F4) {
            bVar.f1094p = F4;
            bVar.f1095q = false;
            bVar.f();
        }
        this.f19684L.setVisibility(0);
        try {
            new CallableC1990a(new CallableC1679b(this, i7)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new androidx.media.j(4, this), g4.b.a(), 0));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19686N.d();
        super.onDestroy();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z5) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            SharedPreferences.Editor edit = this.f19688P.edit();
            edit.putBoolean("app_library_dialog_guide", false);
            edit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
