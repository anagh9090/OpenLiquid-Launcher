package com.luutinhit.launcherios;

import I0.j;
import Z0.k;
import android.app.WallpaperManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.h;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bumptech.glide.l;
import com.bumptech.glide.m;
import com.bumptech.glide.o;
import com.google.android.material.navigation.NavigationView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.BaseActivity;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.customsettings.SettingsView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import l3.C1893f;
import w3.d0;
import w3.j0;

/* loaded from: classes.dex */
public class MainActivity extends BaseActivity implements SharedPreferences.OnSharedPreferenceChangeListener, View.OnClickListener, K2.b {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f19648Z = 0;

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f19649K;

    /* renamed from: L, reason: collision with root package name */
    public Context f19650L;

    /* renamed from: M, reason: collision with root package name */
    public DrawerLayout f19651M;

    /* renamed from: N, reason: collision with root package name */
    public NavigationView f19652N;

    /* renamed from: O, reason: collision with root package name */
    public AppCompatImageView f19653O;

    /* renamed from: P, reason: collision with root package name */
    public SettingsView f19654P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f19655Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f19656R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f19657S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f19658T;

    /* renamed from: U, reason: collision with root package name */
    public h f19659U;

    /* renamed from: V, reason: collision with root package name */
    public h f19660V;

    /* renamed from: W, reason: collision with root package name */
    public d0 f19661W;

    /* renamed from: X, reason: collision with root package name */
    public final BroadcastReceiver f19662X = new BroadcastReceiver() { // from class: com.luutinhit.launcherios.MainActivity.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int intExtra;
            int intExtra2;
            if (intent != null) {
                String action = intent.getAction();
                boolean equals = "com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED".equals(action);
                MainActivity mainActivity = MainActivity.this;
                if (equals) {
                    boolean booleanExtra = intent.getBooleanExtra("dark_mode", mainActivity.f19655Q);
                    SharedPreferences sharedPreferences = mainActivity.f19649K;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("dark_mode", booleanExtra).apply();
                    }
                    if (booleanExtra != mainActivity.f19655Q) {
                        mainActivity.f19655Q = booleanExtra;
                        mainActivity.R(booleanExtra);
                        return;
                    }
                    return;
                }
                if ("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED".equals(action) && mainActivity.f19649K != null) {
                    SharedPreferences.Editor editor = null;
                    if (intent.hasExtra("extra_wallpaper_id") && (intExtra2 = intent.getIntExtra("extra_wallpaper_id", -1)) != -1) {
                        SharedPreferences.Editor putInt = mainActivity.f19649K.edit().putInt("wallpaper_id", intExtra2);
                        com.bumptech.glide.d.N(mainActivity.f19660V);
                        mainActivity.f19660V = null;
                        editor = putInt;
                    }
                    if (intent.hasExtra("extra_not_show_blur_dialog")) {
                        boolean booleanExtra2 = intent.getBooleanExtra("extra_not_show_blur_dialog", false);
                        if (editor == null) {
                            editor = mainActivity.f19649K.edit();
                        }
                        editor.putBoolean("not_show_suggest_blur_effect_dialog", booleanExtra2);
                    }
                    if (intent.hasExtra("extra_highlight_angle") && (intExtra = intent.getIntExtra("extra_highlight_angle", -1)) >= 0 && intExtra <= 360) {
                        if (editor == null) {
                            editor = mainActivity.f19649K.edit();
                        }
                        editor.putInt("preference_glass_highlight_angle", intExtra);
                    }
                    if (editor != null) {
                        editor.apply();
                    }
                }
            }
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f19663Y = new ArrayList(Arrays.asList("widget_weather", "widget_favorite", "widget_suggestion"));

