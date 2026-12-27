package com.luutinhit.wallpaper.activity;

import T3.b;
import T3.i;
import android.app.WallpaperManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.B;
import androidx.fragment.app.C0184a;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class LiveWallpaperActivity extends AppCompatActivity {

    /* renamed from: G, reason: collision with root package name */
    public boolean f20745G;

    /* renamed from: H, reason: collision with root package name */
    public WallpaperManager f20746H;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_live_wallpaper);
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(this);
        this.f20746H = wallpaperManager;
        if (bundle == null) {
            if (wallpaperManager.getWallpaperInfo() != null && this.f20746H.getWallpaperInfo().getPackageName().equals(getPackageName())) {
                B B5 = B();
                B5.getClass();
                C0184a c0184a = new C0184a(B5);
                c0184a.g(new i());
                c0184a.d(false);
                this.f20745G = false;
                return;
            }
            B B6 = B();
            B6.getClass();
            C0184a c0184a2 = new C0184a(B6);
            c0184a2.g(new b());
            c0184a2.d(false);
            this.f20745G = true;
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f20745G = bundle.getBoolean("intro");
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intro", this.f20745G);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (this.f20745G && this.f20746H.getWallpaperInfo() != null && this.f20746H.getWallpaperInfo().getPackageName().equals(getPackageName())) {
            B B5 = B();
            B5.getClass();
            C0184a c0184a = new C0184a(B5);
            c0184a.f6095b = R.anim.fragment_enter;
            c0184a.f6096c = R.anim.fragment_exit;
            c0184a.f6097d = 0;
            c0184a.e = 0;
            c0184a.g(new i());
            c0184a.d(false);
            this.f20745G = false;
            return;
        }
        if (!this.f20745G) {
            if (this.f20746H.getWallpaperInfo() == null || !this.f20746H.getWallpaperInfo().getPackageName().equals(getPackageName())) {
                B B6 = B();
                B6.getClass();
                C0184a c0184a2 = new C0184a(B6);
                c0184a2.g(new b());
                c0184a2.d(false);
                this.f20745G = true;
            }
        }
    }
}
