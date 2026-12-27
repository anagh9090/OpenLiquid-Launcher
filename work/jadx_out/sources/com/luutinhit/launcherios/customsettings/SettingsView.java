package com.luutinhit.launcherios.customsettings;

import F1.a;
import H3.b;
import H3.c;
import H3.f;
import I3.d;
import Z0.k;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.h;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.media.j;
import com.bumptech.glide.l;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.MainActivity;
import com.luutinhit.launcherios.activity.AnimationsActivity;
import com.luutinhit.launcherios.activity.AppsLibraryCategoryActivity;
import com.luutinhit.launcherios.activity.BlurConfigActivity;
import com.luutinhit.launcherios.activity.EditWidgetActivity;
import com.luutinhit.launcherios.activity.HiddenAppsActivity;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import com.luutinhit.launcherios.activity.LabelChangeActivity;
import com.luutinhit.launcherios.activity.LiquidGlassConfigActivity;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;
import com.luutinhit.launcherios.activity.UtilitiesActivity;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.activity.WeatherConfigActivity;
import com.luutinhit.launcherios.customsettings.SettingsView;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import g1.C1765n;
import java.io.File;
import java.util.Objects;
import u1.C2148d;
import w3.d0;
import w3.j0;

/* loaded from: classes.dex */
public class SettingsView extends d implements View.OnClickListener {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f20171m0 = 0;
    public MainActivity f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Context f20172g0;

    /* renamed from: h0, reason: collision with root package name */
    public h f20173h0;

    /* renamed from: i0, reason: collision with root package name */
    public h f20174i0;

    /* renamed from: j0, reason: collision with root package name */
    public final PackageManager f20175j0;

    /* renamed from: k0, reason: collision with root package name */
    public volatile boolean f20176k0;

    /* renamed from: l0, reason: collision with root package name */
    public a f20177l0;

    public SettingsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20176k0 = false;
        Context context2 = getContext();
        this.f20172g0 = context2;
        if (context2 != null) {
            if (context2 instanceof MainActivity) {
                this.f0 = (MainActivity) context2;
            }
            this.f20175j0 = context2.getPackageManager();
            new Thread(new c(this, 0), "SettingsAdsInit").start();
        }
        LayoutInflater.from(context).inflate(R.layout.settings_view, (ViewGroup) this, true);
        SettingsItem settingsItem = (SettingsItem) findViewById(R.id.notification_badges);
        findViewById(R.id.lock_screen).setOnClickListener(this);
        findViewById(R.id.assistive_touch).setOnClickListener(this);
        findViewById(R.id.control_center).setOnClickListener(this);
        settingsItem.setOnClickListener(this);
        findViewById(R.id.theme_studio).setOnClickListener(this);
        findViewById(R.id.config_liquid_glass).setOnClickListener(this);
        findViewById(R.id.choose_wallpaper).setOnClickListener(this);
        findViewById(R.id.config_weather).setOnClickListener(this);
        findViewById(R.id.hidden_apps).setOnClickListener(this);
        findViewById(R.id.protect_apps).setOnClickListener(this);
        findViewById(R.id.config_blur).setOnClickListener(this);
        findViewById(R.id.utilities).setOnClickListener(this);
        findViewById(R.id.change_icon).setOnClickListener(this);
        findViewById(R.id.change_label).setOnClickListener(this);
        findViewById(R.id.app_library).setOnClickListener(this);
        findViewById(R.id.config_widget).setOnClickListener(this);
        findViewById(R.id.config_animation).setOnClickListener(this);
        findViewById(R.id.make_default_launcher).setOnClickListener(this);
        findViewById(R.id.rate).setOnClickListener(this);
        findViewById(R.id.download).setOnClickListener(this);
        if (f3.f18261n) {
            try {
                String packageName = context2.getPackageName();
                String string = Settings.Secure.getString(context2.getContentResolver(), "enabled_notification_listeners");
                if (!TextUtils.isEmpty(string)) {
                    for (String str : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString != null && TextUtils.equals(packageName, unflattenFromString.getPackageName())) {
                            settingsItem.setVisibility(8);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void B(ViewGroup viewGroup, int i6, boolean z5) {
        if (viewGroup != null) {
            if (viewGroup instanceof LinearLayoutRound) {
                ((LinearLayoutRound) viewGroup).setDarkModeBackgroundColor(i6);
            }
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt instanceof SettingsItem) {
                    ((SettingsItem) childAt).setDarkMode(z5);
                }
            }
        }
    }

    public static void G(LinearLayout linearLayout, int i6) {
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = linearLayout.getChildAt(i7);
                if (childAt instanceof SettingsItem) {
                    childAt.setBackgroundResource(i6);
                }
            }
        }
    }

