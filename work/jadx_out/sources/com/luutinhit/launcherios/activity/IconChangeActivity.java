package com.luutinhit.launcherios.activity;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import com.luutinhit.launcherios.cropper.CropImageActivity;
import h4.C1794a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import m4.C1964a;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import r0.AbstractC2049D;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public class IconChangeActivity extends BaseActivity {

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f19777W = 0;

    /* renamed from: K, reason: collision with root package name */
    public Context f19778K;

    /* renamed from: L, reason: collision with root package name */
    public LinearLayout f19779L;

    /* renamed from: M, reason: collision with root package name */
    public SmoothButton f19780M;

    /* renamed from: N, reason: collision with root package name */
    public E3.e f19781N;

    /* renamed from: O, reason: collision with root package name */
    public float f19782O;

    /* renamed from: P, reason: collision with root package name */
    public int f19783P;

    /* renamed from: Q, reason: collision with root package name */
    public AppCompatImageView f19784Q;

    /* renamed from: S, reason: collision with root package name */
    public String f19786S;

    /* renamed from: R, reason: collision with root package name */
    public int f19785R = -1;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f19787T = new ArrayList();

    /* renamed from: U, reason: collision with root package name */
    public final C1794a f19788U = new C1794a(0);

    /* renamed from: V, reason: collision with root package name */
    public final List f19789V = Arrays.asList(Integer.valueOf(R.drawable.new_call_icon), Integer.valueOf(R.drawable.new_message_icon), Integer.valueOf(R.drawable.new_contact_icon), Integer.valueOf(R.drawable.new_camera_icon), Integer.valueOf(R.drawable.new_photos_icon), Integer.valueOf(R.drawable.new_safari_icon), Integer.valueOf(R.drawable.new_email_icon), Integer.valueOf(R.drawable.new_music_icon), Integer.valueOf(R.drawable.new_settings_icon), Integer.valueOf(R.drawable.new_store_icon), Integer.valueOf(R.drawable.new_calculator_icon), Integer.valueOf(R.drawable.new_notes_icon), Integer.valueOf(R.drawable.new_voice_memos_icon), Integer.valueOf(R.drawable.new_face_time_icon), Integer.valueOf(R.drawable.new_file_icon), Integer.valueOf(R.drawable.new_news_icon), Integer.valueOf(R.drawable.new_weather_icon), Integer.valueOf(R.drawable.ic_search_maps), Integer.valueOf(R.drawable.clock_icon), Integer.valueOf(R.drawable.calendar_icon), Integer.valueOf(R.drawable.siri_icon), Integer.valueOf(R.drawable.battery_icon));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.widget.BaseAdapter, android.widget.ListAdapter, E3.g] */
    public final void L(AppCompatImageView appCompatImageView, final String str, final int i6) {
        if (!isFinishing() && !isDestroyed()) {
            this.f19784Q = appCompatImageView;
            this.f19785R = i6;
            View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_choose_icon, (ViewGroup) null);
            LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
            TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
            GridView gridView = (GridView) inflate.findViewById(R.id.grid_icons);
            SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
            SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_pick_image);
            boolean F4 = com.bumptech.glide.d.F(this);
            com.bumptech.glide.d.a0(linearLayoutRound, F4);
            com.bumptech.glide.d.f0(textView, F4);
            com.bumptech.glide.d.X(smoothButton, F4);
            com.bumptech.glide.d.d0(smoothButton2, F4);
            ?? baseAdapter = new BaseAdapter();
            baseAdapter.f1122k = this.f19789V;
            gridView.setAdapter((ListAdapter) baseAdapter);
            E1.h hVar = new E1.h(this);
            androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
            dVar.f4885k = inflate;
            dVar.f4881f = true;
            final androidx.appcompat.app.h f6 = hVar.f();
            com.bumptech.glide.d.M(f6);
            smoothButton.setOnClickListener(new ViewOnClickListenerC1681d(f6, 1));
            smoothButton2.setOnClickListener(new I3.q(this, f6, str));
            gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.luutinhit.launcherios.activity.n
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i7, long j6) {
                    int i8 = 1;
                    int i9 = 0;
                    String str2 = str;
                    int i10 = i6;
                    int i11 = IconChangeActivity.f19777W;
                    final IconChangeActivity iconChangeActivity = IconChangeActivity.this;
                    iconChangeActivity.getClass();
                    try {
                        final int intValue = ((Integer) iconChangeActivity.f19789V.get(i7)).intValue();
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_RELOAD_ICON");
                        intent.putExtra("EXTRA_COMPONENT_NAME", str2);
                        intent.putExtra("EXTRA_ICON_ID", intValue);
                        intent.setPackage(iconChangeActivity.getPackageName());
                        iconChangeActivity.sendBroadcast(intent);
                        C1794a c1794a = iconChangeActivity.f19788U;
                        C2019b P5 = new C2018a(new Callable() { // from class: com.luutinhit.launcherios.activity.o
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                IconChangeActivity iconChangeActivity2 = IconChangeActivity.this;
                                Drawable drawable = iconChangeActivity2.f19778K.getDrawable(intValue);
                                if (drawable == null) {
                                    return null;
                                }
                                return f3.j(drawable, com.luutinhit.launcher6.compat.q.b(), iconChangeActivity2.f19778K);
                            }
                        }).P(AbstractC2142f.f24195b);
                        g4.e a6 = g4.b.a();
                        C1964a c1964a = new C1964a(new C1693p(iconChangeActivity, i10, i9), new C1694q(iconChangeActivity, i9), i8);
                        try {
                            try {
                                P5.N(new RunnableC1991b(c1964a, a6, 1));
                                c1794a.a(c1964a);
                                ArrayList arrayList = iconChangeActivity.f19787T;
                                if (intValue == R.drawable.clock_icon) {
                                    if (!arrayList.contains(str2)) {
                                        arrayList.add(str2);
                                    }
                                } else {
                                    arrayList.remove(str2);
                                }
                            } catch (Throwable th) {
                                com.bumptech.glide.d.h0(th);
                                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                                nullPointerException.initCause(th);
                                throw nullPointerException;
                            }
                        } catch (NullPointerException e) {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    f6.dismiss();
                }
            });
            f6.show();
            com.bumptech.glide.d.b(f6, this, false);
        }
    }

    public final void M(String str) {
        Uri uri;
        Rect rect = f3.f18250a;
        int i6 = T1.b().e.f18282h;
        if (i6 <= 0) {
            i6 = (int) (this.f19782O / 0.23d);
        }
        G3.j jVar = new G3.j();
        jVar.f1381x = 1;
        jVar.f1382y = 1;
        jVar.f1380w = true;
        jVar.f1372o = G3.l.f1388l;
        jVar.f1350O = getString(R.string.pick_image);
        jVar.f1369l = this.f19782O / i6;
        jVar.f1368k = G3.k.f1385l;
        jVar.f1366e0 = "Done";
        jVar.f1353R = Bitmap.CompressFormat.JPEG;
        jVar.f1354S = 100;
        jVar.f1355T = 200;
        jVar.f1356U = 200;
        jVar.f1367g0 = 3;
        try {
            uri = Uri.fromFile(new File(new ContextWrapper(this).getDir("image", 0), str.replace("/", "_") + ".jpg"));
        } catch (Throwable unused) {
            uri = null;
        }
        jVar.f1352Q = uri;
        jVar.b();
        jVar.b();
        Intent intent = new Intent();
        intent.setClass(this, CropImageActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", null);
        bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", jVar);
        intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
        startActivityForResult(intent, 203);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        G3.h hVar;
        Uri uri;
        if (i6 == 203) {
            if (intent != null) {
                hVar = (G3.h) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT");
            } else {
                hVar = null;
            }
            if (i7 == -1 && (uri = hVar.f1318l) != null) {
                uri.toString();
                Intent intent2 = new Intent("com.luutinhit.launcherios.ACTION_RELOAD_ICON");
                intent2.putExtra("EXTRA_COMPONENT_NAME", this.f19786S);
                Uri uri2 = hVar.f1318l;
                intent2.putExtra("EXTRA_ICON_PATH", uri2.getPath());
                intent2.setPackage(getPackageName());
                sendBroadcast(intent2);
                com.bumptech.glide.l W3 = ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(this.f19778K).l().F(true)).i(Z0.k.f4259c)).W(uri2);
                W3.T(new C1695s(this), W3);
            } else if (i7 == 204) {
                Toast.makeText(this, "Cropping failed: " + hVar.f1319m, 1).show();
            }
        }
        super.onActivityResult(i6, i7, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [r0.D, E3.e] */
    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        super.onCreate(bundle);
        setContentView(R.layout.activity_change_icon);
        K(R.string.change_icon);
        this.f19778K = getApplicationContext();
        RealTimeBlurView realTimeBlurView = (RealTimeBlurView) findViewById(R.id.blurring_view);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list_apps);
        int i7 = 0;
        recyclerView.setNestedScrollingEnabled(false);
        this.f19782O = this.f19778K.getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
        this.f19783P = getResources().getDimensionPixelSize(R.dimen.item_hidden_app_size);
        this.f19779L = (LinearLayout) findViewById(R.id.progress_layout);
        SmoothButton smoothButton = (SmoothButton) findViewById(R.id.btn_reset_all);
        this.f19780M = smoothButton;
        smoothButton.setOnClickListener(new ViewOnClickListenerC1682e(this, 1));
        J(realTimeBlurView, findViewById(R.id.blur_source), recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.e1(1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(20);
        recyclerView.setLayoutManager(linearLayoutManager);
        ?? abstractC2049D = new AbstractC2049D();
        this.f19781N = abstractC2049D;
        recyclerView.setAdapter(abstractC2049D);
        this.f19781N.f1113o = this;
        boolean F4 = com.bumptech.glide.d.F(this);
        H(findViewById(R.id.root_layout), !F4);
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
        com.bumptech.glide.d.d0(this.f19780M, F4);
        E3.e eVar = this.f19781N;
        if (eVar != null && eVar.f1114p != F4) {
            eVar.f1114p = F4;
            eVar.f1115q = false;
            eVar.f();
        }
        this.f19779L.setVisibility(0);
        try {
            new CallableC1990a(new r(this, i7)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new f5.h(29, this), g4.b.a(), 0));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19788U.d();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 68) {
            M(this.f19786S);
        }
    }
}