    public final void L() {
        d0 d0Var;
        if (!isFinishing() && !isDestroyed()) {
            if (j0.v(this)) {
                d0 d0Var2 = this.f19661W;
                if (d0Var2 != null && d0Var2.b()) {
                    this.f19661W.a();
                    return;
                }
                return;
            }
            if (!this.f19658T) {
                h hVar = this.f19660V;
                if (hVar == null || !hVar.isShowing()) {
                    h hVar2 = this.f19659U;
                    if ((hVar2 == null || !hVar2.isShowing()) && (d0Var = this.f19661W) != null && !d0Var.b()) {
                        this.f19661W.c();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011f A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:37:0x0074, B:39:0x007a, B:43:0x0082, B:47:0x00ee, B:49:0x00fc, B:51:0x011f, B:53:0x012d, B:55:0x0138, B:56:0x0141), top: B:36:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:37:0x0074, B:39:0x007a, B:43:0x0082, B:47:0x00ee, B:49:0x00fc, B:51:0x011f, B:53:0x012d, B:55:0x0138, B:56:0x0141), top: B:36:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138 A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:37:0x0074, B:39:0x007a, B:43:0x0082, B:47:0x00ee, B:49:0x00fc, B:51:0x011f, B:53:0x012d, B:55:0x0138, B:56:0x0141), top: B:36:0x0074 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        int wallpaperId;
        boolean z5;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        h hVar;
        AppCompatImageView appCompatImageView;
        SmoothButton smoothButton;
        SmoothButton smoothButton2;
        SmoothButton smoothButton3;
        int i6;
        File file;
        if (Build.VERSION.SDK_INT >= 27 && C1893f.v(this)) {
            wallpaperId = WallpaperManager.getInstance(this).getWallpaperId(1);
            SharedPreferences sharedPreferences3 = this.f19649K;
            int i7 = -1;
            if (sharedPreferences3 != null) {
                i7 = sharedPreferences3.getInt("wallpaper_id", -1);
            }
            try {
                file = new File(getApplicationContext().getDir("image", 0), "wallpaper");
            } catch (Throwable unused) {
            }
            if (file.exists()) {
                if (file.length() > 0) {
                    z5 = true;
                    sharedPreferences = this.f19649K;
                    if (sharedPreferences != null && !this.f19657S && !sharedPreferences.getBoolean("not_show_suggest_blur_effect_dialog", false) && (!z5 || wallpaperId != i7)) {
                        sharedPreferences2 = this.f19649K;
                        if (sharedPreferences2 == null && sharedPreferences2.getBoolean("not_show_suggest_blur_effect_dialog", false)) {
                            L();
                            return;
                        }
                        hVar = this.f19660V;
                        if (hVar != null || !hVar.isShowing()) {
                            try {
                                if (!isFinishing() && !isDestroyed()) {
                                    View inflate = getLayoutInflater().inflate(R.layout.dialog_suggest_blur_effect, (ViewGroup) null);
                                    LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                                    appCompatImageView = (AppCompatImageView) inflate.findViewById(R.id.dialog_rating_icon);
                                    TextView textView = (TextView) inflate.findViewById(R.id.dialog_rating_app_name);
                                    TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_rating_title);
                                    smoothButton = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_negative);
                                    smoothButton2 = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_never);
                                    smoothButton3 = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_positive);
                                    boolean F4 = com.bumptech.glide.d.F(this);
                                    com.bumptech.glide.d.a0(linearLayoutRound, F4);
                                    com.bumptech.glide.d.f0(textView, F4);
                                    com.bumptech.glide.d.c0(textView2, F4);
                                    com.bumptech.glide.d.X(smoothButton, F4);
                                    com.bumptech.glide.d.X(smoothButton2, F4);
                                    com.bumptech.glide.d.d0(smoothButton3, F4);
                                    if (appCompatImageView != null) {
                                        if (F4) {
                                            i6 = R.color.smooth_dialog_destructive_dark;
                                        } else {
                                            i6 = R.color.smooth_dialog_destructive_light;
                                        }
                                        i.H(appCompatImageView, ColorStateList.valueOf(i.l(this, i6)));
                                    }
                                    E1.h hVar2 = new E1.h(this);
                                    androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar2.f1071l;
                                    dVar.f4885k = inflate;
                                    dVar.f4881f = false;
                                    h f6 = hVar2.f();
                                    this.f19660V = f6;
                                    com.bumptech.glide.d.M(f6);
                                    this.f19660V.setOnDismissListener(new H3.b(3, this));
                                    if (smoothButton2 != null) {
                                        smoothButton2.setVisibility(0);
                                        final int i8 = 0;
                                        smoothButton2.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.f

                                            /* renamed from: l, reason: collision with root package name */
                                            public final /* synthetic */ MainActivity f20293l;

                                            {
                                                this.f20293l = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                switch (i8) {
                                                    case 0:
                                                        MainActivity mainActivity = this.f20293l;
                                                        mainActivity.f19657S = true;
                                                        SharedPreferences sharedPreferences4 = mainActivity.f19649K;
                                                        if (sharedPreferences4 != null) {
                                                            sharedPreferences4.edit().putBoolean("not_show_suggest_blur_effect_dialog", true).apply();
                                                        }
                                                        Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                        intent.setPackage(mainActivity.getPackageName());
                                                        intent.putExtra("extra_sync_prefs_only", true);
                                                        intent.putExtra("extra_not_show_blur_dialog", true);
                                                        mainActivity.sendBroadcast(intent);
                                                        com.bumptech.glide.d.N(mainActivity.f19660V);
                                                        return;
                                                    case 1:
                                                        MainActivity mainActivity2 = this.f20293l;
                                                        mainActivity2.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity2.f19660V);
                                                        return;
                                                    default:
                                                        MainActivity mainActivity3 = this.f20293l;
                                                        mainActivity3.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity3.f19660V);
                                                        mainActivity3.startActivity(new Intent(mainActivity3, (Class<?>) WallpaperActivity.class));
                                                        return;
                                                }
                                            }
                                        });
                                    }
                                    if (smoothButton != null) {
                                        final int i9 = 1;
                                        smoothButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.f

                                            /* renamed from: l, reason: collision with root package name */
                                            public final /* synthetic */ MainActivity f20293l;

                                            {
                                                this.f20293l = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                switch (i9) {
                                                    case 0:
                                                        MainActivity mainActivity = this.f20293l;
                                                        mainActivity.f19657S = true;
                                                        SharedPreferences sharedPreferences4 = mainActivity.f19649K;
                                                        if (sharedPreferences4 != null) {
                                                            sharedPreferences4.edit().putBoolean("not_show_suggest_blur_effect_dialog", true).apply();
                                                        }
                                                        Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                        intent.setPackage(mainActivity.getPackageName());
                                                        intent.putExtra("extra_sync_prefs_only", true);
                                                        intent.putExtra("extra_not_show_blur_dialog", true);
                                                        mainActivity.sendBroadcast(intent);
                                                        com.bumptech.glide.d.N(mainActivity.f19660V);
                                                        return;
                                                    case 1:
                                                        MainActivity mainActivity2 = this.f20293l;
                                                        mainActivity2.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity2.f19660V);
                                                        return;
                                                    default:
                                                        MainActivity mainActivity3 = this.f20293l;
                                                        mainActivity3.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity3.f19660V);
                                                        mainActivity3.startActivity(new Intent(mainActivity3, (Class<?>) WallpaperActivity.class));
                                                        return;
                                                }
                                            }
                                        });
                                    }
                                    if (smoothButton3 != null) {
                                        final int i10 = 2;
                                        smoothButton3.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.f

                                            /* renamed from: l, reason: collision with root package name */
                                            public final /* synthetic */ MainActivity f20293l;

                                            {
                                                this.f20293l = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                switch (i10) {
                                                    case 0:
                                                        MainActivity mainActivity = this.f20293l;
                                                        mainActivity.f19657S = true;
                                                        SharedPreferences sharedPreferences4 = mainActivity.f19649K;
                                                        if (sharedPreferences4 != null) {
                                                            sharedPreferences4.edit().putBoolean("not_show_suggest_blur_effect_dialog", true).apply();
                                                        }
                                                        Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                                                        intent.setPackage(mainActivity.getPackageName());
                                                        intent.putExtra("extra_sync_prefs_only", true);
                                                        intent.putExtra("extra_not_show_blur_dialog", true);
                                                        mainActivity.sendBroadcast(intent);
                                                        com.bumptech.glide.d.N(mainActivity.f19660V);
                                                        return;
                                                    case 1:
                                                        MainActivity mainActivity2 = this.f20293l;
                                                        mainActivity2.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity2.f19660V);
                                                        return;
                                                    default:
                                                        MainActivity mainActivity3 = this.f20293l;
                                                        mainActivity3.f19657S = true;
                                                        com.bumptech.glide.d.N(mainActivity3.f19660V);
                                                        mainActivity3.startActivity(new Intent(mainActivity3, (Class<?>) WallpaperActivity.class));
                                                        return;
                                                }
                                            }
                                        });
                                    }
                                    this.f19660V.show();
                                    com.bumptech.glide.d.b(this.f19660V, this, false);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                    }
                }
            }
            z5 = false;
            sharedPreferences = this.f19649K;
            if (sharedPreferences != null) {
                sharedPreferences2 = this.f19649K;
                if (sharedPreferences2 == null) {
                }
                hVar = this.f19660V;
                if (hVar != null) {
                }
                if (!isFinishing()) {
                    View inflate2 = getLayoutInflater().inflate(R.layout.dialog_suggest_blur_effect, (ViewGroup) null);
                    LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate2.findViewById(R.id.dialog_root);
                    appCompatImageView = (AppCompatImageView) inflate2.findViewById(R.id.dialog_rating_icon);
                    TextView textView3 = (TextView) inflate2.findViewById(R.id.dialog_rating_app_name);
                    TextView textView22 = (TextView) inflate2.findViewById(R.id.dialog_rating_title);
                    smoothButton = (SmoothButton) inflate2.findViewById(R.id.dialog_blur_effect_button_negative);
                    smoothButton2 = (SmoothButton) inflate2.findViewById(R.id.dialog_blur_effect_button_never);
                    smoothButton3 = (SmoothButton) inflate2.findViewById(R.id.dialog_blur_effect_button_positive);
                    boolean F42 = com.bumptech.glide.d.F(this);
                    com.bumptech.glide.d.a0(linearLayoutRound2, F42);
                    com.bumptech.glide.d.f0(textView3, F42);
                    com.bumptech.glide.d.c0(textView22, F42);
                    com.bumptech.glide.d.X(smoothButton, F42);
                    com.bumptech.glide.d.X(smoothButton2, F42);
                    com.bumptech.glide.d.d0(smoothButton3, F42);
                    if (appCompatImageView != null) {
                    }
                    E1.h hVar22 = new E1.h(this);
                    androidx.appcompat.app.d dVar2 = (androidx.appcompat.app.d) hVar22.f1071l;
                    dVar2.f4885k = inflate2;
                    dVar2.f4881f = false;
                    h f62 = hVar22.f();
                    this.f19660V = f62;
                    com.bumptech.glide.d.M(f62);
                    this.f19660V.setOnDismissListener(new H3.b(3, this));
                    if (smoothButton2 != null) {
                    }
                    if (smoothButton != null) {
                    }
                    if (smoothButton3 != null) {
                    }
                    this.f19660V.show();
                    com.bumptech.glide.d.b(this.f19660V, this, false);
                    return;
                }
                return;
            }
        }
        L();
    }

    public final void N() {
        View childAt;
        AppCompatImageView appCompatImageView;
        if (!isFinishing() && !isDestroyed()) {
            AppCompatImageView appCompatImageView2 = this.f19653O;
            k kVar = k.e;
            X0.a aVar = X0.a.f4034l;
            if (appCompatImageView2 != null) {
                ((l) ((l) com.bumptech.glide.c.c(this).d(this).r(Integer.valueOf(R.drawable.nav_background)).o(aVar)).i(kVar)).S(this.f19653O);
            }
            NavigationView navigationView = this.f19652N;
            if (navigationView != null && navigationView.getHeaderCount() > 0 && (childAt = this.f19652N.f16283q.f1647l.getChildAt(0)) != null && (appCompatImageView = (AppCompatImageView) childAt.findViewById(R.id.nav_header_background)) != null) {
                ((l) ((l) com.bumptech.glide.c.c(this).d(this).r(Integer.valueOf(R.drawable.nav_background)).o(aVar)).i(kVar)).S(appCompatImageView);
            }
        }
    }

    public final void O(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            startActivity(intent);
        } catch (Throwable unused) {
            Toast.makeText(this, R.string.application_not_found, 0).show();
        }
    }

    public final boolean P() {
        if (f3.f18255h) {
            ArrayList arrayList = new ArrayList();
            if (!j0.z(this)) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            ArrayList arrayList2 = this.f19663Y;
            try {
                String string = this.f19649K.getString("list_choose_widget", null);
                if (string != null) {
                    arrayList2 = new ArrayList(Arrays.asList(TextUtils.split(string, "‚‗‚")));
                }
            } catch (Throwable unused) {
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (arrayList2.contains("widget_weather") && !j0.y(this)) {
                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                }
                if (arrayList2.contains("widget_favorite") && !j0.x(this)) {
                    arrayList.add("android.permission.READ_CONTACTS");
                }
                if (arrayList2.contains("widget_calendar") && !j0.w(this)) {
                    arrayList.add("android.permission.READ_CALENDAR");
                }
            }
            if (!arrayList.isEmpty()) {
                i.E(this, (String[]) arrayList.toArray(new String[0]), 68);
                return true;
            }
        }
        return false;
    }

    public final void R(boolean z5) {
        int i6;
        int i7;
        int i8;
        if (z5) {
            i6 = R.color.activity_background_dark;
        } else {
            i6 = R.color.activity_background;
        }
        int l2 = i.l(this, i6);
        if (z5) {
            i7 = R.color.weather_config_card_dark;
        } else {
            i7 = R.color.weather_config_card_light;
        }
        int l5 = i.l(this, i7);
        if (z5) {
            i8 = R.color.weather_config_text_primary_dark;
        } else {
            i8 = R.color.weather_config_text_primary_light;
        }
        int l6 = i.l(this, i8);
        DrawerLayout drawerLayout = this.f19651M;
        if (drawerLayout != null) {
            drawerLayout.setBackgroundColor(l2);
        }
        SettingsView settingsView = this.f19654P;
        if (settingsView != null) {
            settingsView.setDarkMode(z5);
        }
        NavigationView navigationView = this.f19652N;
        if (navigationView != null) {
            navigationView.setBackgroundColor(l5);
            ColorStateList valueOf = ColorStateList.valueOf(l6);
            this.f19652N.setItemTextColor(valueOf);
            this.f19652N.setItemIconTintList(valueOf);
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        G();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            view.toString();
            int id = view.getId();
            if (id == R.id.action_navigation) {
                DrawerLayout drawerLayout = this.f19651M;
                if (drawerLayout != null) {
                    drawerLayout.openDrawer(8388611);
                    return;
                }
                return;
            }
            if (id != R.id.action_like && id != R.id.floating_button) {
                if (id == R.id.action_email) {
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:andywill.itplus@gmail.com"));
                    intent.putExtra("android.intent.extra.SUBJECT", "[" + getString(R.string.app_name) + "]");
                    try {
                        startActivity(Intent.createChooser(intent, getString(R.string.share_via)));
                        return;
                    } catch (ActivityNotFoundException unused) {
                        Toast.makeText(this, "There is no email client installed.", 0).show();
                        return;
                    }
                }
                if (id == R.id.action_share) {
                    try {
                        Intent intent2 = new Intent("android.intent.action.SEND");
                        intent2.setType("text/plain");
                        String str = "https://play.google.com/store/apps/details?id=" + getPackageName();
                        intent2.putExtra("android.intent.extra.SUBJECT", getString(R.string.download_app, getString(R.string.app_name)));
                        intent2.putExtra("android.intent.extra.TEXT", str);
                        startActivity(Intent.createChooser(intent2, getString(R.string.share_via)));
                        return;
                    } catch (Throwable th) {
                        th.getMessage();
                        Toast.makeText(this, R.string.application_not_found, 0).show();
                        return;
                    }
                }
                return;
            }
            com.bumptech.glide.d.N(this.f19659U);
            this.f19659U = com.bumptech.glide.d.U(this, new e(this, 0));
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.f19650L = getApplicationContext();
            setContentView(R.layout.activity_main);
            if (getPackageName().contains("luutinhit")) {
                if (this.f19650L != null) {
                    this.f19651M = (DrawerLayout) findViewById(R.id.drawer_layout);
                    this.f19652N = (NavigationView) findViewById(R.id.nav_view);
                    this.f19653O = (AppCompatImageView) findViewById(R.id.header_layout);
                    this.f19654P = (SettingsView) findViewById(R.id.scroll_settings);
                    N();
                    H(this.f19651M, false);
                    findViewById(R.id.action_like).setOnClickListener(this);
                    findViewById(R.id.action_email).setOnClickListener(this);
                    findViewById(R.id.action_share).setOnClickListener(this);
                    findViewById(R.id.action_navigation).setOnClickListener(this);
                    findViewById(R.id.floating_button).setOnClickListener(this);
                    this.f19649K = e5.b.x(this.f19650L);
                }
                this.f19661W = new d0(this);
                this.f19658T = P();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        View childAt;
        AppCompatImageView appCompatImageView;
        d0 d0Var = this.f19661W;
        if (d0Var != null) {
            d0Var.a();
            this.f19661W = null;
        }
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            if (this.f19653O != null) {
                com.bumptech.glide.c.c(applicationContext).c(applicationContext).n(this.f19653O);
            }
            NavigationView navigationView = this.f19652N;
            if (navigationView != null && navigationView.getHeaderCount() > 0 && (childAt = this.f19652N.f16283q.f1647l.getChildAt(0)) != null && (appCompatImageView = (AppCompatImageView) childAt.findViewById(R.id.nav_header_background)) != null) {
                o c6 = com.bumptech.glide.c.c(applicationContext).c(applicationContext);
                c6.getClass();
                c6.o(new m(appCompatImageView));
            }
        }
        if (this.f19656R) {
            try {
                unregisterReceiver(this.f19662X);
            } catch (Throwable unused) {
            }
            this.f19656R = false;
        }
        SettingsView settingsView = this.f19654P;
        if (settingsView != null) {
            settingsView.f20176k0 = true;
            F1.a aVar = settingsView.f20177l0;
            if (aVar != null) {
                aVar.b(null);
                settingsView.f20177l0 = null;
            }
            com.bumptech.glide.d.N(settingsView.f20173h0);
            settingsView.f20173h0 = null;
            com.bumptech.glide.d.N(settingsView.f20174i0);
            settingsView.f20174i0 = null;
            settingsView.f0 = null;
        }
        com.bumptech.glide.d.N(this.f19659U);
        this.f19659U = null;
        com.bumptech.glide.d.N(this.f19660V);
        this.f19660V = null;
        j0.A(this);
        SharedPreferences sharedPreferences = this.f19649K;
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this);
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        SharedPreferences sharedPreferences = this.f19649K;
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        if (!this.f19656R) {
            IntentFilter intentFilter = new IntentFilter("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
            intentFilter.addAction("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
            i.D(this, this.f19662X, intentFilter, null, 4);
            this.f19656R = true;
        }
        NavigationView navigationView = this.f19652N;
        if (navigationView != null) {
            navigationView.setNavigationItemSelectedListener(this);
        }
        SettingsView settingsView = this.f19654P;
        if (settingsView != null) {
            settingsView.setOnOverScrollListener(new j(29, this));
            boolean F4 = com.bumptech.glide.d.F(this);
            this.f19655Q = F4;
            R(F4);
        }
        if (!this.f19658T) {
            M();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 68) {
            this.f19658T = false;
            M();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        L();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && str.equals("dark_mode")) {
            boolean z5 = sharedPreferences.getBoolean("dark_mode", false);
            this.f19655Q = z5;
            R(z5);
        }
    }
}