    public final void C(String str) {
        Context context = this.f20172g0;
        try {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str)));
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Throwable unused) {
                Toast.makeText(context, R.string.application_not_found, 0).show();
            }
        } catch (ActivityNotFoundException unused2) {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=".concat(str)));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    public final boolean D() {
        String path = this.f20172g0.getDatabasePath("app_icons.db").getPath();
        if (path != null && !path.isEmpty() && new File(path).exists()) {
            return true;
        }
        return false;
    }

    public final boolean E(String str) {
        try {
            return this.f20175j0.getPackageInfo(str, 0).packageName.equals(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void F() {
        if (!this.f20176k0) {
            try {
                Context applicationContext = this.f20172g0.getApplicationContext();
                a.a(applicationContext, applicationContext.getString(R.string.ad_unit_id), new C2148d(new j(22)), new f(this));
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final void H(final int i6, int i7) {
        int i8;
        try {
            MainActivity mainActivity = this.f0;
            if (mainActivity != null && !mainActivity.isFinishing() && !this.f0.isDestroyed()) {
                View inflate = this.f0.getLayoutInflater().inflate(R.layout.download_tool_dialog, (ViewGroup) null);
                LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
                TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_message);
                AppCompatImageView appCompatImageView = (AppCompatImageView) inflate.findViewById(R.id.dialog_preview_image);
                SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
                SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
                boolean F4 = com.bumptech.glide.d.F(this.f0);
                com.bumptech.glide.d.a0(linearLayoutRound, F4);
                com.bumptech.glide.d.f0(textView, F4);
                com.bumptech.glide.d.c0(textView2, F4);
                com.bumptech.glide.d.X(smoothButton, F4);
                com.bumptech.glide.d.d0(smoothButton2, F4);
                if (textView2 != null) {
                    textView2.setText(i7);
                }
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            i8 = 0;
                        } else {
                            i8 = R.drawable.control_center_background;
                        }
                    } else {
                        i8 = R.drawable.assistive_touch_background;
                    }
                } else {
                    i8 = R.drawable.lock_screen_background;
                }
                if (appCompatImageView != null && i8 != 0) {
                    ((l) ((l) ((l) com.bumptech.glide.c.g(this.f0.getApplicationContext()).r(Integer.valueOf(i8)).o(X0.a.f4034l)).m(C1765n.f21456c)).i(k.e)).S(appCompatImageView);
                    final int i9 = 0;
                    appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: H3.a

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ SettingsView f1502l;

                        {
                            this.f1502l = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i9) {
                                case 0:
                                    SettingsView settingsView = this.f1502l;
                                    androidx.appcompat.app.h hVar = settingsView.f20173h0;
                                    if (hVar != null && hVar.isShowing()) {
                                        settingsView.f20173h0.dismiss();
                                    }
                                    int i10 = i6;
                                    if (i10 != 0) {
                                        if (i10 != 1) {
                                            if (i10 == 2) {
                                                settingsView.C("com.luutinhit.controlcenter");
                                                return;
                                            }
                                            return;
                                        }
                                        settingsView.C("com.luutinhit.assistivetouch");
                                        return;
                                    }
                                    settingsView.C("com.luutinhit.lockscreennotificationsios");
                                    return;
                                default:
                                    SettingsView settingsView2 = this.f1502l;
                                    settingsView2.f20173h0.dismiss();
                                    int i11 = i6;
                                    if (i11 != 0) {
                                        if (i11 != 1) {
                                            if (i11 == 2) {
                                                settingsView2.C("com.luutinhit.controlcenter");
                                                return;
                                            }
                                            return;
                                        }
                                        settingsView2.C("com.luutinhit.assistivetouch");
                                        return;
                                    }
                                    settingsView2.C("com.luutinhit.lockscreennotificationsios");
                                    return;
                            }
                        }
                    });
                }
                E1.h hVar = new E1.h(this.f0);
                androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
                dVar.f4885k = inflate;
                dVar.f4881f = true;
                dVar.g = new b(0, appCompatImageView);
                h f6 = hVar.f();
                this.f20173h0 = f6;
                com.bumptech.glide.d.M(f6);
                if (smoothButton != null) {
                    smoothButton.setOnClickListener(new C3.b(3, this));
                }
                if (smoothButton2 != null) {
                    final int i10 = 1;
                    smoothButton2.setOnClickListener(new View.OnClickListener(this) { // from class: H3.a

                        /* renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ SettingsView f1502l;

                        {
                            this.f1502l = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i10) {
                                case 0:
                                    SettingsView settingsView = this.f1502l;
                                    androidx.appcompat.app.h hVar2 = settingsView.f20173h0;
                                    if (hVar2 != null && hVar2.isShowing()) {
                                        settingsView.f20173h0.dismiss();
                                    }
                                    int i102 = i6;
                                    if (i102 != 0) {
                                        if (i102 != 1) {
                                            if (i102 == 2) {
                                                settingsView.C("com.luutinhit.controlcenter");
                                                return;
                                            }
                                            return;
                                        }
                                        settingsView.C("com.luutinhit.assistivetouch");
                                        return;
                                    }
                                    settingsView.C("com.luutinhit.lockscreennotificationsios");
                                    return;
                                default:
                                    SettingsView settingsView2 = this.f1502l;
                                    settingsView2.f20173h0.dismiss();
                                    int i11 = i6;
                                    if (i11 != 0) {
                                        if (i11 != 1) {
                                            if (i11 == 2) {
                                                settingsView2.C("com.luutinhit.controlcenter");
                                                return;
                                            }
                                            return;
                                        }
                                        settingsView2.C("com.luutinhit.assistivetouch");
                                        return;
                                    }
                                    settingsView2.C("com.luutinhit.lockscreennotificationsios");
                                    return;
                            }
                        }
                    });
                }
                this.f20173h0.show();
                com.bumptech.glide.d.b(this.f20173h0, this.f0, false);
            }
        } catch (Throwable unused) {
        }
    }

    public final void I(String str) {
        Context context = this.f20172g0;
        try {
            Intent launchIntentForPackage = this.f20175j0.getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
            }
            context.startActivity(launchIntentForPackage);
        } catch (Throwable unused) {
            Toast.makeText(context, R.string.application_not_found, 0).show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            int id = view.getId();
            if (id == R.id.rate) {
                Context context = this.f0;
                if (context == null) {
                    context = this.f20172g0;
                }
                if (context != null) {
                    com.bumptech.glide.d.N(this.f20174i0);
                    this.f20174i0 = com.bumptech.glide.d.U(context, new c(this, 1));
                    return;
                }
                return;
            }
            if (id == R.id.download) {
                Context context2 = this.f20172g0;
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://dev?id=5295002497598445111"));
                    intent.addFlags(268435456);
                    context2.startActivity(intent);
                    MainActivity mainActivity = this.f0;
                    if (mainActivity != null) {
                        mainActivity.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/dev?id=5295002497598445111"));
                    intent2.addFlags(268435456);
                    context2.startActivity(intent2);
                }
            } else if (id == R.id.lock_screen) {
                if (E("com.luutinhit.lockscreennotificationsios")) {
                    try {
                        Intent intent3 = new Intent();
                        intent3.setComponent(new ComponentName("com.luutinhit.lockscreennotificationsios", "com.luutinhit.lockscreennotificationsios.MainActivity"));
                        intent3.putExtra("hideLayoutIntro", true);
                        intent3.putExtra("not_show_rating_dialog", true);
                        this.f20172g0.startActivity(intent3);
                        MainActivity mainActivity2 = this.f0;
                        if (mainActivity2 != null) {
                            mainActivity2.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                        I("com.luutinhit.lockscreennotificationsios");
                    }
                } else {
                    H(0, R.string.download_lock_screen);
                }
            } else if (id == R.id.assistive_touch) {
                if (E("com.luutinhit.assistivetouch")) {
                    try {
                        Intent intent4 = new Intent();
                        intent4.setComponent(new ComponentName("com.luutinhit.assistivetouch", "com.luutinhit.assistivetouch.MainActivity"));
                        intent4.putExtra("hideLayoutIntro", true);
                        intent4.putExtra("not_show_rating_dialog", true);
                        this.f20172g0.startActivity(intent4);
                        MainActivity mainActivity3 = this.f0;
                        if (mainActivity3 != null) {
                            mainActivity3.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        }
                    } catch (Throwable th3) {
                        th3.getMessage();
                        I("com.luutinhit.assistivetouch");
                    }
                } else {
                    H(1, R.string.download_assistive_touch);
                }
            } else if (id == R.id.control_center) {
                if (E("com.luutinhit.controlcenter")) {
                    try {
                        Intent intent5 = new Intent();
                        intent5.setComponent(new ComponentName("com.luutinhit.controlcenter", "com.luutinhit.controlcenter.MainActivity"));
                        intent5.putExtra("hideLayoutIntro", true);
                        intent5.putExtra("not_show_rating_dialog", true);
                        this.f20172g0.startActivity(intent5);
                        MainActivity mainActivity4 = this.f0;
                        if (mainActivity4 != null) {
                            mainActivity4.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        }
                    } catch (Throwable th4) {
                        th4.getMessage();
                        I("com.luutinhit.controlcenter");
                    }
                } else {
                    H(2, R.string.download_control_center);
                }
            } else if (id == R.id.theme_studio) {
                Context context3 = this.f20172g0;
                try {
                    Intent intent6 = new Intent(context3, (Class<?>) ThemeStudioActivity.class);
                    intent6.putExtra("extra_launch_source", "settings");
                    context3.startActivity(intent6);
                    MainActivity mainActivity5 = this.f0;
                    if (mainActivity5 != null) {
                        mainActivity5.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th5) {
                    Toast.makeText(context3, "Theme Studio error: " + th5.getMessage(), 1).show();
                }
            } else if (id == R.id.choose_wallpaper) {
                Context context4 = this.f20172g0;
                try {
                    context4.startActivity(new Intent(context4, (Class<?>) WallpaperActivity.class));
                    MainActivity mainActivity6 = this.f0;
                    if (mainActivity6 != null) {
                        mainActivity6.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th6) {
                    Toast.makeText(context4, "startWallpapers Error: " + th6.getMessage(), 1).show();
                }
            } else if (id == R.id.config_liquid_glass) {
                Context context5 = this.f20172g0;
                try {
                    context5.startActivity(new Intent(context5, (Class<?>) LiquidGlassConfigActivity.class));
                    MainActivity mainActivity7 = this.f0;
                    if (mainActivity7 != null) {
                        mainActivity7.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th7) {
                    Toast.makeText(context5, "Liquid Glass error: " + th7.getMessage(), 1).show();
                }
            } else if (id == R.id.config_animation) {
                Context context6 = this.f20172g0;
                try {
                    context6.startActivity(new Intent(context6, (Class<?>) AnimationsActivity.class));
                    MainActivity mainActivity8 = this.f0;
                    if (mainActivity8 != null) {
                        mainActivity8.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th8) {
                    Toast.makeText(context6, "startWallpapers Error: " + th8.getMessage(), 1).show();
                }
            } else if (id == R.id.notification_badges) {
                Context context7 = this.f20172g0;
                try {
                    context7.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                    MainActivity mainActivity9 = this.f0;
                    if (mainActivity9 != null) {
                        mainActivity9.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th9) {
                    Toast.makeText(context7, "Error: " + th9.getMessage(), 1).show();
                }
            } else if (id == R.id.config_widget) {
                Context context8 = this.f20172g0;
                try {
                    context8.startActivity(new Intent(context8, (Class<?>) EditWidgetActivity.class));
                    MainActivity mainActivity10 = this.f0;
                    if (mainActivity10 != null) {
                        mainActivity10.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th10) {
                    Toast.makeText(context8, "Error: " + th10.getMessage(), 1).show();
                }
            } else if (id == R.id.config_weather) {
                Context context9 = this.f20172g0;
                try {
                    context9.startActivity(new Intent(context9, (Class<?>) WeatherConfigActivity.class));
                    MainActivity mainActivity11 = this.f0;
                    if (mainActivity11 != null) {
                        mainActivity11.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th11) {
                    Toast.makeText(context9, "Error: " + th11.getMessage(), 1).show();
                }
            } else if (id == R.id.hidden_apps) {
                Context context10 = this.f20172g0;
                try {
                    if (D()) {
                        context10.startActivity(new Intent(context10, (Class<?>) HiddenAppsActivity.class));
                        MainActivity mainActivity12 = this.f0;
                        if (mainActivity12 != null) {
                            mainActivity12.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        }
                    } else {
                        j0.A(context10);
                        Toast.makeText(context10, R.string.start_ios_launcher_firstly, 1).show();
                    }
                } catch (Throwable th12) {
                    Toast.makeText(context10, "Error: " + th12.getMessage(), 1).show();
                }
            } else if (id == R.id.protect_apps) {
                Context context11 = this.f20172g0;
                try {
                    if (D()) {
                        context11.startActivity(new Intent(context11, (Class<?>) ProtectAppsActivity.class));
                        MainActivity mainActivity13 = this.f0;
                        if (mainActivity13 != null) {
                            mainActivity13.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                        }
                    } else {
                        j0.A(context11);
                        Toast.makeText(context11, R.string.start_ios_launcher_firstly, 1).show();
                    }
                } catch (Throwable th13) {
                    Toast.makeText(context11, "Error: " + th13.getMessage(), 1).show();
                }
            } else if (id == R.id.config_blur) {
                Context context12 = this.f20172g0;
                try {
                    context12.startActivity(new Intent(context12, (Class<?>) BlurConfigActivity.class));
                    MainActivity mainActivity14 = this.f0;
                    if (mainActivity14 != null) {
                        mainActivity14.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th14) {
                    Toast.makeText(context12, "Blur error: " + th14.getMessage(), 1).show();
                }
            } else if (id == R.id.utilities) {
                Context context13 = this.f20172g0;
                try {
                    context13.startActivity(new Intent(context13, (Class<?>) UtilitiesActivity.class));
                    MainActivity mainActivity15 = this.f0;
                    if (mainActivity15 != null) {
                        mainActivity15.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th15) {
                    Toast.makeText(context13, "startUtilities Error: " + th15.getMessage(), 1).show();
                }
            } else if (id == R.id.change_icon) {
                Context context14 = this.f20172g0;
                try {
                    context14.startActivity(new Intent(context14, (Class<?>) IconChangeActivity.class));
                    MainActivity mainActivity16 = this.f0;
                    if (mainActivity16 != null) {
                        mainActivity16.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th16) {
                    Toast.makeText(context14, "startChangeIcon Error: " + th16.getMessage(), 1).show();
                }
            } else if (id == R.id.change_label) {
                Context context15 = this.f20172g0;
                try {
                    context15.startActivity(new Intent(context15, (Class<?>) LabelChangeActivity.class));
                    MainActivity mainActivity17 = this.f0;
                    if (mainActivity17 != null) {
                        mainActivity17.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th17) {
                    Toast.makeText(context15, "startChangeLabel Error: " + th17.getMessage(), 1).show();
                }
            } else if (id == R.id.app_library) {
                Context context16 = this.f20172g0;
                try {
                    context16.startActivity(new Intent(context16, (Class<?>) AppsLibraryCategoryActivity.class));
                    MainActivity mainActivity18 = this.f0;
                    if (mainActivity18 != null) {
                        mainActivity18.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                    }
                } catch (Throwable th18) {
                    Toast.makeText(context16, "startChangeLabel Error: " + th18.getMessage(), 1).show();
                }
            } else if (id == R.id.make_default_launcher) {
                new d0(this.f20172g0).c();
            }
            Objects.toString(this.f20177l0);
            try {
                MainActivity mainActivity19 = this.f0;
                if (!this.f20176k0 && this.f20177l0 != null && mainActivity19 != null && !mainActivity19.isFinishing() && !mainActivity19.isDestroyed()) {
                    this.f20177l0.c(mainActivity19);
                }
            } catch (Throwable th19) {
                th19.getMessage();
            }
        }
    }

    public void setDarkMode(boolean z5) {
        int i6;
        if (z5) {
            i6 = R.color.weather_config_card_dark;
        } else {
            i6 = R.color.weather_config_card_light;
        }
        int l2 = i.l(this.f20172g0, i6);
        B((ViewGroup) findViewById(R.id.settings_group_suggest_apps), l2, z5);
        B((ViewGroup) findViewById(R.id.settings_group_settings_app), l2, z5);
        B((ViewGroup) findViewById(R.id.settings_group_rating_app), l2, z5);
    }

    public void setItemBackground(int i6) {
        G((LinearLayout) findViewById(R.id.settings_group_suggest_apps), i6);
        G((LinearLayout) findViewById(R.id.settings_group_settings_app), i6);
        G((LinearLayout) findViewById(R.id.settings_group_rating_app), i6);
    }
}
